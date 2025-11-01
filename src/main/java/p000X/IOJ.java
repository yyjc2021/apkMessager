package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;

/* loaded from: classes8.dex */
public final class IOJ extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("ReshareHubPreviewPhotoComponent");
    public ReshareHubPreviewModel A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ReshareHubPreviewModel reshareHubPreviewModel = this.A00;
        float f = reshareHubPreviewModel.A02 / reshareHubPreviewModel.A00;
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2T(A01);
        c53eA06.A0G();
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        HTF.A00(c53gA0E);
        c53gA0E.A01(InterfaceC84623wX.A05);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(reshareHubPreviewModel.A0A);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A0T();
        c53eA06.A0V(f);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
