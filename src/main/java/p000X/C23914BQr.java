package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.BQr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23914BQr extends C0JW {
    public CJU A00;

    public C23914BQr(CJU cju) {
        C24750yX.A0G(cju, 1);
        this.A00 = cju;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23914BQr) && this.A00 == ((C23914BQr) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
