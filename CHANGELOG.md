## v2.3.7
* Fixed emissive faces of custom models being darkened by ambient occlusion, and quads rebuilt by LDLib2 ignoring their model's ambient occlusion setting
* Fixed a JVM crash from a scene renderer freeing its buffer twice (seen with ModernFix), and slow copying of large block sets in `WorldSceneRenderer`
* Backported changes from upstream v2.2.52
  * Added JOML double vectors (`Vector2d`, `Vector3d`, `Vector4d`) to synced and persisted fields, configurators and graph ports, with codecs in `LDLibExtraCodecs`
  * Added `GraphModel#adaptConstantValue` to convert a port's value when its type changes to one the value no longer fits; by default such a port resets to its default
  * Added `TypeHandleHelpers.setCustomCodec`, a codec every constant of a type persists with, so constant nodes and variables keep values outside the class the type resolves to
  * Fixed graph ports falling out of step with a node definition that changes their type, codec, default or serialization (from an option or a newer version of the node): retyped ports losing their settings or misreading their saved value on load, and values saved before a port had a codec failing to load and costing the port its wires
  * Fixed loaded ports losing their wires over a stale or unreadable saved default; a port's default is now always its definition's, and a saved value the port's codec rejects resets it to that default
  * Fixed nested objects in the scene editor being ticked, drawn and sent mouse events once more for every ancestor
  * Fixed parallel UI test runs sharing the OS clipboard, reading each other's copies and overwriting the user's
