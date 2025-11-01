package p000X;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.29K */
/* loaded from: classes2.dex */
public final class C29K {
    public static final float A00(C27O c27o, AnonymousClass277 anonymousClass277, boolean z) {
        float f;
        byte b = (byte) ((c27o.A00 >> (((anonymousClass277.ordinal() == 0 ? !z : z) ? AnonymousClass277.START : AnonymousClass277.END).mIntValue * 4)) & 15);
        if (b == 15) {
            f = Float.NaN;
        } else {
            float[] fArr = c27o.A02;
            if (fArr == null) {
                throw AnonymousClass001.A0O();
            }
            f = fArr[b];
        }
        return AbstractC478528r.A00(f) ? c27o.A01(anonymousClass277) : f;
    }

    public static final C89744Gn A01(C89744Gn c89744Gn, C89744Gn c89744Gn2) {
        if (c89744Gn == null) {
            return c89744Gn2;
        }
        if (c89744Gn2 == null) {
            return c89744Gn;
        }
        if (!(c89744Gn instanceof C65292xW)) {
            return new C65292xW(c89744Gn, c89744Gn2);
        }
        C65292xW c65292xW = (C65292xW) c89744Gn;
        c65292xW.A00.add(c89744Gn2);
        return c65292xW;
    }

    public static final boolean A02(C29G c29g) {
        C49462Fx c49462Fx;
        C2G2 c2g2 = c29g.A0R;
        return ((c2g2 == null || (c49462Fx = c2g2.A01.A02) == null) ? null : c49462Fx.A04) == C0RG.A00 || c29g.A04().getMountType() == EnumC472725y.DRAWABLE;
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(C29G c29g) {
        C42051so c42051so;
        SparseArray sparseArray;
        CharSequence charSequence;
        boolean z = false;
        if (!c29g.A0s) {
            z = true;
            if (!c29g.A0o) {
                C1GB c1gbA04 = c29g.A04();
                C42051so c42051so2 = c29g.A0M;
                boolean z2 = (c42051so2 != null && c42051so2.A03()) || ((c1gbA04 instanceof AbstractC63432tz) && ((AbstractC63432tz) c1gbA04).A0d());
                int i = c29g.A03;
                C41681s6 c41681s6A05 = c29g.A05();
                C4D3 c4d3 = (C4D3) c41681s6A05.A0F.get();
                boolean z3 = c41681s6A05.A03.A01.A0T && !(c29g.A0B == null && c29g.A0C == null);
                boolean z4 = c4d3 != null && c4d3.BUy() && i != 2 && (z2 || !((c42051so2 == null || (charSequence = c42051so2.A0g) == null || charSequence.length() == 0) && i == 0));
                if (!z3 && !z4 && !c29g.A0m) {
                    if (c42051so2 != null) {
                        boolean z5 = c42051so2.A0M != null;
                        if (c42051so2.A02()) {
                            boolean z6 = c42051so2.A0B != 2;
                            long j = c42051so2.A0H;
                            boolean z7 = (j & 1073741824) != 0;
                            boolean z8 = c42051so2.A0l != null;
                            boolean z9 = c42051so2.A0I != null;
                            boolean z10 = c42051so2.A05 == 0.0f;
                            boolean z11 = c42051so2.A06 != -16777216;
                            boolean z12 = c42051so2.A07 != -16777216;
                            boolean z13 = c42051so2.A0J != null;
                            boolean z14 = c42051so2.A0q;
                            boolean z15 = c42051so2.A0C == 1;
                            boolean z16 = c42051so2.A0A == 1;
                            boolean z17 = c42051so2.A0E == 1;
                            boolean z18 = c42051so2.A0n != null;
                            boolean z19 = (j & 8388608) != 0;
                            boolean z20 = c42051so2.A0o != null;
                            if (!z5 && !z6 && !z7 && !z8 && !z9 && z10 && !z11 && !z12 && !z13 && !z14 && !z19 && !z15 && !z16 && !z17 && !z18 && !z20) {
                                if (c29g.A04 == -1) {
                                    Iterator it = c29g.A0u.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            AnonymousClass205 anonymousClass205 = ((AnonymousClass260) it.next()).A01;
                                            if (anonymousClass205 != null && (sparseArray = anonymousClass205.A05) != null && sparseArray.size() != 0) {
                                                break;
                                            }
                                        } else {
                                            String str = c29g.A0b;
                                            if (str != null && str.length() != 0 && !c29g.A0s) {
                                                return true;
                                            }
                                            if (!c29g.A05().A03.A01.A0S || c29g.A0s || (c42051so = c29g.A0M) == null || c42051so.A0G == 0) {
                                                if (!C1GB.isLayoutSpec(c29g.A04())) {
                                                    if (A02(c29g)) {
                                                        List list = c29g.A0e;
                                                        if (list == null || list.isEmpty()) {
                                                            if (c29g.A0j != null && (!r0.isEmpty())) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                    return false;
                                                }
                                                List list2 = c29g.A0e;
                                                if (list2 == null || list2.isEmpty()) {
                                                    if (c29g.A0j != null && (!r0.isEmpty())) {
                                                        return true;
                                                    }
                                                    if (A02(c29g)) {
                                                    }
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return z;
    }
}
