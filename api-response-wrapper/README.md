# API Response Wrapper Utility

Reusable standard API response wrapper for Spring Boot applications.

## Features
- Generic response structure
- Success/failure handling
- Timestamp support
- Easy integration

## Tech Stack
- Java 17
- Spring Boot
- Lombok

## Example Response

```json
{
  "success": true,
  "message": "User fetched successfully",
  "data": {
    "id": 1,
    "name": "Bala"
  },
  "timestamp": "current time"
}