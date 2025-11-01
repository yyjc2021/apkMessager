package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bke, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24739Bke extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public MsgrQuicksnapArchive A02;
    public MigColorScheme A03;
    public Function1 A04;
    public Function2 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R c03rA0y;
        String strA0P;
        C26T c26tA0I;
        C24750yX.A0G(c479229a, 0);
        long j = this.A00;
        long jA02 = C2H6.A02(j, 2);
        long jA022 = C2H6.A02(j, 5);
        long jA023 = C2H6.A02(jA022, 2);
        long jA0A = AbstractC22357AkI.A0A();
        MsgrQuicksnapArchive msgrQuicksnapArchive = this.A02;
        C24750yX.A0G(msgrQuicksnapArchive, 0);
        List list = msgrQuicksnapArchive.A07;
        int size = list.size();
        if (size == 0) {
            strA0P = null;
        } else {
            String str = "";
            int i = 0;
            if (list.isEmpty()) {
                c03rA0y = C18N.A17("", 0);
            } else {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = ((MsgrQuicksnapArchiveReaction) it.next()).A01;
                    Object obj = linkedHashMapA10.get(str2);
                    if (obj == null) {
                        linkedHashMapA10.put(str2, 0);
                        obj = 0;
                    }
                    int iA01 = AnonymousClass001.A01(obj) + 1;
                    C18N.A1N(str2, linkedHashMapA10, iA01);
                    if (iA01 > i) {
                        str = str2;
                        i = iA01;
                    }
                }
                c03rA0y = C18O.A0y(str, i);
            }
            String str3 = (String) c03rA0y.first;
            if (AbstractC22356AkH.A04(c03rA0y) <= 1) {
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) AbstractC12100Xa.A0V(list);
                str3 = msgrQuicksnapArchiveReaction != null ? msgrQuicksnapArchiveReaction.A01 : null;
            }
            strA0P = AbstractC10760Rg.A0P(str3, ' ', size);
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C29432DsX.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29431DsW.A00);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29695Dwo(c479229a, this));
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C22687Apn(0, c2jgA00, this, c2jgA002, c479229a), new Object[0]);
        C1GB c1gb2 = (C1GB) C2J4.A00(c479229a, new C22490AmU(45, this, c479229a), new Object[0]);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j);
        C28u c28u = C28u.CENTER;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61692qy.A01(c29xA002, num, c28u, 1), num, AbstractC22352AkD.A06(0), 2), function1A01, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        if (!AbstractC165627oS.A1Y(c2jgA00) && !AbstractC165627oS.A1Y(c2jgA002)) {
            c2h4A0O.A00(c1gb2);
        }
        if (!this.A07) {
            if (strA0P != null) {
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num3 = C0RG.A0Y;
                C29X c29xA0X = AbstractC22362AkN.A0X(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num, 0, jA02), num2, 0, jA022), num, C28u.FLEX_START, 1), AbstractC22354AkF.A0o(0, jA023), 0, jA023);
                C41681s6 c41681s62 = c2h4A0O.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                C29X c29xA01 = C61692qy.A01(null, num3, c2gd, 1);
                Integer num4 = C0RG.A01;
                C29X c29xA012 = C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(c29xA01, num4, num, 100.0f, 0), num, c28u, 1), num, AbstractC480029j.A07(c2h4A0V, C01903.msgr_quicksnap_archive_pill_component), 2);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C29X c29xA003 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num3, c2gd, 1), num, c28u, 1), num4, 100.0f, 0), num, 60.0f, 0);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                AbstractC22358AkJ.A1E(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A09, null, C29T.A04, this.A03, null, strA0P, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V2, c29xA003);
                c26tA0I = AbstractC22355AkG.A0I(C2H5.A0C(c41681s63, c2h4A0V2, c29xA012), c41681s62, c2h4A0V, c29xA0X);
            }
            return C2H5.A0F(c41681s6, c2h4A0O, c29xA0W);
        }
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u2 = C28u.FLEX_END;
        C2GD c2gd2 = C2GD.ABSOLUTE;
        Integer num5 = C0RG.A0Y;
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(C61692qy.A01(null, num5, c2gd2, 1), num, 0, jA0A), AbstractC165607oQ.A0s(num2, 0, jA0A), num, c28u2, 1);
        C41681s6 c41681s65 = c2h4A0O.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
        C29X c29xA013 = C61692qy.A01(AbstractC165647oU.A0Q(C61692qy.A01(null, num5, c2gd2, 1), C0RG.A01, num, 100.0f, 0), num, c28u, 1);
        C41681s6 c41681s66 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
        C22930Au2 c22930Au2A05 = C22932Au4.A05(c2h4A0V4.A00);
        c22930Au2A05.A2P(this.A01);
        c22930Au2A05.A2S(this.A06);
        c22930Au2A05.A2Q(this.A03);
        c22930Au2A05.A2M(true);
        AbstractC22358AkJ.A1E(c22930Au2A05.A2N(), c41681s66, c2h4A0V4, c2h4A0V3, c29xA013);
        c26tA0I = C2H5.A0K(c41681s65, c2h4A0V3, c29xA0N, c28u2, null, enumC49622Gn);
        c2h4A0O.A00(c26tA0I);
        return C2H5.A0F(c41681s6, c2h4A0O, c29xA0W);
    }
}
