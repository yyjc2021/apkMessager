package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.base.Function;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class H79 implements Function {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ C137366cA A02;
    public final /* synthetic */ boolean A03;

    public H79(FbUserSession fbUserSession, CallerContext callerContext, C137366cA c137366cA, boolean z) {
        this.A02 = c137366cA;
        this.A03 = z;
        this.A01 = callerContext;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        MediaResource mediaResource = (MediaResource) obj;
        try {
            boolean z = this.A03;
            C137366cA c137366cA = this.A02;
            C35923H7n c35923H7n = new C35923H7n(this.A00, this.A01, c137366cA, mediaResource, z);
            RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
            MediaResource mediaResource2 = (MediaResource) ((OperationResult) C1E6.A0A(c35923H7n, ECH.A0p(c137366cA.A03)).get(LocationComponentOptions.STALE_STATE_DELAY_MS, TimeUnit.MILLISECONDS)).A09();
            return mediaResource2 != null ? mediaResource2 : mediaResource;
        } catch (Exception e) {
            RequestPermissionsConfig requestPermissionsConfig2 = C137366cA.A05;
            C18960nH.A0Q(AbstractC93724aA.A00(780), e, "Failed in compressing video resource.");
            return mediaResource;
        }
    }
}
