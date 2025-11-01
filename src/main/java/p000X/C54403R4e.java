package p000X;

import android.os.SystemClock;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54403R4e implements C4Fo {
    @Override // p000X.C4Fo
    public InterfaceC88984Cy AJP(InterfaceC90384Js interfaceC90384Js, AnonymousClass456 anonymousClass456, InterfaceC88644Bd interfaceC88644Bd, C4C6 c4c6, boolean z, boolean z2) {
        C54407R4j c54407R4j = new C54407R4j(this);
        C54405R4h c54405R4h = new C54405R4h();
        c54405R4h.A0C = c54407R4j;
        c54405R4h.A08 = new C2DQ(new C54408R4k(c54405R4h, c54407R4j));
        c54405R4h.A09 = new C2DQ(new C54408R4k(c54405R4h, c54407R4j));
        c54405R4h.A07 = new C2DQ(new C54408R4k(c54405R4h, c54407R4j));
        c54405R4h.A0A = c4c6;
        c54405R4h.A05 = interfaceC90384Js;
        Object obj = interfaceC90384Js.get();
        C0CO.A03(obj, "mMemoryCacheParamsSupplier returned null");
        c54405R4h.A0B = (C2DR) obj;
        c54405R4h.A04 = SystemClock.uptimeMillis();
        c54405R4h.A01 = 1;
        c54405R4h.A02 = 20;
        c54405R4h.A06 = new C53462QIl(c54405R4h);
        c54405R4h.A0D = AnonymousClass001.A0u(20);
        c54405R4h.A03 = 850;
        c54405R4h.A00 = 10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass456.CmS(c54405R4h);
        return c54405R4h;
    }
}
