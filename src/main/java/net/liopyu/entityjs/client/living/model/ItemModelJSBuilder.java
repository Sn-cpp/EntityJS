package net.liopyu.entityjs.client.living.model;

import dev.latvian.mods.kubejs.typings.Info;
import net.liopyu.entityjs.entities.living.entityjs.IAnimatableJS;
import net.liopyu.entityjs.util.ContextUtils;
import net.liopyu.entityjs.util.EntityJSHelperClass;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

public class ItemModelJSBuilder<T extends LivingEntity & IAnimatableJS> {
    public transient Consumer<ContextUtils.ItemBoneRenderContext<T>> renderItem;
    public transient Object transformType;
    public transient ItemStack overrideRenderItem = null;
    public transient boolean isInRenderCallback = false;

    @Info(value = """
            Set the ItemDisplayContext to be used when rendering the item.
            
            If set outside .renderItem() callback, it is persistent across frames.
            Otherwise, the set value will be valid for that frame only.
            
            When set, Minecraft's automatic display transforms from the item's model JSON
            are applied to the item. This composes with renderItem:
            
            - transformType alone: automatic transform only
            - renderItem alone   : manual-only (ItemDisplayContext.NONE), backward compatible
            - both               : automatic transform, then renderItem tweaks layered on top
            - neither            : defaults to "third_person_right_hand"
            
            Valid values:
            - "none": no automatic transform
            - "third_person_right_hand": default, standard for held items
            - "third_person_left_hand"
            - "first_person_right_hand"
            - "first_person_left_hand"
            - "head"
            - "gui"
            - "ground"
            - "fixed"
            
            Unknown values fall back to "third_person_right_hand" and log a warning.
    
            Example usage:
            ```javascript
            builder.addRenderItemLayer(entity => "right_hand", item => {
                item.transformType("third_person_right_hand")
                item.renderItem(context => {
                    // tweaks layer on top of the automatic transform
                    context.poseStack.translate(0, 0.05, 0)
                })
            })
            """)
    public ItemModelJSBuilder<T> setTransformType(Object type) {
        this.transformType = type;
        return this;
    }

    @Info(value= """
            Override the ItemStack that will be rendered by this layer for the current bone render pass.
            
            Must be used inside renderItem() only. Otherwise, it will be rejected.
            """)
    public ItemModelJSBuilder<T> setOverrideRenderItem(ItemStack overrideStack) {
        if (this.isInRenderCallback) {
            this.overrideRenderItem = overrideStack;
        }
        return this;
    }

    /**
     * @hidden
     */
    public transient Object transformType;
    /**
    * @hidden
    */
    public transient ItemStack overrideRenderItem = null;
    /**
     * @hidden
     */
    public transient boolean isInRenderCallback = false;

    @Info(value = """
            Set the ItemDisplayContext to be used when rendering the item.
            
            If set outside .renderItem() callback, it is persistent across frames.
            Otherwise, the set value will be valid for that frame only.
            
            When set, Minecraft's automatic display transforms from the item's model JSON
            are applied to the item. This composes with renderItem:
            
            - transformType alone: automatic transform only
            - renderItem alone   : manual-only (ItemDisplayContext.NONE), backward compatible
            - both               : automatic transform, then renderItem tweaks layered on top
            - neither            : defaults to "third_person_right_hand"
            
            Valid values:
            - "none": no automatic transform
            - "third_person_right_hand": default, standard for held items
            - "third_person_left_hand"
            - "first_person_right_hand"
            - "first_person_left_hand"
            - "head"
            - "gui"
            - "ground"
            - "fixed"
            
            Unknown values fall back to "third_person_right_hand" and log a warning.
    
            Example usage:
            ```javascript
            builder.addRenderItemLayer(entity => "right_hand", item => {
                item.transformType("third_person_right_hand")
                item.renderItem(context => {
                    // tweaks layer on top of the automatic transform
                    context.poseStack.translate(0, 0.05, 0)
                })
            })
            """)
    public ItemModelJSBuilder<T> setTransformType(Object type) {
        this.transformType = type;
        return this;
    }

    @Info(value= """
            Override the ItemStack that will be rendered by this layer for the current bone render pass.
            
            Must be used inside renderItem() only. Otherwise, it will be rejected.
            """)
    public ItemModelJSBuilder<T> setOverrideRenderItem(ItemStack overrideStack) {
        if (this.isInRenderCallback) {
            this.overrideRenderItem = overrideStack;
        }
        return this;
    }

    @Info(value = """
            A Consumer determining custom rendering logic for an item on a model bone.
            
            Example usage:
            ```javascript
            itemBuilder.renderItem(context => {
                let {
                    poseStack,
                    bone,
                    item,
                    entity,
                    bufferSource,
                    partialTick,
                    packedLight,
                    packedOverlay
                } = context
            
                if (bone.name == "right_hand") {
                    poseStack.translate(0.1, 0.2, -0.05)
                    poseStack.scale(1.5, 1.5, 1.5)
                }
            })
            ```
            """)
    public ItemModelJSBuilder<T> renderItem(Consumer<ContextUtils.ItemBoneRenderContext<T>> render) {
        this.renderItem = render;
        return this;
    }

}