package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2f8 */
/* loaded from: classes2.dex */
public final class C56202f8 implements InterfaceC89954Hn, InterfaceC883149n {
    public final C273418w A01 = C273518x.A00(131128);
    public final C273418w A00 = C273518x.A00(65750);
    public final C273418w A02 = C273518x.A00(65691);
    public final C273418w A03 = C273518x.A00(67648);

    private final void A00(String str, String str2) {
        ((LightweightQuickPerformanceLogger) this.A01.A00.get()).markerAnnotate(25952257, 0, str, str2);
        C56252fD c56252fD = (C56252fD) this.A02.A00.get();
        for (int i : c56252fD.A04) {
            c56252fD.A00.markerAnnotate(i, 0, str, str2);
        }
        Iterator it = c56252fD.A02.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C117165ew c117165ew = (C117165ew) it.next();
            if (str2 == null) {
                C24750yX.A08();
            } else {
                C117155ev c117155ev = c117165ew.A00.A00;
                if (c117155ev != null) {
                    c117155ev.A01(str, str2);
                } else {
                    Preconditions.checkNotNull(c117155ev);
                }
            }
            throw C0RU.createAndThrow();
        }
    }

    private final void A01(String str, String str2, String str3, String str4) throws Throwable {
        int i;
        int i2;
        C0M4 c0m4;
        C0M4 c0m42;
        String str5 = str3;
        String str6 = str;
        String strA00 = AbstractC56232fB.A00(str6, str2);
        if (strA00 == null || strA00.length() == 0) {
            strA00 = "missing_info";
        }
        String strA002 = AbstractC56232fB.A00(str5, str4);
        if (strA002 == null || strA002.length() == 0) {
            strA002 = "missing_info";
        }
        if (str == null || str6.length() == 0) {
            str6 = "missing_info";
        }
        if (str3 == null || str5.length() == 0) {
            str5 = "missing_info";
        }
        C02M.A05("SessionLoggerNavigationEventListener.endSession", 1812260290);
        try {
            A00("next_module", str5);
            A00("next_endpoint", strA002);
            boolean z = ((C56272fF) this.A03.A00.get()).A00 > 0;
            c0m4 = this.A01.A00;
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(25952257, 0, "spinners_visible", z);
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(25952257, 0, (short) 2);
            c0m42 = this.A02.A00;
            C56252fD c56252fD = (C56252fD) c0m42.get();
            for (int i3 : c56252fD.A04) {
                c56252fD.A00.markerEnd(i3, 0, (short) 2);
            }
            Iterator it = c56252fD.A02.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C117155ev c117155ev = ((C117165ew) it.next()).A00.A00;
                if (c117155ev == null) {
                    Preconditions.checkNotNull(c117155ev);
                    throw C0RU.createAndThrow();
                }
                c117155ev.A00();
            }
            C02M.A00(1115307519);
            C02M.A05("SessionLoggerNavigationEventListener.startSession", -757118746);
        } catch (Throwable th) {
            th = th;
            i = 1511486558;
        }
        try {
            long jNow = ((C0Js) this.A00.A00.get()).now();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(25952257, 0, jNow, timeUnit);
            C56252fD c56252fD2 = (C56252fD) c0m42.get();
            boolean zAdd = c56252fD2.A01.add(strA002);
            for (int i4 : c56252fD2.A03) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c56252fD2.A00;
                String strReplace = strA002.replace(':', '_');
                C24750yX.A0C(strReplace);
                String strReplace2 = strReplace.replace('/', '_');
                C24750yX.A0C(strReplace2);
                String strA04 = C24750yX.A04(strReplace2);
                if (strA04.length() > 80) {
                    strA04 = C24750yX.A05(strA04, 0, 80);
                }
                lightweightQuickPerformanceLogger.markerLinkPivot(i4, 0, strA04);
            }
            for (int i5 : c56252fD2.A04) {
                c56252fD2.A00.markerStart(i5, 0, jNow, timeUnit, 0);
            }
            Iterator it2 = c56252fD2.A02.iterator();
            C24750yX.A0C(it2);
            while (it2.hasNext()) {
                C117155ev c117155ev2 = ((C117165ew) it2.next()).A00.A00;
                if (c117155ev2 == null) {
                    Preconditions.checkNotNull(c117155ev2);
                    throw C0RU.createAndThrow();
                }
                c117155ev2.A02(strA002, zAdd);
            }
            A00("previous_module", str6);
            A00("previous_endpoint", strA00);
            A00("current_module", str5);
            A00("current_endpoint", strA002);
            C02M.A00(-1869235502);
            AbstractC56282fG.A00 = AbstractC066106z.A00().toString();
        } catch (Throwable th2) {
            th = th2;
            i = -1308832789;
            C02M.A00(i);
            throw th;
        }
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) throws Throwable {
        C24750yX.A0G(c48442Bl, 0);
        C1BN.A09();
        A01(c48442Bl.A05, c48442Bl.A04, c48442Bl.A03, c48442Bl.A02);
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "SessionLoggerNavigationEventListener";
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) throws Throwable {
        String str3 = "";
        String str4 = "";
        if ((map != null && map.get("dest_module_class") != null && (str3 = (String) map.get("dest_module_class")) == null) || (map != null && map.get("source_module_class") != null && (str4 = (String) map.get("source_module_class")) == null)) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A01(str, str4, str2, str3);
    }
}
