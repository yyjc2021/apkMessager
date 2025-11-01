package p000X;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.HWh */
/* loaded from: classes8.dex */
public final class C36507HWh {
    public static final HX8 A02 = new HX8(new HX7(true), C0RG.A01);
    public final FbUserSession A00;
    public final C36522HWz A01;

    public C36507HWh(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = new C36522HWz(new C22639Ap1(fbUserSession), new JDO(), C470625d.A01, HWm.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0094 A[Catch: all -> 0x018d, TryCatch #2 {, blocks: (B:143:0x007b, B:148:0x008a, B:150:0x0094, B:157:0x00c1, B:159:0x00c7, B:161:0x00d7, B:163:0x00dd, B:166:0x00ec, B:165:0x00e3, B:168:0x0110, B:170:0x0118, B:180:0x0178, B:171:0x0120, B:174:0x0135, B:176:0x0168, B:177:0x016d, B:183:0x0180, B:182:0x017f, B:140:0x0072, B:142:0x0078, B:145:0x0081, B:147:0x0085, B:152:0x00a0, B:153:0x00a4, B:155:0x00aa, B:156:0x00be, B:178:0x0170), top: B:214:0x0070, outer: #4, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0180 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #2 {, blocks: (B:143:0x007b, B:148:0x008a, B:150:0x0094, B:157:0x00c1, B:159:0x00c7, B:161:0x00d7, B:163:0x00dd, B:166:0x00ec, B:165:0x00e3, B:168:0x0110, B:170:0x0118, B:180:0x0178, B:171:0x0120, B:174:0x0135, B:176:0x0168, B:177:0x016d, B:183:0x0180, B:182:0x017f, B:140:0x0072, B:142:0x0078, B:145:0x0081, B:147:0x0085, B:152:0x00a0, B:153:0x00a4, B:155:0x00aa, B:156:0x00be, B:178:0x0170), top: B:214:0x0070, outer: #4, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(EA1 ea1, InterfaceC44160Ks4 interfaceC44160Ks4) {
        Activity activity;
        String str;
        HUZ huz;
        C272118f.A01(67791);
        if (C6XX.A00(this.A00)) {
            C36522HWz c36522HWz = this.A01;
            C26279Cao c26279Cao = new C26279Cao();
            C08O c08oA1G = AbstractC93734aB.A1G(interfaceC44160Ks4.getClass());
            if (AbstractC93744aC.A1U(HUZ.class, c08oA1G)) {
                HX2 hx2 = c36522HWz.A01;
                HUZ huz2 = (HUZ) interfaceC44160Ks4;
                synchronized (hx2) {
                    View viewA0h = AbstractC36435HSq.A0h(huz2.A03);
                    if (viewA0h != null) {
                        HX8 hx8 = huz2.A00;
                        if (hx8.A07) {
                            if (hx8.A00 && (huz = (HUZ) hx2.A01.get(viewA0h)) != null) {
                                HX0 hx0 = hx2.A00;
                                synchronized (hx0) {
                                    try {
                                        if (hx0.A05.containsKey(huz)) {
                                            HX0.A00(huz, hx0, true);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            HX0 hx02 = hx2.A00;
                            HWq hWq = HWq.A00;
                            synchronized (hx02) {
                                try {
                                    C24750yX.A0G(hWq, 2);
                                    WeakHashMap weakHashMap = hx02.A05;
                                    if (weakHashMap.containsKey(huz2)) {
                                        if (weakHashMap.containsKey(huz2)) {
                                            HX0.A00(huz2, hx02, true);
                                        }
                                        if (weakHashMap.isEmpty() && hx02.A01) {
                                            hx02.A01 = false;
                                            hx02.A02();
                                        }
                                        InterfaceC12750aj interfaceC12750aj = hx02.A06;
                                        activity = (Activity) interfaceC12750aj.get();
                                        if (activity == null) {
                                            if (!activity.equals(hx02.A00.get())) {
                                                Iterator itA10 = AnonymousClass001.A10(weakHashMap);
                                                while (itA10.hasNext()) {
                                                    Object key = AnonymousClass001.A13(itA10).getKey();
                                                    C24750yX.A0C(key);
                                                    HX0.A00((InterfaceC44160Ks4) key, hx02, false);
                                                    itA10.remove();
                                                }
                                                weakHashMap.clear();
                                                Window window = activity.getWindow();
                                                if (window != null) {
                                                    View decorView = window.getDecorView();
                                                    C24750yX.A0C(decorView);
                                                    View viewFindViewById = decorView.findViewById(R.id.content);
                                                    if (viewFindViewById == null || viewFindViewById.getRootView() == null || (decorView = viewFindViewById.getRootView()) != null) {
                                                        C1071251k c1071251k = (C1071251k) hx02.A07.get();
                                                        C1071351l c1071351l = c1071251k.A00;
                                                        c1071351l.A00.clear();
                                                        C1071251k.A01(new HUF(decorView, c1071351l), hx02, c1071251k, new HUH(false, true));
                                                        hx02.A00 = AbstractC93734aB.A1C(activity);
                                                    }
                                                }
                                                str = hx02.A04;
                                                C18960nH.A0E(str, "valid container unavailable");
                                            }
                                            String str2 = huz2.A01;
                                            if (((Activity) interfaceC12750aj.get()) == null) {
                                                C18960nH.A0E(hx02.A04, "active activity unavailable");
                                            } else {
                                                C36509HWk c36509HWk = new C36509HWk(C36509HWk.A07, huz2, hx2, str2, ECG.A15(new C22628Aoq(hx02.A02, c26279Cao, hx8, new C36511HWn(ea1), huz2.A02, hWq, hx8.A03 == C0RG.A00, hx8.A01.A00)));
                                                HXA hxa = ((C1071251k) hx02.A07.get()).A01;
                                                if (hxa != null) {
                                                    hxa.A01.A00(c36509HWk, huz2);
                                                }
                                                AbstractC93734aB.A1U(huz2, weakHashMap, true);
                                            }
                                            if (!weakHashMap.isEmpty()) {
                                                hx02.A01 = true;
                                                hx02.A01();
                                            }
                                        } else {
                                            str = hx02.A04;
                                            C18960nH.A0E(str, "active activity unavailable");
                                        }
                                        C18960nH.A0E(str, "unable to watch activity");
                                    } else {
                                        InterfaceC12750aj interfaceC12750aj2 = hx02.A06;
                                        activity = (Activity) interfaceC12750aj2.get();
                                        if (activity == null) {
                                        }
                                        C18960nH.A0E(str, "unable to watch activity");
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        hx2.A01.put(viewA0h, huz2);
                    }
                }
            } else {
                if (AbstractC93744aC.A1U(KKD.class, c08oA1G)) {
                    throw AnonymousClass001.A0R("getView");
                }
                if (AbstractC93744aC.A1U(KKB.class, c08oA1G)) {
                    throw AnonymousClass001.A0R("getConfig");
                }
                if (AbstractC93744aC.A1U(KKA.class, c08oA1G)) {
                    throw AnonymousClass001.A0R("getConfig");
                }
            }
            String str3 = ((HUZ) interfaceC44160Ks4).A01;
            C55792eS c55792eS = c36522HWz.A00;
            c55792eS.remove(str3);
            c55792eS.put(str3, AbstractC93734aB.A1C(interfaceC44160Ks4));
        }
    }
}
