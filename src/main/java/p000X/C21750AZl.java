package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21750AZl extends C0RQ implements Function1 {
    public final /* synthetic */ String $creationSessionId;
    public final /* synthetic */ C70z $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $selectedItemForLogging;
    public final /* synthetic */ String $selectedItemForLoggingExpandableDrawer;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ int $viewName;
    public final /* synthetic */ AnonymousClass804 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21750AZl(FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass804 anonymousClass804, C70z c70z, String str, String str2, String str3, int i) {
        super(1);
        this.this$0 = anonymousClass804;
        this.$fbUserSession = fbUserSession;
        this.$selectedItemForLoggingExpandableDrawer = str;
        this.$selectedItemForLogging = str2;
        this.$entryPoint = c70z;
        this.$threadKey = threadKey;
        this.$viewName = i;
        this.$creationSessionId = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        C2J8 c2j8A01 = AnonymousClass804.A01(this.this$0);
        C273418w.A0G(this.this$0.A01);
        c2j8A01.A0V(AnonymousClass804.A00(this.$entryPoint), this.$fbUserSession, this.$threadKey, C146706t0.A01(this.$fbUserSession, false) ? this.$selectedItemForLoggingExpandableDrawer : this.$selectedItemForLogging, this.$creationSessionId, str, this.$viewName);
        return C0Es.A00;
    }
}
