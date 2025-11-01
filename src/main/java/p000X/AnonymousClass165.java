package p000X;

import com.facebook.rti.push.service.FbnsServiceDelegate;

/* renamed from: X.165 */
/* loaded from: classes.dex */
public final class AnonymousClass165 {
    public final /* synthetic */ FbnsServiceDelegate A00;

    public AnonymousClass165(FbnsServiceDelegate fbnsServiceDelegate) {
        this.A00 = fbnsServiceDelegate;
    }

    public static void A00(AnonymousClass165 anonymousClass165) {
        FbnsServiceDelegate fbnsServiceDelegate = FbnsServiceDelegate.A0E;
        FbnsServiceDelegate fbnsServiceDelegate2 = anonymousClass165.A00;
        fbnsServiceDelegate2.A0B.Aar();
        C0NB c0nb = fbnsServiceDelegate2.A0C.A02;
        if (c0nb != null) {
            c0nb.A05();
        } else {
            C18960nH.A0F(C265015k.A04, "connectionConfigManager is null. Cannot notify about keepalive config change");
        }
    }

    public void A01() {
        FbnsServiceDelegate fbnsServiceDelegate = FbnsServiceDelegate.A0E;
        C265015k c265015k = this.A00.A0C;
        c265015k.A01 = 0;
        int i = c265015k.A00 + 1;
        c265015k.A00 = i;
        if (i % 2 == 0 && C265015k.A00(c265015k, c265015k.A03.get() - 1)) {
            A00(this);
        }
    }
}
