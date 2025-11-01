package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Bkd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24738Bkd extends C1H4 {
    public long A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public C273418w A03;
    public C27648CzJ A04;
    public C23906BQj A05;
    public MigColorScheme A06;
    public String A07;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C1GB c1gbA00;
        EnumC34131dQ enumC34131dQ;
        Map map;
        C24750yX.A0G(c479229a, 0);
        C23906BQj c23906BQj = this.A05;
        if (c23906BQj == null || (map = c23906BQj.A08) == null || map.isEmpty()) {
            C273418w.A0G(this.A03);
            if (C27746D2h.A00(this.A02) && c23906BQj != null && C18O.A1Y(c23906BQj.A04, false)) {
                return null;
            }
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C23906BQj c23906BQj2 = this.A05;
        String strA09 = AbstractC480029j.A09(c2h4A0V, String.valueOf(c23906BQj2 != null ? c23906BQj2.A05 : null), 2132020930);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A06;
        C29Y c29y = C29X.A02;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(AbstractC22363AkO.A0N(null, EnumC45451zD.A05, 0, C18O.A05(EnumC45451zD.A06)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA09, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        if (c23906BQj == null || !C18O.A1Y(c23906BQj.A04, false)) {
            C57C c57cA02 = AbstractC27822D5y.A02(EnumC34131dQ.A4U, this.A06, "", 0);
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023765);
            C22580Anz c22580Anz = new C22580Anz(this, c2h4A0V, 17);
            SpannableString spannableString = new SpannableString(strA08);
            spannableString.setSpan(c22580Anz, 0, strA08.length(), 17);
            C23906BQj c23906BQj3 = this.A05;
            SpannableStringBuilder spannableStringBuilderAppend = AbstractC165607oQ.A0A(AbstractC480029j.A09(c2h4A0V, String.valueOf(c23906BQj3 != null ? c23906BQj3.A05 : null), 2132023766)).append((CharSequence) " ").append((CharSequence) spannableString);
            c41681s6 = c2h4A0V.A00;
            C58H c58hA05 = C58G.A05(c41681s6);
            DAl dAlA01 = DAl.A01();
            dAlA01.A08(AbstractC480029j.A09(c2h4A0V, String.valueOf(c23906BQj3 != null ? c23906BQj3.A05 : null), 2132023767));
            C24750yX.A0F(spannableStringBuilderAppend);
            dAlA01.A02 = AbstractC22743Aqr.A01(SpannableString.valueOf(spannableStringBuilderAppend), 3);
            dAlA01.A03 = c57cA02;
            dAlA01.A07 = this.A06;
            c1gbA00 = DAl.A00(c58hA05, dAlA01);
        } else {
            C23906BQj c23906BQj4 = this.A05;
            Map map2 = c23906BQj4 != null ? c23906BQj4.A08 : null;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (map2 != null && !map2.isEmpty()) {
                Iterator itA12 = AnonymousClass001.A12(map2);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    switch (strA0j.hashCode()) {
                        case -785854187:
                            if (!strA0j.equals("IMMERSIVE_PROFILE_WORK_EXPERIENCES")) {
                                enumC34131dQ = EnumC34131dQ.A4V;
                                break;
                            } else {
                                enumC34131dQ = EnumC34131dQ.A1I;
                                break;
                            }
                        case -756014781:
                            if (strA0j.equals("IMMERSIVE_PROFILE_EDUCATIONAL_EXPERIENCES")) {
                                enumC34131dQ = EnumC34131dQ.A45;
                                break;
                            }
                            break;
                        case -702816501:
                            if (strA0j.equals("IMMERSIVE_PROFILE_HOMETOWN")) {
                                enumC34131dQ = EnumC34131dQ.A4O;
                                break;
                            }
                            break;
                        case -329979221:
                            if (strA0j.equals("IMMERSIVE_PROFILE_CURRENT_CITY")) {
                                enumC34131dQ = EnumC34131dQ.A5l;
                                break;
                            }
                            break;
                    }
                    C57C c57cA022 = AbstractC27822D5y.A02(enumC34131dQ, this.A06, "", 0);
                    DAl dAlA012 = DAl.A01();
                    dAlA012.A08((CharSequence) entryA13.getValue());
                    dAlA012.A03 = c57cA022;
                    dAlA012.A07 = this.A06;
                    InterfaceC163557ke interfaceC163557keA05 = dAlA012.A05();
                    C24750yX.A0C(interfaceC163557keA05);
                    arrayListA0t.add(interfaceC163557keA05);
                }
            }
            c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            if (!arrayListA0t.isEmpty()) {
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    AbstractC22359AkK.A1L(c2h4A0V2, (InterfaceC163557ke) it.next(), AbstractC22353AkE.A0X(c2h4A0V2));
                }
            }
            c1gbA00 = C2H5.A03(c41681s6, c2h4A0V2);
        }
        c2h4A0V.A00(c1gbA00);
        C273418w.A0G(this.A03);
        if (!C27746D2h.A00(this.A02)) {
            ((C22583Ao2) AbstractC272018e.A05(82505)).A01(EnumC81693qi.A1Q, this.A01, C2KO.A0H, this.A07, this.A00);
            C57C c57cA023 = AbstractC27822D5y.A02(EnumC34131dQ.A0J, this.A06, "", 0);
            C58H c58hA052 = C58G.A05(c41681s6);
            DAl dAlA013 = DAl.A01();
            DAl.A03(dAlA013, c2h4A0V, 2132035269);
            dAlA013.A03 = c57cA023;
            MigColorScheme migColorScheme2 = this.A06;
            dAlA013.A07 = migColorScheme2;
            C24750yX.A0G(migColorScheme2, 0);
            dAlA013.A05 = AbstractC22601AoK.A01(EnumC45771zl.SIZE_32, migColorScheme2, "");
            dAlA013.A06(new C57A(null, DRS.A00(this, 147), null, null, null, "android.widget.RadioButton", 1, false, false));
            AbstractC22359AkK.A1L(c2h4A0V, dAlA013.A05(), c58hA052);
        }
        return C2H5.A03(c41681s62, c2h4A0V);
    }
}
