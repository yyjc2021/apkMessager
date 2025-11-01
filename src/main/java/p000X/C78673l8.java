package p000X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3l8 */
/* loaded from: classes3.dex */
public final class C78673l8 extends C1H4 {
    public final C29X A00;
    public final EnumC78663l7 A01;
    public final Integer A02;
    public final Integer A03;

    @NeverInline
    public C78673l8(C29X c29x, EnumC78663l7 enumC78663l7, Integer num, Integer num2) {
        C24750yX.A0G(enumC78663l7, 1);
        C24750yX.A0G(num, 2);
        this.A01 = enumC78663l7;
        this.A03 = num;
        this.A02 = num2;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC45771zl enumC45771zl;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        EnumC78663l7 enumC78663l7 = this.A01;
        Integer num = this.A03;
        Integer num2 = this.A02;
        C29X c29x = this.A00;
        C24750yX.A0G(enumC78663l7, 1);
        C24750yX.A0G(num, 2);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        EnumC34131dQ enumC34131dQA00 = AbstractC78683l9.A00(enumC78663l7);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC45771zl = EnumC45771zl.SIZE_16;
        } else {
            if (iIntValue != 1 && iIntValue != 2) {
                throw new C0zg();
            }
            enumC45771zl = EnumC45771zl.SIZE_32;
        }
        MigColorScheme migColorSchemeA00 = AbstractC78693lA.A00(c41681s6);
        int iB7P = num2 == null ? migColorSchemeA00.B7P() : migColorSchemeA00.CsG(AbstractC78703lB.A00(num2));
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(c45761zk.A0B(enumC34131dQA00, enumC45771zl, iB7P));
        c2ggA05.A2P(iB7P);
        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
        AbstractC49322Fi.A00(c2ggA05, c29x);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }
}
