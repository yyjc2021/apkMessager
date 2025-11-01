package p000X;

import com.facebook.omnistore.Collection;

/* renamed from: X.2nT */
/* loaded from: classes2.dex */
public final class C59752nT {
    public Collection A00;
    public Collection A01;

    public final synchronized Collection A00(Integer num) {
        Collection collection;
        try {
            collection = num.intValue() != 1 ? this.A01 : this.A00;
            if (collection == null) {
                throw new RuntimeException() { // from class: X.3bH
                };
            }
        } catch (Throwable th) {
            throw th;
        }
        return collection;
    }

    public final synchronized void A01(Collection collection, Integer num) {
        C24750yX.A0G(num, 1);
        if (num.intValue() != 1) {
            this.A01 = collection;
        } else {
            this.A00 = collection;
        }
    }

    public final synchronized void A02(Integer num) {
        C24750yX.A0G(num, 0);
        if (num.intValue() != 1) {
            this.A01 = null;
        } else {
            this.A00 = null;
        }
    }

    public final synchronized boolean A03(Integer num) {
        boolean z;
        z = false;
        if (C18P.A02(num) != 1) {
            if (this.A01 != null) {
                z = true;
            }
        } else if (this.A00 != null) {
            z = true;
        }
        return z;
    }
}
