# onpe_android_firebase

Aplicacion Android nativa en Kotlin con Firebase Authentication y Cloud Firestore para:

- Inicio de sesion y registro por correo y contrasena.
- Consulta de elector por DNI.
- Visualizacion de comunicados oficiales.
- Resultados preliminares.

## Abrir en Android Studio

1. Abre Android Studio.
2. Selecciona **Open**.
3. Abre la carpeta [onpe_android_firebase](<C:/Users/fabia/OneDrive/Documentos/VS Code Proyectos/onpe_flutterfire/onpe_android_firebase>).
4. Espera a que Android Studio sincronice Gradle.

## Configuracion de Firebase

1. En [Firebase Console](https://console.firebase.google.com/), crea un proyecto nuevo.
2. Registra una aplicacion Android con este package name:

```text
com.example.onpefirebase
```

3. Descarga el archivo `google-services.json`.
4. Coloca el archivo dentro de:

```text
onpe_android_firebase/app/google-services.json
```

Importante:

```text
Agregar el archivo google-services.json dentro de app/ despues de registrar la aplicacion en Firebase Console.
```

5. En Firebase Console, habilita **Authentication** con el proveedor **Email/Password**.
6. Crea una base de datos **Cloud Firestore**.

## Colecciones esperadas en Firestore

### `electores`

```json
{
  "dni": "12345678",
  "nombres": "Juan Carlos",
  "apellidos": "Perez Gomez",
  "localVotacion": "I.E. Jose Maria Arguedas",
  "direccion": "Av. Principal 123",
  "mesa": "045678",
  "estado": "Habil para votar"
}
```

### `comunicados`

```json
{
  "titulo": "Inicio del proceso electoral",
  "descripcion": "La ONPE informa el inicio oficial del proceso electoral.",
  "fecha": "2026-04-26"
}
```

### `resultados`

```json
{
  "partido": "Partido Democratico",
  "votos": 12500,
  "porcentaje": 35.4
}
```

## Ejecutar localmente

1. Con `google-services.json` ya agregado, sincroniza Gradle en Android Studio.
2. Conecta un emulador o dispositivo Android.
3. Presiona **Run**.
4. Si prefieres compilar por tareas, usa el panel **Gradle** de Android Studio y ejecuta `app > Tasks > build > assembleDebug`.

## Notas

- No se incluye un `google-services.json` real.
- Si Android Studio te pide crear o actualizar el wrapper de Gradle, o descargar el SDK correspondiente, aceptalo desde tu entorno local.
- La actividad inicial es `LoginActivity`.
