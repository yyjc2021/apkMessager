package p000X;

import androidx.lifecycle.LifecycleOwner;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bov, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25004Bov extends C1H4 {
    public final LifecycleOwner A00;
    public final String A01;
    public final float A02;
    public final C29X A03;
    public final String A04;

    public C25004Bov(LifecycleOwner lifecycleOwner, C29X c29x, String str, String str2, float f) {
        this.A00 = lifecycleOwner;
        this.A04 = str;
        this.A02 = f;
        this.A03 = c29x;
        this.A01 = str2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29617DvY.A00);
        C2JI.A00(c479229a, new HU8(6, c2jgA00, c479229a, this), new Object[]{this.A01});
        String str = this.A04;
        float f = this.A02;
        C29X c29x = this.A03;
        String str2 = (String) c2jgA00.A00();
        C24750yX.A0G(str, 1);
        BtT btT = new BtT();
        btT.A04 = str;
        btT.A00 = f;
        btT.A01 = 0;
        btT.A02 = c29x;
        btT.A03 = null;
        btT.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btT;
    }
}
