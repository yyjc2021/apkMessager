package p000X;

import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import androidx.compose.p002ui.scrollcapture.RelativeScroller;
import androidx.lifecycle.CoroutineLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.fbavatar.sticker.fetch.MsgrAvatarStickerDataSource;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.AiBotInsightsService;
import com.facebook.messaging.aibot.botpicker.ugcbot.remix.service.AiBotRemixService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import com.facebook.messaging.aibot.memory.graphql.ManageAiMemoryService;
import com.facebook.messaging.aibot.proactivenudging.eventhandler.AiBotProactiveNudgingHandler;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Dkz */
/* loaded from: classes6.dex */
public final class C29009Dkz extends C0M7 {

    /* renamed from: $t */
    public final int f1429$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29009Dkz(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1429$t = i;
    }

    public static Object A00(FbUserSession fbUserSession, InterfaceC89604Fx interfaceC89604Fx, C29009Dkz c29009Dkz) {
        SettableFuture settableFutureA06 = C1O9.A02(fbUserSession).A06(interfaceC89604Fx);
        c29009Dkz.A00 = 1;
        return C5L7.A00(settableFutureA06, c29009Dkz);
    }

    public static C29009Dkz A01(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C29009Dkz(obj, interfaceC09350Kg, i);
    }

    public static void A02(Object obj, C29009Dkz c29009Dkz) {
        c29009Dkz.A01 = obj;
        c29009Dkz.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A03(int i, Object obj) {
        return (obj instanceof C29009Dkz) && ((C29009Dkz) obj).f1429$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f1429$t) {
            case 0:
                A02(obj, this);
                return HoverableNode.A01((HoverableNode) this.A02, this);
            case 1:
                A02(obj, this);
                return DragGestureNode.A04((DragGestureNode) this.A02, this);
            case 2:
                A02(obj, this);
                return MouseWheelScrollingLogic.A03((MouseWheelScrollingLogic) this.A02, null, this, null);
            case 3:
                A02(obj, this);
                return ((PressGestureScopeImpl) this.A02).A00(this);
            case 4:
                A02(obj, this);
                return ((PressGestureScopeImpl) this.A02).DG1(this);
            case 5:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return TapGestureDetectorKt.A03(null, this);
            case 6:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return TapGestureDetectorKt.A00(null, null, this);
            case 7:
                A02(obj, this);
                return ((NestedScrollDispatcher) this.A02).A02(this, 0L, 0L);
            case 8:
                A02(obj, this);
                return ((NestedScrollDispatcher) this.A02).A01(this, 0L);
            case 9:
                A02(obj, this);
                return ((C0002x1c3886a3) this.A02).DLw(this, null, 0L);
            case 10:
                A02(obj, this);
                return RelativeScroller.A00((RelativeScroller) this.A02, this, 0.0f);
            case 11:
                A02(obj, this);
                return ((CoroutineLiveData) this.A02).clearSource$lifecycle_livedata_release(this);
            case 12:
                A02(obj, this);
                return MfaRequestHandler.A03((MfaRequestHandler) this.A02, this);
            case 13:
                A02(obj, this);
                return MfaRequestHandler.A00(null, (MfaRequestHandler) this.A02, null, this);
            case 14:
                A02(obj, this);
                return MfaRequestHandler.A01(null, (MfaRequestHandler) this.A02, null, this);
            case 15:
                A02(obj, this);
                return ((AvatarArtifactMsys) this.A02).A02(this, 0L);
            case 16:
                A02(obj, this);
                return ((MsgrAvatarStickerDataSource) this.A02).A00(null, null, null, null, this, 0, false, false, false);
            case 17:
                A02(obj, this);
                return FBCreditCardFormApi.A03(null, null, (FBCreditCardFormApi) this.A02, null, this);
            case 18:
                A02(obj, this);
                return FbW3CGraphApi.A03(null, (FbW3CGraphApi) this.A02, null, null, null, null, this);
            case 19:
                A02(obj, this);
                return GamingLoginNativeToSFragment.A01((GamingLoginNativeToSFragment) this.A02, this);
            case 20:
                A02(obj, this);
                return GamingLoginNativeToSComponent.A07(null, null, null, null, (GamingLoginNativeToSComponent) this.A02, this);
            case 21:
                A02(obj, this);
                return GamingLoginNativeToSComponent.A08(null, null, null, null, (GamingLoginNativeToSComponent) this.A02, this);
            case 22:
                A02(obj, this);
                return GamingLoginNativeToSProfileCardComponent.A05(null, null, (GamingLoginNativeToSProfileCardComponent) this.A02, this);
            case 23:
                A02(obj, this);
                return ((AiBotCreationService) this.A02).A09(null, null, this);
            case 24:
                A02(obj, this);
                return ((AiBotCreationService) this.A02).A0B(null, this);
            case 25:
                A02(obj, this);
                return ((AiBotCreationService) this.A02).A0A(null, null, this);
            case 26:
                A02(obj, this);
                return ((AiBotEnhancedCreationService) this.A02).A0G(null, null, this);
            case 27:
                A02(obj, this);
                return AiBotImmersivePreviewTabViewModel.A00((AiBotImmersivePreviewTabViewModel) this.A02, this);
            case 28:
                A02(obj, this);
                return AiBotImmersiveRepository.A00(null, (AiBotImmersiveRepository) this.A02, this);
            case 29:
                A02(obj, this);
                return ((AiBotImmersivePreviewFetchService) this.A02).A0C(null, null, this);
            case 30:
                A02(obj, this);
                return AiBotImmersivePreviewFetchService.A03(null, null, (AiBotImmersivePreviewFetchService) this.A02, null, null, null, null, null, this);
            case 31:
                A02(obj, this);
                return ((AiBotImmersivePreviewFetchService) this.A02).A08(null, null, null, this);
            case 32:
                A02(obj, this);
                return ((AiBotImmersivePreviewFetchService) this.A02).A09(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A02(obj, this);
                return ((AiBotImmersivePreviewFetchService) this.A02).A0B(null, null, null, this);
            case 34:
                A02(obj, this);
                return ((AiBotInsightsService) this.A02).A01(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A02(obj, this);
                return ((AiBotRemixService) this.A02).A01(null, null, this);
            case 36:
                A02(obj, this);
                return ((AiBotRemixService) this.A02).A02(null, null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A02(obj, this);
                return ((AiBotRemixService) this.A02).A00(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A02(obj, this);
                return ((UgcAiBotPickerFetchSectionService) this.A02).A02(null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A02(obj, this);
                return ((MetaAIDigestFetchService) this.A02).A02(null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A02(obj, this);
                return ((MetaAIDigestFetchService) this.A02).A00(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A02(obj, this);
                return ((MetaAIDigestFetchService) this.A02).A03(null, null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A02(obj, this);
                return ManageAiMemoryService.A02(null, (ManageAiMemoryService) this.A02, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A02(obj, this);
                return ManageAiMemoryService.A03(null, (ManageAiMemoryService) this.A02, null, this);
            case 44:
                A02(obj, this);
                return ManageAiMemoryService.A00(null, (ManageAiMemoryService) this.A02, null, null, this);
            case 45:
                A02(obj, this);
                return ManageAiMemoryService.A01(null, (ManageAiMemoryService) this.A02, null, this);
            case 46:
                A02(obj, this);
                return ManageAiMemoryService.A04(null, (ManageAiMemoryService) this.A02, null, this);
            case 47:
                A02(obj, this);
                return ManageAiMemoryService.A05(null, (ManageAiMemoryService) this.A02, null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A02(obj, this);
                return AiBotProactiveNudgingHandler.A00((AiBotProactiveNudgingHandler) this.A02, null, this);
            default:
                A02(obj, this);
                return ((AiBotProactiveNudgingRepository) this.A02).A01(this, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29009Dkz(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1429$t = i;
        this.A02 = obj;
    }
}
