package p000X;

import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public abstract class ELA {
    public static final PicSquare A00(C58462jc c58462jc, C58462jc c58462jc2, C58462jc c58462jc3) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (c58462jc != null) {
            builder.add((Object) new PicSquareUrlWithSize(AbstractC165607oQ.A04(c58462jc), c58462jc.A0n()));
        }
        if (c58462jc2 != null) {
            builder.add((Object) new PicSquareUrlWithSize(AbstractC165607oQ.A04(c58462jc2), c58462jc2.A0n()));
        }
        if (c58462jc3 != null) {
            builder.add((Object) new PicSquareUrlWithSize(AbstractC165607oQ.A04(c58462jc3), c58462jc3.A0n()));
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return null;
        }
        return new PicSquare(immutableListBuild);
    }
}
