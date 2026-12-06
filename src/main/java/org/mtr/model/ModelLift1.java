package org.mtr.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.mtr.data.IGui;
import org.mtr.render.MainRenderer;
import org.mtr.render.QueuedRenderLayer;
import org.mtr.render.StoredMatrixTransformations;
import org.mtr.tool.Drawing;

import java.util.function.Consumer;

/** The tiled MTR 4.0 lift cabin built with vanilla model parts. */
public final class ModelLift1 {

	private static final float DOOR_TRAVEL = 12;

	private static final ModelPart MAIN = bake(CubeListBuilder.create()
			.texOffs(0, 34).addBox(-8, 0, -8, 16, 0, 16));
	private static final ModelPart MAIN_CEILING = bake(CubeListBuilder.create()
			.texOffs(79, 44).addBox(-8, -32, -8, 16, 0, 16));
	private static final ModelPart MAIN_EDGE = bake(CubeListBuilder.create()
			.texOffs(18, 44).addBox(-4, 0, -8, 8, 0, 6)
			.texOffs(76, 33).addBox(-4, -32, -3, 8, 32, 1)
			.texOffs(28, 52).addBox(-4, -13, -4, 8, 1, 1)
			.texOffs(26, 50).addBox(-4, -2, -4, 8, 1, 1));
	private static final ModelPart MAIN_EDGE_WALL = bake(CubeListBuilder.create()
			.texOffs(76, 33).addBox(-4, -40, -3, 8, 8, 1));
	private static final ModelPart MAIN_EDGE_CEILING = bake(CubeListBuilder.create()
			.texOffs(97, 44).addBox(-4, -32, -8, 8, 0, 6));
	private static final ModelPart MAIN_CORNER = bake(CubeListBuilder.create()
			.texOffs(20, 44).addBox(2, 0, -8, 6, 0, 6)
			.texOffs(112, 62).addBox(3, -32, -3, 5, 32, 1)
			.texOffs(29, 52).addBox(5, -13, -4, 3, 1, 1)
			.texOffs(27, 50).addBox(5, -2, -4, 3, 1, 1)
			.texOffs(104, 68).addBox(2, -32, -3, 1, 32, 1), root -> {
			root.addOrReplaceChild("handrail_bottom_r1", CubeListBuilder.create()
					.texOffs(36, 50).addBox(-8, -2, -4, 3, 1, 1)
					.texOffs(38, 52).addBox(-8, -13, -4, 3, 1, 1)
					.texOffs(112, 62).addBox(-8, -32, -3, 5, 32, 1), PartPose.rotation(0, -1.5708F, 0));
			});
	private static final ModelPart MAIN_CORNER_WALL = bake(CubeListBuilder.create()
			.texOffs(112, 62).addBox(3, -40, -3, 5, 8, 1)
			.texOffs(104, 68).addBox(2, -40, -3, 1, 8, 1), root -> {
			root.addOrReplaceChild("wall_r1", CubeListBuilder.create()
					.texOffs(112, 62).addBox(-8, -40, -3, 5, 8, 1), PartPose.rotation(0, -1.5708F, 0));
			});
	private static final ModelPart MAIN_CORNER_CEILING = bake(CubeListBuilder.create()
			.texOffs(99, 44).addBox(2, -32, -8, 6, 0, 6));
	private static final ModelPart MAIN_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(0, 17).addBox(-8, 0, -8, 16, 1, 16));
	private static final ModelPart MAIN_EXTERIOR_CEILING = bake(CubeListBuilder.create()
			.texOffs(0, 0).addBox(-8, -33, -8, 16, 1, 16));
	private static final ModelPart MAIN_EXTERIOR_EDGE = bake(CubeListBuilder.create()
			.texOffs(18, 27).addBox(-4, 0, -8, 8, 1, 6));
	private static final ModelPart MAIN_EXTERIOR_EDGE_CEILING = bake(CubeListBuilder.create()
			.texOffs(18, 10).addBox(-4, -33, -8, 8, 1, 6));
	private static final ModelPart MAIN_EXTERIOR_CORNER = bake(CubeListBuilder.create()
			.texOffs(20, 27).addBox(2, 0, -8, 6, 1, 6));
	private static final ModelPart MAIN_EXTERIOR_CORNER_WALL = bake(CubeListBuilder.create()
			.texOffs(108, 68).addBox(2, -40, -3, 1, 8, 1));
	private static final ModelPart MAIN_EXTERIOR_CORNER_CEILING = bake(CubeListBuilder.create()
			.texOffs(20, 10).addBox(2, -33, -8, 6, 1, 6));
	private static final ModelPart MAIN_LIGHT = bake(CubeListBuilder.create()
			.texOffs(79, 28).addBox(-8, -32.5F, -8, 16, 0, 16));
	private static final ModelPart DOOR = bake(CubeListBuilder.create()
			.texOffs(90, 66).addBox(-16, -32, 4, 4, 32, 3)
			.texOffs(14, 84).addBox(12, -32, 4, 4, 32, 3)
			.texOffs(20, 101).addBox(-16, 0, 0, 32, 0, 8));
	private static final ModelPart DOOR_LEFT = bake(CubeListBuilder.create()
			.texOffs(52, 68).addBox(-12, -32, 6, 12, 32, 0));
	private static final ModelPart DOOR_RIGHT = bake(CubeListBuilder.create()
			.texOffs(28, 68).addBox(0, -32, 6, 12, 32, 0));
	private static final ModelPart DOOR_WALL = bake(CubeListBuilder.create()
			.texOffs(48, 0).addBox(-16, -40, 4, 32, 8, 3));
	private static final ModelPart DOOR_CEILING = bake(CubeListBuilder.create()
			.texOffs(20, 101).addBox(-16, -32, 0, 32, 0, 8));
	private static final ModelPart DOOR_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(0, 84).addBox(-16, -32, 4, 4, 32, 3)
			.texOffs(76, 66).addBox(12, -32, 4, 4, 32, 3)
			.texOffs(28, 109).addBox(-16, 0, 0, 32, 1, 8));
	private static final ModelPart DOOR_LEFT_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(0, 50).addBox(-12, -32, 6, 12, 32, 2));
	private static final ModelPart DOOR_RIGHT_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(48, 34).addBox(0, -32, 6, 12, 32, 2));
	private static final ModelPart DOOR_WALL_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(48, 17).addBox(-16, -40, 5, 32, 8, 3));
	private static final ModelPart DOOR_CEILING_EXTERIOR = bake(CubeListBuilder.create()
			.texOffs(0, 119).addBox(-16, -33, 0, 32, 1, 8));
	private static final ModelPart WALL_PATCH = bake(CubeListBuilder.create(), root -> {
			root.addOrReplaceChild("wall_r2", CubeListBuilder.create()
					.texOffs(108, 95).addBox(0, -32, 13, 4, 32, 1)
					.texOffs(30, 50).addBox(0, -2, 12, 4, 1, 1)
					.texOffs(32, 52).addBox(0, -13, 12, 4, 1, 1), PartPose.rotation(0, -1.5708F, 0));
			root.addOrReplaceChild("wall_r3", CubeListBuilder.create()
					.texOffs(108, 95).addBox(-4, -32, 13, 4, 32, 1)
					.texOffs(30, 50).addBox(-4, -2, 12, 4, 1, 1)
					.texOffs(32, 52).addBox(-4, -13, 12, 4, 1, 1), PartPose.rotation(0, 1.5708F, 0));
			});
	private static final ModelPart WALL_PATCH_WALL = bake(CubeListBuilder.create(), root -> {
			root.addOrReplaceChild("wall_r4", CubeListBuilder.create()
					.texOffs(108, 95).addBox(0, -40, 13, 4, 8, 1), PartPose.rotation(0, -1.5708F, 0));
			root.addOrReplaceChild("wall_r5", CubeListBuilder.create()
					.texOffs(108, 95).addBox(-4, -40, 13, 4, 8, 1), PartPose.rotation(0, 1.5708F, 0));
			});

	private final int width;
	private final int depth;
	private final int heightCount;
	private final int heightOffset;
	private final boolean isDoubleSided;

	public ModelLift1(int height, int width, int depth, boolean isDoubleSided) {
		this.width = width;
		this.depth = depth;
		heightCount = height - 4;
		heightOffset = -heightCount * 8;
		this.isDoubleSided = isDoubleSided;
	}

	public void scheduleRender(StoredMatrixTransformations transformations, ResourceLocation texture, int light, float frontDoorProgress, float rearDoorProgress) {
		final float frontDoorOffset = DOOR_TRAVEL * Mth.clamp(frontDoorProgress, 0, 1);
		final float rearDoorOffset = DOOR_TRAVEL * Mth.clamp(rearDoorProgress, 0, 1);
		scheduleLayer(transformations, texture, QueuedRenderLayer.LIGHT, Stage.LIGHT, LightTexture.FULL_BRIGHT, frontDoorOffset, rearDoorOffset);
		scheduleLayer(transformations, texture, QueuedRenderLayer.INTERIOR, Stage.INTERIOR, IGui.MAX_LIGHT_INTERIOR, frontDoorOffset, rearDoorOffset);
		scheduleLayer(transformations, texture, QueuedRenderLayer.EXTERIOR, Stage.EXTERIOR, light, frontDoorOffset, rearDoorOffset);
	}

	private void scheduleLayer(StoredMatrixTransformations transformations, ResourceLocation texture, QueuedRenderLayer layer, Stage stage, int light, float frontDoorOffset, float rearDoorOffset) {
		MainRenderer.scheduleRender(texture, false, layer, (poseStack, vertices, offset) -> {
			transformations.transform(poseStack, offset);
			render(new RenderContext(poseStack, vertices, light), stage, frontDoorOffset, rearDoorOffset);
			poseStack.popPose();
		});
	}

	private void render(RenderContext context, Stage renderStage, float frontDoorOffset, float rearDoorOffset) {
		for (int i = 0; i <= width; i++) {
			for (int j = 0; j <= depth; j++) {
				final float x = (i - width / 2F) * 16;
				final float z = (j - depth / 2F) * 16;

				final boolean edge1X = i == 0;
				final boolean edge2X = i == width;
				final boolean edge1Z = j == 0;
				final boolean edge2Z = j == depth;

				switch (renderStage) {
					case LIGHT:
						if (!edge1X && !edge2X && !edge1Z && !edge2Z) {
							context.render(MAIN_LIGHT, x, heightOffset, z, 0);
						}
						break;
					case INTERIOR:
					case EXTERIOR:
						final ModelPart mainPiece = renderStage == Stage.INTERIOR ? MAIN : MAIN_EXTERIOR;
						final ModelPart mainCeilingPiece = renderStage == Stage.INTERIOR ? MAIN_CEILING : MAIN_EXTERIOR_CEILING;
						final ModelPart mainEdgePiece = renderStage == Stage.INTERIOR ? MAIN_EDGE : MAIN_EXTERIOR_EDGE;
						final ModelPart mainEdgeCeilingPiece = renderStage == Stage.INTERIOR ? MAIN_EDGE_CEILING : MAIN_EXTERIOR_EDGE_CEILING;
						final ModelPart mainCornerPiece = renderStage == Stage.INTERIOR ? MAIN_CORNER : MAIN_EXTERIOR_CORNER;
						final ModelPart mainCornerWallPiece = renderStage == Stage.INTERIOR ? MAIN_CORNER_WALL : MAIN_EXTERIOR_CORNER_WALL;
						final ModelPart mainCornerCeilingPiece = renderStage == Stage.INTERIOR ? MAIN_CORNER_CEILING : MAIN_EXTERIOR_CORNER_CEILING;

						if (!edge1X && !edge2X && !edge1Z && !edge2Z) {
							context.render(mainPiece, x, 0, z, 0);
							context.render(mainCeilingPiece, x, heightOffset, z, 0);
						}

						if (edge1X && !edge2X && !edge1Z && !edge2Z) {
							context.render(mainEdgePiece, x, 0, z - 4, (float) -Math.PI / 2);
							context.render(mainEdgePiece, x, 0, z + 4, (float) -Math.PI / 2);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, MAIN_EDGE_WALL, x, z - 4, (float) -Math.PI / 2);
								renderWall(context, MAIN_EDGE_WALL, x, z + 4, (float) -Math.PI / 2);
							}
							context.render(mainEdgeCeilingPiece, x, heightOffset, z - 4, (float) -Math.PI / 2);
							context.render(mainEdgeCeilingPiece, x, heightOffset, z + 4, (float) -Math.PI / 2);
						}
						if (!edge1X && edge2X && !edge1Z && !edge2Z) {
							context.render(mainEdgePiece, x, 0, z - 4, (float) Math.PI / 2);
							context.render(mainEdgePiece, x, 0, z + 4, (float) Math.PI / 2);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, MAIN_EDGE_WALL, x, z - 4, (float) Math.PI / 2);
								renderWall(context, MAIN_EDGE_WALL, x, z + 4, (float) Math.PI / 2);
							}
							context.render(mainEdgeCeilingPiece, x, heightOffset, z - 4, (float) Math.PI / 2);
							context.render(mainEdgeCeilingPiece, x, heightOffset, z + 4, (float) Math.PI / 2);
						}
						if (!edge1X && !edge2X && !edge1Z && edge2Z && !isDoubleSided) {
							context.render(mainEdgePiece, x - 4, 0, z, 0);
							context.render(mainEdgePiece, x + 4, 0, z, 0);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, MAIN_EDGE_WALL, x - 4, z, 0);
								renderWall(context, MAIN_EDGE_WALL, x + 4, z, 0);
							}
							context.render(mainEdgeCeilingPiece, x - 4, heightOffset, z, 0);
							context.render(mainEdgeCeilingPiece, x + 4, heightOffset, z, 0);
						}

						if (edge1X && !edge2X && !edge1Z && edge2Z && (width > 2 || !isDoubleSided)) {
							context.render(mainCornerPiece, x, 0, z, 0);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, mainCornerWallPiece, x, z, 0);
							}
							context.render(mainCornerCeilingPiece, x, heightOffset, z, 0);
						}
						if (!edge1X && edge2X && !edge1Z && edge2Z && (width > 2 || !isDoubleSided)) {
							context.render(mainCornerPiece, x, 0, z, (float) Math.PI / 2);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, mainCornerWallPiece, x, z, (float) Math.PI / 2);
							}
							context.render(mainCornerCeilingPiece, x, heightOffset, z, (float) Math.PI / 2);
						}
						if (edge1X && !edge2X && edge1Z && !edge2Z && width > 2) {
							context.render(mainCornerPiece, x, 0, z, (float) -Math.PI / 2);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, mainCornerWallPiece, x, z, (float) -Math.PI / 2);
							}
							context.render(mainCornerCeilingPiece, x, heightOffset, z, (float) -Math.PI / 2);
						}
						if (!edge1X && edge2X && edge1Z && !edge2Z && width > 2) {
							context.render(mainCornerPiece, x, 0, z, (float) Math.PI);
							if (renderStage == Stage.INTERIOR) {
								renderWall(context, mainCornerWallPiece, x, z, (float) Math.PI);
							}
							context.render(mainCornerCeilingPiece, x, heightOffset, z, (float) Math.PI);
						}

						break;
				}
			}
		}

		if (renderStage == Stage.INTERIOR || renderStage == Stage.EXTERIOR) {
			final ModelPart doorLeftPiece = renderStage == Stage.INTERIOR ? DOOR_LEFT : DOOR_LEFT_EXTERIOR;
			final ModelPart doorRightPiece = renderStage == Stage.INTERIOR ? DOOR_RIGHT : DOOR_RIGHT_EXTERIOR;
			final ModelPart doorPiece = renderStage == Stage.INTERIOR ? DOOR : DOOR_EXTERIOR;
			final ModelPart doorWallPiece = renderStage == Stage.INTERIOR ? DOOR_WALL : DOOR_WALL_EXTERIOR;
			final ModelPart doorCeilingPiece = renderStage == Stage.INTERIOR ? DOOR_CEILING : DOOR_CEILING_EXTERIOR;
			final ModelPart mainEdgePiece = renderStage == Stage.INTERIOR ? MAIN_EDGE : MAIN_EXTERIOR_EDGE;
			final ModelPart mainEdgeCeilingPiece = renderStage == Stage.INTERIOR ? MAIN_EDGE_CEILING : MAIN_EXTERIOR_EDGE_CEILING;

			context.render(doorLeftPiece, frontDoorOffset, 0, 8 - depth * 8, (float) Math.PI);
			context.render(doorRightPiece, -frontDoorOffset, 0, 8 - depth * 8, (float) Math.PI);
			context.render(doorPiece, 0, 0, 8 - depth * 8, (float) Math.PI);
			renderWall(context, doorWallPiece, 0, 8 - depth * 8, (float) Math.PI);
			context.render(doorCeilingPiece, 0, heightOffset, 8 - depth * 8, (float) Math.PI);

			if (isDoubleSided) {
				context.render(doorLeftPiece, -rearDoorOffset, 0, -8 + depth * 8, 0);
				context.render(doorRightPiece, rearDoorOffset, 0, -8 + depth * 8, 0);
				context.render(doorPiece, 0, 0, -8 + depth * 8, 0);
				renderWall(context, doorWallPiece, 0, -8 + depth * 8, 0);
				context.render(doorCeilingPiece, 0, heightOffset, -8 + depth * 8, 0);
			}

			if (renderStage == Stage.INTERIOR && width == 2) {
				context.render(WALL_PATCH, 0, 0, 8 - depth * 8, (float) Math.PI);
				renderWall(context, WALL_PATCH_WALL, 0, 8 - depth * 8, (float) Math.PI);
				if (isDoubleSided) {
					context.render(WALL_PATCH, 0, 0, -8 + depth * 8, 0);
					renderWall(context, WALL_PATCH_WALL, 0, -8 + depth * 8, 0);
				}
			}

			for (int i = 1; i < width - 2; i++) {
				context.render(mainEdgePiece, -(i * 8 - width * 8 + 4), 0, -depth * 8, (float) Math.PI);
				context.render(mainEdgePiece, -(-i * 8 + width * 8 - 4), 0, -depth * 8, (float) Math.PI);
				if (renderStage == Stage.INTERIOR) {
					renderWall(context, MAIN_EDGE_WALL, -(i * 8 - width * 8 + 4), -depth * 8, (float) Math.PI);
					renderWall(context, MAIN_EDGE_WALL, -(-i * 8 + width * 8 - 4), -depth * 8, (float) Math.PI);
				}
				context.render(mainEdgeCeilingPiece, -(i * 8 - width * 8 + 4), heightOffset, -depth * 8, (float) Math.PI);
				context.render(mainEdgeCeilingPiece, -(-i * 8 + width * 8 - 4), heightOffset, -depth * 8, (float) Math.PI);
				if (isDoubleSided) {
					context.render(mainEdgePiece, i * 8 - width * 8 + 4, 0, depth * 8, 0);
					context.render(mainEdgePiece, -i * 8 + width * 8 - 4, 0, depth * 8, 0);
					if (renderStage == Stage.INTERIOR) {
						renderWall(context, MAIN_EDGE_WALL, i * 8 - width * 8 + 4, depth * 8, 0);
						renderWall(context, MAIN_EDGE_WALL, -i * 8 + width * 8 - 4, depth * 8, 0);
					}
					context.render(mainEdgeCeilingPiece, i * 8 - width * 8 + 4, heightOffset, depth * 8, 0);
					context.render(mainEdgeCeilingPiece, -i * 8 + width * 8 - 4, heightOffset, depth * 8, 0);
				}
			}
		}
	}

	private void renderWall(RenderContext context, ModelPart part, float x, float z, float yaw) {
		for (int i = 0; i < heightCount; i++) {
			context.render(part, x, -i * 8, z, yaw);
		}
	}

	private static ModelPart bake(CubeListBuilder cubes) {
		return bake(cubes, part -> { });
	}

	private static ModelPart bake(CubeListBuilder cubes, Consumer<PartDefinition> addChildren) {
		final MeshDefinition mesh = new MeshDefinition();
		// Model coordinates start at the cabin floor. The old 24-pixel pivot and its base transform cancel out.
		final PartDefinition part = mesh.getRoot().addOrReplaceChild("piece", cubes, PartPose.ZERO);
		addChildren.accept(part);
		return LayerDefinition.create(mesh, 128, 128).bakeRoot().getChild("piece");
	}

	private enum Stage { LIGHT, INTERIOR, EXTERIOR }

	private record RenderContext(PoseStack poses, VertexConsumer vertices, int light) {

		private void render(ModelPart part, float x, float y, float z, float yaw) {
			poses.pushPose();
			poses.translate(x / 16, y / 16, z / 16);
			Drawing.rotateYRadians(poses, yaw);
			part.render(poses, vertices, light, OverlayTexture.NO_OVERLAY);
			poses.popPose();
		}
	}
}
