package p000X;

import android.net.Uri;

/* renamed from: X.6LW */
/* loaded from: classes4.dex */
public final class C6LW {
    public static final Object A0G = new Object();
    public static final C6LV A0H;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public C132516Le A08;
    public Object A0A;

    @Deprecated
    public Object A0B;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public Object A0C = A0G;
    public C6LV A09 = A0H;

    static {
        C6LX c6lx = new C6LX();
        c6lx.A0A = "androidx.media3.common.Timeline";
        c6lx.A01 = Uri.EMPTY;
        A0H = c6lx.A00();
    }

    public void A00(C132516Le c132516Le, C6LV c6lv, Object obj, Object obj2, int i, long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2) {
        C132496Lc c132496Lc;
        this.A0C = obj;
        this.A09 = c6lv != null ? c6lv : A0H;
        this.A0B = (c6lv == null || (c132496Lc = c6lv.A03) == null) ? null : c132496Lc.A04;
        this.A0A = obj2;
        this.A06 = j;
        this.A07 = j2;
        this.A04 = j3;
        this.A0F = z;
        this.A0D = z2;
        this.A08 = c132516Le;
        this.A02 = j4;
        this.A03 = j5;
        this.A00 = 0;
        this.A01 = i;
        this.A05 = j6;
        this.A0E = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass().equals(obj.getClass())) {
                C6LW c6lw = (C6LW) obj;
                if (!AbstractC57752iI.A00(this.A0C, c6lw.A0C) || !AbstractC57752iI.A00(this.A09, c6lw.A09) || !AbstractC57752iI.A00(this.A0A, c6lw.A0A) || !AbstractC57752iI.A00(this.A08, c6lw.A08) || this.A06 != c6lw.A06 || this.A07 != c6lw.A07 || this.A04 != c6lw.A04 || this.A0F != c6lw.A0F || this.A0D != c6lw.A0D || this.A0E != c6lw.A0E || this.A02 != c6lw.A02 || this.A03 != c6lw.A03 || this.A00 != c6lw.A00 || this.A01 != c6lw.A01 || this.A05 != c6lw.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A05, (((AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A02, (((((AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A07, AnonymousClass002.A01(this.A06, (((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A0C, 217)) + AnonymousClass001.A00(this.A0A)) * 31) + AbstractC93734aB.A02(this.A08)) * 31))) + (this.A0F ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31) + (this.A0E ? 1 : 0)) * 31)) + this.A00) * 31) + this.A01) * 31);
    }
}
