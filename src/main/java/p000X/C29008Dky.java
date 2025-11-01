package p000X;

import android.content.Context;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.room.coroutines.PooledConnectionImpl;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.eventhandler.ThirdPartyChatsUsernameRevocationEventHandlerUtils;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.loader.HTMomentCardMetadataManager;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.montage.data.creation.repository.MessengerStoryCreationRepositoryImpl;
import com.facebook.messaging.montage.domain.creation.MessengerStoryCreationUseCase;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.messaging.reels.dal.ReelsRecapReceiverFetcher;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import com.facebook.rtc.screenshare.casttofriends.StartCastCallUseCase;
import com.facebook.wearable.mediastream.p118ul.voltron.loader.impl.MediaStreamLibraryLoaderImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import com.meta.mfa.platform.MfaPlatformImmediateMediationGetCredentialHandler;
import com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler;

/* renamed from: X.Dky */
/* loaded from: classes6.dex */
public final class C29008Dky extends C0M7 {

    /* renamed from: $t */
    public final int f1428$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29008Dky(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1428$t = 0;
    }

    public static void A00(Object obj, Object obj2, Object obj3, C29008Dky c29008Dky, int i) {
        c29008Dky.A02 = obj;
        c29008Dky.A03 = obj2;
        c29008Dky.A04 = obj3;
        c29008Dky.A00 = i;
    }

    public static void A01(Object obj, C29008Dky c29008Dky) {
        c29008Dky.A05 = obj;
        c29008Dky.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof C29008Dky) && ((C29008Dky) obj).f1428$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C29008Dky c29008Dky;
        C03G c03gA0x;
        Context context;
        C4DE c4de;
        AbstractC63672uT abstractC63672uTA00;
        AbstractC63672uT c22w;
        switch (this.f1428$t) {
            case 0:
                this.A06 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return MouseWheelScrollingLogic.A04(null, null, this, null, null, null, 0L);
            case 1:
                A01(obj, this);
                return ((PooledConnectionImpl) this.A06).DK4(null, this, null);
            case 2:
                A01(obj, this);
                return ((MfaRequestHandler) this.A06).BQm(null, null, null, this);
            case 3:
                A01(obj, this);
                return ((C28965Djj) this.A06).emit(null, this);
            case 4:
                A01(obj, this);
                return ((ParodyRepository) this.A06).A00(null, null, null, null, this);
            case 5:
                A01(obj, this);
                return ((AiBotCreationService) this.A06).A02(null, null, null, null, null, this);
            case 6:
                A01(obj, this);
                return ((ThirdPartyChatsUsernameRevocationEventHandlerUtils) this.A06).A00(null, null, null, this);
            case 7:
                A01(obj, this);
                return GoogleAuthController.A01(null, null, (GoogleAuthController) this.A06, null, this, false);
            case 8:
                this.A05 = obj;
                int i = this.A00 | Integer.MIN_VALUE;
                this.A00 = i;
                Object obj2 = this.A06;
                C4DE c4de2 = null;
                if (A02(8, this)) {
                    c29008Dky = this;
                    this.A00 = i - Integer.MIN_VALUE;
                } else {
                    c29008Dky = new C29008Dky(obj2, this, 8);
                }
                Object objA03 = c29008Dky.A05;
                C0AY c0ay = C0AY.A02;
                int i2 = c29008Dky.A00;
                if (i2 == 0) {
                    C0AX.A01(objA03);
                    c03gA0x = AbstractC22352AkD.A0x();
                    c03gA0x.element = obj2;
                    context = null;
                    AbstractC42861uR.A00(c29008Dky.getContext());
                    GoogleAuthController googleAuthController = (GoogleAuthController) c03gA0x.element;
                    c29008Dky.A01 = null;
                    c29008Dky.A02 = null;
                    c29008Dky.A03 = c03gA0x;
                    c29008Dky.A04 = null;
                    c29008Dky.A00 = 1;
                    objA03 = GoogleAuthController.A03(googleAuthController, c29008Dky);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    c4de = null;
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4de2 = (C4DE) c29008Dky.A04;
                    c03gA0x = (C03G) c29008Dky.A03;
                    context = (Context) c29008Dky.A02;
                    c4de = (C4DE) c29008Dky.A01;
                    C0AX.A01(objA03);
                }
                ActivityResult activityResult = (ActivityResult) c4de2.ABX((AbstractC63672uT) objA03);
                C463021w c463021w = new C463021w();
                try {
                    AbstractC63672uT abstractC63672uTA002 = GoogleAuthController.A00(context, (GoogleAuthController) c03gA0x.element, ((GoogleAuthController) c03gA0x.element).A01.A00(context, activityResult.A01));
                    if (abstractC63672uTA002 instanceof C22X) {
                        c22w = new C22X(((C22X) abstractC63672uTA002).A00);
                    } else {
                        if (!(abstractC63672uTA002 instanceof C22W)) {
                            throw C18N.A16();
                        }
                        c22w = new C22W(new C22571Anq((E6W) ((C22W) abstractC63672uTA002).A00));
                    }
                    CTK ctk = (CTK) c463021w.ABX(c22w);
                    c463021w.A00();
                    abstractC63672uTA00 = new C22X(ctk);
                } catch (AbstractC79343mQ e) {
                    abstractC63672uTA00 = AbstractC63672uT.A00(c463021w, e);
                } catch (Throwable th) {
                    c463021w.A00();
                    Ma7.A00(th);
                    throw th;
                }
                if (abstractC63672uTA00 instanceof C22X) {
                    return ((C22X) abstractC63672uTA00).A00;
                }
                if (!(abstractC63672uTA00 instanceof C22W)) {
                    throw C18N.A16();
                }
                C22571Anq c22571Anq = (C22571Anq) ((C22W) abstractC63672uTA00).A00;
                if (!C22571Anq.A00(9, c22571Anq)) {
                    throw C18N.A16();
                }
                c4de.Cka(c22571Anq.A00);
                throw C0RU.createAndThrow();
            case 9:
                A01(obj, this);
                return NetworkVerificationViewData.A00((NetworkVerificationViewData) this.A06, this);
            case 10:
                A01(obj, this);
                return NuxLoadingViewData.A02(null, null, (NuxLoadingViewData) this.A06, this, false);
            case 11:
                A01(obj, this);
                return ((EbPasskeySetupApi) this.A06).A06(null, null, null, null, this);
            case 12:
                A01(obj, this);
                return ((HTMomentCardMetadataManager) this.A06).A00(null, this);
            case 13:
                A01(obj, this);
                return ((MediaMessageFactory) this.A06).A02(null, null, null, null, null, null, null, null, null, null, null, null, this, 0);
            case 14:
                A01(obj, this);
                return ((MessengerMsysDbNetworkFetcher) this.A06).A02(null, this);
            case 15:
                A01(obj, this);
                return ((C28965Djj) this.A06).A00(null, this);
            case 16:
                A01(obj, this);
                return MagicModGenerateImageService.A01(null, null, null, (MagicModGenerateImageService) this.A06, this);
            case 17:
                A01(obj, this);
                return ((MessengerStoryCreationRepositoryImpl) this.A06).A00(null, null, null, this);
            case 18:
                A01(obj, this);
                return MessengerStoryCreationUseCase.A00(null, null, (MessengerStoryCreationUseCase) this.A06, null, this);
            case 19:
                A01(obj, this);
                return ((WriteWithAiService) this.A06).A0B(null, null, null, null, null, this);
            case 20:
                A01(obj, this);
                return PrivacyCheckupSummaryViewModel.A00((PrivacyCheckupSummaryViewModel) this.A06, null, this);
            case 21:
                A01(obj, this);
                return ((ReelsRecapReceiverFetcher) this.A06).A01(null, null, null, this);
            case 22:
                A01(obj, this);
                return ((PurchaseHistoryControllerCoro) this.A06).A01(null, null, this, null);
            case 23:
                A01(obj, this);
                return QuoteControllerCoro.A00((QuoteControllerCoro) this.A06, null, null, this);
            case 24:
                A01(obj, this);
                return ((StartCastCallUseCase) this.A06).A02(null, null, null, null, this);
            case 25:
                A01(obj, this);
                return MediaStreamLibraryLoaderImpl.A00(null, null, (MediaStreamLibraryLoaderImpl) this.A06, this);
            case 26:
                A01(obj, this);
                return ((ImagineNetworkService) this.A06).A06(null, null, null, null, null, null, this, false, false);
            case 27:
                A01(obj, this);
                return TaskViewModel.A02(null, (TaskViewModel) this.A06, null, this, null, null);
            case 28:
                A01(obj, this);
                return ((WriteSuggestionsRepository) this.A06).A02(null, null, null, this);
            case 29:
                A01(obj, this);
                return ((WriteSuggestionsRepository) this.A06).A03(null, null, null, this);
            case 30:
                A01(obj, this);
                return ((WriteSuggestionsRepository) this.A06).A05(this);
            case 31:
                A01(obj, this);
                return ((WriteWithAINetworkService) this.A06).A04(null, null, null, this);
            case 32:
                A01(obj, this);
                return ((MfaPlatformImmediateMediationGetCredentialHandler) this.A06).A01(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A01(obj, this);
                return GattHandler.A01((GattHandler) this.A06, null, this);
            case 34:
                A01(obj, this);
                return C51126OkY.A00(null, this, (C51126OkY) this.A06);
            default:
                A01(obj, this);
                return ((C36565HYs) this.A06).A02(this, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29008Dky(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1428$t = i;
        this.A06 = obj;
    }
}
