package p000X;

import android.text.Editable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24431Bfg extends C1H4 {
    public FbUserSession A00;
    public C27019CnV A01;
    public C23139Axq A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00c3  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA0a;
        String str;
        D8O d8o;
        String str2;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(148051);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C27019CnV c27019CnV = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1L(migColorScheme, 2, c27019CnV);
        CV9 cv9 = new CV9();
        cv9.A00 = fbUserSession;
        cv9.A04 = migColorScheme;
        cv9.A02 = c27019CnV;
        cv9.A05 = AbstractC16250gj.A1H(new BSN(EnumC34131dQ.A4F, 2132023270, true), new BSN(EnumC34131dQ.A4E, 2132019063, false));
        cv9.A03 = AbstractC22359AkK.A0f();
        cv9.A01 = AbstractC93754aD.A0O();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23139Axq c23139Axq = this.A02;
        BR9 br9 = (BR9) AbstractC51082Nu.A00(c479229a, c23139Axq.A0G);
        String str3 = br9.A02;
        String str4 = br9.A01;
        boolean z2 = br9.A04;
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        Integer num = C0RG.A01;
        c1287564uA0K.A02(1 - num.intValue() != 0 ? 16.0f : 8.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c1287564uA0K.A07(anonymousClass277, AbstractC165607oQ.A02(enumC45451zD));
        C29X c29xA00 = C61672qw.A00(AbstractC22361AkM.A0O(AbstractC165637oT.A0V(num, c1287564uA0K.A01(), 1), num, 1), num, C18N.A0B(C1CO.A03(), 72621239779918306L), 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c27019CnV, 117);
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c27019CnV, 59);
        if (str3 == null || str3.length() == 0) {
            z = false;
        } else {
            z = true;
            if (z2) {
            }
        }
        C24642Bj5 c24642Bj5 = new C24642Bj5();
        c24642Bj5.A00 = fbUserSession;
        c24642Bj5.A02 = migColorScheme;
        c24642Bj5.A03 = c22615AoZA0w;
        c24642Bj5.A04 = c22433AlXA0v;
        c24642Bj5.A01 = cv9;
        c24642Bj5.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24642Bj5);
        String str5 = br9.A03;
        if (str5 != null) {
            C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V.A00, migColorScheme, str5, 0);
            c2heA0h.A2X();
            c2heA0h.A2U();
            AbstractC165617oR.A1H(c2heA0h, EnumC45451zD.A04);
            AbstractC165617oR.A1C(c2heA0h, enumC45451zD);
            AbstractC93744aC.A1H(c2h4A0V, c2heA0h);
        }
        if ((str3 == null || str3.length() == 0) && str4 == null) {
            C29X c29xA0O = AbstractC22361AkM.A0O(C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001c)), num, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190002);
            Integer numValueOf = Integer.valueOf(R.raw.white_sparkle_anim);
            Integer num2 = C0RG.A00;
            c1gbA0a = AbstractC165607oQ.A0a(new C38589IRf(new C41760Jn5(null, AbstractC165647oU.A0P(null, num2, 0, jA05), numValueOf, num2, null, null)), c41681s62, c2h4A0V2, c29xA0O);
        } else {
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            C29X c29xA0L = AbstractC165637oT.A0L(C61682qx.A00(null, C0RG.A0I, 0, C18O.A05(enumC45451zD2)), AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD2)), 0, C18O.A05(enumC45451zD));
            if (z2) {
                c29xA0L = AbstractC22362AkN.A0e(c29xA0L, c2h4A0V, C01882._name_removed__res_0x7f1900b7, 0);
            }
            C41681s6 c41681s63 = c2h4A0V.A00;
            C41957JsS c41957JsS = new C41957JsS(C41681s6.A00(c41681s63), null, null, null, -1, -1, -1, true, true, true, true, true, true, true);
            Editable.Factory factory = Editable.Factory.getInstance();
            String str6 = str4;
            if (str4 == null) {
                str6 = str3;
            }
            Editable editableNewEditable = factory.newEditable(str6);
            try {
                C41957JsS.A01(editableNewEditable, c41957JsS);
                str = editableNewEditable;
            } catch (Exception e) {
                C18960nH.A0I("MetaAiThreadSummaryResultComponent", "Failed to apply rich text formatting", e);
                str = str3;
                if (str4 != null) {
                    str = str4;
                }
            }
            C29X c29xA0R = AbstractC165637oT.A0R(null, C0RG.A0N, 2, true);
            long jA04 = AbstractC165617oR.A04();
            C2GO c2goA00 = C2GL.A00(c41681s63);
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s63, migColorScheme, str, 0);
            c2heA0h2.A2c();
            c2heA0h2.A2U();
            C2H9 c2h9A2N = c2heA0h2.A2N();
            if (str4 == null) {
                int i = br9.A00;
                boolean z3 = !z2;
                D8O.A01((D8O) C273418w.A0D(c23139Axq.A03), "total_chunk_rendered", String.valueOf(i));
                if (i == 1) {
                    d8o = (D8O) C273418w.A0D(c23139Axq.A03);
                    str2 = "first_token_rendered";
                } else if (z3) {
                    d8o = (D8O) C273418w.A0D(c23139Axq.A03);
                    str2 = "last_token_rendered";
                }
                D8O.A00(d8o, str2);
            }
            c1gbA0a = new C22828AsM(AbstractC22358AkJ.A0U(c2h9A2N, c29xA0L, c2goA00), c29xA0R, null, null, null, null, jA04, jA04, false, true, false, false, true, true);
        }
        c2h4A0V.A00(c1gbA0a);
        return C2H5.A0G(c41681s6, c2h4A0V, c29xA00);
    }
}
