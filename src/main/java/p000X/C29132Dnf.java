package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.launcher.AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dnf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29132Dnf extends C0RQ implements Function0 {
    public final /* synthetic */ C28048DJt $aiBotBottomSheetDialogDelegate;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $contextualThreadId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ EnumC25905CJd $launchMode;
    public final /* synthetic */ Long $minPrimarySortKey;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata $onThreadOpenSendMessageParamsMetadata;
    public final /* synthetic */ InterfaceC30131E9r $realTimeSessionController;
    public final /* synthetic */ boolean $shouldNavToTvDirectly;
    public final /* synthetic */ String $threadViewSource;
    public final /* synthetic */ C22367AkT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29132Dnf(Context context, C0X0 c0x0, FbUserSession fbUserSession, C28048DJt c28048DJt, C22367AkT c22367AkT, InterfaceC30131E9r interfaceC30131E9r, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, Long l, String str, String str2, boolean z) {
        super(0);
        this.$realTimeSessionController = interfaceC30131E9r;
        this.this$0 = c22367AkT;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$fragmentManager = c0x0;
        this.$threadViewSource = str;
        this.$shouldNavToTvDirectly = z;
        this.$launchMode = enumC25905CJd;
        this.$onThreadOpenSendMessageParamsMetadata = onThreadOpenSendMessageParamsMetadata;
        this.$minPrimarySortKey = l;
        this.$aiBotBottomSheetDialogDelegate = c28048DJt;
        this.$contextualThreadId = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C43081up c43081upA10 = AbstractC93754aD.A10();
        InterfaceC30131E9r interfaceC30131E9r = this.$realTimeSessionController;
        C22367AkT c22367AkT = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        Context context = this.$context;
        C0X0 c0x0 = this.$fragmentManager;
        String str = this.$threadViewSource;
        boolean z = this.$shouldNavToTvDirectly;
        EnumC25905CJd enumC25905CJd = this.$launchMode;
        AbstractC42681u7.A02(null, null, new AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1(context, c0x0, fbUserSession, this.$aiBotBottomSheetDialogDelegate, c22367AkT, interfaceC30131E9r, this.$onThreadOpenSendMessageParamsMetadata, enumC25905CJd, this.$minPrimarySortKey, str, this.$contextualThreadId, null, z), c43081upA10, 3);
        return C0Es.A00;
    }
}
