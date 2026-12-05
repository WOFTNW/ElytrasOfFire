package org.woftnw.eof;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jspecify.annotations.NonNull;
import org.woftnw.eof.attribute.Attribute;
import org.woftnw.eof.attribute.AttributeModifierAttribute;
import org.woftnw.eof.attribute.PotionEffectAttribute;

public class DefaultFeatures {
	public static @NonNull Tribe getHiveWingTribe() {
		final Tribe tribe = new Tribe("HiveWing", NamedTextColor.GOLD);

		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 6.0, AttributeModifier.Operation.ADD_NUMBER);

		tribe.addAttribute(strength);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getIceWingTribe() {
		final Tribe tribe = new Tribe("IceWing", NamedTextColor.AQUA);

		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 6.0, AttributeModifier.Operation.ADD_NUMBER);

		tribe.addAttribute(strength);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getLeafWingTribe() {
		final Tribe tribe = new Tribe("LeafWing", NamedTextColor.DARK_GREEN);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.2, AttributeModifier.Operation.ADD_SCALAR);
		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 3.0, AttributeModifier.Operation.ADD_NUMBER);

		tribe.addAttribute(speed);
		tribe.addAttribute(strength);

		// TODO: Add abilities

		return tribe;
	}


	public static @NonNull Tribe getMudWingTribe() {
		final Tribe tribe = new Tribe("MudWing", NamedTextColor.RED);

		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 6.0, AttributeModifier.Operation.ADD_NUMBER);
		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.2, AttributeModifier.Operation.ADD_SCALAR, Entity::isUnderWater);
		final Attribute holdBreath = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.OXYGEN_BONUS, ElytrasOfFire.getPlugin(), 9, AttributeModifier.Operation.ADD_NUMBER, Entity::isUnderWater);

		tribe.addAttribute(strength);
		tribe.addAttribute(speed);
		tribe.addAttribute(holdBreath);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getNightWingTribe() {
		final Tribe tribe = new Tribe("NightWing", NamedTextColor.DARK_PURPLE);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.2, AttributeModifier.Operation.ADD_SCALAR);
		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 3.0, AttributeModifier.Operation.ADD_NUMBER);
		final Attribute nightVision = new PotionEffectAttribute(new PotionEffect(PotionEffectType.NIGHT_VISION, 30 * 20, 0, true, false, false));
		final Attribute invisibility = new PotionEffectAttribute(new PotionEffect(PotionEffectType.INVISIBILITY, 10 * 20, 0, true, false, false), Player::isSneaking);

		tribe.addAttribute(strength);
		tribe.addAttribute(speed);
		tribe.addAttribute(nightVision);
		tribe.addAttribute(invisibility);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getRainWingTribe() {
		final Tribe tribe = new Tribe("RainWing", NamedTextColor.GREEN);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.4, AttributeModifier.Operation.ADD_SCALAR);

		tribe.addAttribute(speed);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getSandWingTribe() {
		final Tribe tribe = new Tribe("SandWing", NamedTextColor.YELLOW);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.2, AttributeModifier.Operation.ADD_SCALAR);
		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 3.0, AttributeModifier.Operation.ADD_NUMBER);

		tribe.addAttribute(speed);
		tribe.addAttribute(strength);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getSeaWingTribe() {
		final Tribe tribe = new Tribe("SeaWing", NamedTextColor.BLUE);

		final Attribute nightVision = new PotionEffectAttribute(new PotionEffect(PotionEffectType.NIGHT_VISION, 30 * 20, 0, true, false, false));
		final Attribute conduitPower = new PotionEffectAttribute(new PotionEffect(PotionEffectType.CONDUIT_POWER, 3 * 20, 0, true, false, false));
		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.4, AttributeModifier.Operation.ADD_SCALAR, Player::isSwimming);

		tribe.addAttribute(nightVision);
		tribe.addAttribute(conduitPower);
		tribe.addAttribute(speed);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getSilkWingTribe() {
		final Tribe tribe = new Tribe("SilkWing", NamedTextColor.LIGHT_PURPLE);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.4, AttributeModifier.Operation.ADD_SCALAR);

		tribe.addAttribute(speed);

		// TODO: Add abilities

		return tribe;
	}

	public static @NonNull Tribe getSkyWingTribe() {
		final Tribe tribe = new Tribe("SkyWing", NamedTextColor.DARK_RED);

		final Attribute speed = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.MOVEMENT_SPEED, ElytrasOfFire.getPlugin(), 0.6, AttributeModifier.Operation.ADD_SCALAR);
		final Attribute strength = new AttributeModifierAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE, ElytrasOfFire.getPlugin(), 3.0, AttributeModifier.Operation.ADD_NUMBER);

		tribe.addAttribute(speed);
		tribe.addAttribute(strength);

		// TODO: Add abilities

		return tribe;
	}
}
