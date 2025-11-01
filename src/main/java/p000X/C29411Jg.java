package p000X;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.PopupMenu;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Jg */
/* loaded from: classes2.dex */
public final class C29411Jg extends C4I6 implements C4GU {
    public WindowManager.LayoutParams A00;
    public WindowManager A01;
    public Button A02;
    public C65942yi A03;
    public HashMap A04;
    public QuickPerformanceLogger A05;
    public final Context A06;
    public final C273418w A07;
    public final C273418w A08;
    public final FbSharedPreferences A09;
    public volatile boolean A0A;
    public volatile boolean A0B;

    public C29411Jg() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        this.A09 = fbSharedPreferences;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        this.A07 = C273518x.A00(16424);
        this.A08 = C273518x.A00(65777);
        fbSharedPreferences.CmV(new Runnable() { // from class: X.1Jh
            public static final String __redex_internal_original_name = "ImagePerfOverlay$1";

            public RunnableC29421Jh() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C29411Jg.A00(this.A00, true);
            }
        });
        fbSharedPreferences.CmX(this, AbstractC28031Ca.A09);
        this.A04 = new HashMap();
    }

    public static final void A00(final C29411Jg c29411Jg, boolean z) {
        boolean zAc7 = c29411Jg.A09.Ac7(AbstractC28031Ca.A09, false);
        if (!z || zAc7) {
            Object systemService = c29411Jg.A06.getSystemService("window");
            C24750yX.A0K(systemService, AbstractC165597oP.A00(25));
            final WindowManager windowManager = (WindowManager) systemService;
            c29411Jg.A01 = windowManager;
            if (c29411Jg.A0B != zAc7) {
                c29411Jg.A0B = zAc7;
                QuickPerformanceLogger quickPerformanceLogger = c29411Jg.A05;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.updateListenerMarkers();
                }
                C273418w.A07(c29411Jg.A07).A06(zAc7 ? new Runnable() { // from class: X.3WE
                    public static final String __redex_internal_original_name = "ImagePerfOverlay$updateConfigWithLatestSharedPreferences$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C65942yi c65942yi;
                        final C29411Jg c29411Jg2 = this.A00;
                        WindowManager windowManager2 = c29411Jg2.A01;
                        if (windowManager2 != null) {
                            c29411Jg2.A00 = new WindowManager.LayoutParams(-1, -1, 2038, 24, -3);
                            Context context = c29411Jg2.A06;
                            C24750yX.A0G(context, 1);
                            C65942yi c65942yi2 = new C65942yi(context);
                            C65952yj c65952yj = new C65952yj(context);
                            c65942yi2.A01 = c65952yj;
                            C65952yj c65952yj2 = new C65952yj(context);
                            c65942yi2.A02 = c65952yj2;
                            c65942yi2.A00 = new C3MY();
                            c65942yi2.A05 = true;
                            c65942yi2.A04 = true;
                            c65942yi2.setOrientation(1);
                            c65942yi2.setGravity(48);
                            int iApplyDimension = (int) TypedValue.applyDimension(1, 8.0f, C18O.A08(context));
                            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 24.0f, C18O.A08(context));
                            c65942yi2.setPadding(iApplyDimension2, iApplyDimension, iApplyDimension2, iApplyDimension);
                            c65952yj.setTypeface(null, 1);
                            C18Q.A0L(c65952yj.getContext(), c65952yj, R.color.holo_blue_light);
                            c65952yj2.setTypeface(null, 1);
                            C18Q.A0L(c65952yj2.getContext(), c65952yj2, R.color.holo_blue_light);
                            c65942yi2.addView(c65952yj2, 0);
                            c65952yj.setText(C19510oB.A01());
                            c65952yj2.setText(c65942yi2.A00.A03(true));
                            c65942yi2.addView(c65952yj, 0);
                            c65942yi2.A03 = C18N.A10();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c29411Jg2.A03 = c65942yi2;
                            if (!c65942yi2.isShown()) {
                                C0M4 c0m4 = c29411Jg2.A08.A00;
                                if (((L77) c0m4.get()).A0B()) {
                                    ViewGroup.LayoutParams layoutParams = c29411Jg2.A00;
                                    if (layoutParams == null) {
                                        C24750yX.A0O("layoutParams");
                                        throw C0RU.createAndThrow();
                                    }
                                    windowManager2.addView(c65942yi2, layoutParams);
                                } else if (!c29411Jg2.A0A) {
                                    ((L77) c0m4.get()).A03();
                                    c29411Jg2.A0A = true;
                                }
                            }
                        }
                        WindowManager windowManager3 = c29411Jg2.A01;
                        if (windowManager3 != null && (c65942yi = c29411Jg2.A03) != null) {
                            Context context2 = c29411Jg2.A06;
                            Button button = new Button(context2);
                            c29411Jg2.A02 = button;
                            C18Q.A0L(context2, button, R.color.holo_blue_dark);
                            button.setText(" Overlay options ");
                            PopupMenu popupMenu = new PopupMenu(context2, button);
                            popupMenu.getMenu().add(0, 1, 1, "Hide overlay");
                            popupMenu.getMenu().add(0, 2, 2, "Highlight outliers");
                            popupMenu.getMenu().add(0, 3, 3, "Show full calling class + context chain");
                            popupMenu.getMenu().add(0, 4, 4, "Show full counter labels");
                            popupMenu.getMenu().add(0, 5, 5, "Clear entire overlay (counters + overall)");
                            popupMenu.getMenu().add(0, 6, 6, "Clear counters, keep overall");
                            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: X.3NH
                                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    int i;
                                    switch (menuItem.getItemId()) {
                                        case 1:
                                            C65942yi c65942yi3 = c65942yi;
                                            if (c65942yi3.getVisibility() == 0) {
                                                menuItem.setTitle("Show overlay");
                                                c65942yi3.setVisibility(4);
                                                return true;
                                            }
                                            menuItem.setTitle("Hide overlay");
                                            c65942yi3.setVisibility(0);
                                            return true;
                                        case 2:
                                            boolean zAreEqual = C24750yX.areEqual(menuItem.getTitle(), "Highlight outliers");
                                            C65942yi c65942yi4 = c65942yi;
                                            if (zAreEqual) {
                                                c65942yi4.A06 = true;
                                                menuItem.setTitle("Unhighlight outliers");
                                            } else {
                                                c65942yi4.A06 = false;
                                                menuItem.setTitle("Highlight outliers");
                                            }
                                            LinkedHashMap linkedHashMap = c65942yi4.A03;
                                            Iterator itA0t = C18O.A0t(linkedHashMap);
                                            while (itA0t.hasNext()) {
                                                C3CZ c3cz = (C3CZ) linkedHashMap.get(C18N.A0o(itA0t));
                                                if (c3cz != null && c3cz.A01.A00.A09) {
                                                    c3cz.A00(c65942yi4.A06);
                                                }
                                            }
                                            return true;
                                        case 3:
                                            boolean zAreEqual2 = C24750yX.areEqual(menuItem.getTitle(), "Show full calling class + context chain");
                                            C65942yi c65942yi5 = c65942yi;
                                            if (zAreEqual2) {
                                                c65942yi5.A05 = false;
                                                menuItem.setTitle("Ellipsize calling class + context chain");
                                            } else {
                                                c65942yi5.A05 = true;
                                                menuItem.setTitle("Show full calling class + context chain");
                                            }
                                            LinkedHashMap linkedHashMap2 = c65942yi5.A03;
                                            Iterator itA0t2 = C18O.A0t(linkedHashMap2);
                                            while (itA0t2.hasNext()) {
                                                C3CZ c3cz2 = (C3CZ) linkedHashMap2.get(C18N.A0o(itA0t2));
                                                if (c3cz2 != null) {
                                                    C65952yj c65952yj3 = c3cz2.A00;
                                                    if (c65942yi5.A05) {
                                                        c65952yj3.setEllipsize(TextUtils.TruncateAt.END);
                                                        i = 1;
                                                    } else {
                                                        i = 3;
                                                    }
                                                    c65952yj3.setMaxLines(i);
                                                }
                                            }
                                            return true;
                                        case 4:
                                            boolean zAreEqual3 = C24750yX.areEqual(menuItem.getTitle(), "Show full counter labels");
                                            C65942yi c65942yi6 = c65942yi;
                                            if (zAreEqual3) {
                                                c65942yi6.A04 = false;
                                                menuItem.setTitle("Abbreviate counter labels");
                                            } else {
                                                c65942yi6.A04 = true;
                                                menuItem.setTitle("Show full counter labels");
                                            }
                                            C65952yj c65952yj4 = c65942yi6.A02;
                                            if (!c65942yi6.A04) {
                                                c65952yj4.setMaxLines(3);
                                            }
                                            c65952yj4.setText(c65942yi6.A00.A03(c65942yi6.A04));
                                            LinkedHashMap linkedHashMap3 = c65942yi6.A03;
                                            Iterator itA0t3 = C18O.A0t(linkedHashMap3);
                                            while (itA0t3.hasNext()) {
                                                C3CZ c3cz3 = (C3CZ) linkedHashMap3.get(C18N.A0o(itA0t3));
                                                if (c3cz3 != null) {
                                                    c3cz3.A01.A00(c65942yi6.A04);
                                                }
                                            }
                                            return true;
                                        case 5:
                                            c65942yi.A00();
                                            return true;
                                        case 6:
                                            C65942yi c65942yi7 = c65942yi;
                                            c65942yi7.A03.clear();
                                            if (c65942yi7.getChildCount() > 2) {
                                                c65942yi7.removeViewsInLayout(2, c65942yi7.getChildCount() - 2);
                                            }
                                            return true;
                                        default:
                                            return false;
                                    }
                                }
                            });
                            button.setOnClickListener(new K09(popupMenu, 18));
                            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 2038, 8388616, -1);
                            layoutParams2.gravity = 85;
                            if (!button.isShown()) {
                                C0M4 c0m42 = c29411Jg2.A08.A00;
                                if (((L77) c0m42.get()).A0B()) {
                                    windowManager3.addView(button, layoutParams2);
                                } else if (!c29411Jg2.A0A) {
                                    ((L77) c0m42.get()).A03();
                                    c29411Jg2.A0A = true;
                                }
                            }
                        }
                        final C65942yi c65942yi3 = c29411Jg2.A03;
                        if (c65942yi3 != null) {
                            C19510oB.A03(new InterfaceC19490o9() { // from class: X.3Pq
                                @Override // p000X.InterfaceC19490o9
                                public /* synthetic */ void C2z(String str) {
                                    C29411Jg c29411Jg3 = c29411Jg2;
                                    if (c29411Jg3.A0B) {
                                        c29411Jg3.A04 = AnonymousClass001.A0w();
                                        C65942yi c65942yi4 = c65942yi3;
                                        c65942yi4.A00();
                                        c65942yi4.A01.setText(str);
                                    }
                                }
                            });
                        }
                    }
                } : new Runnable() { // from class: X.3Xe
                    public static final String __redex_internal_original_name = "ImagePerfOverlay$updateConfigWithLatestSharedPreferences$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Button button;
                        C29411Jg c29411Jg2 = c29411Jg;
                        C65942yi c65942yi = c29411Jg2.A03;
                        if (c65942yi == null || (button = c29411Jg2.A02) == null) {
                            return;
                        }
                        if (c65942yi.isAttachedToWindow()) {
                            windowManager.removeViewImmediate(c65942yi);
                        }
                        if (button.isAttachedToWindow()) {
                            windowManager.removeViewImmediate(button);
                        }
                    }
                });
            }
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        if (this.A0B) {
            return new AnonymousClass055(new int[]{42663937}, null);
        }
        AnonymousClass055 anonymousClass055 = AnonymousClass055.A03;
        C24750yX.A0D(anonymousClass055);
        return anonymousClass055;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "ImagePerfOverlay";
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006f  */
    @Override // p000X.InterfaceC09520Lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        int i;
        int i2;
        boolean z;
        Object obj;
        int i3;
        C24750yX.A0G(interfaceC09780Mr, 0);
        interfaceC09780Mr.Akm();
        short sAXC = interfaceC09780Mr.AXC();
        int iAkm = interfaceC09780Mr.Akm();
        String strAZB = interfaceC09780Mr.AZB("msSinceLastNavigation");
        int i4 = strAZB != null ? Integer.parseInt(strAZB) : Integer.MIN_VALUE;
        String strValueOf = String.valueOf(interfaceC09780Mr.AZB(AbstractC93724aA.A00(67)));
        String strValueOf2 = String.valueOf(interfaceC09780Mr.AZB("contextChain"));
        String strValueOf3 = String.valueOf(interfaceC09780Mr.AZB("mountSurface"));
        String strAZB2 = interfaceC09780Mr.AZB("previousSuccessfulLoadCount");
        Integer numValueOf = strAZB2 != null ? Integer.valueOf(Integer.parseInt(strAZB2)) : null;
        String strValueOf4 = String.valueOf(interfaceC09780Mr.AZB("imageOrigin"));
        if (sAXC != 3) {
            i = iAkm > 1000 ? 1 : 0;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue() == 0 ? 1 : 0;
        }
        boolean zA1P = AnonymousClass001.A1P(sAXC, 3);
        boolean zA1P2 = AnonymousClass001.A1P(sAXC, 4);
        int i5 = sAXC == 2 ? 1 : 0;
        boolean zA0I = AbstractC061004r.A0I(strValueOf4, AbstractC69253Ez.A00);
        boolean zAreEqual = C24750yX.areEqual(strValueOf4, "network");
        HashMap map = this.A04;
        Object obj2 = map.get(strValueOf3);
        Object obj3 = obj2;
        if (obj2 == null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            map.put(strValueOf3, linkedHashMapA10);
            obj3 = linkedHashMapA10;
        }
        AbstractMap abstractMap = (AbstractMap) obj3;
        String strA0b = AbstractC10760Rg.A0b(strValueOf, strValueOf2, ' ');
        Object obj4 = abstractMap.get(strA0b);
        Object obj5 = obj4;
        if (obj4 == null) {
            C3MY c3my = new C3MY();
            abstractMap.put(strA0b, c3my);
            obj5 = c3my;
        }
        C3MY c3my2 = (C3MY) obj5;
        long j = i;
        long j2 = c3my2.A04 + j;
        c3my2.A04 = j2;
        if (j2 > 0) {
            c3my2.A09 = true;
        }
        long j3 = c3my2.A03;
        long j4 = zA1P ? 1L : 0L;
        c3my2.A03 = j3 + j4;
        long j5 = c3my2.A01;
        long j6 = zA1P2 ? 1L : 0L;
        c3my2.A01 = j5 + j6;
        long j7 = i2;
        c3my2.A02 += j7;
        c3my2.A08++;
        long j8 = i5;
        c3my2.A07 += j8;
        long j9 = c3my2.A05;
        long j10 = zA0I ? 1L : 0L;
        c3my2.A05 = j9 + j10;
        long j11 = c3my2.A06;
        long j12 = zAreEqual ? 1L : 0L;
        c3my2.A06 = j11 + j12;
        c3my2.A00 = i4;
        ArrayList arrayList = c3my2.A0A;
        AnonymousClass001.A1J(arrayList, iAkm);
        C0VB.A01(arrayList);
        C65942yi c65942yi = this.A03;
        if (c65942yi != null) {
            C3MY c3my3 = c65942yi.A00;
            c3my3.A04 += j;
            c3my3.A03 += j4;
            c3my3.A01 += j6;
            c3my3.A02 += j7;
            c3my3.A08++;
            c3my3.A07 += j8;
            c3my3.A05 += j10;
            c3my3.A06 += j12;
            c3my3.A00 = i4;
            String strA0b2 = AbstractC10760Rg.A0b(strValueOf, strValueOf2, ' ');
            C24750yX.A0G(strA0b2, 0);
            C65952yj c65952yj = c65942yi.A02;
            if (!c65942yi.A04) {
                c65952yj.setMaxLines(3);
            }
            c65952yj.setText(c65942yi.A00.A03(c65942yi.A04));
            LinkedHashMap linkedHashMap = c65942yi.A03;
            Object obj6 = linkedHashMap.get(strA0b2);
            if (obj6 == null) {
                Context context = c65942yi.getContext();
                C24750yX.A0C(context);
                C3CZ c3cz = new C3CZ();
                c3cz.A00 = new C65952yj(context);
                c3cz.A01 = new C65952yj(context);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedHashMap.put(strA0b2, c3cz);
                z = true;
                obj = c3cz;
            } else {
                z = false;
                obj = obj6;
            }
            C3CZ c3cz2 = (C3CZ) obj;
            if (c3my2.A09) {
                c3cz2.A00(c65942yi.A06);
            }
            C65952yj c65952yj2 = c3cz2.A00;
            if (c65942yi.A05) {
                c65952yj2.setEllipsize(TextUtils.TruncateAt.END);
                i3 = 1;
            } else {
                i3 = 3;
            }
            c65952yj2.setMaxLines(i3);
            boolean z2 = c65942yi.A04;
            if (!z) {
                C65952yj c65952yj3 = c3cz2.A01;
                c65952yj3.A00 = c3my2;
                c65952yj3.A00(z2);
            } else {
                c3cz2.A00.setText(strA0b2);
                C65952yj c65952yj4 = c3cz2.A01;
                c65952yj4.A00 = c3my2;
                c65952yj4.A00(z2);
                c65942yi.addView(c3cz2.A01, 2);
                c65942yi.addView(c65952yj2, 2);
            }
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(this, false);
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        this.A05 = quickPerformanceLogger;
    }
}
