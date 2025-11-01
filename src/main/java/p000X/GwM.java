package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GwM implements HOG {
    public final /* synthetic */ EVd A00;
    public final /* synthetic */ boolean A01;

    public GwM(EVd eVd, boolean z) {
        this.A00 = eVd;
        this.A01 = z;
    }

    @Override // p000X.HOG
    public final void CZ9(int i) {
        C34664GdI c34664GdI = this.A00.A01;
        if (c34664GdI == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        boolean z = this.A01;
        EVd eVd = c34664GdI.A0D;
        ImmutableList immutableList = (ImmutableList) c34664GdI.A0I.get(i == 0 ? 0 : 1);
        ImmutableList immutableList2 = c34664GdI.A0F;
        C24750yX.A0G(immutableList2, 1);
        EVd.A01(eVd, immutableList, immutableList2, i, z, true);
    }
}
