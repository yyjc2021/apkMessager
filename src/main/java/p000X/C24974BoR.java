package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24974BoR extends C1H4 {
    public static final List A04 = AbstractC16250gj.A1H(EnumC25946CKs.A02, EnumC25946CKs.A03);
    public EnumC25946CKs A00;
    public MigColorScheme A01;
    public Function1 A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, AbstractC22359AkK.A07());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        C29X c29xA01 = C61692qy.A01(null, C0RG.A01, "android.widget.AbsListView", zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = 0;
        for (Object obj : A04) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EnumC25946CKs enumC25946CKs = (EnumC25946CKs) obj;
            MigColorScheme migColorScheme = this.A01;
            boolean zA1W = C18O.A1W(this.A00, enumC25946CKs);
            if (!this.A03) {
                z = true;
                if (enumC25946CKs != EnumC25946CKs.A02) {
                    z = false;
                }
            }
            Function1 function1 = this.A02;
            C24750yX.A0G(migColorScheme, 1);
            AbstractC93754aD.A1M(enumC25946CKs, function1);
            C24630Bit c24630Bit = new C24630Bit();
            c24630Bit.A02 = migColorScheme;
            c24630Bit.A00 = i;
            c24630Bit.A05 = zA1W;
            c24630Bit.A04 = z;
            c24630Bit.A01 = enumC25946CKs;
            c24630Bit.A03 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24630Bit);
            i = i2;
        }
        c6g4A05.A2d(C2H5.A0F(c41681s62, c2h4A0V2, c29xA01));
        MigColorScheme migColorScheme2 = this.A01;
        c6g4A05.A2W(migColorScheme2.B7V());
        c6g4A05.A2S(16.0f);
        c6g4A05.A2i(zA1b);
        c6g4A05.A2X(migColorScheme2.BHB());
        c6g4A05.A2U(0.0f);
        return AbstractC165617oR.A0J(c6g4A05.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
