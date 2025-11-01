package p000X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bka, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24735Bka extends C1H4 {
    public FbUserSession A00;
    public C26930Clt A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.text.SpannableString] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ?? A09;
        String str;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(82246);
        C273418w c273418wA002 = C273318u.A00(82127);
        C273418w c273418wA003 = C273318u.A00(82128);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 82453);
        C273418w c273418wA004 = C273318u.A00(82812);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0d, num, iBHB);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, this.A03, null, this.A05, null, 0, true, false, false, true));
        FbUserSession fbUserSession = this.A00;
        String str2 = this.A04;
        C26930Clt c26930Clt = this.A01;
        List<PeerDevice> list = this.A06;
        boolean z = this.A07;
        C27464CvY c27464CvY = (C27464CvY) C273418w.A0D(c273418wA00);
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvY.A00(c41681s62, migColorScheme);
        int i = D9Y.A01;
        LightColorScheme.A00();
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030652);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132030650);
        Object objA0D = C273418w.A0D(c273418wA01);
        C24750yX.A0C(objA0D);
        C120075lL c120075lL = (C120075lL) objA0D;
        Object objA0D2 = C273418w.A0D(c273418wA004);
        C24750yX.A0C(objA0D2);
        C27498CwB c27498CwB = (C27498CwB) objA0D2;
        EFW efwA0p = AbstractC165627oS.A0p();
        C0DK c0dkA0D = AbstractC22361AkM.A0D(c41681s62.A0C, StringLocaleUtil.A00(strA08, AbstractC480029j.A08(c2h4A0V, z ? 2132026101 : 2132022450)));
        c0dkA0D.A06(efwA0p.A01(AbstractC480329m.A00(c2h4A0V), new ViewOnClickListenerC27925DEy(fbUserSession, c2h4A0V, c120075lL, c27498CwB, this, z), migColorScheme, num), "[[full-list]]", strA082, 33);
        SpannableString spannableStringA00 = c0dkA0D.A00();
        C24750yX.A0G(spannableStringA00, 0);
        AnonymousClass578 anonymousClass578A00 = D9Y.A00(c29v, c29t, migColorScheme, spannableStringA00, AbstractC22353AkE.A02(), AbstractC22353AkE.A01(), EnumC45451zD.A09.A00(), -1L, true);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) anonymousClass578A00);
        if (list != null) {
            for (PeerDevice peerDevice : list) {
                Object objA0D3 = C273418w.A0D(c273418wA003);
                C24750yX.A0C(objA0D3);
                Object objA0D4 = C273418w.A0D(c273418wA002);
                C24750yX.A0C(objA0D4);
                D4I d4i = (D4I) objA0D4;
                Integer numA01 = peerDevice.A01();
                C5D2 c5d2A00 = ((C27452CvL) objA0D3).A00(migColorScheme, numA01, true);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A02(new C57A(null, new DRL(peerDevice, c2h4A0V, c26930Clt, this, str2, 0), null, null, null, "android.widget.Button", 0, false, false));
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A03 = c5d2A00;
                c1083656wA0c.A08((numA01 == num || (str = peerDevice.A0C) == null) ? AbstractC480029j.A08(c2h4A0V, 2132018734) : AbstractC10760Rg.A0k(AbstractC26226CZi.A00(numA01), " \u00b7 ", str));
                c1083656wA0c.A01();
                if (peerDevice.A0E) {
                    String strA083 = AbstractC480029j.A08(c2h4A0V, 2132030698);
                    A09 = new SpannableString(strA083);
                    A09.setSpan(new ForegroundColorSpan(migColorScheme.AqZ()), 0, strA083.length(), 0);
                } else {
                    A09 = peerDevice.A07 == null ? AbstractC480029j.A09(c2h4A0V, D4I.A00(c41681s62, d4i, peerDevice.A04).toString(), 2132030649) : D4I.A00(c41681s62, d4i, peerDevice.A05).toString();
                }
                c1083656wA0c.A07((CharSequence) A09);
                AbstractC22358AkJ.A1N(c1083656wA0c, builder);
            }
        }
        return DBB.A00(c41681s6, c2h4A0V, c29xA0f, dbbA00);
    }
}
