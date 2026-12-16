# REST API JSON Response Schemas (/api/v1)

This document describes the OpenAPI 3.1.0 response schemas for all 13 REST API endpoints defined in the `api` directory.

---

## 1. Response Envelopes

### Success Envelope (200 OK)
All successful REST endpoints wrap their response payload in a standard success envelope:

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "type": "object",
  "required": ["data", "meta"],
  "properties": {
    "data": { 
      "description": "Endpoint-specific data payload" 
    },
    "meta": {
      "type": "object",
      "required": ["demo"],
      "properties": {
        "demo": { "type": "boolean" }
      }
    }
  }
}
```

### Error Envelope (400 / 404 / 500 / 503)
Errors return a standard error envelope:

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "type": "object",
  "required": ["error"],
  "properties": {
    "error": {
      "type": "object",
      "required": ["status", "code", "message"],
      "properties": {
        "status": { "type": "integer" },
        "code": {
          "type": "string",
          "enum": ["query_too_short", "bad_request", "not_found", "method_not_allowed", "catalog_unavailable", "internal_error"]
        },
        "message": { "type": "string" }
      }
    }
  }
}
```

---

## 2. Core Data Objects & Component Schemas

```json
{
  "PublicationType": {
    "type": "string",
    "enum": ["Βιβλίο", "Μπροσούρα", "Περιοδικό"],
    "description": "Τύπος εντύπου."
  },
  "EntityRef": {
    "type": "object",
    "description": "Πρόσωπο ή εκδότης: όνομα με qualifier, έτοιμο για εμφάνιση.",
    "required": ["documentId", "displayName"],
    "properties": {
      "documentId": { "type": "string" },
      "displayName": { "type": "string" }
    }
  },
  "MagazineRef": {
    "type": "object",
    "description": "Περιοδικό: τίτλος με qualifier και ISSN.",
    "required": ["documentId", "displayName", "issn"],
    "properties": {
      "documentId": { "type": "string" },
      "displayName": { "type": "string" },
      "issn": { "type": ["string", "null"] }
    }
  },
  "LibraryRef": {
    "type": "object",
    "description": "Βιβλιοθήκη σε λίστα.",
    "required": ["documentId", "name", "description"],
    "properties": {
      "documentId": { "type": "string" },
      "name": { "type": "string" },
      "description": { "type": ["string", "null"] }
    }
  },
  "LibraryOption": {
    "type": "object",
    "description": "Βιβλιοθήκη για το φίλτρο βιβλιοθήκης.",
    "required": ["documentId", "name"],
    "properties": {
      "documentId": { "type": "string" },
      "name": { "type": "string" }
    }
  },
  "AvailabilityLabel": {
    "type": "object",
    "description": "Σύνοψη διαθεσιμότητας: κατάσταση για το χρώμα και έτοιμο κείμενο.",
    "required": ["status", "label"],
    "properties": {
      "status": { "type": "string", "enum": ["available", "borrowed", "none"] },
      "label": { "type": "string" }
    }
  },
  "LibraryAvailability": {
    "type": "object",
    "description": "Αντίτυπα σε μία βιβλιοθήκη.",
    "required": ["documentId", "name", "total", "available", "status", "label"],
    "properties": {
      "documentId": { "type": "string" },
      "name": { "type": "string" },
      "total": { "type": "integer", "minimum": 0 },
      "available": { "type": "integer", "minimum": 0 },
      "status": { "type": "string", "enum": ["available", "borrowed"] },
      "label": { "type": "string" }
    }
  },
  "Availability": {
    "type": "object",
    "description": "Αντίτυπα και διαθέσιμα, συνολικά και ανά βιβλιοθήκη.",
    "required": ["total", "available", "libraries"],
    "properties": {
      "total": { "type": "integer", "minimum": 0 },
      "available": { "type": "integer", "minimum": 0 },
      "libraries": { "type": "array", "items": { "$ref": "#/components/schemas/LibraryAvailability" } }
    }
  },
  "PublicationSummary": {
    "type": "object",
    "description": "Κάρτα εντύπου.",
    "required": ["documentId", "title", "type", "coverUrl", "headline", "personRoles", "availability", "availabilityLabel"],
    "properties": {
      "documentId": { "type": "string" },
      "title": { "type": "string" },
      "type": { "$ref": "#/components/schemas/PublicationType" },
      "coverUrl": { "type": ["string", "null"] },
      "headline": { "type": ["string", "null"] },
      "personRoles": { "type": ["array", "null"], "items": { "type": "string" } },
      "availability": { "$ref": "#/components/schemas/Availability" },
      "availabilityLabel": { "$ref": "#/components/schemas/AvailabilityLabel" }
    }
  },
  "RoleGroup": {
    "type": "object",
    "description": "Συντελεστές ενός ρόλου.",
    "required": ["role", "isAuthor", "people"],
    "properties": {
      "role": { "type": "string" },
      "isAuthor": { "type": "boolean" },
      "people": { "type": "array", "items": { "$ref": "#/components/schemas/EntityRef" } }
    }
  },
  "PublicationDetail": {
    "type": "object",
    "description": "Όλα τα στοιχεία ενός εντύπου.",
    "required": [
      "documentId", "title", "type", "coverUrl", "headline", "personRoles", "availability", "availabilityLabel",
      "subtitle", "contributors", "publisher", "magazine", "issueNumber", "period", "isbn", "year", "pages",
      "language", "series", "edition", "subjects", "description", "summary"
    ],
    "properties": {
      "documentId": { "type": "string" },
      "title": { "type": "string" },
      "type": { "$ref": "#/components/schemas/PublicationType" },
      "coverUrl": { "type": ["string", "null"] },
      "headline": { "type": ["string", "null"] },
      "personRoles": { "type": ["array", "null"], "items": { "type": "string" } },
      "availability": { "$ref": "#/components/schemas/Availability" },
      "availabilityLabel": { "$ref": "#/components/schemas/AvailabilityLabel" },
      "subtitle": { "type": ["string", "null"] },
      "contributors": { "type": "array", "items": { "$ref": "#/components/schemas/RoleGroup" } },
      "publisher": { "oneOf": [{ "$ref": "#/components/schemas/EntityRef" }, { "type": "null" }] },
      "magazine": { "oneOf": [{ "$ref": "#/components/schemas/EntityRef" }, { "type": "null" }] },
      "issueNumber": { "type": ["string", "null"] },
      "period": { "type": ["string", "null"] },
      "isbn": { "type": ["string", "null"] },
      "year": { "type": ["integer", "null"] },
      "pages": { "type": ["integer", "null"] },
      "language": { "type": ["string", "null"] },
      "series": { "type": ["string", "null"] },
      "edition": { "type": ["string", "null"] },
      "subjects": { "type": "array", "items": { "type": "string" } },
      "description": { "type": ["string", "null"] },
      "summary": { "type": ["string", "null"] }
    }
  },
  "PageOf<T>": {
    "type": "object",
    "description": "Μία σελίδα λίστας.",
    "required": ["items", "page", "pageCount", "total"],
    "properties": {
      "items": { "type": "array", "items": { "description": "Type T" } },
      "page": { "type": "integer", "minimum": 0 },
      "pageCount": { "type": "integer", "minimum": 0 },
      "total": { "type": "integer", "minimum": 0 }
    }
  },
  "SearchCounts": {
    "type": "object",
    "description": "Πλήθη των καρτελών αναζήτησης.",
    "required": ["publications", "persons", "publishers", "magazines"],
    "properties": {
      "publications": { "type": "integer", "minimum": 0 },
      "persons": { "type": "integer", "minimum": 0 },
      "publishers": { "type": "integer", "minimum": 0 },
      "magazines": { "type": "integer", "minimum": 0 }
    }
  },
  "SearchResults": {
    "type": "object",
    "description": "Αναζήτηση: πλήθη, ενεργή καρτέλα και η πρώτη σελίδα της.",
    "required": ["counts", "tab", "publications", "persons", "publishers", "magazines"],
    "properties": {
      "counts": { "$ref": "#/components/schemas/SearchCounts" },
      "tab": { "type": "string", "enum": ["publications", "persons", "publishers", "magazines"] },
      "publications": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<PublicationSummary>" }, { "type": "null" }] },
      "persons": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<EntityRef>" }, { "type": "null" }] },
      "publishers": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<EntityRef>" }, { "type": "null" }] },
      "magazines": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<MagazineRef>" }, { "type": "null" }] }
    }
  },
  "RoleFacet": {
    "type": "object",
    "required": ["documentId", "name", "count"],
    "properties": {
      "documentId": { "type": "string" },
      "name": { "type": "string" },
      "count": { "type": "integer", "minimum": 0 }
    }
  },
  "PersonPage": {
    "type": "object",
    "required": ["person", "roles", "publications"],
    "properties": {
      "person": {
        "type": "object",
        "required": ["documentId", "displayName", "years", "biography"],
        "properties": {
          "documentId": { "type": "string" },
          "displayName": { "type": "string" },
          "years": { "type": ["string", "null"] },
          "biography": { "type": ["string", "null"] }
        }
      },
      "roles": { "type": "array", "items": { "$ref": "#/components/schemas/RoleFacet" } },
      "publications": { "$ref": "#/components/schemas/PageOf<PublicationSummary>" }
    }
  },
  "PublisherPage": {
    "type": "object",
    "required": ["publisher", "counts", "tab", "publications", "magazines"],
    "properties": {
      "publisher": {
        "type": "object",
        "required": ["documentId", "displayName", "website", "websiteHref"],
        "properties": {
          "documentId": { "type": "string" },
          "displayName": { "type": "string" },
          "website": { "type": ["string", "null"] },
          "websiteHref": { "type": ["string", "null"] }
        }
      },
      "counts": {
        "type": "object",
        "required": ["publications", "magazines"],
        "properties": {
          "publications": { "type": "integer", "minimum": 0 },
          "magazines": { "type": "integer", "minimum": 0 }
        }
      },
      "tab": { "type": "string", "enum": ["publications", "magazines"] },
      "publications": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<PublicationSummary>" }, { "type": "null" }] },
      "magazines": { "oneOf": [{ "$ref": "#/components/schemas/PageOf<MagazineRef>" }, { "type": "null" }] }
    }
  },
  "MagazinePage": {
    "type": "object",
    "required": ["magazine", "issues"],
    "properties": {
      "magazine": {
        "type": "object",
        "required": ["documentId", "displayName", "issn", "place", "periodicity", "publisher"],
        "properties": {
          "documentId": { "type": "string" },
          "displayName": { "type": "string" },
          "issn": { "type": ["string", "null"] },
          "place": { "type": ["string", "null"] },
          "periodicity": { "type": ["string", "null"] },
          "publisher": { "oneOf": [{ "$ref": "#/components/schemas/EntityRef" }, { "type": "null" }] }
        }
      },
      "issues": { "$ref": "#/components/schemas/PageOf<PublicationSummary>" }
    }
  },
  "LibraryPage": {
    "type": "object",
    "required": ["library", "publications"],
    "properties": {
      "library": {
        "type": "object",
        "required": ["documentId", "name", "description", "address", "email", "emailHref", "phone", "phoneHref", "website", "websiteHref"],
        "properties": {
          "documentId": { "type": "string" },
          "name": { "type": "string" },
          "description": { "type": ["string", "null"] },
          "address": { "type": ["string", "null"] },
          "email": { "type": ["string", "null"] },
          "emailHref": { "type": ["string", "null"] },
          "phone": { "type": ["string", "null"] },
          "phoneHref": { "type": ["string", "null"] },
          "website": { "type": ["string", "null"] },
          "websiteHref": { "type": ["string", "null"] }
        }
      },
      "publications": { "$ref": "#/components/schemas/PageOf<PublicationSummary>" }
    }
  }
}
```

---

## 3. All API Endpoints & Response Schema Table

| # | Endpoint Path | Method | Query / Path Parameters | Example Query (with all parameters) | Data Payload Schema (`data` field) |
|---|---|---|---|---|---|
| **1** | `/api/v1/recent` | GET | None | `/api/v1/recent` | `Array<PublicationSummary>` |
| **2** | `/api/v1/libraries` | GET | `page` (int, 1–999999), `pageSize` (int, 1–100) | `/api/v1/libraries?page=1&pageSize=24` | `PageOf<LibraryRef>` |
| **3** | `/api/v1/library-options` | GET | None | `/api/v1/library-options` | `Array<LibraryOption>` |
| **4** | `/api/v1/search` | GET | `q` (string, max 200, req.), `type`, `library`, `available`, `tab` | `/api/v1/search?q=ιστορία&type=Βιβλίο&library=lib_123&available=1&tab=publications` | `SearchResults` |
| **5** | `/api/v1/publications` | GET | `q`, `type`, `library`, `available`, `page` | `/api/v1/publications?q=καζαντζακης&type=Βιβλίο&library=lib_123&available=1&page=1` | `PageOf<PublicationSummary>` |
| **6** | `/api/v1/persons` | GET | `q` (string, req.), `page` | `/api/v1/persons?q=καζαντζακης&page=1` | `PageOf<EntityRef>` |
| **7** | `/api/v1/publishers` | GET | `q` (string, req.), `page` | `/api/v1/publishers?q=καστανιωτης&page=1` | `PageOf<EntityRef>` |
| **8** | `/api/v1/magazines` | GET | `q` (string, req.), `page` | `/api/v1/magazines?q=διαβαζω&page=1` | `PageOf<MagazineRef>` |
| **9** | `/api/v1/publications/{id}` | GET | `id` (path string, req.) | `/api/v1/publications/pub_987654` | `PublicationDetail` |
| **10** | `/api/v1/persons/{id}` | GET | `id` (path, req.), `role`, `type`, `available`, `page` | `/api/v1/persons/person_456?role=role_author&type=Βιβλίο&available=1&page=1` | `PersonPage` |
| **11** | `/api/v1/publishers/{id}` | GET | `id` (path, req.), `tab`, `page` | `/api/v1/publishers/pub_123?tab=publications&page=1` | `PublisherPage` |
| **12** | `/api/v1/magazines/{id}` | GET | `id` (path, req.), `page` | `/api/v1/magazines/mag_789?page=1` | `MagazinePage` |
| **13** | `/api/v1/libraries/{id}` | GET | `id` (path, req.), `type`, `available`, `page` | `/api/v1/libraries/lib_123?type=Βιβλίο&available=1&page=1` | `LibraryPage` |
| **14** | `/api/v1/openapi.json` | GET | None | `/api/v1/openapi.json` | Full OpenAPI 3.1.0 JSON document |
