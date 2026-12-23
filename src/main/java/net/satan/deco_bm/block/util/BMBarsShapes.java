package net.satan.deco_bm.block.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public interface BMBarsShapes {

    static VoxelShape[] makeArch() {
        VoxelShape post = Block.box(7, 0, 7, 9, 16, 9);

        VoxelShape east = Shapes.or(
                Block.box(7, 0, 0, 9, 13, 2),
                Block.box(7, 13, 0, 9, 16, 9)
        );
        VoxelShape north = Shapes.or(
                Block.box(7, 0, 14, 9, 13, 16),
                Block.box(7, 13, 7, 9, 16, 16)
        );
        VoxelShape south = Shapes.or(
                Block.box(0, 0, 7, 2, 13, 9),
                Block.box(0, 13, 7, 9, 16, 9)
        );
        VoxelShape west = Shapes.or(
                Block.box(14, 0, 7, 16, 13, 9),
                Block.box(7, 13, 7, 16, 16, 9)
        );
        VoxelShape voxelshape5 = Shapes.or(east, west);
        VoxelShape voxelshape6 = Shapes.or(north, south);

        return  new VoxelShape[]{ post, north, south, voxelshape6, east,

                Shapes.or(north, east), Shapes.or(south, east),
                Shapes.or(voxelshape6, east), west,
                Shapes.or(north, west), Shapes.or(south, west),
                Shapes.or(voxelshape6, west), voxelshape5,
                Shapes.or(north, voxelshape5), Shapes.or(south, voxelshape5),
                Shapes.or(voxelshape6, voxelshape5)
        };
    }

    static VoxelShape[] makeArchAlt() {
        VoxelShape post = Block.box(7, 0, 7, 9, 16, 9);

        VoxelShape east = Shapes.or(
                Block.box(7, 0, 7, 9, 13, 9),
                Block.box(7, 13, 7, 9, 16, 16)
        );
        VoxelShape north = Shapes.or(
                Block.box(7, 0, 7, 9, 13, 9),
                Block.box(7, 13, 0, 9, 16, 9)
        );
        VoxelShape south = Shapes.or(
                Block.box(7, 0, 7, 9, 13, 9),
                Block.box(7, 13, 7, 16, 16, 9)
        );
        VoxelShape west = Shapes.or(
                Block.box(7, 0, 7, 9, 13, 9),
                Block.box(0, 13, 7, 9, 16, 9)
        );
        VoxelShape voxelshape5 = Shapes.or(east, west);
        VoxelShape voxelshape6 = Shapes.or(north, south);

        return new VoxelShape[]{post, east, west, voxelshape5, north,

                Shapes.or(east, north), Shapes.or(west, north),
                Shapes.or(voxelshape5, north), south,
                Shapes.or(east, south), Shapes.or(west, south),
                Shapes.or(voxelshape5, south), voxelshape6,
                Shapes.or(east, voxelshape6), Shapes.or(west, voxelshape6),
                Shapes.or(voxelshape5, voxelshape6)
        };
    }

    static VoxelShape[] makeReversedArch() {
        VoxelShape post = Block.box(7, 0, 7, 9, 16, 9);

        VoxelShape east = Shapes.or(
                Block.box(7, 3, 0, 9, 16, 2),
                Block.box(7, 0, 0, 9, 3, 9)
        );
        VoxelShape north = Shapes.or(
                Block.box(7, 3, 14, 9, 16, 16),
                Block.box(7, 0, 7, 9, 3, 16)
        );
        VoxelShape south = Shapes.or(
                Block.box(0, 3, 7, 2, 16, 9),
                Block.box(0, 0, 7, 9, 3, 9)
        );
        VoxelShape west = Shapes.or(
                Block.box(14, 3, 7, 16, 16, 9),
                Block.box(7, 0, 7, 16, 3, 9)
        );
        VoxelShape voxelshape5 = Shapes.or(east, west);
        VoxelShape voxelshape6 = Shapes.or(north, south);

        return  new VoxelShape[]{ post, north, south, voxelshape6, east,

                Shapes.or(north, east), Shapes.or(south, east),
                Shapes.or(voxelshape6, east), west,
                Shapes.or(north, west), Shapes.or(south, west),
                Shapes.or(voxelshape6, west), voxelshape5,
                Shapes.or(north, voxelshape5), Shapes.or(south, voxelshape5),
                Shapes.or(voxelshape6, voxelshape5)
        };
    }

    static VoxelShape[] makeReversedArchAlt() {
        VoxelShape post = Block.box(7, 0, 7, 9, 16, 9);

        VoxelShape east = Shapes.or(
                Block.box(7, 3, 7, 9, 16, 9),
                Block.box(7, 0, 7, 9, 3, 16)
        );
        VoxelShape north = Shapes.or(
                Block.box(7, 3, 7, 9, 16, 9),
                Block.box(7, 0, 0, 9, 3, 9)
        );
        VoxelShape south = Shapes.or(
                Block.box(7, 3, 7, 9, 16, 9),
                Block.box(7, 0, 7, 16, 3, 9)
        );
        VoxelShape west = Shapes.or(
                Block.box(7, 3, 7, 9, 16, 9),
                Block.box(0, 0, 7, 9, 3, 9)
        );
        VoxelShape voxelshape5 = Shapes.or(east, west);
        VoxelShape voxelshape6 = Shapes.or(north, south);

        return new VoxelShape[]{post, east, west, voxelshape5, north,

                Shapes.or(east, north), Shapes.or(west, north),
                Shapes.or(voxelshape5, north), south,
                Shapes.or(east, south), Shapes.or(west, south),
                Shapes.or(voxelshape5, south), voxelshape6,
                Shapes.or(east, voxelshape6), Shapes.or(west, voxelshape6),
                Shapes.or(voxelshape5, voxelshape6)
        };
    }

    static VoxelShape[] makeStraightHorizontalBars() {
        VoxelShape post = Block.box(7, 0, 7, 9, 16, 9);

        VoxelShape east = Block.box(7, 2, 0, 9, 14, 9);
        VoxelShape north = Block.box(7, 2, 7, 9, 14, 16);
        VoxelShape south = Block.box(0, 2, 7, 9, 14, 9);
        VoxelShape west = Block.box(7, 2, 7, 16, 14, 9);

        VoxelShape voxelshape5 = Shapes.or(east, west);
        VoxelShape voxelshape6 = Shapes.or(north, south);
        return new VoxelShape[]{
                post, north, south, voxelshape6, east,

                Shapes.or(north, east), Shapes.or(south, east),
                Shapes.or(voxelshape6, east), west,
                Shapes.or(north, west), Shapes.or(south, west),
                Shapes.or(voxelshape6, west), voxelshape5,
                Shapes.or(north, voxelshape5), Shapes.or(south, voxelshape5),
                Shapes.or(voxelshape6, voxelshape5)
        };
    }

}
