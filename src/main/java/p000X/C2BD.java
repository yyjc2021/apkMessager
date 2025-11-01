package p000X;

import android.net.Uri;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2BD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2BD extends C0RQ implements Function0 {
    public static final C2BD A00 = new C2BD();

    public C2BD() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final C4KP c4kp = (C4KP) C272118f.A01(32822);
        final C2ET c2et = new C2ET();
        return new C4KP(c4kp, c2et) { // from class: X.2EU
            public final C4KP A00;
            public final C2ET A01;

            {
                C24750yX.A0G(c4kp, 2);
                this.A01 = c2et;
                this.A00 = c4kp;
            }

            @Override // p000X.C4KP
            public InterfaceC90034Hy AbV(C2CD c2cd, Object obj) {
                C24750yX.A0G(c2cd, 0);
                if (!(c2cd instanceof C2L1)) {
                    Uri uri = c2cd.A05;
                    if (!DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uri != null ? uri.getScheme() : null)) {
                        return this.A00.AbV(c2cd, obj);
                    }
                }
                return this.A01.AbV(c2cd, obj);
            }

            @Override // p000X.C4KP
            public InterfaceC90034Hy Am0(C2CD c2cd, Object obj) {
                C24750yX.A0G(c2cd, 0);
                if (c2cd instanceof C2L1) {
                    return this.A01.Am0(c2cd, obj);
                }
                InterfaceC90034Hy interfaceC90034HyAm0 = this.A00.Am0(c2cd, obj);
                if (interfaceC90034HyAm0 != null) {
                    return interfaceC90034HyAm0;
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }

            @Override // p000X.C4KP
            public InterfaceC90034Hy Am1(Uri uri, C2CD c2cd, Object obj) {
                if (!(c2cd instanceof C2L1)) {
                    InterfaceC90034Hy interfaceC90034HyAm1 = this.A00.Am1(uri, c2cd, obj);
                    C24750yX.A0F(interfaceC90034HyAm1);
                    return interfaceC90034HyAm1;
                }
                C2ET c2et2 = this.A01;
                if (uri == null) {
                    uri = ((C2L1) c2cd).A00;
                }
                return c2et2.Am1(uri, c2cd, obj);
            }

            @Override // p000X.C4KP
            public InterfaceC90034Hy B6k(C2CD c2cd, Object obj) {
                if (!(c2cd instanceof C2L1)) {
                    Uri uri = c2cd.A05;
                    if (!DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uri != null ? uri.getScheme() : null)) {
                        return this.A00.B6k(c2cd, obj);
                    }
                }
                return this.A01.B6k(c2cd, obj);
            }
        };
    }
}
