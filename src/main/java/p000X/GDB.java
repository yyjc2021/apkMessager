package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;

/* loaded from: classes7.dex */
public final class GDB {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(int i) {
        C273418w.A0C(this.A00).markerEnd(628374051, i, (short) 3);
    }

    public final void A01(int i) {
        C273418w.A0C(this.A00).markerEnd(628374051, i, (short) 2);
    }

    public final void A02(String str, String str2, int i) {
        C24750yX.A0G(str, 2);
        C0M4 c0m4 = this.A00.A00;
        C18N.A0W(c0m4).markerStart(628374051, i, true);
        C18N.A0W(c0m4).markerAnnotate(628374051, i, "fetcher_name", str);
        C18N.A0W(c0m4).markerAnnotate(628374051, i, "method_name", str2);
        C18N.A0W(c0m4).markerAnnotate(628374051, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
    }
}
