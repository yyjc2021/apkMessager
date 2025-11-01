package p000X;

import com.mapbox.mapboxsdk.BuildConfig;

/* renamed from: X.N2d */
/* loaded from: classes9.dex */
public final class C48390N2d {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(String str) {
        C0M4 c0m4 = this.A00.A00;
        if (C18N.A0W(c0m4).isMarkerOn(2293785)) {
            C18N.A0W(c0m4).markerPoint(2293785, str);
        }
    }

    public final void A01(String str) {
        C0M4 c0m4 = this.A00.A00;
        C18N.A0W(c0m4).markerStart(2293785);
        C18N.A0W(c0m4).markerAnnotate(2293785, "login_flow", BuildConfig.KEYSTORE_TYPE);
        C1BN.A09();
        C18N.A0W(c0m4).markerAnnotate(2293785, "login_type", str);
    }

    public final void A02(short s) {
        C273418w.A0C(this.A00).markerEnd(2293785, s);
    }
}
