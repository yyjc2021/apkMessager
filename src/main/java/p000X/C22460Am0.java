package p000X;

import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.room.coroutines.Pool;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.AiBotInsightsService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.aibot.rpg.ScenesRPGInfoLoader;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Am0 */
/* loaded from: classes6.dex */
public final class C22460Am0 extends C0M7 {

    /* renamed from: $t */
    public final int f931$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22460Am0(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f931$t = i;
    }

    public static Object A00(FbUserSession fbUserSession, InterfaceC89604Fx interfaceC89604Fx, Object obj, C22460Am0 c22460Am0) {
        SettableFuture settableFutureA06 = C1O9.A02(fbUserSession).A06(interfaceC89604Fx);
        c22460Am0.A01 = obj;
        c22460Am0.A00 = 1;
        return C5L7.A00(settableFutureA06, c22460Am0);
    }

    @NeverInline
    public static void A01(Object obj, C22460Am0 c22460Am0) {
        c22460Am0.A02 = obj;
        c22460Am0.A00 |= Integer.MIN_VALUE;
    }

    @NeverInline
    public static boolean A02(int i, Object obj) {
        return (obj instanceof C22460Am0) && ((C22460Am0) obj).f931$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f931$t) {
            case 0:
                A01(obj, this);
                return HoverableNode.A00((HoverableNode) this.A03, this);
            case 1:
                A01(obj, this);
                return DragGestureNode.A03(null, (DragGestureNode) this.A03, this);
            case 2:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ForEachGestureKt.A00(null, null, this);
            case 3:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ScrollableKt.A00(null, this, 0L);
            case 4:
                A01(obj, this);
                return ((ScrollingLogic) this.A03).AP8(this, 0L);
            case 5:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return TapGestureDetectorKt.A01(null, null, this);
            case 6:
                A01(obj, this);
                return ((AwaitFirstLayoutModifier) this.A03).A00(this);
            case 7:
                A01(obj, this);
                return ((PausableMonotonicFrameClock) this.A03).DLs(this, null);
            case 8:
                A01(obj, this);
                return ((AndroidContentCaptureManager) this.A03).A08(this);
            case 9:
                A01(obj, this);
                return ((C0002x1c3886a3) this.A03).DLv(this, null, 0L);
            case 10:
            case 16:
            case 18:
            case 21:
            case 22:
            case 36:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((C22376Akc) this.A03).emit(null, this);
            case 11:
                A01(obj, this);
                return ((Pool) this.A03).A00(this);
            case 12:
                A01(obj, this);
                return ((SignInWithGoogleFetchHelper) this.A03).fetchSignInWithGoogleCredentials(null, this);
            case 13:
                A01(obj, this);
                return MfaRequestHandler.A02(null, (MfaRequestHandler) this.A03, null, this);
            case 14:
                A01(obj, this);
                return PasskeyService.A02((PasskeyService) this.A03, this, null);
            case 15:
                A01(obj, this);
                return ((AvatarArtifactRepository) this.A03).A02(null, null, null, this, 0);
            case 17:
            case 19:
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((C22412AlC) this.A03).emit(null, this);
            case 23:
                A01(obj, this);
                return ((ParodyRepository) this.A03).A01(null, null, this);
            case 24:
                A01(obj, this);
                return ((AiBotCreationService) this.A03).A01(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this);
            case 25:
                A01(obj, this);
                return ((AiBotCreationService) this.A03).A07(null, null, null, this);
            case 26:
                A01(obj, this);
                return ((AiBotCreationService) this.A03).A08(null, null, null, this);
            case 27:
                A01(obj, this);
                return ((AiBotCreationService) this.A03).A03(null, null, null, null, null, null, this);
            case 28:
                A01(obj, this);
                return ((AiBotCreationService) this.A03).A06(null, null, null, null, this, false);
            case 29:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A05(null, null, null, this);
            case 30:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A0D(null, null, null, this);
            case 31:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A0C(null, null, null, null, this);
            case 32:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A0E(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A06(null, null, null, this);
            case 34:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A08(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A01(obj, this);
                return ((AiBotEnhancedCreationService) this.A03).A09(null, null, null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A01(obj, this);
                return ((C22376Akc) this.A03).A0n(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A01(obj, this);
                return ((C22376Akc) this.A03).A0p(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A01(obj, this);
                return ((C22376Akc) this.A03).A0q(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A01(obj, this);
                return AiBotImmersivePreviewFetchService.A02(null, null, null, (AiBotImmersivePreviewFetchService) this.A03, this);
            case 44:
                A01(obj, this);
                return ((AiBotInsightsService) this.A03).A00(null, null, null, this, 0, 0);
            case 45:
                A01(obj, this);
                return ((UgcAiBotPickerFetchSectionService) this.A03).A01(null, this);
            case 46:
                A01(obj, this);
                return ((MetaAIDigestFetchService) this.A03).A01(null, null, null, this);
            case 47:
                A01(obj, this);
                return PsiUtil.A01(null, (PsiUtil) this.A03, null, null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A01(obj, this);
                return ((ScenesRPGInfoLoader) this.A03).A00(null, this, 0L);
            default:
                A01(obj, this);
                return AvatarDetailActivityViewModel.A03((AvatarDetailActivityViewModel) this.A03, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22460Am0(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f931$t = i;
        this.A03 = obj;
    }
}
