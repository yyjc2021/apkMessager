package p000X;

import android.graphics.Rect;
import android.util.Log;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* renamed from: X.P3i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51803P3i extends AbstractC53851QhI {
    public C51797P3c A00;
    public C53866Qhd A01;

    public static boolean A00(C53866Qhd c53866Qhd, C53393QFe c53393QFe, int i, boolean z) {
        return z | C53866Qhd.A00(c53866Qhd, c53393QFe, Integer.valueOf(i));
    }

    public static boolean A01(C53866Qhd c53866Qhd, C53393QFe c53393QFe, boolean z, boolean z2) {
        return z2 | C53866Qhd.A00(c53866Qhd, c53393QFe, Boolean.valueOf(z));
    }

    public void A02() {
        A04(super.A00.A01());
    }

    public void A03() {
        C51797P3c c51797P3c = this.A00;
        Rect rect = AbstractC54004Qlc.A00;
        List listA13 = AbstractC50863Ofy.A13(QYE.A0z, c51797P3c);
        int i = 4;
        if (!AbstractC50864Ofz.A1Y(4, listA13)) {
            i = 1;
            if (!AbstractC50864Ofz.A1Y(1, listA13)) {
                i = 6;
                if (!AbstractC50864Ofz.A1Y(6, listA13)) {
                    return;
                }
            }
        }
        C53735QZy.A00(AbstractC53883Qhv.A0E, super.A00, i);
    }

    public void A04(C52802Ptd c52802Ptd) {
        C51800P3f c51800P3f;
        super.A00 = new C53735QZy();
        C53866Qhd c53866Qhd = this.A01;
        try {
            c51800P3f = (C51800P3f) c53866Qhd.A04.clone();
        } catch (CloneNotSupportedException e) {
            Log.e("ParametersModificationApplier", "Could not clone the camera settings", e);
            c51800P3f = null;
        }
        boolean zA00 = c52802Ptd.A17 ? C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0E, Integer.valueOf(c52802Ptd.A0D)) : false;
        if (c52802Ptd.A0d) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A00, c52802Ptd.A07, zA00);
        }
        if (c52802Ptd.A0x) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A07, c52802Ptd.A09, zA00);
        }
        if (c52802Ptd.A0n) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0P, c52802Ptd.A0m, zA00);
        }
        if (c52802Ptd.A0r) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0R, c52802Ptd.A0q, zA00);
        }
        if (c52802Ptd.A14) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0B, c52802Ptd.A0C, zA00);
        }
        if (c52802Ptd.A10) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A09, c52802Ptd.A0B, zA00);
        }
        if (c52802Ptd.A16) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0D, c52802Ptd.A0b);
        }
        if (c52802Ptd.A1M) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0a, c52802Ptd.A0F, zA00);
        }
        if (c52802Ptd.A1N) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0b, c52802Ptd.A0G, zA00);
        }
        if (c52802Ptd.A1O) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0c, c52802Ptd.A0T);
        }
        if (c52802Ptd.A1T) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0g, c52802Ptd.A0c);
        }
        if (c52802Ptd.A1X) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0j, c52802Ptd.A0J, zA00);
        }
        if (c52802Ptd.A1Y) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0l, c52802Ptd.A0U);
        }
        if (c52802Ptd.A1Z) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0n, c52802Ptd.A0K, zA00);
        }
        if (c52802Ptd.A1b) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0p, c52802Ptd.A0L, zA00);
        }
        if (c52802Ptd.A1a) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0o, c52802Ptd.A1u);
        }
        if (c52802Ptd.A1c) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0r, c52802Ptd.A0V);
        }
        if (c52802Ptd.A1h) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0t, c52802Ptd.A0M, zA00);
        }
        if (c52802Ptd.A1o) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0Z, c52802Ptd.A1n, zA00);
        }
        if (c52802Ptd.A1m) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0z, c52802Ptd.A0W);
        }
        if (c52802Ptd.A1k) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0x, c52802Ptd.A0Y);
        }
        if (c52802Ptd.A1p) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A10, c52802Ptd.A0O, zA00);
        }
        if (c52802Ptd.A1r) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A12, c52802Ptd.A0P, zA00);
        }
        if (c52802Ptd.A1I) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0W, c52802Ptd.A1H, zA00);
        }
        if (c52802Ptd.A1g) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0s, c52802Ptd.A1f, zA00);
        }
        if (c52802Ptd.A1A) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0F, Double.valueOf(c52802Ptd.A00));
        }
        if (c52802Ptd.A1B) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0G, Double.valueOf(c52802Ptd.A01));
        }
        if (c52802Ptd.A1C) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0H, Double.valueOf(c52802Ptd.A02));
        }
        if (c52802Ptd.A1D) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0I, c52802Ptd.A0Z);
        }
        if (c52802Ptd.A1E) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0J, Long.valueOf(c52802Ptd.A0R));
        }
        if (c52802Ptd.A1W) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0h, c52802Ptd.A0I, zA00);
        }
        if (c52802Ptd.A1l) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0y, c52802Ptd.A0N, zA00);
        }
        if (c52802Ptd.A1L) {
            zA00 = A00(c53866Qhd, AbstractC53883Qhv.A0L, c52802Ptd.A0E, zA00);
        }
        if (c52802Ptd.A0z) {
            zA00 |= C53866Qhd.A00(c53866Qhd, AbstractC53883Qhv.A0m, null);
        }
        if (c52802Ptd.A1K) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0V, c52802Ptd.A1J, zA00);
        }
        if (c52802Ptd.A0j) {
            zA00 = A01(c53866Qhd, AbstractC53883Qhv.A0N, c52802Ptd.A0i, zA00);
        }
        if (zA00) {
            int iIncrementAndGet = C53866Qhd.A05.incrementAndGet();
            try {
                AbstractC54007Qlg.A00(34, iIncrementAndGet, null);
                if (AbstractC58553TNs.A02(TKY.A00)) {
                    c52802Ptd.A00();
                }
                c53866Qhd.A02.setParameters(c53866Qhd.A01);
                AbstractC54007Qlg.A00(35, iIncrementAndGet, null);
            } catch (RuntimeException e2) {
                AbstractC54007Qlg.A00(36, iIncrementAndGet, e2);
                throw C18N.A0r(String.format("Failed to apply parameters. previous settings: (%s), new settings: (%s), parameters: (%s), modifications: (%s)", c51800P3f != null ? c51800P3f.A06() : StrictModeDI.empty, c53866Qhd.A04.A06(), c53866Qhd.A01.flatten(), c52802Ptd.A00()), e2);
            }
        }
    }
}
