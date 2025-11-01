package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BmX */
/* loaded from: classes6.dex */
public final class C24856BmX extends C1H4 {
    public int A00;
    public View A01;
    public Fragment A02;
    public FbUserSession A03;
    public C146426sY A04;
    public InterfaceC22548AnS A05;
    public C4H5 A06;
    public COR A07;
    public InterfaceC163967lM A08;
    public AbstractC22426AlQ A09;
    public Function1 A0A;
    public Function1 A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC22426AlQ abstractC22426AlQ = this.A09;
        List list = abstractC22426AlQ.A06;
        int size = abstractC22426AlQ instanceof C25842CGk ? ((C25842CGk) abstractC22426AlQ).A00.A08.size() : 0;
        int i = this.A00;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C43756Kke(size, 3, list, this, c479229a), new Object[]{Integer.valueOf(i), list});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22405Al5(this, 30));
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0P(null, num, 0), C0RG.A15, 0, AbstractC22352AkD.A05(iA00));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        if (this.A07 == COR.A09) {
            if (this.A09.A08) {
                InterfaceC22548AnS interfaceC22548AnS = this.A05;
                C120895ms.A01(new C25187Brs(this.A0E ? EnumC34141dR.A2n : EnumC34141dR.A3Q, null, interfaceC22548AnS, C28u.CENTER, null, null, new C22461Am1(this, 36), 78.0f, 2132018330), c120895ms, null, "cutout_sticker_entrypoint", false, false);
            }
            if (this.A0D && !this.A0E) {
                InterfaceC22548AnS interfaceC22548AnS2 = this.A05;
                boolean z2 = this.A0C;
                C120895ms.A01(new C25187Brs(z2 ? EnumC34141dR.A1i : EnumC34141dR.A3P, null, interfaceC22548AnS2, C28u.CENTER, z2 ? null : 2132023151, null, new C22461Am1(this, 37), 78.0f, 2132018330), c120895ms, null, "generated_sticker_entrypoint", false, false);
            }
        }
        if (list == null || list.isEmpty()) {
            for (int i2 = 0; i2 < size; i2++) {
                String strA0V = AbstractC10760Rg.A0V("sticker_placeholder_", i2);
                C41681s6 c41681s63 = c120895ms.A00;
                C120895ms.A01(AbstractC22354AkF.A0e(AbstractC22361AkM.A0N(AbstractC22362AkN.A0e(null, c120895ms, C01882._name_removed__res_0x7f19004c, 0), c120895ms, num, C01882._name_removed__res_0x7f19004c, 0), AbstractC165637oT.A0X(AbstractC26591CgG.A00(c41681s63), c41681s63)), c120895ms, null, strA0V, false, false);
            }
        } else {
            C120895ms.A04(c120895ms, AbstractC12100Xa.A11(list), C29951E2s.A00, new C36627Hac(5, function1A01, this));
        }
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A03(c41681s62, c77983jn, null, null, null, 1, Integer.MIN_VALUE, AbstractC165617oR.A02(c2h4A0V, jA04), i, z, true), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        return C2H5.A0P(c41681s6, c2h4A0V, c28u);
    }
}
