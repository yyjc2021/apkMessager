package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl2 */
/* loaded from: classes6.dex */
public final class C24763Bl2 extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsFeedContent A04;
    public MigColorScheme A05;
    public List A06;
    public Function1 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        int size;
        C24734BkZ c24734BkZ;
        C24750yX.A0G(c479229a, 0);
        List list = this.A06;
        if (list.size() > AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0014)) {
            z = true;
            size = AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0014) - 1;
        } else {
            z = false;
            size = list.size();
        }
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 21));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190071)), C0RG.A0G, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19009d)).A00(this.A01);
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(AbstractC480029j.A04(c479229a)), null, AbstractC22352AkD.A0f(AbstractC480029j.A04(c479229a)));
        DJX djx = new DJX();
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        C25149BrG c25149BrG = new C25149BrG();
        c25149BrG.A00 = 2132344848;
        c25149BrG.A01 = function1A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c25149BrG, anonymousClass655A0Y, null, false);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC480029j.A05(anonymousClass655A0Y, C01882._name_removed__res_0x7f1900fb));
        boolean z3 = true;
        for (int i = 0; i < size; i++) {
            C29X c29xA003 = (i == 0 && this.A08) ? C61682qx.A00(c29xA002, C0RG.A09, 0, AbstractC480029j.A04(anonymousClass655A0Y)) : c29xA002;
            String str = ((HighlightsAttachmentContent) list.get(i)).A0E;
            if (str != null && str.length() != 0) {
                FbUserSession fbUserSession = this.A00;
                C25222BsZ c25222BsZ = new C25222BsZ(fbUserSession, c29xA003, this.A02, this.A03, (HighlightsAttachmentContent) list.get(i), this.A04, this.A05, this.A07, 0, false, z3, false);
                String str2 = ((HighlightsAttachmentContent) list.get(i)).A0B;
                C41681s6 c41681s62 = anonymousClass655A0Y.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                C24750yX.A0J(fbUserSession, ((HighlightsAttachmentContent) list.get(i)).A0B);
                AnonymousClass655.A00(AbstractC165617oR.A0H(c25222BsZ, c41681s62, c2h4A0V), anonymousClass655A0Y, str2, false);
                Integer num = ((HighlightsAttachmentContent) list.get(i)).A03;
                int i2 = CLM.A09.value;
                if (num != null && num.intValue() == i2) {
                    z3 = false;
                }
            }
        }
        if (z) {
            FbUserSession fbUserSession2 = this.A00;
            HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) list.get(size);
            HighlightsFeedContent highlightsFeedContent = this.A04;
            C22485AmP c22485AmP = this.A02;
            C22711AqC c22711AqC = this.A03;
            Function1 function1 = this.A07;
            MigColorScheme migColorScheme = this.A05;
            int iA05 = AbstractC22353AkE.A05(list, size);
            C24750yX.A0G(fbUserSession2, 1);
            AbstractC22363AkO.A1V(highlightsAttachmentContent, highlightsFeedContent, c22485AmP, c22711AqC, function1);
            C24750yX.A0G(migColorScheme, 7);
            c24734BkZ = new C24734BkZ();
            c24734BkZ.A01 = fbUserSession2;
            c24734BkZ.A04 = highlightsAttachmentContent;
            c24734BkZ.A05 = highlightsFeedContent;
            c24734BkZ.A02 = c22485AmP;
            c24734BkZ.A03 = c22711AqC;
            c24734BkZ.A07 = function1;
            c24734BkZ.A06 = migColorScheme;
            c24734BkZ.A00 = iA05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24734BkZ = null;
        }
        AnonymousClass655.A00(c24734BkZ, anonymousClass655A0Y, null, false);
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA00, djx, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
