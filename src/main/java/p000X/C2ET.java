package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2ET, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ET extends C89944Hm {
    @Override // p000X.C89944Hm
    public Uri A01(Uri uri) {
        C24750yX.A0G(uri, 0);
        return C66O.A00.A00(uri);
    }

    @Override // p000X.C89944Hm, p000X.C4KP
    @NeverInline
    public InterfaceC90034Hy Am0(C2CD c2cd, Object obj) {
        C24750yX.A0G(c2cd, 0);
        if (c2cd instanceof C2L1) {
            Uri uri = c2cd.A05;
            C24750yX.A0C(uri);
            return Am1(uri, c2cd, obj);
        }
        C18960nH.A0F("[MP] EncryptedCacheKeyFactory", "Request is not an instance of E2EEImageRequest, fallback to DefaultCacheKeyFactory");
        InterfaceC90034Hy interfaceC90034HyAm1 = super.Am1(c2cd.A05, c2cd, obj);
        C24750yX.A0F(interfaceC90034HyAm1);
        return interfaceC90034HyAm1;
    }

    @Override // p000X.C89944Hm, p000X.C4KP
    public InterfaceC90034Hy Am1(Uri uri, C2CD c2cd, Object obj) {
        C24750yX.A0G(uri, 1);
        if (!(c2cd instanceof C2L1)) {
            C18960nH.A0F("[MP] EncryptedCacheKeyFactory", "Request is not an instance of E2EEImageRequest, fallback to DefaultCacheKeyFactory");
            InterfaceC90034Hy interfaceC90034HyAm1 = super.Am1(uri, c2cd, obj);
            C24750yX.A0F(interfaceC90034HyAm1);
            return interfaceC90034HyAm1;
        }
        C2L1 c2l1 = (C2L1) c2cd;
        C1291766s c1291766s = c2l1.A03;
        C1283262k c1283262k = new C1283262k(C66y.A00(c1291766s != null ? Integer.valueOf(c1291766s.A00) : null), c2l1.A00);
        c1283262k.A01 = c2l1.A06;
        c1283262k.A00 = uri;
        return c1283262k;
    }
}
