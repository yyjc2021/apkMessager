package p000X;

import com.google.common.base.Preconditions;
import java.util.Arrays;

/* renamed from: X.JLz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40631JLz {
    public final int[] A00;

    public C40631JLz(int... iArr) {
        Arrays.sort(iArr);
        Preconditions.checkArgument(iArr[0] > 0);
        this.A00 = iArr;
    }
}
