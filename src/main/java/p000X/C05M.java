package p000X;

import java.util.ArrayList;

/* renamed from: X.05M */
/* loaded from: classes.dex */
public final class C05M {
    public final int A00;
    public final int A01;
    public final ArrayList A02;
    public final ArrayList A03;
    public final C0K4 A04 = AnonymousClass016.A01(new C05N(this));
    public final C0K4 A05 = AnonymousClass016.A01(new C05O(this));

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C05M) {
                C05M c05m = (C05M) obj;
                if (this.A00 != c05m.A00 || this.A01 != c05m.A01 || !C24750yX.areEqual(this.A02, c05m.A02) || !C24750yX.areEqual(this.A03, c05m.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.A00 * 31) + this.A01) * 31;
        ArrayList arrayList = this.A02;
        int iHashCode = (i + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList arrayList2 = this.A03;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public C05M(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = arrayList;
        this.A03 = arrayList2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CrashResilientEventSchema(markerId=");
        sbA0k.append(this.A00);
        sbA0k.append(", maxConcurrentEvents=");
        sbA0k.append(this.A01);
        sbA0k.append(", annotationFields=");
        sbA0k.append(this.A02);
        sbA0k.append(", pointNames=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
