package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import org.apache.http.HttpRequest;

/* renamed from: X.2qX */
/* loaded from: classes2.dex */
public final class C61452qX {
    public C85613ym A00;
    public boolean A01 = true;

    /* JADX WARN: Removed duplicated region for block: B:67:0x007d A[Catch: all -> 0x009e, TRY_ENTER, TryCatch #0 {, blocks: (B:42:0x0002, B:44:0x0006, B:45:0x000a, B:47:0x0020, B:49:0x0031, B:51:0x003b, B:52:0x0042, B:54:0x0046, B:56:0x0053, B:67:0x007d, B:69:0x0088, B:71:0x0091, B:59:0x0063, B:53:0x0043), top: B:75:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A00(HttpRequest httpRequest) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (this.A01 && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319497585900909L)) {
            String uri = httpRequest.getRequestLine().getUri();
            if (uri == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            if (new C03L("^https?://(b-)?((api|api2|z-m-api|api-read)|(graph|graph2|z-m-graph))\\.([0-9a-zA-Z\\.-]*)?facebook\\.com.*$").A08(uri)) {
                boolean zA0V = AbstractC18130li.A0V(uri, "method/mobile.zeroCampaign", false);
                boolean zA0V2 = AbstractC18130li.A0V(uri, "mobile_zero_campaign", false);
                if (zA0V || zA0V2) {
                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319497586425198L);
                    if ((!zA0V || zAc4) && (!zA0V2 || !zAc4)) {
                        httpRequest.addHeader("X-ZERO-STATE", XplatRemoteAsset.UNKNOWN);
                        C85613ym c85613ym = this.A00;
                        if (c85613ym != null && C85613ym.A04.A00(2)) {
                            c85613ym.A02.markerPoint(238949517, c85613ym.A00, "waiting_for_headers");
                        }
                    }
                }
            }
        }
    }
}
