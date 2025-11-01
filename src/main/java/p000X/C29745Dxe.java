package p000X;

import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29745Dxe extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $allowStackOfMultipleAiBotBottomSheets;
    public final /* synthetic */ ComposerInitialTextMetadata $composerInitialTextMetadata;
    public final /* synthetic */ String $contextualThreadId;
    public final /* synthetic */ E65 $delegate;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ Long $minPrimarySortKey;
    public final /* synthetic */ OnThreadOpenLoadPreviewParamsMetadata $onThreadOpenLoadPreviewParamsMetadata;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata $onThreadOpenSendMessageParamsMetadata;
    public final /* synthetic */ boolean $shouldNavToTvDirectly;
    public final /* synthetic */ String $threadViewSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29745Dxe(C0X0 c0x0, E65 e65, OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, ComposerInitialTextMetadata composerInitialTextMetadata, Long l, String str, String str2, boolean z, boolean z2) {
        super(1);
        this.$threadViewSource = str;
        this.$shouldNavToTvDirectly = z;
        this.$onThreadOpenSendMessageParamsMetadata = onThreadOpenSendMessageParamsMetadata;
        this.$onThreadOpenLoadPreviewParamsMetadata = onThreadOpenLoadPreviewParamsMetadata;
        this.$minPrimarySortKey = l;
        this.$composerInitialTextMetadata = composerInitialTextMetadata;
        this.$delegate = e65;
        this.$contextualThreadId = str2;
        this.$fragmentManager = c0x0;
        this.$allowStackOfMultipleAiBotBottomSheets = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        EnumC25905CJd enumC25905CJd = (EnumC25905CJd) obj;
        C24750yX.A0G(enumC25905CJd, 0);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        String str = this.$threadViewSource;
        boolean z = this.$shouldNavToTvDirectly;
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = this.$onThreadOpenSendMessageParamsMetadata;
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = this.$onThreadOpenLoadPreviewParamsMetadata;
        Long l = this.$minPrimarySortKey;
        AbstractC27674Czj.A00(this.$delegate, onThreadOpenLoadPreviewParamsMetadata, onThreadOpenSendMessageParamsMetadata, enumC25905CJd, this.$composerInitialTextMetadata, l, str, null, this.$contextualThreadId, C17700kr.A00, z).A1H(this.$fragmentManager, "AiBotLauncher", this.$allowStackOfMultipleAiBotBottomSheets);
        return C0Es.A00;
    }
}
