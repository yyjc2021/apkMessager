package p000X;

import android.graphics.Rect;
import android.os.Handler;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HUU {
    public C1071451m A00;
    public final Handler A04;
    public final C0Js A05;
    public final C186268pi A06;
    public final HUF A07;
    public final HX9 A08;
    public final HUH A09;
    public final Rect A03 = AbstractC36435HSq.A0Y();
    public final Rect A02 = AbstractC36435HSq.A0Y();
    public final List A0E = AnonymousClass001.A0t();
    public final List A0C = AnonymousClass001.A0t();
    public final List A0D = AnonymousClass001.A0t();
    public final List A0B = AnonymousClass001.A0t();
    public boolean A01 = false;
    public final Runnable A0A = new HUG(this, new Exception());

    public HUU(Handler handler, C0Js c0Js, C186268pi c186268pi, HUF huf, HX9 hx9, HUH huh) {
        this.A06 = c186268pi;
        this.A07 = huf;
        this.A05 = c0Js;
        this.A09 = huh;
        this.A08 = hx9;
        this.A04 = handler;
    }

    public static void A00(C36509HWk c36509HWk, HUU huu, InterfaceC44384Kvn interfaceC44384Kvn) {
        C36509HWk c36509HWk2;
        C36509HWk c36509HWk3;
        boolean z;
        Rect rect;
        int iMin;
        int iMin2;
        int iMax;
        int iMax2;
        for (Rect rect2 : huu.A0B) {
            Rect rect3 = huu.A03;
            Rect rect4 = huu.A02;
            if (interfaceC44384Kvn.BOK(rect3, rect4, rect2) && c36509HWk != (c36509HWk2 = C36509HWk.A07)) {
                HUH huh = huu.A09;
                boolean z2 = huu.A06.A01;
                Map map = huh.A03;
                C36513HWp c36513HWp = (C36513HWp) map.get(c36509HWk.A00);
                HUI hui = huh.A02;
                if (hui.A01.add(c36509HWk)) {
                    hui.A00.remove(c36509HWk.A00);
                    if (c36513HWp == null) {
                        long j = huh.A00;
                        c36513HWp = new C36513HWp();
                        c36513HWp.A00 = j;
                        map.put(c36509HWk.A00, c36513HWp);
                    } else {
                        c36513HWp.A01 = C0RG.A01;
                    }
                } else {
                    if (c36513HWp != null) {
                    }
                    c36509HWk3 = c36509HWk.A02;
                    if (c36509HWk3 == c36509HWk2 && c36509HWk3 != null) {
                        HUI hui2 = huh.A01;
                        if (hui2.A01.add(c36509HWk3)) {
                            hui2.A00.remove(c36509HWk3.A00);
                            z = true;
                        } else {
                            z = false;
                        }
                        C36513HWp c36513HWp2 = (C36513HWp) map.get(c36509HWk3.A00);
                        if (z) {
                            if (c36513HWp2 != null) {
                                c36513HWp2.A03.clear();
                                if (!huh.A04 || c36509HWk3.A01) {
                                    c36513HWp2.A01 = C0RG.A01;
                                }
                            } else {
                                long j2 = huh.A00;
                                c36513HWp2 = new C36513HWp();
                                c36513HWp2.A00 = j2;
                                c36513HWp2.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                                map.put(c36509HWk3.A00, c36513HWp2);
                            }
                            if (z2) {
                                rect = c36513HWp2.A02;
                                iMin = rect4.left;
                                iMin2 = rect4.top;
                                iMax = rect4.right;
                                iMax2 = rect4.bottom;
                                rect.set(iMin, iMin2, iMax, iMax2);
                            }
                            c36513HWp2.A03.add(new Rect(rect3));
                        } else if (z2) {
                            if (c36513HWp2 != null) {
                                rect = c36513HWp2.A02;
                                iMin = Math.min(rect4.left, rect.left);
                                iMin2 = Math.min(rect4.top, rect.top);
                                iMax = Math.max(rect4.right, rect.right);
                                iMax2 = Math.max(rect4.bottom, rect.bottom);
                                rect.set(iMin, iMin2, iMax, iMax2);
                                c36513HWp2.A03.add(new Rect(rect3));
                            }
                        } else if (c36513HWp2 != null) {
                            c36513HWp2.A03.add(new Rect(rect3));
                        }
                    }
                }
                c36513HWp.A02.set(rect4);
                c36513HWp.A03.add(new Rect(rect3));
                c36509HWk3 = c36509HWk.A02;
                if (c36509HWk3 == c36509HWk2) {
                }
            }
        }
    }

    public void A01() {
        C1071451m c1071451m = this.A00;
        if (c1071451m != null) {
            c1071451m.A00();
        }
        if (this.A01) {
            this.A04.removeCallbacks(this.A0A);
            long jNow = this.A05.now();
            if (!this.A0C.isEmpty()) {
                throw new IllegalStateException();
            }
            HUF huf = this.A07;
            List list = this.A0B;
            huf.A00(list);
            HUH huh = this.A09;
            huh.A04(jNow, list);
            HUI hui = huh.A02;
            HUH.A01(hui, huh);
            HUH.A00(hui, huh);
            HUI hui2 = huh.A01;
            HUH.A01(hui2, huh);
            HUH.A00(hui2, huh);
        }
        this.A01 = false;
    }
}
