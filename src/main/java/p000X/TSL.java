package p000X;

import java.util.AbstractCollection;

/* loaded from: classes11.dex */
public final class TSL {
    public final int A00;
    public final int A01;
    public final Object A02;
    public final String A03;

    public TSL(Object obj, String str, int i, int i2) {
        this.A02 = obj;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = str;
        if (i > i2) {
            throw AnonymousClass001.A0L("Reversed range is not supported");
        }
    }

    public static void A00(Object obj, AbstractCollection abstractCollection, int i, int i2) {
        abstractCollection.add(new TSL(obj, "", i, i2));
    }

    public static boolean A01(TSL tsl, int i, int i2) {
        return TIw.A00(i, i2, tsl.A01, tsl.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TSL) {
                TSL tsl = (TSL) obj;
                if (!C24750yX.areEqual(this.A02, tsl.A02) || this.A01 != tsl.A01 || this.A00 != tsl.A00 || !C24750yX.areEqual(this.A03, tsl.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, ((((AnonymousClass001.A00(this.A02) * 31) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Range(item=");
        sbA0k.append(this.A02);
        sbA0k.append(", start=");
        sbA0k.append(this.A01);
        sbA0k.append(", end=");
        sbA0k.append(this.A00);
        sbA0k.append(", tag=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
