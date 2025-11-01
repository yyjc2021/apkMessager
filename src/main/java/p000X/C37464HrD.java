package p000X;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrD */
/* loaded from: classes8.dex */
public final class C37464HrD extends ViewModel {
    public Application A00;
    public LifecycleCoroutineScope A01;
    public JXL A02;
    public C40953JZi A03;
    public C40199J4n A04;
    public JSO A05;
    public InterfaceC17500kW A06;
    public InterfaceC12030Wt A07;
    public C0WC A08;
    public C0WC A09;
    public C0WF A0A;
    public C0WF A0B;
    public boolean A0C;
    public boolean A0D;
    public InterfaceC880948m A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:28:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C40962JZr A00(JZN jzn, KLJ klj, String str) {
        String str2;
        String str3;
        Uri uriA04;
        C41748Jmt c41748Jmt;
        List list;
        JAL jal;
        String str4 = null;
        if (jzn != null) {
            str2 = jzn.A03;
            str3 = jzn.A00;
            String str5 = jzn.A01;
            if (str5 != null) {
                uriA04 = C0C4.A04(str5);
            }
            String str6 = klj.A03;
            String str7 = klj.A04;
            Integer num = klj.A02;
            String str8 = klj.A06;
            c41748Jmt = klj.A01;
            if (c41748Jmt == null) {
                list = c41748Jmt.A02;
                jal = c41748Jmt.A00;
                str4 = c41748Jmt.A01;
            } else {
                list = null;
                jal = null;
            }
            C40962JZr c40962JZr = new C40962JZr();
            c40962JZr.A0A = str;
            c40962JZr.A08 = str2;
            c40962JZr.A09 = str3;
            c40962JZr.A00 = uriA04;
            c40962JZr.A05 = str;
            c40962JZr.A03 = str6;
            c40962JZr.A04 = str7;
            c40962JZr.A02 = num;
            c40962JZr.A06 = str8;
            c40962JZr.A0B = list;
            c40962JZr.A01 = jal;
            c40962JZr.A07 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40962JZr;
        }
        str2 = null;
        str3 = null;
        uriA04 = null;
        String str9 = jzn == null ? null : jzn.A02;
        String str62 = klj.A03;
        String str72 = klj.A04;
        Integer num2 = klj.A02;
        String str82 = klj.A06;
        c41748Jmt = klj.A01;
        if (c41748Jmt == null) {
        }
        C40962JZr c40962JZr2 = new C40962JZr();
        c40962JZr2.A0A = str;
        c40962JZr2.A08 = str2;
        c40962JZr2.A09 = str3;
        c40962JZr2.A00 = uriA04;
        c40962JZr2.A05 = str9;
        c40962JZr2.A03 = str62;
        c40962JZr2.A04 = str72;
        c40962JZr2.A02 = num2;
        c40962JZr2.A06 = str82;
        c40962JZr2.A0B = list;
        c40962JZr2.A01 = jal;
        c40962JZr2.A07 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40962JZr2;
    }

    public static JZD A01(C39648Isc c39648Isc) {
        return (JZD) ((C37464HrD) c39648Isc.A02.getValue()).A0B.getValue();
    }

    public static final void A02(C41771JnH c41771JnH, C37464HrD c37464HrD, boolean z) {
        Object value;
        JZO jzo;
        List list;
        JAL jal;
        KLJ klj;
        String str;
        String str2;
        String str3;
        JSO jso;
        QuickPerformanceLogger quickPerformanceLogger;
        KLJ klj2;
        C0WC c0wc = c37464HrD.A08;
        do {
            value = c0wc.getValue();
            jzo = (JZO) value;
            JZN jzn = c41771JnH.A00;
            String str4 = null;
            if (jzn == null) {
                InterfaceC44389Kvs interfaceC44389Kvs = jzo.A00;
                jzn = (!(interfaceC44389Kvs instanceof KLJ) || (klj2 = (KLJ) interfaceC44389Kvs) == null) ? null : klj2.A00;
            }
            if (!c37464HrD.A0D && jzn != null && (((str = jzn.A04) != null && str.length() != 0) || (((str2 = jzn.A03) != null && str2.length() != 0) || ((str3 = jzn.A00) != null && str3.length() != 0)))) {
                c37464HrD.A0D = true;
                if (z && c37464HrD.A0C && (quickPerformanceLogger = (jso = c37464HrD.A05).A01) != null) {
                    quickPerformanceLogger.markerPoint(325718833, jso.A00, "sheet_header_loaded");
                }
            }
            if (!c37464HrD.A0F && c41771JnH.A04 != null) {
                c37464HrD.A0F = true;
                if (z && c37464HrD.A0C) {
                    JSO jso2 = c37464HrD.A05;
                    QuickPerformanceLogger quickPerformanceLogger2 = jso2.A01;
                    if (quickPerformanceLogger2 != null) {
                        quickPerformanceLogger2.markerPoint(325718833, jso2.A00, "loading_indicator_disappeared");
                    }
                    QuickPerformanceLogger quickPerformanceLogger3 = jso2.A01;
                    if (quickPerformanceLogger3 != null) {
                        quickPerformanceLogger3.markerPoint(325718833, jso2.A00, AbstractC10760Rg.A0i("chunk_", "_rendered", 1));
                    }
                    QuickPerformanceLogger quickPerformanceLogger4 = jso2.A01;
                    if (quickPerformanceLogger4 != null) {
                        quickPerformanceLogger4.markerPoint(325718833, jso2.A00, "network_response_received");
                    }
                }
                JXL jxl = c37464HrD.A02;
                String str5 = c41771JnH.A07;
                ThreadKey threadKey = jxl.A05;
                Pio pio = jxl.A03;
                C40933JYn c40933JYn = jxl.A09;
                C113225St c113225St = jxl.A06;
                if (jxl.A08.A02 == null) {
                    C113225St.A00(null, pio, null, EnumC40070Izk.A0H, EnumC26019CNt.BOTTOM_SHEET, null, threadKey, c113225St, null);
                    if (str5 != null && c40933JYn != null) {
                        c40933JYn.A01(str5);
                    }
                }
            }
            boolean z2 = c41771JnH.A08;
            String str6 = c41771JnH.A04;
            String str7 = c41771JnH.A06;
            String str8 = c41771JnH.A07;
            C41748Jmt c41748Jmt = c41771JnH.A01;
            if (c41748Jmt != null) {
                list = c41748Jmt.A02;
                jal = c41748Jmt.A00;
                str4 = c41748Jmt.A01;
            } else {
                list = null;
                jal = null;
            }
            C41748Jmt c41748Jmt2 = new C41748Jmt(jal, str4, list);
            String str9 = c41771JnH.A05;
            Integer num = c41771JnH.A03;
            klj = new KLJ();
            klj.A07 = z2;
            klj.A00 = jzn;
            klj.A03 = str6;
            klj.A05 = str7;
            klj.A06 = str8;
            klj.A01 = c41748Jmt2;
            klj.A04 = str9;
            klj.A02 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, JZO.A00(klj, jzo.A01, jzo.A02, c37464HrD.A03.A03.A04, jzo.A03)));
    }

    public static final void A03(AbstractC40100J0p abstractC40100J0p, C37464HrD c37464HrD) {
        String string;
        String string2;
        if (C24750yX.areEqual(abstractC40100J0p, C39444Ip8.A00) || C24750yX.areEqual(abstractC40100J0p, C39443Ip7.A00) || (abstractC40100J0p instanceof C39439Ip3)) {
            string = c37464HrD.A00.getString(2132026348);
        } else if (C24750yX.areEqual(abstractC40100J0p, C39441Ip5.A00)) {
            Application application = c37464HrD.A00;
            C40953JZi c40953JZi = c37464HrD.A03;
            string = AbstractC165617oR.A0s(application, AbstractC18140lj.A0Y(C24750yX.A04(c40953JZi.A07), "_", " "), c40953JZi.A06, 2132026347);
        } else {
            if (!C24750yX.areEqual(abstractC40100J0p, C39442Ip6.A00) && !C24750yX.areEqual(abstractC40100J0p, C39440Ip4.A00)) {
                throw C18N.A16();
            }
            string = null;
        }
        C0WC c0wc = c37464HrD.A08;
        JZO jzo = (JZO) c0wc.getValue();
        if (C24750yX.areEqual(abstractC40100J0p, C39442Ip6.A00)) {
            string2 = null;
        } else {
            string2 = c37464HrD.A00.getString(C24750yX.areEqual(abstractC40100J0p, C39441Ip5.A00) ? 2132026350 : 2132026351);
        }
        KLI kli = new KLI();
        kli.A01 = string;
        kli.A02 = string2;
        kli.A00 = abstractC40100J0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0wc.D60(JZO.A00(kli, jzo.A01, jzo.A02, jzo.A04, jzo.A03));
        JXL jxl = c37464HrD.A02;
        String strA00 = abstractC40100J0p instanceof C39444Ip8 ? "Unknown" : abstractC40100J0p instanceof C39443Ip7 ? C18M.A00(309) : abstractC40100J0p instanceof C39442Ip6 ? "NoSerializedData" : abstractC40100J0p instanceof C39441Ip5 ? "NoResults" : abstractC40100J0p instanceof C39439Ip3 ? AbstractC10760Rg.A0Z("NetworkError: ", ((C39439Ip3) abstractC40100J0p).A00) : AbstractC44809L6o.A00(14);
        C24750yX.A0G(strA00, 1);
        C113225St.A00(null, jxl.A03, null, EnumC40070Izk.A0F, EnumC26019CNt.BOTTOM_SHEET, null, jxl.A05, jxl.A06, strA00);
    }

    public static final void A04(C37464HrD c37464HrD) {
        InterfaceC44389Kvs interfaceC44389Kvs = ((JZO) c37464HrD.A08.getValue()).A00;
        if (interfaceC44389Kvs instanceof KLJ) {
            KLJ klj = (KLJ) interfaceC44389Kvs;
            if (klj.A07) {
                JXL jxl = c37464HrD.A02;
                String str = klj.A06;
                ThreadKey threadKey = jxl.A05;
                Pio pio = jxl.A03;
                C40933JYn c40933JYn = jxl.A09;
                C113225St c113225St = jxl.A06;
                boolean zA1S = AnonymousClass001.A1S(jxl.A08.A02);
                C113225St.A00(null, pio, zA1S ? EnumC26017CNr.XMA : EnumC26017CNr.ENTITY_LINK, EnumC40070Izk.A0G, EnumC26019CNt.BOTTOM_SHEET, null, threadKey, c113225St, null);
                if (zA1S || str == null || c40933JYn == null) {
                    return;
                }
                c40933JYn.A03(str);
            }
        }
    }

    public final void A05() {
        Object value;
        JZO jzo;
        C40953JZi c40953JZi;
        KLJ klj;
        JSO jso;
        QuickPerformanceLogger quickPerformanceLogger;
        C40351JAu c40351JAu = this.A03.A02;
        if (c40351JAu != null) {
            A02(new C41771JnH(new JZN(c40351JAu.A09, c40351JAu.A08, c40351JAu.A03, c40351JAu.A05, c40351JAu.A06), new C41748Jmt(c40351JAu.A00, null, c40351JAu.A0A), null, c40351JAu.A01, c40351JAu.A02, null, c40351JAu.A07, c40351JAu.A04, true), this, false);
            A04(this);
            return;
        }
        InterfaceC880948m interfaceC880948m = this.A0E;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0D = false;
        this.A0F = false;
        C0WC c0wc = this.A08;
        do {
            value = c0wc.getValue();
            jzo = (JZO) value;
            c40953JZi = this.A03;
            JZN jzn = new JZN(c40953JZi.A06, null, null, null, null);
            klj = new KLJ();
            klj.A07 = false;
            klj.A00 = jzn;
            klj.A03 = null;
            klj.A05 = null;
            klj.A06 = null;
            klj.A01 = null;
            klj.A04 = null;
            klj.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, JZO.A00(klj, jzo.A01, jzo.A02, c40953JZi.A03.A04, jzo.A03)));
        C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C36497HVq(this, null, 28), this.A01, 3);
        this.A0E = c42701u9A02;
        c42701u9A02.start();
        if (!this.A0C || (quickPerformanceLogger = (jso = this.A05).A01) == null) {
            return;
        }
        quickPerformanceLogger.markerPoint(325718833, jso.A00, "network_request_sent");
    }
}
