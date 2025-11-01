package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35923H7n implements C4AA {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ C137366cA A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ boolean A04;

    public C35923H7n(FbUserSession fbUserSession, CallerContext callerContext, C137366cA c137366cA, MediaResource mediaResource, boolean z) {
        this.A03 = mediaResource;
        this.A04 = z;
        this.A02 = c137366cA;
        this.A01 = callerContext;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4AA
    public final ListenableFuture ADF() {
        int i;
        int i2;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("mediaResource", this.A03);
        bundleA0G.putBoolean("transcode", true);
        boolean z = this.A04;
        C137366cA c137366cA = this.A02;
        RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
        BlueServiceOperationFactory blueServiceOperationFactoryA0A = ECH.A0A(c137366cA.A01);
        CallerContext callerContext = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (z) {
            i = -1902688058;
            i2 = 254;
        } else {
            i = -1880360671;
            i2 = 255;
        }
        return C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, blueServiceOperationFactoryA0A, C18M.A00(i2), i), true);
    }
}
