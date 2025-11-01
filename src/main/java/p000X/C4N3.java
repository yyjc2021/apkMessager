package p000X;

import android.net.Uri;

/* renamed from: X.4N3, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4N3 {
    public long A00;
    public C3La A01;
    public final InterfaceC877346o A02;
    public final C4Hb A03;

    public C4N3(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C18P.A1I(interfaceC877346o, c4Hb);
        this.A02 = interfaceC877346o;
        this.A03 = c4Hb;
    }

    public Uri A00() {
        C4Hb c4Hb;
        if (this instanceof C42z) {
            C42z c42z = (C42z) this;
            Uri uri = c42z.A02;
            if (uri != null) {
                return uri;
            }
            c4Hb = ((C4N3) c42z).A03;
        } else {
            c4Hb = this.A03;
        }
        Uri uri2 = ((C46J) c4Hb).A07.A05;
        C24750yX.A0C(uri2);
        return uri2;
    }
}
