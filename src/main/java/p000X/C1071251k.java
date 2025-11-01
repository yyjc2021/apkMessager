package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.51k */
/* loaded from: classes4.dex */
public final class C1071251k {
    public static boolean stopWhenActivityDestroyed;
    public C1071351l A00;
    public HXA A01;
    public final C186268pi A02;
    public final LinkedHashMap A04 = new LinkedHashMap();
    public final C1071451m A03 = new C1071451m(this);

    public C1071251k(C186268pi c186268pi, C1071351l c1071351l) {
        this.A02 = c186268pi;
        this.A00 = c1071351l;
    }

    public static C1071251k A00() {
        return new C1071251k(new C186268pi(1), new C1071351l());
    }

    public static void A01(HUF huf, AbstractC36510HWl abstractC36510HWl, C1071251k c1071251k, HUH huh) {
        C186268pi c186268pi = c1071251k.A02;
        HX9 hx9 = new HX9(c186268pi);
        HXA hxa = new HXA(c186268pi, abstractC36510HWl, hx9, new HUU(new Handler(Looper.getMainLooper()), C1521079r.A00, c186268pi, huf, hx9, huh));
        c1071251k.A01 = hxa;
        hxa.A02.A00 = c1071251k.A03;
    }

    public void A02(View view) {
        C191108z8 c191108z8A00 = view != null ? AnonymousClass998.A00(view) : null;
        HXA hxa = this.A01;
        if (hxa == null || c191108z8A00 == null) {
            return;
        }
        hxa.A01.A01(c191108z8A00);
    }

    public void A03(View view, AnonymousClass891 anonymousClass891) {
        C191108z8 c191108z8A00 = view != null ? AnonymousClass998.A00(view) : null;
        HXA hxa = this.A01;
        if (hxa == null || c191108z8A00 == null) {
            return;
        }
        if (!this.A02.A00 || anonymousClass891 == null || !hxa.A00.A00) {
            hxa.A01.A01(c191108z8A00);
            return;
        }
        HX9 hx9 = hxa.A01;
        synchronized (hx9) {
            Map map = hx9.A01;
            Map mapA12 = C18N.A12(c191108z8A00, map);
            if (mapA12 != null) {
                mapA12.remove(anonymousClass891);
                if (mapA12.isEmpty()) {
                    map.remove(c191108z8A00);
                }
            }
        }
    }

    public void A04(View view, C36509HWk c36509HWk) {
        C191108z8 c191108z8A00 = AnonymousClass998.A00(view);
        HXA hxa = this.A01;
        if (hxa == null || c191108z8A00 == null) {
            return;
        }
        hxa.A01.A00(c36509HWk, c191108z8A00);
    }

    @NeverInline
    public void A05(View view, AbstractC36510HWl abstractC36510HWl) {
        if (view != null) {
            C1071351l c1071351l = this.A00;
            c1071351l.A00.clear();
            A01(new HUF(view, c1071351l), abstractC36510HWl, this, new HUH(false, false));
        }
    }
}
