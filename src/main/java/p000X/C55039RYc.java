package p000X;

import android.content.Context;
import com.facebook.rsys.litecamera.LiteCameraProxy;
import redex.C$StoreFenceHelper;

/* renamed from: X.RYc */
/* loaded from: classes10.dex */
public final class C55039RYc implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f3229$t;
    public Object A00;
    public final Object A01;

    public C55039RYc(LiteCameraProxy liteCameraProxy) {
        this.f3229$t = 3;
        this.A01 = liteCameraProxy;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0030  */
    @Override // p000X.InterfaceC12750aj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        Object obj;
        boolean z;
        switch (this.f3229$t) {
            case 0:
                return C1C7.A04((AnonymousClass473) this.A01, 32933);
            case 1:
                return C28231Dh.A01((Context) this.A01, 114885);
            case 2:
                C13J c13j = (C13J) this.A01;
                if (!c13j.A0m) {
                    z = c13j.A0h.get();
                }
                return Boolean.valueOf(z);
            case 3:
                synchronized (this) {
                    Object obj2 = this.A00;
                    obj = obj2;
                    if (obj2 == null) {
                        LiteCameraProxy liteCameraProxy = (LiteCameraProxy) this.A01;
                        liteCameraProxy.A0E = false;
                        InterfaceC12750aj interfaceC12750aj = liteCameraProxy.A08;
                        C54462R6v c54462R6v = new C54462R6v(liteCameraProxy);
                        C53471QIv c53471QIv = new C53471QIv();
                        R7L r7l = (R7L) interfaceC12750aj.get();
                        c53471QIv.A00 = r7l;
                        r7l.A07(1);
                        P3F p3f = InterfaceC56151Rwq.A00;
                        InterfaceC55976Rtc interfaceC55976Rtc = r7l.A00;
                        c53471QIv.A02 = (InterfaceC56151Rwq) interfaceC55976Rtc.AfJ(p3f);
                        c53471QIv.A01 = (InterfaceC56146Rwl) interfaceC55976Rtc.AfJ(InterfaceC56146Rwl.A01);
                        ((InterfaceC56152Rwr) interfaceC55976Rtc.AfJ(InterfaceC56152Rwr.A00)).A7j(c54462R6v);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A00 = c53471QIv;
                        obj = c53471QIv;
                    }
                }
                return obj;
            default:
                return null;
        }
    }

    public C55039RYc(Object obj, Object obj2, int i) {
        this.f3229$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public C55039RYc(int i) {
        this.f3229$t = i;
    }
}
