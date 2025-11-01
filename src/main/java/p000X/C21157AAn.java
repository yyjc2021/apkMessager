package p000X;

import android.util.Log;

/* renamed from: X.AAn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21157AAn implements InterfaceC22097Aff {
    public final /* synthetic */ C8FU A00;

    public C21157AAn(C8FU c8fu) {
        this.A00 = c8fu;
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
        Log.w("FbOpticDeviceController", "Failed to unlock camera exposure and focus on release.");
    }

    @Override // p000X.InterfaceC22097Aff
    public /* bridge */ /* synthetic */ void DE3() {
    }
}
