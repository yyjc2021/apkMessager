package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class INH extends C1H4 {
    public MFX A00;
    public BTO A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        K7B k7b;
        C24750yX.A0G(c479229a, 0);
        BTO bto = this.A01;
        String str = bto.A01;
        Integer num = C0RG.A00;
        JWT jwt = new JWT(str, null, num);
        JW1 jw1 = new JW1(bto.A02, null);
        boolean z = this.A06;
        boolean z2 = !z;
        MFX mfx = this.A00;
        if (mfx == null || mfx == MFX.A03 || z) {
            k7b = null;
        } else {
            k7b = new K7B(null, EnumC39762IuV.A03, EnumC39829Iva.A02, num, this.A02, new C43769Kkr(this, 13));
        }
        SY2 sy2 = (SY2) bto.A00;
        Integer num2 = C0RG.A01;
        return new IQQ(CallerContext.A08, null, k7b, new K7D(sy2, num2), jw1, jwt, num, num2, num, new C43769Kkr(this, 14), z2);
    }
}
