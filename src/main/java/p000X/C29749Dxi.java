package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29749Dxi extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $contextualThreadId;
    public final /* synthetic */ E65 $delegate;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ Long $minPrimarySortKey;
    public final /* synthetic */ C03G $newLaunchMode;
    public final /* synthetic */ OnThreadOpenLoadPreviewParamsMetadata $onThreadOpenLoadPreviewParamsMetadata;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata $onThreadOpenSendMessageParamsMetadata;
    public final /* synthetic */ boolean $shouldNavToTvDirectly;
    public final /* synthetic */ String $threadViewSource;
    public final /* synthetic */ C22367AkT this$0;
    public final /* synthetic */ ComposerInitialTextMetadata $composerInitialTextMetadata = null;
    public final /* synthetic */ boolean $allowStackOfMultipleAiBotBottomSheets = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29749Dxi(Context context, C0X0 c0x0, FbUserSession fbUserSession, E65 e65, C22367AkT c22367AkT, OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, Long l, String str, String str2, C03G c03g, boolean z) {
        super(1);
        this.$newLaunchMode = c03g;
        this.this$0 = c22367AkT;
        this.$fbUserSession = fbUserSession;
        this.$threadViewSource = str;
        this.$context = context;
        this.$shouldNavToTvDirectly = z;
        this.$onThreadOpenSendMessageParamsMetadata = onThreadOpenSendMessageParamsMetadata;
        this.$onThreadOpenLoadPreviewParamsMetadata = onThreadOpenLoadPreviewParamsMetadata;
        this.$minPrimarySortKey = l;
        this.$delegate = e65;
        this.$contextualThreadId = str2;
        this.$fragmentManager = c0x0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = this.$threadViewSource;
        boolean z = this.$shouldNavToTvDirectly;
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = this.$onThreadOpenSendMessageParamsMetadata;
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = this.$onThreadOpenLoadPreviewParamsMetadata;
        Long l = this.$minPrimarySortKey;
        ComposerInitialTextMetadata composerInitialTextMetadata = this.$composerInitialTextMetadata;
        C29745Dxe c29745Dxe = new C29745Dxe(this.$fragmentManager, this.$delegate, onThreadOpenLoadPreviewParamsMetadata, onThreadOpenSendMessageParamsMetadata, composerInitialTextMetadata, l, str, this.$contextualThreadId, z, this.$allowStackOfMultipleAiBotBottomSheets);
        if (C18O.A1Y(obj, false)) {
            this.$newLaunchMode.element = EnumC25905CJd.A02;
        }
        C03G c03g = this.$newLaunchMode;
        C22367AkT c22367AkT = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        String str2 = this.$threadViewSource;
        Object obj2 = c03g.element;
        InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
        if (AbstractC22356AkH.A0G(EnumC28021Bz.A1r, str2) == C2ON.A0M && (obj2 == EnumC25905CJd.A03 || obj2 == EnumC25905CJd.A04)) {
            C273418w.A0G(c22367AkT.A03);
            if (C40501pk.A03(fbUserSession) && AbstractC22357AkI.A0Q(c22367AkT.A01).A0O(fbUserSession)) {
                obj2 = EnumC25905CJd.A02;
            }
        }
        c03g.element = obj2;
        C22367AkT c22367AkT2 = this.this$0;
        FbUserSession fbUserSession2 = this.$fbUserSession;
        Context context = this.$context;
        Object obj3 = this.$newLaunchMode.element;
        EnumC22700Aq0 enumC22700Aq0A00 = ((C22693Apt) AbstractC29061Hl.A06(fbUserSession2, 82420)).A00();
        if ((obj3 != EnumC25905CJd.A03 && obj3 != EnumC25905CJd.A04) || enumC22700Aq0A00 == EnumC22700Aq0.A03) {
            c29745Dxe.invoke(obj3);
        } else if (enumC22700Aq0A00 == EnumC22700Aq0.A02) {
            c29745Dxe.invoke(EnumC25905CJd.A02);
        } else {
            D8S d8s = (D8S) C273418w.A0D(c22367AkT2.A05);
            C29676DwV c29676DwVA00 = C29676DwV.A00(obj3, c29745Dxe, 32);
            D8S.A00(context, enumC22700Aq0A00, new C28348DVr(c29676DwVA00), d8s, AbstractC22361AkM.A1a(fbUserSession2, context, enumC22700Aq0A00));
        }
        return C0Es.A00;
    }
}
