package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43385KeX extends C0RQ implements Function0 {
    public final /* synthetic */ String $consentSubtitle;
    public final /* synthetic */ String $entryPoint = "OTHER_APPOINTMENT_CREATION";
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Function0 $onConsentFlowComplete;
    public final /* synthetic */ C41666JlP $reportedOutcomesLogger;
    public final /* synthetic */ JY4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43385KeX(FbUserSession fbUserSession, C41666JlP c41666JlP, JY4 jy4, String str, Function0 function0) {
        super(0);
        this.this$0 = jy4;
        this.$fbUserSession = fbUserSession;
        this.$onConsentFlowComplete = function0;
        this.$consentSubtitle = str;
        this.$reportedOutcomesLogger = c41666JlP;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        JY4.A00(this.this$0, this.$entryPoint, this.$onConsentFlowComplete);
        C41666JlP.A00(this.$fbUserSession, this.$reportedOutcomesLogger, "second_screen");
        return C0Es.A00;
    }
}
