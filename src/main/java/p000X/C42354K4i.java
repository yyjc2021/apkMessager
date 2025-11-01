package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;
import com.facebook.orca.R;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.K4i */
/* loaded from: classes8.dex */
public final class C42354K4i implements C4FJ {

    /* renamed from: $t */
    public final int f2360$t;
    public final Object A00;

    public C42354K4i(Object obj, int i) {
        this.f2360$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0240  */
    @Override // p000X.C4FJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) {
        String str;
        GDPRConsentsActivity gDPRConsentsActivity;
        C0A7 c0a7A1A;
        int i;
        String strA02;
        C37773HxD c37773HxD;
        GDPRConsentsActivity gDPRConsentsActivity2;
        C40826JUd c40826JUd;
        C40826JUd c40826JUd2;
        DialogC37024HhJ dialogC37024HhJ;
        Integer num;
        C40826JUd c40826JUd3;
        J63 j63;
        C41800Jnn c41800Jnn;
        EnumC39839Ivk enumC39839Ivk;
        switch (this.f2360$t) {
            case 0:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                switch (str3.hashCode()) {
                    case -2086721885:
                        if (str3.equals("gdpr_checkup_back")) {
                            GDPRConsentsActivity.A1E((GDPRConsentsActivity) this.A00);
                            break;
                        }
                        GDPRConsentsActivity gDPRConsentsActivity3 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity3.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case -2086359889:
                        str = "gdpr_checkup_next";
                        if (str3.equals(str)) {
                            gDPRConsentsActivity = (GDPRConsentsActivity) this.A00;
                            ImmutableList immutableList2 = GDPRConsentsActivity.A0K;
                            C40978Ja8 c40978Ja8 = gDPRConsentsActivity.A02;
                            C06D.A02(c40978Ja8);
                            if (c40978Ja8.A03()) {
                                C0X0 c0x0BH4 = gDPRConsentsActivity.BH4();
                                C40978Ja8 c40978Ja82 = gDPRConsentsActivity.A02;
                                C06D.A02(c40978Ja82);
                                c0a7A1A = GDPRConsentsActivity.A1A(gDPRConsentsActivity, c40978Ja82.A00 != -1 ? C0RG.A00 : C0RG.A01);
                                C40978Ja8 c40978Ja83 = gDPRConsentsActivity.A02;
                                C06D.A02(c40978Ja83);
                                if (c40978Ja83.A03()) {
                                    c40978Ja83.A00++;
                                }
                                C40978Ja8 c40978Ja84 = gDPRConsentsActivity.A02;
                                C06D.A02(c40978Ja84);
                                Fragment fragmentA0a = c0x0BH4.A0a(c40978Ja84.A02());
                                if (fragmentA0a != null) {
                                    c0a7A1A.A0N(fragmentA0a);
                                    c0a7A1A.A06();
                                    break;
                                } else {
                                    C40978Ja8 c40978Ja85 = gDPRConsentsActivity.A02;
                                    C06D.A02(c40978Ja85);
                                    FbUserSession fbUserSession = gDPRConsentsActivity.A01;
                                    AnonymousClass066.A00(fbUserSession);
                                    int i2 = c40978Ja85.A01;
                                    if (i2 >= 0) {
                                        ImmutableList immutableList3 = c40978Ja85.A08;
                                        Preconditions.checkNotNull(immutableList3);
                                        if (i2 < immutableList3.size() && (i = c40978Ja85.A00) >= 0 && i < ((C58462jc) c40978Ja85.A08.get(c40978Ja85.A01)).A1K(-746436398, 1055088658).size()) {
                                            if (c40978Ja85.A00 == 0) {
                                                ImmutableList immutableList4 = c40978Ja85.A08;
                                                Preconditions.checkNotNull(immutableList4);
                                                ImmutableList immutableListA1K = ((C58462jc) immutableList4.get(c40978Ja85.A01)).A1K(-746436398, 1055088658);
                                                for (int i3 = 0; i3 < immutableListA1K.size(); i3++) {
                                                    C124755u4 c124755u4A0r = AbstractC36435HSq.A0r(AbstractC165607oQ.A0G(immutableListA1K, i3), -1963741247);
                                                    C40206J4u c40206J4u = (C40206J4u) c40978Ja85.A05.get();
                                                    Preconditions.checkNotNull(c124755u4A0r);
                                                    String strA0t = c124755u4A0r.A0t(-538310583);
                                                    Map map = c40206J4u.A03;
                                                    if (!map.containsKey(strA0t)) {
                                                        C40266J7h c40266J7hA01 = ((C36705Hbs) c40206J4u.A01.get()).A01(fbUserSession, AbstractC36436HSr.A0q(c124755u4A0r));
                                                        c40266J7hA01.A01 = gDPRConsentsActivity;
                                                        C118825ig c118825igA00 = c40266J7hA01.A00(gDPRConsentsActivity);
                                                        C41623Jke c41623Jke = new C41623Jke();
                                                        c41623Jke.A05 = AbstractC165607oQ.A1B();
                                                        JU1 ju1A00 = C41935Js1.A00(c41623Jke, c124755u4A0r, c118825igA00);
                                                        AbstractC42003Jtb.A05(ju1A00, c118825igA00);
                                                        map.put(strA0t, c118825igA00);
                                                        K4Q k4q = c40206J4u.A00;
                                                        Iterator it = new HashSet(ju1A00.A06).iterator();
                                                        while (it.hasNext()) {
                                                            k4q.A00.A0C(C2CD.A01(AnonymousClass001.A0h(it)), K4Q.A03);
                                                        }
                                                    }
                                                }
                                            }
                                            HT4 ht4A0G = AbstractC165607oQ.A0G(((C58462jc) c40978Ja85.A08.get(c40978Ja85.A01)).A1K(-746436398, 1055088658), c40978Ja85.A00);
                                            strA02 = c40978Ja85.A02();
                                            c37773HxD = new C37773HxD();
                                            Bundle bundleA0G = C18N.A0G();
                                            NQ3.A07(bundleA0G, ht4A0G, "checkup_nt_data");
                                            c37773HxD.setArguments(bundleA0G);
                                            c37773HxD.A04 = strA02;
                                            c0a7A1A.A0S(c37773HxD, strA02, R.id._name_removed__res_0x7f0b0939);
                                            c0a7A1A.A0X(null);
                                            c0a7A1A.A06();
                                            AbstractC49542Gf.A03(gDPRConsentsActivity.getWindow().getDecorView());
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        GDPRConsentsActivity gDPRConsentsActivity32 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList5 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity32.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case -1268113805:
                        if (str3.equals("gdpr_consent_open_settings")) {
                            ImmutableList immutableList6 = GDPRConsentsActivity.A0K;
                            break;
                        }
                        GDPRConsentsActivity gDPRConsentsActivity322 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList52 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity322.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case -843059920:
                        if (str3.equals("gdpr_consent_locale_change")) {
                            if (str2 != null && !str2.isEmpty()) {
                                GDPRConsentsActivity gDPRConsentsActivity4 = (GDPRConsentsActivity) this.A00;
                                GDPRConsentsActivity.A1C(gDPRConsentsActivity4);
                                ((GSD) gDPRConsentsActivity4.A0J.get()).A05(gDPRConsentsActivity4.getBaseContext(), str2);
                                break;
                            }
                        }
                        GDPRConsentsActivity gDPRConsentsActivity3222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList522 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity3222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case -722290134:
                        if (str3.equals("gdpr_logout")) {
                            GDPRConsentsActivity gDPRConsentsActivity5 = (GDPRConsentsActivity) this.A00;
                            ImmutableList immutableList7 = GDPRConsentsActivity.A0K;
                            C0M4 c0m4 = gDPRConsentsActivity5.A05;
                            C06D.A02(c0m4);
                            ((C30781Pp) c0m4.get()).A01(gDPRConsentsActivity5);
                            break;
                        }
                        GDPRConsentsActivity gDPRConsentsActivity32222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList5222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity32222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case -262605892:
                        if (str3.equals("gdpr_checkup_close")) {
                            GDPRConsentsActivity gDPRConsentsActivity6 = (GDPRConsentsActivity) this.A00;
                            ImmutableList immutableList8 = GDPRConsentsActivity.A0K;
                            C40978Ja8 c40978Ja86 = gDPRConsentsActivity6.A02;
                            C06D.A02(c40978Ja86);
                            C0A7 c0a7A1A2 = GDPRConsentsActivity.A1A(gDPRConsentsActivity6, c40978Ja86.A00 != -1 ? C0RG.A01 : C0RG.A00);
                            while (true) {
                                C40978Ja8 c40978Ja87 = gDPRConsentsActivity6.A02;
                                C06D.A02(c40978Ja87);
                                if (c40978Ja87.A00 == -1) {
                                    c0a7A1A2.A06();
                                    Fragment fragmentA00 = C40978Ja8.A00(gDPRConsentsActivity6);
                                    if (fragmentA00 != null) {
                                        ((C37773HxD) fragmentA00).A1X();
                                        break;
                                    }
                                } else {
                                    Fragment fragmentA002 = C40978Ja8.A00(gDPRConsentsActivity6);
                                    if (fragmentA002 != null) {
                                        c0a7A1A2.A0K(fragmentA002);
                                    }
                                    C40978Ja8 c40978Ja88 = gDPRConsentsActivity6.A02;
                                    C06D.A02(c40978Ja88);
                                    int i4 = c40978Ja88.A00;
                                    if (i4 != -1) {
                                        c40978Ja88.A00 = i4 - 1;
                                    }
                                }
                            }
                        }
                        GDPRConsentsActivity gDPRConsentsActivity322222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList52222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity322222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case 86940727:
                        str = "gdpr_consent_flow_checkup";
                        if (str3.equals(str)) {
                        }
                        GDPRConsentsActivity gDPRConsentsActivity3222222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList522222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity3222222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case 383211460:
                        if (str3.equals("gdpr_checkup_accept")) {
                            gDPRConsentsActivity = (GDPRConsentsActivity) this.A00;
                            ImmutableList immutableList9 = GDPRConsentsActivity.A0K;
                            long jNanoTime = System.nanoTime();
                            C0A7 c0a7A1A3 = GDPRConsentsActivity.A1A(gDPRConsentsActivity, C0RG.A01);
                            while (true) {
                                C40978Ja8 c40978Ja89 = gDPRConsentsActivity.A02;
                                C06D.A02(c40978Ja89);
                                if (c40978Ja89.A00 != -1) {
                                    Fragment fragmentA003 = C40978Ja8.A00(gDPRConsentsActivity);
                                    if (fragmentA003 != null) {
                                        c0a7A1A3.A0L(fragmentA003);
                                    }
                                    C40978Ja8 c40978Ja810 = gDPRConsentsActivity.A02;
                                    C06D.A02(c40978Ja810);
                                    int i5 = c40978Ja810.A00;
                                    if (i5 != -1) {
                                        c40978Ja810.A00 = i5 - 1;
                                    }
                                } else {
                                    c0a7A1A3.A06();
                                    gDPRConsentsActivity.BH4().A0s();
                                    C40978Ja8 c40978Ja811 = gDPRConsentsActivity.A02;
                                    C06D.A02(c40978Ja811);
                                    AnonymousClass066.A00(gDPRConsentsActivity.A01);
                                    C58462jc c58462jcA01 = c40978Ja811.A01();
                                    if (c58462jcA01 != null) {
                                        c0a7A1A = GDPRConsentsActivity.A1A(gDPRConsentsActivity, C0RG.A0C);
                                        C40978Ja8 c40978Ja812 = gDPRConsentsActivity.A02;
                                        C06D.A02(c40978Ja812);
                                        strA02 = c40978Ja812.A02();
                                        c37773HxD = new C37773HxD();
                                        Bundle bundleA0G2 = C18N.A0G();
                                        NQ3.A07(bundleA0G2, c58462jcA01, "consent_nt_data");
                                        c37773HxD.setArguments(bundleA0G2);
                                        c37773HxD.A04 = strA02;
                                        c37773HxD.A00 = jNanoTime;
                                        c37773HxD.A05 = true;
                                        c0a7A1A.A0S(c37773HxD, strA02, R.id._name_removed__res_0x7f0b0939);
                                        c0a7A1A.A0X(null);
                                        c0a7A1A.A06();
                                        AbstractC49542Gf.A03(gDPRConsentsActivity.getWindow().getDecorView());
                                        break;
                                    } else {
                                        GDPRConsentsActivity.A1C(gDPRConsentsActivity);
                                        AbstractC49542Gf.A03(gDPRConsentsActivity.getWindow().getDecorView());
                                    }
                                }
                            }
                        }
                        GDPRConsentsActivity gDPRConsentsActivity32222222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList5222222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity32222222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case 716564703:
                        if (str3.equals("gdpr_consent_flow_next")) {
                            gDPRConsentsActivity2 = (GDPRConsentsActivity) this.A00;
                            if (GDPRConsentsActivity.A1F(gDPRConsentsActivity2, System.nanoTime())) {
                            }
                            GDPRConsentsActivity.A1C(gDPRConsentsActivity2);
                            break;
                        }
                        GDPRConsentsActivity gDPRConsentsActivity322222222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList52222222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity322222222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    case 728710540:
                        if (str3.equals("gdpr_consent_flow_close")) {
                            gDPRConsentsActivity2 = (GDPRConsentsActivity) this.A00;
                            GDPRConsentsActivity.A1C(gDPRConsentsActivity2);
                            break;
                        }
                        GDPRConsentsActivity gDPRConsentsActivity3222222222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList522222222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity3222222222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                    default:
                        GDPRConsentsActivity gDPRConsentsActivity32222222222 = (GDPRConsentsActivity) this.A00;
                        ImmutableList immutableList5222222222 = GDPRConsentsActivity.A0K;
                        C18N.A0I(gDPRConsentsActivity32222222222.A0I).DBI("GDPR NT action listener", AbstractC10760Rg.A0Z("unknown NT action: ", str3));
                        break;
                }
            case 1:
                C40775JRu c40775JRu = ((C37764Hx4) this.A00).A00;
                if (c40775JRu != null) {
                    C6UO c6uo = c40775JRu.A01.A01;
                    MZp mZpA04 = C45074LNr.A04("next_click");
                    mZpA04.A01(MLA.A0P);
                    c6uo.A06(mZpA04);
                    c40775JRu.A02.A03();
                    break;
                }
                break;
            case 2:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                switch (str5.hashCode()) {
                    case -1906939744:
                        if (str5.equals("frx_flow_done")) {
                            c40826JUd = (C40826JUd) this.A00;
                            J63 j632 = c40826JUd.A09;
                            if (j632 != null) {
                                j632.A04 = "frx_flow_done";
                            }
                            num = C0RG.A0C;
                            C40826JUd.A00(c40826JUd, num);
                            break;
                        }
                        break;
                    case -293116577:
                        if (str5.equals("frx_flow_feedback_submitted") && (j63 = (c40826JUd3 = (C40826JUd) this.A00).A09) != null) {
                            j63.A06 = true;
                            if (!AbstractC29281Ij.A0A(str4)) {
                                c40826JUd3.A09.A05 = Arrays.asList(str4.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
                                break;
                            }
                        }
                        break;
                    case -17730899:
                        if (str5.equals("frx_flow_hide_loading_indicator")) {
                            c40826JUd = (C40826JUd) this.A00;
                            num = C0RG.A01;
                            C40826JUd.A00(c40826JUd, num);
                            break;
                        }
                        break;
                    case 497254774:
                        if (str5.equals("frx_flow_show_error_state")) {
                            c40826JUd = (C40826JUd) this.A00;
                            ((C41885Jr6) c40826JUd.A06.get()).A01(((JV6) c40826JUd.A07.get()).A00(2132033583));
                            num = C0RG.A0C;
                            C40826JUd.A00(c40826JUd, num);
                            break;
                        }
                        break;
                    case 604411816:
                        if (str5.equals("frx_flow_show_loading_indicator")) {
                            c40826JUd = (C40826JUd) this.A00;
                            num = C0RG.A00;
                            C40826JUd.A00(c40826JUd, num);
                            break;
                        }
                        break;
                    case 931287385:
                        if (str5.equals("frx_dismiss_uf") && (dialogC37024HhJ = (c40826JUd2 = (C40826JUd) this.A00).A03) != null && dialogC37024HhJ.isShowing()) {
                            c40826JUd2.A03.dismiss();
                            break;
                        }
                        break;
                    case 1013398682:
                        if (str5.equals("frx_flow_close")) {
                            c40826JUd = (C40826JUd) this.A00;
                            J63 j633 = c40826JUd.A09;
                            if (j633 != null) {
                                j633.A04 = "frx_flow_close";
                            }
                            num = C0RG.A0C;
                            C40826JUd.A00(c40826JUd, num);
                            break;
                        }
                        break;
                }
            default:
                String str6 = (String) obj2;
                switch (str6.hashCode()) {
                    case -1907013115:
                        if (str6.equals("frx_flow_back")) {
                            ((C41800Jnn) this.A00).A03();
                            break;
                        }
                        break;
                    case 1013398682:
                        if (str6.equals("frx_flow_close")) {
                            c41800Jnn = (C41800Jnn) this.A00;
                            enumC39839Ivk = EnumC39839Ivk.DISMISSED;
                            break;
                        }
                        break;
                    case 1685276063:
                        if (str6.equals("frx_android_reload_confirmation_screen_deprecated")) {
                            c41800Jnn = (C41800Jnn) this.A00;
                            enumC39839Ivk = EnumC39839Ivk.SEND_REPORT;
                            break;
                        }
                        break;
                }
                c41800Jnn.A06(enumC39839Ivk);
                break;
        }
    }
}
