package p000X;

/* renamed from: X.6LV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LV {
    public static final C6LV A08 = new C6LX().A00();
    public final C7AR A00;

    @Deprecated
    public final C132506Ld A01;
    public final C132516Le A02;
    public final C132496Lc A03;

    @Deprecated
    public final C132496Lc A04;
    public final C132486Lb A05;
    public final C132526Lf A06;
    public final String A07;

    public C6LV(C132506Ld c132506Ld, C132516Le c132516Le, C132496Lc c132496Lc, C132486Lb c132486Lb, C132526Lf c132526Lf, String str) {
        this.A07 = str;
        this.A03 = c132496Lc;
        this.A04 = c132496Lc;
        this.A02 = c132516Le;
        this.A06 = c132526Lf;
        this.A00 = c132506Ld;
        this.A01 = c132506Ld;
        this.A05 = c132486Lb;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6LV) {
                C6LV c6lv = (C6LV) obj;
                if (!AbstractC57752iI.A00(this.A07, c6lv.A07) || !this.A00.equals(c6lv.A00) || !AbstractC57752iI.A00(this.A03, c6lv.A03) || !AbstractC57752iI.A00(this.A02, c6lv.A02) || !AbstractC57752iI.A00(this.A06, c6lv.A06) || !AbstractC57752iI.A00(this.A05, c6lv.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, (AbstractC93734aB.A03(this.A07) + AnonymousClass001.A03(this.A03)) * 31)));
    }
}
