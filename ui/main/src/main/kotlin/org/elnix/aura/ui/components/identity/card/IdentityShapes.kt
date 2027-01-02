package org.elnix.aura.ui.components.identity.card

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import org.elnix.aura.database.models.IdentityCardShape

@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun IdentityCardShape.resolveShape(): Shape = when (this) {
    IdentityCardShape.RoundedSquare -> RoundedCornerShape(18)
    IdentityCardShape.Circle -> CircleShape
    IdentityCardShape.Pill -> MaterialShapes.Pill.toShape()
    IdentityCardShape.Oval -> MaterialShapes.Oval.toShape()
    IdentityCardShape.Triangle -> MaterialShapes.Triangle.toShape()
    IdentityCardShape.Diamond -> MaterialShapes.Diamond.toShape()
    IdentityCardShape.ClamShell -> MaterialShapes.ClamShell.toShape()
    IdentityCardShape.Pentagon -> MaterialShapes.Pentagon.toShape()
    IdentityCardShape.Gem -> MaterialShapes.Gem.toShape()
    IdentityCardShape.Sunny -> MaterialShapes.Sunny.toShape()
    IdentityCardShape.VerySunny -> MaterialShapes.VerySunny.toShape()
    IdentityCardShape.Cookie4Sided -> MaterialShapes.Cookie4Sided.toShape()
    IdentityCardShape.Cookie6Sided -> MaterialShapes.Cookie6Sided.toShape()
    IdentityCardShape.Cookie7Sided -> MaterialShapes.Cookie7Sided.toShape()
    IdentityCardShape.Cookie9Sided -> MaterialShapes.Cookie9Sided.toShape()
    IdentityCardShape.Cookie12Sided -> MaterialShapes.Cookie12Sided.toShape()
    IdentityCardShape.Ghostish -> MaterialShapes.Ghostish.toShape()
    IdentityCardShape.Clover4Leaf -> MaterialShapes.Clover4Leaf.toShape()
    IdentityCardShape.Clover8Leaf -> MaterialShapes.Clover8Leaf.toShape()
    IdentityCardShape.Burst -> MaterialShapes.Burst.toShape()
    IdentityCardShape.SoftBurst -> MaterialShapes.SoftBurst.toShape()
    IdentityCardShape.Boom -> MaterialShapes.Boom.toShape()
    IdentityCardShape.SoftBoom -> MaterialShapes.SoftBoom.toShape()
    IdentityCardShape.Flower -> MaterialShapes.Flower.toShape()
    IdentityCardShape.Puffy -> MaterialShapes.Puffy.toShape()
    IdentityCardShape.PuffyDiamond -> MaterialShapes.PuffyDiamond.toShape()
    IdentityCardShape.PixelCircle -> MaterialShapes.PixelCircle.toShape()
    IdentityCardShape.Bun -> MaterialShapes.Bun.toShape()
    IdentityCardShape.Heart -> MaterialShapes.Heart.toShape()
    IdentityCardShape.Fan -> MaterialShapes.Fan.toShape()
    IdentityCardShape.Arch -> MaterialShapes.Arch.toShape()
    IdentityCardShape.Slanted -> MaterialShapes.Slanted.toShape()
    IdentityCardShape.SemiCircle -> MaterialShapes.SemiCircle.toShape()
    IdentityCardShape.Arrow -> MaterialShapes.Arrow.toShape()
}
