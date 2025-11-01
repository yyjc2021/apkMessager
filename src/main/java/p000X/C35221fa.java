package p000X;

import android.app.Activity;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1fa */
/* loaded from: classes2.dex */
public final class C35221fa {
    public final C0M4 A00 = new C271818c(16764);
    public final Set A03 = C272118f.A02(117);
    public final C0M4 A02 = new C271918d(16396);
    public final C0M4 A01 = new C271818c(16424);

    public static C48432Bk A00(C35221fa c35221fa, Object obj) {
        C48432Bk c48432Bk = (C48432Bk) c35221fa.A00.get();
        c48432Bk.A01.A06(obj, "manual_logging_reason");
        return c48432Bk;
    }

    public static void A01(Activity activity, C35221fa c35221fa) {
        Iterator it = c35221fa.A03.iterator();
        if (it.hasNext()) {
            throw C18P.A0e(it);
        }
        A00(c35221fa, "separate_process").A01(activity);
    }

    public static void A02(C35221fa c35221fa, String str) {
        Iterator it = c35221fa.A03.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("reportManualNavigationEvent");
        }
        C48432Bk c48432BkA00 = A00(c35221fa, str);
        WeakReference weakReference = c48432BkA00.A03;
        if (weakReference == null || weakReference.get() == null || !((Fragment) weakReference.get()).isResumed()) {
            return;
        }
        c48432BkA00.A02((Fragment) weakReference.get());
    }

    public static void A03(C35221fa c35221fa, String str) {
        Iterator it = c35221fa.A03.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("reportManualNavigationEvent");
        }
        A00(c35221fa, "not_activity_or_fragment").A03(str, "KeyboardHolder", null);
    }

    public static void A04(C35221fa c35221fa, String str, String str2) {
        Iterator it = c35221fa.A03.iterator();
        if (it.hasNext()) {
            throw C18P.A0e(it);
        }
        C48432Bk c48432Bk = (C48432Bk) c35221fa.A00.get();
        c48432Bk.A01.A06(str2, "manual_logging_reason");
        c48432Bk.A01.A06(0, "dest_fragment_hash_value");
        c48432Bk.A03(str, null, null);
    }

    public void A05(final String str) {
        if (((C1CI) this.A01.get()).A0A()) {
            A02(this, str);
        } else {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.3XP
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda11";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa.A02(this.A00, str);
                }
            });
        }
    }

    public void A06(final String str, final Object obj) {
        if (((C1CI) this.A01.get()).A0A()) {
            ((C48432Bk) this.A00.get()).A01.A06(obj, str);
        } else {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.3Ym
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa c35221fa = this.A00;
                    String str2 = str;
                    ((C48432Bk) c35221fa.A00.get()).A01.A06(obj, str2);
                }
            });
        }
    }

    public void A07(final String str, final Object obj) {
        if (!((C1CI) this.A01.get()).A0A()) {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.3Yn
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda9";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa c35221fa = this.A00;
                    String str2 = str;
                    Object obj2 = obj;
                    C48442Bl c48442Bl = ((C48432Bk) c35221fa.A00.get()).A01;
                    Map mapA0w = c48442Bl.A07;
                    if (mapA0w == null) {
                        mapA0w = AnonymousClass001.A0w();
                        c48442Bl.A07 = mapA0w;
                    }
                    C58522jm c58522jm = new C58522jm();
                    c58522jm.A01 = obj2;
                    c58522jm.A00 = System.currentTimeMillis();
                    mapA0w.put(str2, c58522jm);
                }
            });
            return;
        }
        C48442Bl c48442Bl = ((C48432Bk) this.A00.get()).A01;
        Map map = c48442Bl.A07;
        if (map == null) {
            map = new HashMap();
            c48442Bl.A07 = map;
        }
        C58522jm c58522jm = new C58522jm();
        c58522jm.A01 = obj;
        c58522jm.A00 = System.currentTimeMillis();
        map.put(str, c58522jm);
    }

    public void A08(String str, Object obj) {
        if (((C1CI) this.A01.get()).A0A()) {
            ((C48432Bk) this.A00.get()).A01.A07(obj, str);
        } else {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.2e9
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda1";
                public final /* synthetic */ Object A01;
                public final /* synthetic */ String A02;

                public /* synthetic */ C2e9(Object obj2, String str2) {
                    str = str2;
                    obj = obj2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa c35221fa = this.A00;
                    String str2 = str;
                    ((C48432Bk) c35221fa.A00.get()).A01.A07(obj, str2);
                }
            });
        }
    }

    @NeverInline
    public void A09(final String str, final String str2) {
        if (((C1CI) this.A01.get()).A0A()) {
            A04(this, str, str2);
        } else {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.3Yl
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda13";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa.A04(this.A00, str, str2);
                }
            });
        }
    }

    public void A0A(final Map map) {
        if (!((C1CI) this.A01.get()).A0A()) {
            ((Handler) this.A02.get()).post(new Runnable() { // from class: X.3XS
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa c35221fa = this.A00;
                    Map map2 = map;
                    C48442Bl c48442Bl = ((C48432Bk) c35221fa.A00.get()).A01;
                    Map mapA0w = c48442Bl.A06;
                    if (mapA0w == null) {
                        mapA0w = AnonymousClass001.A0w();
                        c48442Bl.A06 = mapA0w;
                    }
                    mapA0w.putAll(map2);
                }
            });
            return;
        }
        C48442Bl c48442Bl = ((C48432Bk) this.A00.get()).A01;
        Map mapA0w = c48442Bl.A06;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            c48442Bl.A06 = mapA0w;
        }
        mapA0w.putAll(map);
    }
}
