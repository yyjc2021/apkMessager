package p000X;

import android.text.TextUtils;

/* renamed from: X.7B0, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7B0 {
    public final int A00;
    public final int A01;
    public final C132756Mc A02;
    public final C6M3 A03;

    public C7B0(C6M3 c6m3, int i, int i2) {
        this.A00 = i;
        this.A03 = c6m3;
        this.A01 = i2;
        this.A02 = c6m3.A04[i2];
    }

    public int A01() {
        return this instanceof C133476Oy ? ((C133476Oy) this).A08 : ((C133466Ox) this).A00;
    }

    public boolean A02(C7B0 c7b0) {
        boolean z;
        boolean z2;
        int i;
        String str;
        int i2;
        if (this instanceof C133476Oy) {
            C133476Oy c133476Oy = (C133476Oy) this;
            C133476Oy c133476Oy2 = (C133476Oy) c7b0;
            if (!c133476Oy.A0A && !AbstractC57752iI.A00(((C7B0) c133476Oy).A02.A0b, ((C7B0) c133476Oy2).A02.A0b)) {
                return false;
            }
            if (c133476Oy.A09.A07) {
                return true;
            }
            if (c133476Oy.A0G != c133476Oy2.A0G) {
                return false;
            }
            z = c133476Oy.A0F;
            z2 = c133476Oy2.A0F;
        } else {
            C133466Ox c133466Ox = (C133466Ox) this;
            C133466Ox c133466Ox2 = (C133466Ox) c7b0;
            C6LA c6la = c133466Ox.A01;
            if (!c6la.A02 && ((i2 = ((C7B0) c133466Ox).A02.A06) == -1 || i2 != ((C7B0) c133466Ox2).A02.A06)) {
                return false;
            }
            if (!c6la.A04 && ((str = ((C7B0) c133466Ox).A02.A0b) == null || !TextUtils.equals(str, ((C7B0) c133466Ox2).A02.A0b))) {
                return false;
            }
            if (!c6la.A05 && ((i = ((C7B0) c133466Ox).A02.A0L) == -1 || i != ((C7B0) c133466Ox2).A02.A0L)) {
                return false;
            }
            if (c6la.A03) {
                return true;
            }
            if (c133466Ox.A04 != c133466Ox2.A04) {
                return false;
            }
            z = c133466Ox.A03;
            z2 = c133466Ox2.A03;
        }
        return z == z2;
    }
}
