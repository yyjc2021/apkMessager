package p000X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.INc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38483INc extends C1H4 {
    public long A00;
    public C29X A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A04.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43743KkR.A00(c479229a, 42), AbstractC22352AkD.A1a());
        long j = this.A00;
        C29X c29x = this.A01;
        Function0 function0 = this.A05;
        C43764Kkm c43764KkmA00 = C43764Kkm.A00(c479229a, drawableA00, this, 16);
        C24750yX.A0G(c29x, 2);
        IMS ims = new IMS();
        ims.A00 = j;
        ims.A01 = c29x;
        ims.A03 = function0;
        ims.A02 = c43764KkmA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ims;
    }
}
