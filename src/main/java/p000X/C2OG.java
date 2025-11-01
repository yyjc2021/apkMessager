package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2OG */
/* loaded from: classes2.dex */
public final class C2OG extends C0RQ implements Function1 {
    public final /* synthetic */ C34631eO $aiFabDebouncer;
    public final /* synthetic */ C2J8 $aiFabLoggingUtil;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata $onThreadOpenSendMessageParamsMetadata;
    public final /* synthetic */ String $selectedItem;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C35171fR $uiState;
    public final /* synthetic */ C2Ng this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2OG(C34631eO c34631eO, C479229a c479229a, C2Ng c2Ng, C35171fR c35171fR, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, C2J8 c2j8, String str) {
        super(1);
        this.$aiFabDebouncer = c34631eO;
        this.this$0 = c2Ng;
        this.$uiState = c35171fR;
        this.$selectedItem = str;
        this.$this_render = c479229a;
        this.$onThreadOpenSendMessageParamsMetadata = onThreadOpenSendMessageParamsMetadata;
        this.$aiFabLoggingUtil = c2j8;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        if (!this.$aiFabDebouncer.A00()) {
            C2Ng c2Ng = this.this$0;
            C35171fR c35171fR = this.$uiState;
            String str = this.$selectedItem;
            FbUserSession fbUserSession = c2Ng.A03;
            EnumC28021Bz enumC28021Bz = c2Ng.A04;
            C0X0 c0x0 = c2Ng.A02;
            C2Ng.A06(C41681s6.A00(this.$this_render.A06), c0x0, fbUserSession, c2Ng, c35171fR, enumC28021Bz, this.$onThreadOpenSendMessageParamsMetadata, (EnumC25905CJd) this.this$0.A06.invoke(), str, false);
            C2J8 c2j8 = this.$aiFabLoggingUtil;
            FbUserSession fbUserSession2 = this.this$0.A03;
            String str2 = this.$selectedItem;
            C2ON c2on = C2ON.A0M;
            C24750yX.A0G(fbUserSession2, 0);
            C2J8.A08(c2on, null, c2j8, null, str2, 50);
        }
        return C0Es.A00;
    }
}
