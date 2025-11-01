package p000X;

/* renamed from: X.7TM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TM {
    public long A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C7TM c7tm = (C7TM) obj;
                if (c7tm.A01 != this.A01 || c7tm.A00 != this.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A00, AnonymousClass002.A00(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PeriodicityInfo{repeatIntervalMillis=");
        sbA0k.append(this.A01);
        sbA0k.append(", flexIntervalMillis=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
