package p000X;

import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public final class TGD {
    public C42121sv A00;

    public static final Object A00(C42121sv c42121sv) {
        Object objA04 = c42121sv.A04(null);
        if (objA04 == null) {
            return null;
        }
        if (!(objA04 instanceof C56376S3v)) {
            c42121sv.A0A(null);
            return objA04;
        }
        C56376S3v c56376S3v = (C56376S3v) objA04;
        int i = c56376S3v.A00;
        if (i == 0) {
            throw new NoSuchElementException(AnonymousClass000.A00(277));
        }
        int i2 = i - 1;
        Object objA01 = c56376S3v.A01(i2);
        c56376S3v.A03(i2);
        C24750yX.A0K(objA01, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (c56376S3v.A00 == 0) {
            c42121sv.A0A(null);
        }
        if (c56376S3v.A00 == 1) {
            c42121sv.A0E(null, c56376S3v.A01[0]);
        }
        return objA01;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TGD) && C24750yX.areEqual(this.A00, ((TGD) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C42121sv c42121sv = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MultiValueMap(map=");
        return AnonymousClass001.A0a(c42121sv, sbA0k);
    }
}
