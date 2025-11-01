package p000X;

import android.net.Uri;

/* renamed from: X.4Hm */
/* loaded from: classes3.dex */
public class C89944Hm implements C4KP {
    public static C89944Hm A00;

    public Uri A01(Uri uri) {
        return uri;
    }

    @Override // p000X.C4KP
    public InterfaceC90034Hy AbV(C2CD c2cd, Object obj) {
        String string = A01(c2cd.A05).toString();
        return new C2L2(null, c2cd.A07, c2cd.A09, c2cd.A0A, string, null);
    }

    @Override // p000X.C4KP
    public InterfaceC90034Hy Am0(C2CD c2cd, Object obj) {
        return Am1(c2cd.A05, c2cd, obj);
    }

    @Override // p000X.C4KP
    public InterfaceC90034Hy Am1(Uri uri, C2CD c2cd, Object obj) {
        return new L7M(A01(uri).toString());
    }

    @Override // p000X.C4KP
    public InterfaceC90034Hy B6k(C2CD c2cd, Object obj) {
        InterfaceC90034Hy interfaceC90034HyB6l;
        String strA0Y;
        C4ZN c4zn = c2cd.A0F;
        if (c4zn != null) {
            interfaceC90034HyB6l = c4zn.B6l();
            strA0Y = AnonymousClass001.A0Y(c4zn);
        } else {
            interfaceC90034HyB6l = null;
            strA0Y = null;
        }
        return new C2L2(interfaceC90034HyB6l, c2cd.A07, c2cd.A09, c2cd.A0A, A01(c2cd.A05).toString(), strA0Y);
    }
}
