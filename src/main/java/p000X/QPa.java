package p000X;

/* loaded from: classes10.dex */
public final class QPa {
    public final /* synthetic */ C116475dj A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public QPa(C116475dj c116475dj, String str, String str2) {
        this.A00 = c116475dj;
        this.A01 = str;
        this.A02 = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0029, code lost:
    
        if (p000X.C24750yX.areEqual(r2 != null ? r2.A06 : null, r1) != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != null) {
            if (this.A00.A0C.gen.skip_navigation_critical_prefetch_from_cancellation) {
                C9HY c9hy = obj instanceof C51122OkS ? ((C51122OkS) obj).A04 : null;
                String str = this.A01;
                if (str != null && str.length() != 0) {
                }
            }
            C139376fn c139376fnA00 = AbstractC157587aH.A00(obj);
            return C24750yX.areEqual(c139376fnA00 != null ? c139376fnA00.A0R : null, this.A02);
        }
        return false;
    }

    public int hashCode() {
        hashCode();
        throw null;
    }
}
