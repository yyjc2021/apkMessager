package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.2dK */
/* loaded from: classes2.dex */
public final class C55132dK {
    public final Context A05;
    public final C0M4 A01 = new C271818c(67276);
    public final C0M4 A02 = new C271818c(68654);
    public final C0M4 A06 = new C271818c(67278);
    public final C0M4 A00 = new C271818c(16424);
    public final C0M4 A04 = new C271818c(49436);
    public final C0M4 A03 = new C271818c(16811);

    public C55132dK() {
        this.A05 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static LightweightQuickPerformanceLogger A00(C0M4 c0m4) {
        return (LightweightQuickPerformanceLogger) ((C1OC) c0m4.get()).A01.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0132 A[Catch: Exception -> 0x0194, TryCatch #2 {Exception -> 0x0194, blocks: (B:95:0x00aa, B:97:0x00c1, B:99:0x00d6, B:100:0x00dc, B:102:0x00e1, B:105:0x00f1, B:108:0x00ff, B:119:0x0125, B:121:0x012b, B:122:0x0131, B:135:0x018b, B:112:0x0106, B:117:0x0121, B:123:0x0132, B:125:0x0138, B:127:0x013e, B:129:0x0146, B:131:0x014a, B:132:0x0150, B:133:0x015a, B:104:0x00e6, B:116:0x0115, B:134:0x0161), top: B:148:0x00a8, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(Locale locale) throws C682139a {
        Exception exc;
        String strA00;
        C18O.A12(this.A00);
        Context context = this.A05;
        C1BN.A0E(context.getApplicationContext());
        C0M4 c0m4 = this.A06;
        C0M4 c0m42 = ((C1OC) c0m4.get()).A01.A00;
        ((LightweightQuickPerformanceLogger) c0m42.get()).markerStart(30478405);
        ((LightweightQuickPerformanceLogger) c0m42.get()).markerAnnotate(30478405, "locale", locale.toString());
        C1070050v c1070050v = (C1070050v) this.A02.get();
        C1GT.A00(c1070050v.A03, null, Boolean.valueOf(C16320gt.A01(C18N.A0D()).A9y));
        Boolean bool = (Boolean) c1070050v.A02.get();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        A00(c0m4).markerAnnotate(30478405, "is_sideload", zBooleanValue);
        C55162dN c55162dN = (C55162dN) this.A03.get();
        try {
            File fileA00 = c55162dN.A00(locale);
            boolean z = true;
            if (fileA00 == null) {
                z = false;
                strA00 = null;
            } else {
                strA00 = AbstractC55172dO.A00(fileA00);
            }
            A00(c0m4).markerAnnotate(30478405, "is_from_cache", z);
            A00(c0m4).markerAnnotate(30478405, "voltron_module_type", strA00);
            if (strA00 != null && strA00.equals("apk")) {
                A00(c0m4).markerEnd(30478405, (short) 2);
                return true;
            }
        } catch (Exception unused) {
        }
        try {
            if (zBooleanValue) {
                String strA02 = c55162dN.A02(locale);
                C3BT c3bt = (C3BT) c55162dN.A07.get();
                C24750yX.A0G(strA02, 0);
                if (!AbstractC066707j.A1W(strA02)) {
                    throw new C682139a(AbstractC10760Rg.A0Z("Unknown i18n module name received: ", strA02));
                }
                C3L3 c3l3 = new C3L3(EnumC60882pR.A04, C18N.A13(strA02));
                C60942pY c60942pYA04 = c3bt.A00.A04(c3l3);
                C60942pY c60942pYA01 = c3bt.A02 ? null : c3bt.A01.A01(c3l3, true);
                try {
                    AnonymousClass517.A00(c60942pYA04);
                    if (c60942pYA01 != null) {
                        AnonymousClass517.A00(c60942pYA01);
                    }
                    C3JS c3js = (C3JS) c60942pYA04.A04();
                    if (!c60942pYA04.A09() || c3js == null || c3js.A00 != 1) {
                        if (c60942pYA01 != null) {
                            C3JS c3js2 = (C3JS) c60942pYA01.A04();
                            if (!c60942pYA01.A09() || c3js2 == null || c3js2.A00 != 1) {
                                if (!c60942pYA04.A08()) {
                                    throw AnonymousClass001.A0T("Time out when downloading the voltron module");
                                }
                                if (c60942pYA04.A03() != null) {
                                    throw new C682139a(c60942pYA04.A03());
                                }
                                C3JS c3js3 = (C3JS) c60942pYA04.A04();
                                if (c3js3 != null && (exc = c3js3.A01) != null) {
                                    throw new C682139a(exc);
                                }
                            }
                        }
                    }
                    if (c55162dN.A00(locale) == null) {
                        throw AnonymousClass001.A0T("The voltron module file doesn't actually exist locally after downloading.");
                    }
                } catch (InterruptedException e) {
                    C18960nH.A0H("i18n_VoltronFbtLanguagePackPreloader", "InterruptedException happened when executing download module task", e);
                    throw new C682139a(e);
                }
            } else {
                AbstractC60422oe.A00(context.getApplicationContext()).ANR(Arrays.asList(c55162dN.A02(locale)));
                A00(c0m4).markerAnnotate(30478405, "voltron_module_type", AbstractC55172dO.A00(c55162dN.A01(locale, 30, true, false)));
            }
            A00(c0m4).markerEnd(30478405, (short) 2);
            return true;
        } catch (Exception e2) {
            C0M4 c0m43 = ((C1OC) c0m4.get()).A01.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m43.get();
            String message = e2.getMessage();
            if (message == null) {
                message = StrictModeDI.empty;
            }
            lightweightQuickPerformanceLogger.markerAnnotate(30478405, "error_message", message);
            ((LightweightQuickPerformanceLogger) c0m43.get()).markerEnd(30478405, (short) 3);
            C18960nH.A0H("i18n_VoltronFbtLanguagePackDownloader", "prefetching fbt language pack using voltron failed with exception", e2);
            return false;
        }
    }
}
