package com.robdu.survivalistsmagicks.spells;

import com.mna.api.affinity.Affinity;
import com.mna.api.faction.IFaction;
import com.mna.api.particles.MAParticleType;
import com.mna.api.particles.ParticleInit;
import com.mna.api.spells.attributes.Attribute;
import com.mna.api.spells.attributes.AttributeValuePair;
import com.mna.api.spells.base.ISpellDefinition;
import com.mna.factions.Factions;
import com.mna.spells.components.PotionEffectComponent;
import com.robdu.survivalistsmagicks.effects.EffectRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import sfiomn.legendarysurvivaloverhaul.registry.SoundRegistry;

public class ComponentFrostShield extends PotionEffectComponent {
    public ComponentFrostShield(ResourceLocation guiIcon) {
        super(guiIcon, EffectRegistry.FROST_SHIELD, new AttributeValuePair(Attribute.DURATION, 15.0f, 15.0f, 100.0f,5.0f, 2.0f), new AttributeValuePair(Attribute.LESSER_MAGNITUDE, 1.0f, 1.0f, 3.0f,1.0f,4.0f));
    }

    @Override
    public Affinity getAffinity() {
        return Affinity.ICE;
    }

    @Override
    public float initialComplexity() {
        return 20.0f;
    }

    @Override
    public int requiredXPForRote() {
        return 100;
    }

    @Override
    public IFaction getFactionRequirement() {
        return Factions.UNDEAD;
    }

    @Override
    public boolean canBeOnRandomStaff() {
        return true;
    }

    @Override
    public int baselineCooldown() {
        return 10;
    }

    @Override
    public SoundEvent SoundEffect() {
        return SoundRegistry.FROSTBITE.get();
    }

    @Override
    public void SpawnParticles(Level world, Vec3 impact_position, Vec3 normal, int age, LivingEntity caster, ISpellDefinition recipe) {
        if (age <= 10) {

            double particleSpread = 1.0F;
            double v = 0.4F;
            int particleCount = 15;

            for(int i = 0; i < particleCount; ++i) {
                Vec3 velocity = new Vec3(0.0, -Math.random() * v, 0.0);

                world.addParticle(recipe.colorParticle(new MAParticleType(ParticleInit.FROST.get()), caster),
                        impact_position.x + (-particleSpread) + Math.random() * particleSpread * 2.0,
                        impact_position.y + (-particleSpread) + Math.random() * particleSpread * 2.0,
                        impact_position.z + (-particleSpread) + Math.random() * particleSpread * 2.0,
                        velocity.x,
                        velocity.y,
                        velocity.z);
            }
        }
    }
}
