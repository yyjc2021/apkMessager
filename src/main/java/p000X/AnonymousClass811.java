package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.811, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass811 extends C0RQ implements Function1 {
    public final /* synthetic */ String $creationSessionId;
    public final /* synthetic */ C2ON $entryPointAgent;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isFromClick;
    public final /* synthetic */ String $selectedItem;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ AnonymousClass804 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass811(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, AnonymousClass804 anonymousClass804, String str, String str2, boolean z) {
        super(1);
        this.$isFromClick = z;
        this.this$0 = anonymousClass804;
        this.$fbUserSession = fbUserSession;
        this.$selectedItem = str;
        this.$entryPointAgent = c2on;
        this.$threadKey = threadKey;
        this.$creationSessionId = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        boolean z = this.$isFromClick;
        C2J8 c2j8A01 = AnonymousClass804.A01(this.this$0);
        if (z) {
            c2j8A01.A0V(this.$entryPointAgent, this.$fbUserSession, this.$threadKey, this.$selectedItem, this.$creationSessionId, str, 24);
        } else {
            c2j8A01.A0d(this.$entryPointAgent, this.$threadKey, this.$selectedItem, this.$creationSessionId, str, 24);
        }
        return C0Es.A00;
    }
}
