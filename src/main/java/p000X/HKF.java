package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKF extends C0RQ implements Function1 {
    public final /* synthetic */ CallerContext $callerContext;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $destinationFilename;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ InterfaceC165107nL $runtimePermissionsManager;
    public final /* synthetic */ boolean $shouldUseVideoLite;
    public final /* synthetic */ C137366cA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKF(Context context, FbUserSession fbUserSession, CallerContext callerContext, C137366cA c137366cA, InterfaceC165107nL interfaceC165107nL, String str, boolean z) {
        super(1);
        this.this$0 = c137366cA;
        this.$fbUserSession = fbUserSession;
        this.$callerContext = callerContext;
        this.$context = context;
        this.$runtimePermissionsManager = interfaceC165107nL;
        this.$destinationFilename = str;
        this.$shouldUseVideoLite = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MediaResource mediaResource = (MediaResource) obj;
        if (mediaResource == null) {
            throw AnonymousClass001.A0T("Downloading media failed");
        }
        C5VO c5vo = C5VO.A0G;
        C5VO c5vo2 = mediaResource.A0R;
        if (c5vo == c5vo2) {
            C137366cA c137366cA = this.this$0;
            FbUserSession fbUserSession = this.$fbUserSession;
            CallerContext callerContext = this.$callerContext;
            return c137366cA.A05(this.$context, mediaResource.A0G, fbUserSession, callerContext, this.$runtimePermissionsManager);
        }
        if (C5VO.A0I != c5vo2) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(c5vo2, "Unknown media resource type: ", AnonymousClass001.A0k()));
        }
        if (!C5VN.A06(mediaResource)) {
            return this.this$0.A04(mediaResource.A0G, this.$fbUserSession, this.$callerContext, this.$destinationFilename);
        }
        C137366cA c137366cA2 = this.this$0;
        FbUserSession fbUserSession2 = this.$fbUserSession;
        CallerContext callerContext2 = this.$callerContext;
        String str = this.$destinationFilename;
        boolean z = this.$shouldUseVideoLite;
        AbstractC93754aD.A1K(fbUserSession2, callerContext2);
        C1FJ c1fj = new C1FJ(mediaResource);
        H79 h79 = new H79(fbUserSession2, callerContext2, c137366cA2, z);
        C0M4 c0m4 = c137366cA2.A02.A00;
        return C2AA.A00(new C35924H7o(new HK9(callerContext2, c137366cA2, fbUserSession2, str, 3), 0), C2AA.A02(h79, c1fj, (Executor) c0m4.get()), (Executor) c0m4.get());
    }
}
