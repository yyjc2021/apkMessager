package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;

/* renamed from: X.54g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1077854g implements InterfaceC164697mc {
    public static final Throwable A03 = new NullPointerException("No image to prefetch.");
    public final C1076453r A00;
    public final C2FC A01;
    public final C2DT A02;

    public C1077854g(C1076453r c1076453r, C2FC c2fc, C2DT c2dt) {
        C24750yX.A0G(c1076453r, 2);
        this.A02 = c2dt;
        this.A00 = c1076453r;
        this.A01 = c2fc;
    }

    private final C4AG A00(InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd, Integer num, Object obj) {
        if (c2cd == null) {
            Throwable th = A03;
            C113515Ue c113515Ue = new C113515Ue();
            c113515Ue.A07(th);
            return c113515Ue;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return C2DT.A02(EnumC49262Fc.A04, this.A02, interfaceC90054Ia, c2cd, obj);
        }
        if (iIntValue != 1) {
            return C2DT.A03(EnumC49262Fc.A04, this.A02, interfaceC90054Ia, c2cd, obj);
        }
        return C2DT.A04(EnumC49262Fc.A04, this.A02, interfaceC90054Ia, c2cd, obj);
    }

    @Override // p000X.InterfaceC164697mc
    public C4AG CiE(Uri uri, C53F c53f, Integer num, Object obj) {
        C24750yX.A0I(num, uri);
        return CiL(uri, c53f, obj);
    }

    @Override // p000X.InterfaceC164697mc
    public C4AG CiF(ContextChain contextChain, C1075753k c1075753k, InterfaceC90054Ia interfaceC90054Ia, Integer num, Object obj, String str) {
        C24750yX.A0I(num, c1075753k);
        return CiG(c1075753k, interfaceC90054Ia, num, obj, str);
    }

    @Override // p000X.InterfaceC164697mc
    public C4AG CiG(C1075753k c1075753k, InterfaceC90054Ia interfaceC90054Ia, Integer num, Object obj, String str) {
        C24750yX.A0G(num, 0);
        InterfaceC162197iL interfaceC162197iL = c1075753k.A04;
        if (!(interfaceC162197iL instanceof C1078054i)) {
            return A00(interfaceC90054Ia, c1075753k.A05, num, obj);
        }
        C24750yX.A0K(interfaceC162197iL, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableResImageSource");
        ((C1078054i) interfaceC162197iL).A01(c1075753k.A00);
        C7AT c7at = C7AT.A00;
        C24750yX.A0F(c7at);
        return c7at;
    }

    @Override // p000X.InterfaceC164697mc
    public C4AG CiJ(Uri uri, HTG htg, Object obj, String str) {
        C1076453r c1076453r = this.A00;
        if (htg == null) {
            htg = C53F.A0P;
        }
        return A00(null, c1076453r.A01(uri, htg), C0RG.A00, obj);
    }

    @Override // p000X.InterfaceC164697mc
    public void CiK(Uri uri, ContextChain contextChain, HTG htg, Object obj) {
        CiJ(uri, htg, obj, "BloksImageComponent");
    }

    @Override // p000X.InterfaceC164697mc
    public C4AG CiL(Uri uri, C53F c53f, Object obj) {
        C24750yX.A0G(c53f, 1);
        C2F8 c2f8A01 = C2F8.A01(uri);
        EnumC49262Fc enumC49262Fc = ((HTH) c53f).A00;
        if (enumC49262Fc != null) {
            c2f8A01.A05 = enumC49262Fc;
        }
        EnumC49252Fb enumC49252Fb = ((HTH) c53f).A01;
        if (enumC49252Fb != null) {
            c2f8A01.A0A = enumC49252Fb;
        }
        String str = ((HTH) c53f).A02;
        if (str != null) {
            c2f8A01.A0G = str;
        }
        return A00(null, c2f8A01.A04(), C0RG.A0C, obj);
    }
}
