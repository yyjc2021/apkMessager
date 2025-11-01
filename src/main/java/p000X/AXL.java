package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXL extends C0RQ implements Function0 {
    public final /* synthetic */ C273418w $aiBotNuxUtils$delegate;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ EnumC170457xd $flow;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ Function0 $onContinueCallback;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ boolean $useAir131NuxFallback = true;
    public final /* synthetic */ boolean $isTee = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXL(C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, EnumC170457xd enumC170457xd, Function0 function0) {
        super(0);
        this.$fbUserSession = fbUserSession;
        this.$fragmentManager = c0x0;
        this.$onContinueCallback = function0;
        this.$threadKey = threadKey;
        this.$flow = enumC170457xd;
        this.$aiBotNuxUtils$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$useAir131NuxFallback) {
            C143036mS c143036mS = (C143036mS) C273418w.A0D(this.$aiBotNuxUtils$delegate);
            FbUserSession fbUserSession = this.$fbUserSession;
            C0X0 c0x0 = this.$fragmentManager;
            Function0 function0 = this.$onContinueCallback;
            c143036mS.A0S(c0x0, this.$flow.entryPoint, fbUserSession, this.$threadKey, function0, this.$isTee);
        }
        return C0Es.A00;
    }
}
