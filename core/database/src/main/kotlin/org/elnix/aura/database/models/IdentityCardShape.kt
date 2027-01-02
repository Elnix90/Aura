package org.elnix.aura.database.models

/**
 * Shapes that can be used for an identity card or its animated decorations.
 * Stored by [name] so the database stays free of Compose dependencies.
 */
public enum class IdentityCardShape {
    RoundedSquare,
    Circle,
    Pill,
    Oval,
    Triangle,
    Diamond,
    ClamShell,
    Pentagon,
    Gem,
    Sunny,
    VerySunny,
    Cookie4Sided,
    Cookie6Sided,
    Cookie7Sided,
    Cookie9Sided,
    Cookie12Sided,
    Ghostish,
    Clover4Leaf,
    Clover8Leaf,
    Burst,
    SoftBurst,
    Boom,
    SoftBoom,
    Flower,
    Puffy,
    PuffyDiamond,
    PixelCircle,
    Bun,
    Heart,
    Fan,
    Arch,
    Slanted,
    SemiCircle,
    Arrow;

    public companion object {
        public val defaultCardShape: IdentityCardShape = RoundedSquare

        public val decorShapes: List<IdentityCardShape> = entries.filterNot {
            it == RoundedSquare || it == Circle
        }

        public fun fromName(name: String?): IdentityCardShape? =
            entries.firstOrNull { it.name == name }

        public fun cardShape(stored: String?): IdentityCardShape =
            fromName(stored) ?: defaultCardShape

        public fun decorShape(stored: String?, identityId: Long): IdentityCardShape =
            fromName(stored)
                ?: decorShapes[java.lang.Math.floorMod(identityId, decorShapes.size.toLong()).toInt()]
    }
}
