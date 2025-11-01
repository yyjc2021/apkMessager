package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ket, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43407Ket extends C0RQ implements Function0 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $downloadMedia;
    public final /* synthetic */ CKZ $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ CharSequence $headerSubtitleText = null;
    public final /* synthetic */ ImageAspectRatio $imageAspectRatio;
    public final /* synthetic */ ImagineSource $imageSource;
    public final /* synthetic */ boolean $isE2EE;
    public final /* synthetic */ boolean $isEditWithAI;
    public final /* synthetic */ MediaEditParams $mediaEditParams;
    public final /* synthetic */ int $numberOfImagesToGenerate;
    public final /* synthetic */ Function1 $onSuccessCallback;
    public final /* synthetic */ PopoverParams $popoverParams;
    public final /* synthetic */ PromptParams $promptParams;
    public final /* synthetic */ boolean $shouldOverrideSaveAction;
    public final /* synthetic */ String $surfaceSessionId;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C22367AkT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43407Ket(Context context, FbUserSession fbUserSession, C22367AkT c22367AkT, ThreadKey threadKey, CKZ ckz, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, String str, Function1 function1, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$entryPoint = ckz;
        this.this$0 = c22367AkT;
        this.$isE2EE = z;
        this.$isEditWithAI = z2;
        this.$shouldOverrideSaveAction = z3;
        this.$promptParams = promptParams;
        this.$threadKey = threadKey;
        this.$imageSource = imagineSource;
        this.$imageAspectRatio = imageAspectRatio;
        this.$surfaceSessionId = str;
        this.$popoverParams = popoverParams;
        this.$numberOfImagesToGenerate = i;
        this.$mediaEditParams = mediaEditParams;
        this.$downloadMedia = z4;
        this.$onSuccessCallback = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        boolean zA1X;
        InterfaceC90164Io interfaceC90164IoA0B;
        long j2;
        boolean zA1X2;
        boolean zA1X3;
        InterfaceC90164Io interfaceC90164IoA082;
        long j3;
        boolean zA1X4;
        Integer num;
        int iOrdinal;
        PromptParams promptParams;
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        C24750yX.A0G(fbUserSession, 0);
        switch (this.$entryPoint.ordinal()) {
            case 0:
                C22367AkT.A00(this.this$0);
                C1BN.A0A();
                interfaceC90164IoA08 = C1CO.A08();
                j = 36321052373894272L;
                zA1X = C18N.A1X(interfaceC90164IoA08, j);
                switch (this.$entryPoint.ordinal()) {
                    case 0:
                        C22367AkT.A00(this.this$0);
                        interfaceC90164IoA0B = C1CO.A0B(this.$fbUserSession, 0);
                        j2 = 2342164061590275220L;
                        zA1X2 = C18N.A1X(interfaceC90164IoA0B, j2);
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                C22367AkT.A00(this.this$0);
                                C1BN.A0A();
                                zA1X3 = C18N.A1X(C1CO.A08(), 36321052376646805L);
                                break;
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 8:
                            case 10:
                            case 11:
                            case 12:
                            case 15:
                            case 16:
                            case 17:
                            case 19:
                            case 21:
                            case 22:
                                C22367AkT.A00(this.this$0);
                                zA1X3 = C34781ei.A0R();
                                break;
                            case 5:
                            case 9:
                            case 13:
                            case 14:
                            case 18:
                            case 20:
                                zA1X3 = false;
                                break;
                            default:
                                throw C18N.A16();
                        }
                        ImagineFeature imagineFeature = this.$isEditWithAI ? ImagineFeature.A03 : ImagineFeature.A02;
                        switch (this.$entryPoint.ordinal()) {
                            case 0:
                                C22367AkT.A00(this.this$0);
                                C1BN.A0A();
                                interfaceC90164IoA082 = C1CO.A08();
                                j3 = 36321052376712342L;
                                zA1X4 = C18N.A1X(interfaceC90164IoA082, j3);
                                if (this.$shouldOverrideSaveAction) {
                                    num = C0RG.A01;
                                } else if (!this.$isEditWithAI) {
                                    switch (this.$entryPoint.ordinal()) {
                                        case 0:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                        case 22:
                                            num = C0RG.A0C;
                                            break;
                                        case 9:
                                        case 13:
                                            num = C0RG.A00;
                                            break;
                                        default:
                                            throw C18N.A16();
                                    }
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if ((iOrdinal == 10 && iOrdinal != 14 && iOrdinal != 11 && iOrdinal != 12) || (promptParams = this.$promptParams) == null) {
                                    promptParams = new PromptParams(null, null, false, false, true, true);
                                }
                                PromptParams promptParams2 = new PromptParams(promptParams.A01, promptParams.A00, promptParams.A03, promptParams.A02, false, promptParams.A05);
                                CharSequence charSequence = iOrdinal == 10 ? this.$headerSubtitleText : null;
                                ThreadKey threadKey = this.$threadKey;
                                EnumC77263iL enumC77263iLA00 = threadKey != null ? AbstractC77253iK.A00(threadKey) : null;
                                ImagineSource imagineSource = this.$imageSource;
                                ImageAspectRatio imageAspectRatio = this.$imageAspectRatio;
                                String str = this.$surfaceSessionId;
                                boolean z = this.$isE2EE;
                                PopoverParams popoverParams = this.$popoverParams;
                                int i = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams = this.$mediaEditParams;
                                String strA0e = C18O.A0e();
                                MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iLA00, strA0e, str, null, null, null, null, null, null, null);
                                Integer num2 = C0RG.A00;
                                AbstractC42014Jtp.A04(context, fbUserSession, new ImagineCreateParams(enumC77263iLA00, null, null, imageAspectRatio, imagineFeature, imagineSource, mediaEditParams, popoverParams, promptParams2, metaAILoggingParams, null, charSequence, num, num2, num2, null, null, str, strA0e, null, null, null, null, i, zA1X, zA1X2, zA1X3, false, false, z, zA1X4, true, false, false, false, false, false, false, false, false, false), new KON(this.$context, this.$imageSource, this.this$0, this.$fbUserSession, this.$onSuccessCallback, 0, this.$shouldOverrideSaveAction, this.$downloadMedia), C43888Kmy.A00, C43889Kmz.A00);
                                return C0Es.A00;
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                C22367AkT.A00(this.this$0);
                                C1BN.A0A();
                                interfaceC90164IoA082 = C1CO.A08();
                                j3 = 36321052375532687L;
                                zA1X4 = C18N.A1X(interfaceC90164IoA082, j3);
                                if (this.$shouldOverrideSaveAction) {
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                    promptParams = new PromptParams(null, null, false, false, true, true);
                                    break;
                                } else {
                                    promptParams = new PromptParams(null, null, false, false, true, true);
                                    break;
                                }
                                PromptParams promptParams22 = new PromptParams(promptParams.A01, promptParams.A00, promptParams.A03, promptParams.A02, false, promptParams.A05);
                                if (iOrdinal == 10) {
                                }
                                ThreadKey threadKey2 = this.$threadKey;
                                if (threadKey2 != null) {
                                }
                                ImagineSource imagineSource2 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio2 = this.$imageAspectRatio;
                                String str2 = this.$surfaceSessionId;
                                boolean z2 = this.$isE2EE;
                                PopoverParams popoverParams2 = this.$popoverParams;
                                int i2 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams2 = this.$mediaEditParams;
                                String strA0e2 = C18O.A0e();
                                MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iLA00, strA0e2, str2, null, null, null, null, null, null, null);
                                Integer num22 = C0RG.A00;
                                AbstractC42014Jtp.A04(context, fbUserSession, new ImagineCreateParams(enumC77263iLA00, null, null, imageAspectRatio2, imagineFeature, imagineSource2, mediaEditParams2, popoverParams2, promptParams22, metaAILoggingParams2, null, charSequence, num, num22, num22, null, null, str2, strA0e2, null, null, null, null, i2, zA1X, zA1X2, zA1X3, false, false, z2, zA1X4, true, false, false, false, false, false, false, false, false, false), new KON(this.$context, this.$imageSource, this.this$0, this.$fbUserSession, this.$onSuccessCallback, 0, this.$shouldOverrideSaveAction, this.$downloadMedia), C43888Kmy.A00, C43889Kmz.A00);
                                return C0Es.A00;
                            case 14:
                                zA1X4 = true;
                                if (this.$shouldOverrideSaveAction) {
                                }
                                iOrdinal = this.$entryPoint.ordinal();
                                if (iOrdinal == 10) {
                                }
                                PromptParams promptParams222 = new PromptParams(promptParams.A01, promptParams.A00, promptParams.A03, promptParams.A02, false, promptParams.A05);
                                if (iOrdinal == 10) {
                                }
                                ThreadKey threadKey22 = this.$threadKey;
                                if (threadKey22 != null) {
                                }
                                ImagineSource imagineSource22 = this.$imageSource;
                                ImageAspectRatio imageAspectRatio22 = this.$imageAspectRatio;
                                String str22 = this.$surfaceSessionId;
                                boolean z22 = this.$isE2EE;
                                PopoverParams popoverParams22 = this.$popoverParams;
                                int i22 = this.$numberOfImagesToGenerate;
                                MediaEditParams mediaEditParams22 = this.$mediaEditParams;
                                String strA0e22 = C18O.A0e();
                                MetaAILoggingParams metaAILoggingParams22 = new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iLA00, strA0e22, str22, null, null, null, null, null, null, null);
                                Integer num222 = C0RG.A00;
                                AbstractC42014Jtp.A04(context, fbUserSession, new ImagineCreateParams(enumC77263iLA00, null, null, imageAspectRatio22, imagineFeature, imagineSource22, mediaEditParams22, popoverParams22, promptParams222, metaAILoggingParams22, null, charSequence, num, num222, num222, null, null, str22, strA0e22, null, null, null, null, i22, zA1X, zA1X2, zA1X3, false, false, z22, zA1X4, true, false, false, false, false, false, false, false, false, false), new KON(this.$context, this.$imageSource, this.this$0, this.$fbUserSession, this.$onSuccessCallback, 0, this.$shouldOverrideSaveAction, this.$downloadMedia), C43888Kmy.A00, C43889Kmz.A00);
                                return C0Es.A00;
                            default:
                                throw C18N.A16();
                        }
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        boolean z3 = this.$isE2EE;
                        C22367AkT.A00(this.this$0);
                        interfaceC90164IoA0B = C1CO.A0B(this.$fbUserSession, 0);
                        j2 = z3 ? 36321052377695392L : 2342164061587981444L;
                        zA1X2 = C18N.A1X(interfaceC90164IoA0B, j2);
                        switch (this.$entryPoint.ordinal()) {
                        }
                        if (this.$isEditWithAI) {
                        }
                        switch (this.$entryPoint.ordinal()) {
                        }
                    case 5:
                    case 7:
                    case 9:
                    case 13:
                    case 14:
                    case 15:
                    case 22:
                        zA1X2 = false;
                        switch (this.$entryPoint.ordinal()) {
                        }
                        if (this.$isEditWithAI) {
                        }
                        switch (this.$entryPoint.ordinal()) {
                        }
                    default:
                        throw C18N.A16();
                }
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                C22367AkT.A00(this.this$0);
                C1BN.A0A();
                interfaceC90164IoA08 = C1CO.A08();
                j = 36321052373959809L;
                zA1X = C18N.A1X(interfaceC90164IoA08, j);
                switch (this.$entryPoint.ordinal()) {
                }
            case 14:
                C34781ei c34781eiA00 = C22367AkT.A00(this.this$0);
                C24750yX.A0G(this.$fbUserSession, 0);
                C34781ei.A02(c34781eiA00);
                zA1X = C18N.A1X(C1CO.A03(), 72341650290843021L);
                switch (this.$entryPoint.ordinal()) {
                }
            default:
                throw C18N.A16();
        }
    }
}
