package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.encryptedbackups.storagemanagers.otc.model.OneTimeCodeDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryEnd;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.Lce;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.loader.HTMomentCardMetadataManager;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.plugins.mediaediting.plugins.defaultlayers.preprocessor.HTMomentsMediaEditingDefaultLayersPreprocessorImplementation;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.domain.creation.MessengerStoryCreationUseCase;
import com.facebook.messaging.msys.thread.aibot.nullstate.network.AISuggestedPromptsFetcher;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.traveldrawerfolder.TravelFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.travel.traveldrawerfolder.TravelDrawerFolderImplementation;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import com.facebook.messaging.quicksnap.consumption.nux.QuicksnapConsumptionOnboardingNuxBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ake */
/* loaded from: classes6.dex */
public final class C22378Ake extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f860$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22378Ake(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f860$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22378Ake c22378Ake) {
        CP8 cp8;
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            ((EbOneTimeCodeRestoreViewModel) c22378Ake.A03).A0J.D60(Lce.Loading.A00);
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) c22378Ake.A03;
            c22378Ake.A00 = 1;
            if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel.A07).A0F() && AbstractC43451vZ.A01(c22378Ake, 2000L) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                cp8 = (CP8) obj;
                if (!(cp8 instanceof C93844aN)) {
                    Iterable<OneTimeCodeDevice> iterable = (Iterable) ((C93844aN) cp8).A00;
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) c22378Ake.A03;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
                    for (OneTimeCodeDevice oneTimeCodeDevice : iterable) {
                        C24750yX.A0G(oneTimeCodeDevice, 0);
                        List listA1E = AbstractC93734aB.A1E(new String[]{oneTimeCodeDevice.A01, oneTimeCodeDevice.A02});
                        String strA0j = !listA1E.isEmpty() ? C18O.A0j(ebOneTimeCodeRestoreViewModel2.A0D, listA1E, null) : "";
                        String str = oneTimeCodeDevice.A03;
                        arrayListA1R.add(new DeviceInfo(str != null ? AbstractC22360AkL.A0n(Long.parseLong(str)) : null, strA0j, oneTimeCodeDevice.A04, oneTimeCodeDevice.A00));
                    }
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = (EbOneTimeCodeRestoreViewModel) c22378Ake.A03;
                    Lce.Content content = new Lce.Content();
                    content.A00 = arrayListA1R;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel3.A0J, content);
                    Function1 function1 = (Function1) c22378Ake.A02;
                    if (function1 != null) {
                        function1.invoke(arrayListA1R);
                    }
                } else {
                    if (!(cp8 instanceof C23227AzL)) {
                        throw C18N.A16();
                    }
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel4 = (EbOneTimeCodeRestoreViewModel) c22378Ake.A03;
                    Integer numA0k = AbstractC22352AkD.A0k(0);
                    Lce.Failure failure = new Lce.Failure();
                    failure.A00 = numA0k;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel4.A0J, failure);
                    AbstractC22356AkH.A1S(c22378Ake.A01);
                }
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        C5LH c5lh = (C5LH) C273418w.A0D(((EbOneTimeCodeRestoreViewModel) c22378Ake.A03).A08);
        C22I c22iA00 = C22I.A00();
        C22C c22c = c5lh.A00;
        C22388Ako c22388AkoA00 = C22388Ako.A00(c22iA00, 7);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C56232Ryg(c22c, mailboxFutureImplA06, 11));
        c22378Ake.A00 = 2;
        obj = CompletableFutureExtensionsKt.A01(c22iA00, c22378Ake);
        if (obj == c0ay) {
            return c0ay;
        }
        cp8 = (CP8) obj;
        if (!(cp8 instanceof C93844aN)) {
        }
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22378Ake c22378Ake) {
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22378Ake.A02;
        EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = (EbOneTimeCodeRestoreFragment) c22378Ake.A03;
        C27613Cyc c27613Cyc = ebOneTimeCodeRestoreFragment.A02;
        if (c27613Cyc != null) {
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = ebOneTimeCodeRestoreFragment.A04;
            String str = "viewModel";
            if (ebOneTimeCodeRestoreViewModel != null) {
                InterfaceC12090Wz interfaceC12090Wz = ebOneTimeCodeRestoreViewModel.A0U;
                View view = (View) c22378Ake.A01;
                C18Q.A0W(interfaceC12090Wz, c4d0, view);
                AbstractC22356AkH.A1X(new C29050DmC(c27613Cyc, ebOneTimeCodeRestoreFragment, view, "EbOneTimeCodeRestoreComponent-bottomButton", null, 4), c4d0, interfaceC12090Wz);
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment2 = (EbOneTimeCodeRestoreFragment) c22378Ake.A03;
                C27613Cyc c27613Cyc2 = ebOneTimeCodeRestoreFragment2.A02;
                if (c27613Cyc2 != null) {
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = ebOneTimeCodeRestoreFragment2.A04;
                    if (ebOneTimeCodeRestoreViewModel2 != null) {
                        c27613Cyc2.A00(ebOneTimeCodeRestoreFragment2, ebOneTimeCodeRestoreViewModel2, AbstractC22352AkD.A0w(ebOneTimeCodeRestoreFragment2, 81), c4d0);
                        EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment3 = (EbOneTimeCodeRestoreFragment) c22378Ake.A03;
                        C27613Cyc c27613Cyc3 = ebOneTimeCodeRestoreFragment3.A02;
                        if (c27613Cyc3 != null) {
                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = ebOneTimeCodeRestoreFragment3.A04;
                            if (ebOneTimeCodeRestoreViewModel3 != null) {
                                C0WF c0wf = ebOneTimeCodeRestoreViewModel3.A0V;
                                AtomicReference atomicReference = ebOneTimeCodeRestoreFragment3.A08;
                                EAA eaa = ebOneTimeCodeRestoreFragment3.A01;
                                if (eaa != null) {
                                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(ebOneTimeCodeRestoreFragment3, 82);
                                    C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(ebOneTimeCodeRestoreFragment3, 83);
                                    C18P.A1I(c0wf, atomicReference);
                                    C24750yX.A0G(c4d0, 6);
                                    AbstractC22356AkH.A1X(new C43337Kde(c27613Cyc3, ebOneTimeCodeRestoreFragment3, atomicReference, c22615AoZA0w, eaa, c22615AoZA0w2, null, 3), c4d0, c0wf);
                                    return C0Es.A00;
                                }
                                str = "bottomSheetListener";
                            }
                        }
                    }
                }
                C24750yX.A0O("helper");
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("helper");
        }
        throw C0RU.createAndThrow();
    }

    public static Object A02(Object obj, C22378Ake c22378Ake) {
        String str;
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        InterfaceC30037E6a interfaceC30037E6a = (InterfaceC30037E6a) c22378Ake.A02;
        if (!(interfaceC30037E6a instanceof C28115DMn)) {
            if (!(interfaceC30037E6a instanceof BVY)) {
                throw C18N.A16();
            }
            String strA0t = C18N.A0t(((CW3) c22378Ake.A03).A00, 2132022109);
            String strA0t2 = C18N.A0t(((CW3) c22378Ake.A03).A00, 2132022108);
            BVY bvy = (BVY) interfaceC30037E6a;
            String str2 = bvy.A01;
            if (str2 != null && !AbstractC18130li.A0Q(str2) && (str = bvy.A00) != null && !AbstractC18130li.A0Q(str)) {
                strA0t = str2;
                strA0t2 = str;
            }
            C273418w.A0G(((CW3) c22378Ake.A03).A04);
            C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U((Context) c22378Ake.A01, ((CW3) c22378Ake.A03).A02);
            c23061AwOA0U.A0P(strA0t);
            c23061AwOA0U.A0J(strA0t2);
            c23061AwOA0U.A0D(null, 2132029486);
            AbstractC22355AkG.A17(c23061AwOA0U);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22378Ake c22378Ake) {
        int i;
        int i2;
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = c22378Ake.A02;
        Context contextA0C = AbstractC22353AkE.A0C(c22378Ake.A03);
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k((AbstractC25831CFz) c22378Ake.A03);
        View view = (View) c22378Ake.A01;
        AbstractC93754aD.A1K(obj2, view);
        C93834aM c93834aMA0g = AbstractC22359AkK.A0g(contextA0C);
        if (obj2.equals(D5A.A00)) {
            i2 = 2132021893;
        } else {
            if (!obj2.equals(D59.A00)) {
                if (obj2.equals(D5C.A00)) {
                    i = 2132021892;
                } else {
                    if (!obj2.equals(D5B.A00)) {
                        throw C18N.A16();
                    }
                    i = 2132021890;
                }
                c93834aMA0g.A04(view, migColorSchemeA0k, C18N.A0t(contextA0C, i));
                return C0Es.A00;
            }
            i2 = 2132021891;
        }
        AbstractC22359AkK.A17(contextA0C, view, migColorSchemeA0k, c93834aMA0g, i2);
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22378Ake c22378Ake) {
        String str;
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        CPO cpo = (CPO) c22378Ake.A02;
        GoogleDriveViewData googleDriveViewData = ((EbEvergreenRestoreNuxFragment) c22378Ake.A03).A02;
        if (googleDriveViewData == null) {
            str = "googleDriveViewData";
        } else {
            googleDriveViewData.A0J(cpo);
            EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = (EbEvergreenRestoreNuxFragment) c22378Ake.A03;
            C27640CzA c27640CzA = ebEvergreenRestoreNuxFragment.A00;
            if (c27640CzA == null) {
                str = "errorDialogHandler";
            } else {
                FragmentActivity fragmentActivityRequireActivity = ebEvergreenRestoreNuxFragment.requireActivity();
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment2 = (EbEvergreenRestoreNuxFragment) c22378Ake.A03;
                GoogleAuthController googleAuthController = ebEvergreenRestoreNuxFragment2.A01;
                if (googleAuthController != null) {
                    c27640CzA.A01(fragmentActivityRequireActivity, (FbUserSession) c22378Ake.A01, googleAuthController, cpo, C29671DwQ.A00(ebEvergreenRestoreNuxFragment2, 14), C29671DwQ.A00(ebEvergreenRestoreNuxFragment2, 15), C29671DwQ.A00(ebEvergreenRestoreNuxFragment2, 16), C29966E3h.A00(ebEvergreenRestoreNuxFragment2, 27));
                    ((BaseFragment) c22378Ake.A03).A1g();
                    return C0Es.A00;
                }
                str = "googleAuthController";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A05(Object obj, C22378Ake c22378Ake) {
        String str;
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        CPO cpo = (CPO) c22378Ake.A02;
        GoogleDriveViewData googleDriveViewData = ((EncryptedBackupsGdriveRestoreFailureFragment) c22378Ake.A03).A02;
        if (googleDriveViewData == null) {
            str = "googleDriveViewData";
        } else {
            googleDriveViewData.A0J(cpo);
            EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = (EncryptedBackupsGdriveRestoreFailureFragment) c22378Ake.A03;
            C27640CzA c27640CzA = encryptedBackupsGdriveRestoreFailureFragment.A00;
            if (c27640CzA == null) {
                str = "errorDialogHandler";
            } else {
                FragmentActivity fragmentActivityRequireActivity = encryptedBackupsGdriveRestoreFailureFragment.requireActivity();
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment2 = (EncryptedBackupsGdriveRestoreFailureFragment) c22378Ake.A03;
                GoogleAuthController googleAuthController = encryptedBackupsGdriveRestoreFailureFragment2.A01;
                if (googleAuthController != null) {
                    c27640CzA.A01(fragmentActivityRequireActivity, (FbUserSession) c22378Ake.A01, googleAuthController, cpo, C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment2, 6), C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment2, 7), C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment2, 8), E3Y.A00(encryptedBackupsGdriveRestoreFailureFragment2, 38));
                    ((BaseFragment) c22378Ake.A03).A1g();
                    return C0Es.A00;
                }
                str = "googleAuthController";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A06(Object obj, C22378Ake c22378Ake) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            HTMomentCardMetadataManager hTMomentCardMetadataManager = (HTMomentCardMetadataManager) AbstractC165617oR.A0o(c22378Ake.A02);
            String strA00 = AbstractC156457Vf.A00(((HTMomentsMediaEditingDefaultLayersPreprocessorImplementation) c22378Ake.A03).A02.A00());
            c22378Ake.A00 = 1;
            obj = hTMomentCardMetadataManager.A00(strA00, c22378Ake);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        BTH bth = (BTH) obj;
        Iterator itA10 = AbstractC22353AkE.A10(c22378Ake.A01);
        while (itA10.hasNext()) {
            TextLayer textLayer = (TextLayer) itA10.next();
            if (bth == null || (str = bth.A04) == null) {
                str = "";
            }
            textLayer.A0C(str);
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22378Ake c22378Ake) {
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C166767qn c166767qn = (C166767qn) c22378Ake.A03;
            EnumC170477xf enumC170477xf = (EnumC170477xf) c22378Ake.A02;
            c22378Ake.A00 = 1;
            obj = c166767qn.A00(enumC170477xf);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        AnonymousClass189 anonymousClass189A00 = C29056DmN.A00(c22378Ake.A01, obj, 9);
        C22412AlC c22412AlCA00 = C22412AlC.A00(c22378Ake.A01, 109);
        c22378Ake.A00 = 2;
        if (anonymousClass189A00.collect(c22412AlCA00, c22378Ake) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22378Ake c22378Ake) {
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            OnDeviceMemoriesController onDeviceMemoriesController = (OnDeviceMemoriesController) c22378Ake.A03;
            FbUserSession fbUserSession = onDeviceMemoriesController.A00;
            c22378Ake.A00 = 1;
            obj = OnDeviceMemoriesController.A00(fbUserSession, onDeviceMemoriesController, c22378Ake);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        boolean zA1U = AnonymousClass001.A1U(obj);
        OnDeviceMemoriesController onDeviceMemoriesController2 = (OnDeviceMemoriesController) c22378Ake.A03;
        C6FA c6fa = onDeviceMemoriesController2.A07;
        if (c6fa != null) {
            c6fa.DGk();
        }
        onDeviceMemoriesController2.A07 = null;
        if (zA1U) {
            OnDeviceMemoriesController onDeviceMemoriesController3 = (OnDeviceMemoriesController) c22378Ake.A03;
            MediaResource mediaResource = (MediaResource) c22378Ake.A02;
            c22378Ake.A00 = 2;
            if (OnDeviceMemoriesController.A01(onDeviceMemoriesController3, mediaResource, c22378Ake) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22378Ake c22378Ake) {
        String str;
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        InterfaceC30038E6b interfaceC30038E6b = (InterfaceC30038E6b) c22378Ake.A02;
        if (interfaceC30038E6b instanceof C28117DMp) {
            EbPasskeySetupFragment ebPasskeySetupFragment = (EbPasskeySetupFragment) c22378Ake.A03;
            View view = (View) c22378Ake.A01;
            C24750yX.A0G(view, 0);
            if (ebPasskeySetupFragment.A1n()) {
                ((C49Y) AbstractC22356AkH.A0l(ebPasskeySetupFragment, 65619)).Cur(AnonymousClass001.A08("com.facebook.orca.ACTION_SHOW_PASSKEY_CREATION_SUCCESS_SNACKBAR"));
                NL1 nl1 = ebPasskeySetupFragment.A01;
                if (nl1 == null) {
                    C24750yX.A0O("intentBuilder");
                    throw C0RU.createAndThrow();
                }
                Intent intentA02 = nl1.A02(Bundle.EMPTY, ebPasskeySetupFragment.A1b(), ebPasskeySetupFragment, EnumC26000CMu.A0D.key, ebPasskeySetupFragment.A1n());
                if (intentA02 != null) {
                    ebPasskeySetupFragment.A1Y(intentA02);
                }
            } else {
                AbstractC22361AkM.A0X(ebPasskeySetupFragment).A03(view, ebPasskeySetupFragment.A1f(), AbstractC22354AkF.A0x(ebPasskeySetupFragment, 2132022117));
                AbstractC22359AkK.A1C(ebPasskeySetupFragment);
            }
        } else if (interfaceC30038E6b instanceof C28116DMo) {
            EbPasskeySetupFragment.A07((EbPasskeySetupFragment) c22378Ake.A03);
        } else {
            if (!(interfaceC30038E6b instanceof BVZ)) {
                throw C18N.A16();
            }
            String strA0x = AbstractC22354AkF.A0x((Fragment) c22378Ake.A03, 2132022113);
            String strA0x2 = AbstractC22354AkF.A0x((Fragment) c22378Ake.A03, 2132022112);
            BVZ bvz = (BVZ) interfaceC30038E6b;
            String str2 = bvz.A01;
            if (str2 != null && !AbstractC18130li.A0Q(str2) && (str = bvz.A00) != null && !AbstractC18130li.A0Q(str)) {
                strA0x = str2;
                strA0x2 = str;
            }
            ((BaseFragment) c22378Ake.A03).A1h();
            Context contextA0C = AbstractC22353AkE.A0C(c22378Ake.A03);
            MigColorScheme migColorSchemeA1f = ((BaseFragment) c22378Ake.A03).A1f();
            C24750yX.A0I(contextA0C, migColorSchemeA1f);
            C23061AwO c23061AwO = new C23061AwO(contextA0C, migColorSchemeA1f);
            c23061AwO.A0P(strA0x);
            c23061AwO.A0J(strA0x2);
            DDF.A04(c23061AwO, c22378Ake.A03, 80, 2132034698);
            DDF.A03(c23061AwO, c22378Ake.A03, 81, 2132029486);
            c23061AwO.A06(new DBP(c22378Ake.A03, 2));
            AbstractC22355AkG.A17(c23061AwO);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0A(Object obj, C22378Ake c22378Ake) {
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22378Ake.A02;
        EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = ebOneTimeCodeWaitFragment.A04;
        if (ebOneTimeCodeRestoreViewModel != null) {
            AbstractC22356AkH.A1X(new C22448Alo(ebOneTimeCodeWaitFragment, null, 20), c4d0, ebOneTimeCodeRestoreViewModel.A0M);
            EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment2 = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = ebOneTimeCodeWaitFragment2.A04;
            if (ebOneTimeCodeRestoreViewModel2 != null) {
                AbstractC22356AkH.A1X(new C22448Alo(ebOneTimeCodeWaitFragment2, null, 21), c4d0, ebOneTimeCodeRestoreViewModel2.A0W);
                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment3 = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
                C27613Cyc c27613Cyc = ebOneTimeCodeWaitFragment3.A02;
                String str = "helper";
                if (c27613Cyc != null) {
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = ebOneTimeCodeWaitFragment3.A04;
                    if (ebOneTimeCodeRestoreViewModel3 != null) {
                        InterfaceC12090Wz interfaceC12090Wz = ebOneTimeCodeRestoreViewModel3.A0U;
                        View view = (View) c22378Ake.A01;
                        C18Q.A0W(interfaceC12090Wz, c4d0, view);
                        AbstractC22356AkH.A1X(new C29050DmC(c27613Cyc, ebOneTimeCodeWaitFragment3, view, "mig_nux_vertical_button_container", null, 4), c4d0, interfaceC12090Wz);
                        EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment4 = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
                        C27613Cyc c27613Cyc2 = ebOneTimeCodeWaitFragment4.A02;
                        if (c27613Cyc2 != null) {
                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel4 = ebOneTimeCodeWaitFragment4.A04;
                            if (ebOneTimeCodeRestoreViewModel4 != null) {
                                c27613Cyc2.A00(ebOneTimeCodeWaitFragment4, ebOneTimeCodeRestoreViewModel4, AbstractC22352AkD.A0w(ebOneTimeCodeWaitFragment4, 84), c4d0);
                                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment5 = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
                                C27613Cyc c27613Cyc3 = ebOneTimeCodeWaitFragment5.A02;
                                if (c27613Cyc3 != null) {
                                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel5 = ebOneTimeCodeWaitFragment5.A04;
                                    if (ebOneTimeCodeRestoreViewModel5 != null) {
                                        C0WF c0wf = ebOneTimeCodeRestoreViewModel5.A0V;
                                        AtomicReference atomicReference = ebOneTimeCodeWaitFragment5.A0A;
                                        EAA eaa = ebOneTimeCodeWaitFragment5.A01;
                                        if (eaa != null) {
                                            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(ebOneTimeCodeWaitFragment5, 85);
                                            C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(ebOneTimeCodeWaitFragment5, 86);
                                            C18P.A1I(c0wf, atomicReference);
                                            C24750yX.A0G(c4d0, 6);
                                            AbstractC22356AkH.A1X(new C43337Kde(c27613Cyc3, ebOneTimeCodeWaitFragment5, atomicReference, c22615AoZA0w, eaa, c22615AoZA0w2, null, 3), c4d0, c0wf);
                                            AbstractC42681u7.A02(null, null, new C22448Alo(c22378Ake.A03, null, 22), c4d0, 3);
                                            EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment6 = (EbOneTimeCodeWaitFragment) c22378Ake.A03;
                                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel6 = ebOneTimeCodeWaitFragment6.A04;
                                            if (ebOneTimeCodeRestoreViewModel6 != null) {
                                                AbstractC22356AkH.A1X(new C22448Alo(ebOneTimeCodeWaitFragment6, null, 23), c4d0, ebOneTimeCodeRestoreViewModel6.A0T);
                                                return C0Es.A00;
                                            }
                                        } else {
                                            str = "bottomSheetListener";
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("viewModel");
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O("viewModel");
            }
        }
        throw C0RU.createAndThrow();
    }

    public static Object A0B(Object obj, C22378Ake c22378Ake) {
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C27765D3a c27765D3a = (C27765D3a) c22378Ake.A03;
        String str = ((BSQ) c22378Ake.A02).A04;
        Set<String> setA13 = str != null ? C18N.A13(str) : C18170lm.A00;
        C37781kC c37781kC = ((C27765D3a) c22378Ake.A03).A07;
        c22378Ake.A00 = 1;
        C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22378Ake);
        C26143CTx c26143CTx = (C26143CTx) c27765D3a.A09.getValue();
        C24750yX.A0G(c37781kC, 1);
        HashMap mapA0w = AnonymousClass001.A0w();
        SettableFuture settableFutureA0f = C18N.A0f();
        ArrayList arrayListA1R = AnonymousClass177.A1R(setA13);
        for (String str2 : setA13) {
            SettableFuture settableFutureA0f2 = C18N.A0f();
            C34083G3w c34083G3w = new C34083G3w(c26143CTx, c37781kC, settableFutureA0f2, str2, mapA0w);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C4AG c4agA09 = c26143CTx.A02.A09(AbstractC22364AkP.A0J(uriA04), c26143CTx.A01);
            c4agA09.DDv(new C31710ErB(1, c4agA09, c26143CTx, c34083G3w), c26143CTx.A03);
            arrayListA1R.add(settableFutureA0f2);
        }
        C1E6.A04(arrayListA1R).A00(new RunnableC28730Dfr(settableFutureA0f, mapA0w), c26143CTx.A03);
        C1E6.A0E(C28534DcO.A00(c42811uKA0w, 40), settableFutureA0f, c27765D3a.A08);
        Object objA0F = c42811uKA0w.A0F();
        return objA0F == c0ay ? c0ay : objA0F;
    }

    public static Object A0C(Object obj, C22378Ake c22378Ake) {
        Object next;
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            EB7 eb7 = (EB7) AbstractC165617oR.A0o(c22378Ake.A01);
            c22378Ake.A00 = 1;
            obj = eb7.ATl(c22378Ake);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        List list = (List) obj;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(((NoteWithUserInfo) it.next()).A00);
        }
        MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) c22378Ake.A03;
        List list2 = (List) c22378Ake.A02;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            User userA0Z = C18N.A0Z(it2);
            C56K c56kB6u = ((DefaultPresenceManager) ((C46M) C273418w.A0D(messengerInternalPresenceDebugActivity.A09))).B6u(userA0Z.A0n, -1);
            Iterator it3 = arrayListA1S.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (((Note) next).A06 == AbstractC22358AkJ.A0B(userA0Z)) {
                    break;
                }
            }
            arrayListA1S2.add(new BTQ((Note) next, c56kB6u, userA0Z));
        }
        messengerInternalPresenceDebugActivity.A04 = arrayListA1S2;
        MessengerInternalPresenceDebugActivity.A1A((MessengerInternalPresenceDebugActivity) c22378Ake.A03);
        ((EB7) AbstractC165617oR.A0o(c22378Ake.A01)).CmL(((MessengerInternalPresenceDebugActivity) c22378Ake.A03).A0D);
        return C0Es.A00;
    }

    public static Object A0D(Object obj, C22378Ake c22378Ake) {
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            B4K b4k = (B4K) c22378Ake.A03;
            EB7 eb7 = b4k.A01;
            if (eb7 == null) {
                C24750yX.A0O("notesRepository");
                throw C0RU.createAndThrow();
            }
            b4k.requireContext();
            long jA0B = AbstractC22358AkJ.A0B((User) ((B4K) c22378Ake.A03).A05.getValue());
            c22378Ake.A00 = 1;
            obj = eb7.ATk(c22378Ake, jA0B);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        Note note = (Note) obj;
        LithoView lithoView = (LithoView) c22378Ake.A02;
        FbUserSession fbUserSession = (FbUserSession) c22378Ake.A01;
        User user = (User) ((B4K) c22378Ake.A03).A05.getValue();
        C51262Oq c51262Oq = (C51262Oq) ((DefaultPresenceManager) ((C46M) C273418w.A0D(((B4K) c22378Ake.A03).A04))).A0x.get(((User) ((B4K) c22378Ake.A03).A05.getValue()).A0n);
        C46M c46m = (C46M) C273418w.A0D(((B4K) c22378Ake.A03).A04);
        boolean zA15 = AbstractC12100Xa.A15(((DefaultPresenceManager) c46m).A0F, ((User) ((B4K) c22378Ake.A03).A05.getValue()).A0n);
        B4K b4k2 = (B4K) c22378Ake.A03;
        C27281Cru c27281Cru = new C27281Cru((FbUserSession) c22378Ake.A01, (LithoView) c22378Ake.A02, b4k2, note);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4k2.A03);
        C18P.A1I(fbUserSession, user);
        C24750yX.A0G(migColorSchemeA0o, 7);
        C25047Bpc c25047Bpc = new C25047Bpc();
        c25047Bpc.A00 = fbUserSession;
        c25047Bpc.A05 = user;
        c25047Bpc.A04 = c51262Oq;
        c25047Bpc.A03 = note;
        c25047Bpc.A06 = zA15;
        c25047Bpc.A01 = c27281Cru;
        c25047Bpc.A02 = migColorSchemeA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c25047Bpc);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0E(Object obj, C22378Ake c22378Ake) {
        THD thd;
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A05(C42.A00);
            ((C100514mk) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A02)).A04(true);
            C22I c22iA00 = C22A.A00(AbstractC22358AkJ.A0M(((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A06));
            c22378Ake.A00 = 1;
            obj = CompletableFutureExtensionsKt.A00(c22iA00, c22378Ake);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C27643CzE c27643CzE = (C27643CzE) c22378Ake.A02;
                AbstractC93744aC.A0O(c27643CzE.A06).flowMarkPoint(c27643CzE.A05, "DELETE_BACKUP_SUCCESS");
                C27643CzE c27643CzE2 = (C27643CzE) c22378Ake.A02;
                AbstractC93744aC.A0O(c27643CzE2.A06).flowEndSuccess(c27643CzE2.A05);
                thd = ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A00;
                if (thd != null) {
                    thd.A01();
                }
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) c22378Ake.A03;
                Context context = (Context) c22378Ake.A01;
                C24750yX.A0G(context, 0);
                AbstractC22362AkN.A15(context, AbstractC26372CcO.A00(context, EnumC25999CMt.A09, false, true, false), encryptedBackupsSettingFragmentViewData.A0H);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        CP8 cp8 = (CP8) obj;
        if (cp8 instanceof C23227AzL) {
            C27643CzE c27643CzE3 = (C27643CzE) c22378Ake.A02;
            AbstractC93744aC.A0O(c27643CzE3.A06).flowMarkPoint(c27643CzE3.A05, "DELETE_BACKUP_FAILED");
            Exception exc = ((C23227AzL) cp8).A00;
            if (exc != null) {
                ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A05(new C41(exc));
            }
            return C0Es.A00;
        }
        ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A05(C43.A00);
        InterfaceC43091uq interfaceC43091uq = ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A0O;
        CKH ckh = CKH.A06;
        c22378Ake.A00 = 2;
        if (interfaceC43091uq.Cuo(ckh, c22378Ake) == c0ay) {
            return c0ay;
        }
        C27643CzE c27643CzE4 = (C27643CzE) c22378Ake.A02;
        AbstractC93744aC.A0O(c27643CzE4.A06).flowMarkPoint(c27643CzE4.A05, "DELETE_BACKUP_SUCCESS");
        C27643CzE c27643CzE22 = (C27643CzE) c22378Ake.A02;
        AbstractC93744aC.A0O(c27643CzE22.A06).flowEndSuccess(c27643CzE22.A05);
        thd = ((EncryptedBackupsSettingFragmentViewData) c22378Ake.A03).A00;
        if (thd != null) {
        }
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = (EncryptedBackupsSettingFragmentViewData) c22378Ake.A03;
        Context context2 = (Context) c22378Ake.A01;
        C24750yX.A0G(context2, 0);
        AbstractC22362AkN.A15(context2, AbstractC26372CcO.A00(context2, EnumC25999CMt.A09, false, true, false), encryptedBackupsSettingFragmentViewData2.A0H);
        return C0Es.A00;
    }

    public static Object A0F(Object obj, C22378Ake c22378Ake) {
        if (c22378Ake.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22378Ake.A02;
        C25714C6l c25714C6l = (C25714C6l) c22378Ake.A03;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = c25714C6l.A03;
        String str = "viewData";
        if (encryptedBackupsSettingFragmentViewData != null) {
            C0WF c0wf = encryptedBackupsSettingFragmentViewData.A0U;
            if (c0wf == null) {
                str = "_settingModel";
            } else {
                C0WF c0wf2 = encryptedBackupsSettingFragmentViewData.A0T;
                if (c0wf2 == null) {
                    str = "_contentModel";
                } else {
                    C0B1.A03(c4d0, C29057DmO.A01(c25714C6l, c0wf, c0wf2, 6));
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = ((C25714C6l) c22378Ake.A03).A03;
                    if (encryptedBackupsSettingFragmentViewData2 != null) {
                        AbstractC22356AkH.A1X(new C29061DmW(c22378Ake.A03, 1), c4d0, C0BB.A00(new C29059DmR(5, null), encryptedBackupsSettingFragmentViewData2.A0S, AbstractC22361AkM.A0v(encryptedBackupsSettingFragmentViewData2.A0G), encryptedBackupsSettingFragmentViewData2.A0Q));
                        C25714C6l c25714C6l2 = (C25714C6l) c22378Ake.A03;
                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData3 = c25714C6l2.A03;
                        if (encryptedBackupsSettingFragmentViewData3 != null) {
                            AbstractC22356AkH.A1X(new C29061DmW(c25714C6l2, 2), c4d0, encryptedBackupsSettingFragmentViewData3.A0P);
                            C25714C6l c25714C6l3 = (C25714C6l) c22378Ake.A03;
                            C23080Awl c23080Awl = c25714C6l3.A02;
                            if (c23080Awl != null) {
                                AbstractC22356AkH.A1X(A0I(c22378Ake.A01, c25714C6l3, null, 10), c4d0, c23080Awl.A07);
                                return C0Es.A00;
                            }
                            str = "minosViewModel";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0G(Object obj, C22378Ake c22378Ake) {
        C27564Cxf c27564Cxf;
        C27583Cy1 c27583Cy1;
        AbstractC63672uT abstractC63672uT;
        InterfaceC43091uq interfaceC43091uq;
        Object obj2;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22378Ake.A00;
        if (i == 0) {
            C0AX.A01(obj);
            c27564Cxf = (C27564Cxf) c22378Ake.A02;
            Object obj3 = c22378Ake.A03;
            c22378Ake.A02 = c27564Cxf;
            c22378Ake.A00 = 1;
            if (c27564Cxf.A01(c22378Ake, new C22448Alo(obj3, null, 36), new C29056DmN(obj3, null, 8)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    c27564Cxf = (C27564Cxf) c22378Ake.A02;
                    C0AX.A01(obj);
                    c22378Ake.A02 = null;
                    c22378Ake.A00 = 3;
                    objA00 = c27564Cxf.A00((AbstractC27424Cur) objA00, c22378Ake);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    C27583Cy1 c27583Cy12 = (C27583Cy1) objA00;
                    c27583Cy1 = ((C23088Awu) c22378Ake.A03).A03;
                    if (c27583Cy1 != null) {
                    }
                    C23088Awu c23088Awu = (C23088Awu) c22378Ake.A03;
                    EbPasskeySetupApi ebPasskeySetupApi = c23088Awu.A04;
                    FbUserSession fbUserSession = c23088Awu.A02;
                    String str = ((FbUserSessionImpl) fbUserSession).A00;
                    Context context = (Context) c22378Ake.A01;
                    c22378Ake.A00 = 4;
                    objA00 = ebPasskeySetupApi.A06(context, fbUserSession, c27583Cy12, str, c22378Ake);
                    if (objA00 == c0ay) {
                    }
                    abstractC63672uT = (AbstractC63672uT) objA00;
                    C23088Awu c23088Awu2 = (C23088Awu) c22378Ake.A03;
                    c22378Ake.A00 = 5;
                    if (!(abstractC63672uT instanceof C22X)) {
                    }
                    if (interfaceC43091uq.Cuo(obj2, c22378Ake) == c0ay) {
                    }
                    return C0Es.A00;
                }
                if (i == 3) {
                    C0AX.A01(obj);
                    C27583Cy1 c27583Cy122 = (C27583Cy1) objA00;
                    c27583Cy1 = ((C23088Awu) c22378Ake.A03).A03;
                    if (c27583Cy1 != null) {
                        c27583Cy1.A00("PASSKEY_SETUP_START");
                    }
                    C23088Awu c23088Awu3 = (C23088Awu) c22378Ake.A03;
                    EbPasskeySetupApi ebPasskeySetupApi2 = c23088Awu3.A04;
                    FbUserSession fbUserSession2 = c23088Awu3.A02;
                    String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                    Context context2 = (Context) c22378Ake.A01;
                    c22378Ake.A00 = 4;
                    objA00 = ebPasskeySetupApi2.A06(context2, fbUserSession2, c27583Cy122, str2, c22378Ake);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    abstractC63672uT = (AbstractC63672uT) objA00;
                    C23088Awu c23088Awu22 = (C23088Awu) c22378Ake.A03;
                    c22378Ake.A00 = 5;
                    if (!(abstractC63672uT instanceof C22X)) {
                    }
                    if (interfaceC43091uq.Cuo(obj2, c22378Ake) == c0ay) {
                    }
                    return C0Es.A00;
                }
                if (i != 4) {
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                abstractC63672uT = (AbstractC63672uT) objA00;
                C23088Awu c23088Awu222 = (C23088Awu) c22378Ake.A03;
                c22378Ake.A00 = 5;
                if (!(abstractC63672uT instanceof C22X)) {
                    C18960nH.A0E("EbPasskeySetupViewModel", "Passkey creation succeeded");
                    C27583Cy1 c27583Cy13 = c23088Awu222.A03;
                    if (c27583Cy13 != null) {
                        c27583Cy13.A00("PASSKEY_SETUP_SUCCESS");
                    }
                    C27583Cy1 c27583Cy14 = c23088Awu222.A03;
                    if (c27583Cy14 != null) {
                        c27583Cy14.A01.flowEndSuccess(c27583Cy14.A00);
                    }
                    InterfaceC43091uq interfaceC43091uq2 = c23088Awu222.A06;
                    obj2 = C28117DMp.A00;
                    interfaceC43091uq = interfaceC43091uq2;
                } else {
                    if (!(abstractC63672uT instanceof C22W)) {
                        throw C18N.A16();
                    }
                    Object obj4 = ((C22W) abstractC63672uT).A00;
                    if (obj4 instanceof C49585Nr0) {
                        C27583Cy1 c27583Cy15 = c23088Awu222.A03;
                        if (c27583Cy15 != null) {
                            c27583Cy15.A00("PASSKEY_SETUP_CANCEL");
                        }
                        InterfaceC43091uq interfaceC43091uq3 = c23088Awu222.A06;
                        obj2 = C28116DMo.A00;
                        interfaceC43091uq = interfaceC43091uq3;
                    } else {
                        boolean z = obj4 instanceof C49587Nr2;
                        C27583Cy1 c27583Cy16 = c23088Awu222.A03;
                        if (z) {
                            if (c27583Cy16 != null) {
                                c27583Cy16.A00("PASSKEY_SETUP_FAIL");
                            }
                            InterfaceC43091uq interfaceC43091uq4 = c23088Awu222.A06;
                            String strA0t = C18N.A0t(c23088Awu222.A00, 2132022115);
                            String strA0t2 = C18N.A0t(c23088Awu222.A00, 2132022114);
                            BVZ bvz = new BVZ();
                            bvz.A01 = strA0t;
                            bvz.A00 = strA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = bvz;
                            interfaceC43091uq = interfaceC43091uq4;
                        } else {
                            if (c27583Cy16 != null) {
                                c27583Cy16.A00("PASSKEY_SETUP_FAIL");
                            }
                            InterfaceC43091uq interfaceC43091uq5 = c23088Awu222.A06;
                            BVZ bvz2 = new BVZ();
                            bvz2.A01 = null;
                            bvz2.A00 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = bvz2;
                            interfaceC43091uq = interfaceC43091uq5;
                        }
                    }
                }
                if (interfaceC43091uq.Cuo(obj2, c22378Ake) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            c27564Cxf = (C27564Cxf) c22378Ake.A02;
            C0AX.A01(obj);
        }
        UserFlowLogger userFlowLogger = ((C23088Awu) c22378Ake.A03).A05;
        c22378Ake.A02 = c27564Cxf;
        c22378Ake.A00 = 2;
        objA00 = AbstractC26395Ccl.A00(userFlowLogger, 231353317);
        c22378Ake.A02 = null;
        c22378Ake.A00 = 3;
        objA00 = c27564Cxf.A00((AbstractC27424Cur) objA00, c22378Ake);
        if (objA00 == c0ay) {
        }
        C27583Cy1 c27583Cy1222 = (C27583Cy1) objA00;
        c27583Cy1 = ((C23088Awu) c22378Ake.A03).A03;
        if (c27583Cy1 != null) {
        }
        C23088Awu c23088Awu32 = (C23088Awu) c22378Ake.A03;
        EbPasskeySetupApi ebPasskeySetupApi22 = c23088Awu32.A04;
        FbUserSession fbUserSession22 = c23088Awu32.A02;
        String str22 = ((FbUserSessionImpl) fbUserSession22).A00;
        Context context22 = (Context) c22378Ake.A01;
        c22378Ake.A00 = 4;
        objA00 = ebPasskeySetupApi22.A06(context22, fbUserSession22, c27583Cy1222, str22, c22378Ake);
        if (objA00 == c0ay) {
        }
        abstractC63672uT = (AbstractC63672uT) objA00;
        C23088Awu c23088Awu2222 = (C23088Awu) c22378Ake.A03;
        c22378Ake.A00 = 5;
        if (!(abstractC63672uT instanceof C22X)) {
        }
        if (interfaceC43091uq.Cuo(obj2, c22378Ake) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:835:0x030b, code lost:
    
        if (r0 == r2) goto L836;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1145:0x0c3b  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:1178:0x0cc3  */
    /* JADX WARN: Removed duplicated region for block: B:1180:0x0cc9  */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x0cf0  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x0cf2  */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x0cfa  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x0cfd  */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x0d00  */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x0d07  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x0d0f  */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0f0b  */
    /* JADX WARN: Removed duplicated region for block: B:1277:0x0f15  */
    /* JADX WARN: Removed duplicated region for block: B:1286:0x0f6b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1354:0x1167 A[PHI: r6
      0x1167: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:1352:0x1163, B:1323:0x10c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1358:0x1178  */
    /* JADX WARN: Removed duplicated region for block: B:1360:0x117e A[PHI: r0 r6
      0x117e: PHI (r0v4 java.util.ArrayList) = (r0v295 java.util.ArrayList), (r0v296 java.util.ArrayList), (r0v297 java.util.ArrayList) binds: [B:1355:0x1168, B:1357:0x1176, B:1359:0x117c] A[DONT_GENERATE, DONT_INLINE]
      0x117e: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:1355:0x1168, B:1357:0x1176, B:1359:0x117c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1367:0x11a2  */
    /* JADX WARN: Removed duplicated region for block: B:1370:0x11be  */
    /* JADX WARN: Removed duplicated region for block: B:1373:0x11d7  */
    /* JADX WARN: Removed duplicated region for block: B:1375:0x11e0  */
    /* JADX WARN: Removed duplicated region for block: B:1378:0x1200  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x1204 A[PHI: r9
      0x1204: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v6 java.lang.String) binds: [B:1379:0x1201, B:1366:0x11a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1384:0x1208 A[PHI: r7 r8 r9
      0x1208: PHI (r7v1 int) = (r7v0 int), (r7v4 int) binds: [B:1383:0x1207, B:1369:0x11bc] A[DONT_GENERATE, DONT_INLINE]
      0x1208: PHI (r8v1 java.lang.Boolean) = (r8v0 java.lang.Boolean), (r8v4 java.lang.Boolean) binds: [B:1383:0x1207, B:1369:0x11bc] A[DONT_GENERATE, DONT_INLINE]
      0x1208: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:1383:0x1207, B:1369:0x11bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x0caa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1441:0x0dd4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x0ba7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1461:0x0ba7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1464:0x115d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1467:0x10df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:759:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:829:0x02ce A[PHI: r4
      0x02ce: PHI (r4v73 java.lang.Object) = (r4v70 java.lang.Object), (r4v76 java.lang.Object) binds: [B:828:0x02cc, B:801:0x0212] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:836:0x030d A[PHI: r2
      0x030d: PHI (r2v145 java.lang.Object) = (r2v110 java.lang.Object), (r2v146 java.lang.Object) binds: [B:828:0x02cc, B:835:0x030b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:931:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:933:0x06fc  */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v23, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v43, types: [X.BVv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v110, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v86, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v87 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0H(Object obj, C22378Ake c22378Ake, int i) throws Throwable {
        String strA0t;
        ArrayList arrayListA0t;
        ArrayList arrayList;
        String strA0l;
        List list;
        String strA0m;
        Boolean boolA0n;
        int intValue;
        Boolean boolA0q;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        BTM btm;
        String strA0l2;
        String strA0t2;
        HT4 ht4A0J3;
        C0AY c0ay;
        Object objCollect;
        int i2;
        InterfaceC30139E9z interfaceC30139E9z;
        ArrayList arrayListA0t2;
        List list2;
        BSb bSb;
        String strA0l3;
        Integer num;
        C51332Ox c51332OxA00;
        EnumC81763qp enumC81763qp;
        EnumC25977CLx enumC25977CLxA01;
        String strA0t3;
        C23849BOc c23849BOc;
        C23848BOb c23848BObA0w;
        C23847BOa c23847BOaA0w;
        HT4 ht4A0K;
        EnumC25978CLy enumC25978CLy;
        C23976BVw c23976BVw;
        String strA0m2;
        Uri uriA04;
        String strA0k;
        String strA0t4;
        Uri uriA042;
        Uri uriA043;
        C23849BOc c23849BOc2;
        C23848BOb c23848BObA0w2;
        HT4 ht4A0O;
        HT4 ht4A0K2;
        C23689BHy c23689BHy;
        C23153Ay5 c23153Ay5;
        InterfaceC17470kT interfaceC17470kT;
        Uri uriA01;
        int iA02;
        int iA022;
        String strA02;
        String path;
        C23928BRf c23928BRf;
        C23928BRf c23928BRf2;
        Integer numA02;
        List listA1R;
        String path2;
        ?? A0t;
        BQX bqx;
        Set<String> setKeySet;
        C4D0 c4d0;
        C25694C4p c25694C4p;
        Object objA00;
        int i3;
        MailboxFutureImpl mailboxFutureImplA01;
        Object objA002;
        String str;
        Object objCollect2;
        CanvasEditorView canvasEditorView;
        C27326Csj c27326Csj;
        Object obj2;
        Object value;
        List list3;
        Object objA02 = obj;
        switch (i) {
            case 23:
                c0ay = C0AY.A02;
                int i4 = c22378Ake.A00;
                try {
                    if (i4 == 0) {
                        C0AX.A01(objA02);
                        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) c22378Ake.A01;
                        C22376Akc c22376Akc = new C22376Akc(interfaceC17500kW, (InterfaceC43091uq) c22378Ake.A02, 26);
                        c22378Ake.A00 = 1;
                        if (interfaceC17500kW.collect(c22376Akc, c22378Ake) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw AnonymousClass001.A0N();
                                }
                                Throwable th = (Throwable) c22378Ake.A03;
                                C0AX.A01(objA02);
                                throw th;
                            }
                            C0AX.A01(objA02);
                            return C0Es.A00;
                        }
                        C0AX.A01(objA02);
                    }
                    InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) c22378Ake.A02;
                    InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) c22378Ake.A01;
                    C24750yX.A0G(interfaceC17500kW2, 1);
                    C4Y c4y = new C4Y();
                    c4y.A00 = interfaceC17500kW2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22378Ake.A00 = 2;
                    objCollect = interfaceC89424Fb.Cuo(c4y, c22378Ake);
                    if (objCollect == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                } catch (Throwable th2) {
                    InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) c22378Ake.A02;
                    InterfaceC17500kW interfaceC17500kW3 = (InterfaceC17500kW) c22378Ake.A01;
                    C24750yX.A0G(interfaceC17500kW3, 1);
                    C4Y c4y2 = new C4Y();
                    c4y2.A00 = interfaceC17500kW3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22378Ake.A03 = th2;
                    c22378Ake.A00 = 3;
                    if (interfaceC89424Fb2.Cuo(c4y2, c22378Ake) == c0ay) {
                        return c0ay;
                    }
                    throw th2;
                }
            case 24:
                objA002 = C0AY.A02;
                int i5 = c22378Ake.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                MagicModUploadImageService magicModUploadImageService = (MagicModUploadImageService) c22378Ake.A03;
                FbUserSession fbUserSession = (FbUserSession) c22378Ake.A01;
                BTR btr = (BTR) c22378Ake.A02;
                String str2 = btr.A01;
                Bitmap bitmap = (Bitmap) btr.A00;
                c22378Ake.A00 = 1;
                objCollect2 = MagicModUploadImageService.A00(bitmap, fbUserSession, magicModUploadImageService, str2, c22378Ake);
                break;
            case 25:
                Object obj3 = C0AY.A02;
                int i6 = c22378Ake.A00;
                if (i6 == 0) {
                    C0AX.A01(objA02);
                    CutoutStickerODMLService cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(((MagicModBackdropFragmentViewModel) c22378Ake.A03).A05);
                    AbstractC22353AkE.A17(((MagicModBackdropFragmentViewModel) c22378Ake.A03).A00);
                    c22378Ake.A00 = 1;
                    C28051Cd c28051Cd = C1DM.A16;
                    String strBGH = C273418w.A0B(cutoutStickerODMLService.A01).BGH(c28051Cd);
                    if (cutoutStickerODMLService.A05.get() || !(strBGH == null || strBGH.length() == 0 || !AnonymousClass001.A0G(strBGH).exists())) {
                        obj2 = C0Es.A00;
                        if (obj2 == obj3) {
                            return obj3;
                        }
                    } else {
                        Object objA003 = CutoutStickerODMLService.A00(EnumC25920CJs.A02, cutoutStickerODMLService, c28051Cd, "MessengerCutoutStickerSAMModelConfigId", c22378Ake);
                        obj2 = objA003;
                        if (objA003 != obj3) {
                        }
                        if (obj2 == obj3) {
                        }
                    }
                    return C0Es.A00;
                }
                if (i6 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22378Ake.A03;
                Context contextA08 = AbstractC22353AkE.A08(magicModBackdropFragmentViewModel.A00);
                Object obj4 = c22378Ake.A01;
                Object obj5 = c22378Ake.A02;
                CYK cyk = magicModBackdropFragmentViewModel.A0H;
                if (cyk != null) {
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22684Apk(cyk, magicModBackdropFragmentViewModel, obj4, obj5, contextA08, (InterfaceC09350Kg) null, 20), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel), 2);
                }
                return C0Es.A00;
            case 26:
                C0AY c0ay2 = C0AY.A02;
                int i7 = c22378Ake.A00;
                if (i7 == 0) {
                    C0AX.A01(objA02);
                    C122715q4 c122715q4A11 = AbstractC22356AkH.A11(new C22494AmY(c22378Ake.A03, null, 47), (C4D0) c22378Ake.A02);
                    c22378Ake.A00 = 1;
                    objA02 = c122715q4A11.AAi(c22378Ake);
                    if (objA02 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                Map map = (Map) objA02;
                EnumC25919CJr enumC25919CJr = EnumC25919CJr.A04;
                BTS bts = (BTS) map.get(enumC25919CJr);
                if (bts != null) {
                    String strA0s = AbstractC93744aC.A0s(bts);
                    Uri uri = (Uri) bts.A00;
                    ((MagicModBackdropFragmentViewModel) c22378Ake.A03).A06(new BTP(new BTR(strA0s, uri, 11), new BRZ(null, null, null, 3), ""));
                    KDA kda = ((MagicModBackdropFragmentViewModel) c22378Ake.A03).A0G;
                    if (kda != null) {
                        kda.A0Q.A0X = true;
                    }
                    C5VS c5vs = new C5VS();
                    c5vs.A03(uri);
                    c5vs.A02();
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c22378Ake.A03;
                    KDA kda2 = magicModBackdropFragmentViewModel2.A0G;
                    if (kda2 != null) {
                        FbUserSession fbUserSession2 = magicModBackdropFragmentViewModel2.A01;
                        C24750yX.A0G(fbUserSession2, 0);
                        KD4 kd4 = kda2.A0J;
                        ((GDL) C273418w.A0D(kd4.A07)).A01(fbUserSession2, kd4.A0B.A01(), mediaResourceA0p);
                        kd4.A0H.D2o(mediaResourceA0p.A0G, null, EnumC131556Ha.A04, C5VV.A04, C0RG.A01, null, null, 3);
                        kd4.A0F.D9g();
                        kd4.A0D.A00();
                        kd4.A0C.A00.A0T();
                        kd4.A0I = mediaResourceA0p;
                    }
                    List listA1E = AbstractC93734aB.A1E(new BTS[]{(BTS) map.get(enumC25919CJr), (BTS) map.get(EnumC25919CJr.A05), (BTS) map.get(EnumC25919CJr.A02), (BTS) map.get(EnumC25919CJr.A03)});
                    KDA kda3 = ((MagicModBackdropFragmentViewModel) c22378Ake.A03).A0G;
                    if (kda3 != null && (c27326Csj = (canvasEditorView = kda3.A0Q.A0L).A09) != null) {
                        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(canvasEditorView.getContext());
                        C24750yX.A0G(fbUserSessionA0N, 0);
                        ((List) c27326Csj.A01.A02).addAll(listA1E);
                        List listA00 = C27326Csj.A00(c27326Csj);
                        ((LithoView) c27326Csj.A04.A01()).A11(new C24944Bnx(fbUserSessionA0N, c27326Csj.A03, listA00, C22660ApM.A00(listA00, c27326Csj, 1)));
                    }
                    AbstractC22352AkD.A1R(c22378Ake.A01);
                }
                return C0Es.A00;
            case 27:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                objA002 = C0AY.A02;
                int i8 = c22378Ake.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                CYK cyk2 = (CYK) c22378Ake.A02;
                BTS bts2 = (BTS) AbstractC12100Xa.A0a(cyk2.A02, cyk2.A00);
                if (bts2 != null && (list3 = (List) bts2.A00) != null) {
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel3 = (MagicModBackdropFragmentViewModel) c22378Ake.A03;
                    EnumC25901CIz enumC25901CIz = EnumC25901CIz.A03;
                    EnumC25921CJt enumC25921CJt = EnumC25921CJt.A04;
                    boolean zA01 = ((CYK) c22378Ake.A02).A01();
                    boolean zA00 = ((CYK) c22378Ake.A02).A00();
                    c22378Ake.A00 = 1;
                    objCollect2 = MagicModBackdropFragmentViewModel.A02(null, enumC25921CJt, enumC25901CIz, magicModBackdropFragmentViewModel3, list3, c22378Ake, zA01, zA00, false);
                    break;
                } else {
                    C0WC c0wc = ((MagicModBackdropFragmentViewModel) c22378Ake.A03).A0L;
                    CYK cyk3 = (CYK) c22378Ake.A02;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, C22379Akf.A01(null, null, null, null, (C22379Akf) value, new BSY(null, EnumC25921CJt.A04, EnumC25901CIz.A03, AbstractC165607oQ.A1B(), false, false, cyk3.A01(), cyk3.A00(), false), null, null, null, 2031, false, false)));
                    return C0Es.A00;
                }
            case 29:
                if (c22378Ake.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C122295pL c122295pL = (C122295pL) C273418w.A0D(((JTQ) c22378Ake.A03).A03);
                FbUserSession fbUserSession3 = (FbUserSession) c22378Ake.A02;
                C42565KCl c42565KCl = new C42565KCl(fbUserSession3, (JTQ) c22378Ake.A03, (C40855JVh) c22378Ake.A01);
                C24750yX.A0G(fbUserSession3, 0);
                C122295pL.A00(fbUserSession3, c122295pL, new KJX(c42565KCl, 11));
                return C0Es.A00;
            case 30:
                if (c22378Ake.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                return C1ER.A00(C1EO.A00((Bundle) c22378Ake.A01, (FbUserSession) c22378Ake.A03, (CallerContext) c22378Ake.A02, AbstractC22359AkK.A0J(), C18M.A00(254), 2025438734), true).get();
            case 31:
                if (c22378Ake.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                HT4 ht4A0J4 = C18N.A0J((HT4) c22378Ake.A02, BGP.class, -1230925466, -660493796);
                Boolean boolA0n2 = null;
                if (ht4A0J4 == null || (ht4A0J3 = C18N.A0J(ht4A0J4, BGN.class, -1782890311, -2102813238)) == null) {
                    strA0t = null;
                    if (ht4A0J4 == null) {
                        arrayListA0t = null;
                        arrayList = null;
                        if (ht4A0J4 != null) {
                            ht4A0J2 = C18N.A0J(ht4A0J4, BGJ.class, 1968590782, -1130745579);
                            arrayList = arrayListA0t;
                            if (ht4A0J2 == null) {
                                strA0l = ht4A0J2.A0l();
                                list = arrayListA0t;
                                arrayList = arrayListA0t;
                                if (strA0l == null) {
                                    strA0l = "";
                                    list = arrayList;
                                }
                            }
                        }
                    }
                    if (ht4A0J4 != null || (ht4A0J = C18N.A0J(ht4A0J4, BGJ.class, 1968590782, -1130745579)) == null) {
                        strA0m = null;
                        if (ht4A0J4 == null) {
                            boolA0n = null;
                            if (ht4A0J4 == null) {
                                intValue = 0;
                            } else {
                                intValue = ht4A0J4.getIntValue(-2077151615);
                                TreeJNI treeJNIA0L3 = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                                boolA0q = treeJNIA0L3 != null ? AbstractC22353AkE.A0q(treeJNIA0L3.getBooleanValue(890334178)) : null;
                                treeJNIA0L = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                                if (treeJNIA0L != null) {
                                    boolA0n2 = AbstractC22355AkG.A0n(treeJNIA0L, -1693910782);
                                }
                            }
                            if (ht4A0J4 != null) {
                                treeJNIA0L = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                                if (treeJNIA0L != null) {
                                }
                            }
                        }
                        if (list == null) {
                            list = C17700kr.A00;
                        }
                        BRG brg = new BRG();
                        brg.A05 = strA0l;
                        brg.A04 = strA0m;
                        brg.A02 = boolA0n;
                        brg.A00 = intValue;
                        brg.A03 = boolA0q;
                        brg.A01 = boolA0n2;
                        brg.A06 = list;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new BTS(23, brg, strA0t);
                    }
                    strA0m = ht4A0J.A0m();
                    treeJNIA0L2 = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                    if (treeJNIA0L2 == null) {
                        boolA0n = AbstractC22355AkG.A0n(treeJNIA0L2, -464089615);
                    }
                    intValue = ht4A0J4.getIntValue(-2077151615);
                    TreeJNI treeJNIA0L32 = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                    if (treeJNIA0L32 != null) {
                        if (ht4A0J4 != null) {
                        }
                        if (list == null) {
                        }
                        BRG brg2 = new BRG();
                        brg2.A05 = strA0l;
                        brg2.A04 = strA0m;
                        brg2.A02 = boolA0n;
                        brg2.A00 = intValue;
                        brg2.A03 = boolA0q;
                        brg2.A01 = boolA0n2;
                        brg2.A06 = list;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new BTS(23, brg2, strA0t);
                    }
                    treeJNIA0L = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                    if (treeJNIA0L != null) {
                    }
                    if (list == null) {
                    }
                    BRG brg22 = new BRG();
                    brg22.A05 = strA0l;
                    brg22.A04 = strA0m;
                    brg22.A02 = boolA0n;
                    brg22.A00 = intValue;
                    brg22.A03 = boolA0q;
                    brg22.A01 = boolA0n2;
                    brg22.A06 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return new BTS(23, brg22, strA0t);
                }
                strA0t = ht4A0J3.A0t(-1349119146);
                HT4 ht4A0J5 = C18N.A0J(ht4A0J4, BGN.class, -1782890311, -2102813238);
                if (ht4A0J5 != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J5, BGM.class, 926934164, 538115211);
                    C27520Cwc c27520Cwc = (C27520Cwc) c22378Ake.A03;
                    FbUserSession fbUserSession4 = (FbUserSession) c22378Ake.A01;
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V != null) {
                            AbstractC22360AkL.A1B(c27520Cwc.A01, fbUserSession4);
                            HT4 ht4A0J6 = C18N.A0J(ht4A0V, BGK.class, 767422259, -1631375003);
                            if (ht4A0J6 != null) {
                                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V, BGL.class, -1884266413, -1336249116);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x2);
                                Iterator it2 = immutableListA0x2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                        boolean booleanValue = AbstractC22355AkG.A1Z(fbUserSession4, ht4A0J6.A0m()) ? true : ht4A0V2.getBooleanValue(1240610283);
                                        String strA0m3 = ht4A0V2.A0m();
                                        if (strA0m3 != null) {
                                            arrayListA1R.add(new BT0(strA0m3, booleanValue, 4));
                                        }
                                    } else {
                                        String strA0m4 = ht4A0J6.A0m();
                                        if (strA0m4 != null && (strA0l2 = ht4A0J6.A0l()) != null && (strA0t2 = ht4A0J6.A0t(1837164432)) != null) {
                                            btm = new BTM(strA0m4, strA0l2, strA0t2, arrayListA1R);
                                        }
                                    }
                                }
                                btm = null;
                                if (btm == null) {
                                    arrayListA0t.add(btm);
                                }
                            } else {
                                btm = null;
                                if (btm == null) {
                                }
                            }
                        }
                    }
                }
                ht4A0J2 = C18N.A0J(ht4A0J4, BGJ.class, 1968590782, -1130745579);
                arrayList = arrayListA0t;
                if (ht4A0J2 == null) {
                }
                if (ht4A0J4 != null) {
                    strA0m = null;
                    if (ht4A0J4 == null) {
                        treeJNIA0L2 = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                        if (treeJNIA0L2 == null) {
                        }
                        intValue = ht4A0J4.getIntValue(-2077151615);
                        TreeJNI treeJNIA0L322 = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                        if (treeJNIA0L322 != null) {
                        }
                        treeJNIA0L = ht4A0J4.A0L(-459573593, BGO.class, 5047990);
                        if (treeJNIA0L != null) {
                        }
                    }
                }
                if (list == null) {
                }
                BRG brg222 = new BRG();
                brg222.A05 = strA0l;
                brg222.A04 = strA0m;
                brg222.A02 = boolA0n;
                brg222.A00 = intValue;
                brg222.A03 = boolA0q;
                brg222.A01 = boolA0n2;
                brg222.A06 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new BTS(23, brg222, strA0t);
            case 32:
                C0AY c0ay3 = C0AY.A02;
                int i9 = c22378Ake.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return obj;
                }
                C0AX.A01(objA02);
                MessengerStoryCreationUseCase messengerStoryCreationUseCase = (MessengerStoryCreationUseCase) c22378Ake.A03;
                BTQ btq = (BTQ) c22378Ake.A02;
                FbUserSession fbUserSession5 = (FbUserSession) btq.A01;
                C33338Fnt c33338Fnt = (C33338Fnt) c22378Ake.A01;
                c22378Ake.A00 = 1;
                objA00 = MessengerStoryCreationUseCase.A00(fbUserSession5, btq, messengerStoryCreationUseCase, c33338Fnt, c22378Ake);
                return objA00 == c0ay3 ? c0ay3 : objA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                objA002 = C0AY.A02;
                int i10 = c22378Ake.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                IFB ifb = (IFB) ((C25686C4b) c22378Ake.A03).A01.getValue();
                if (ifb != null && (str = ifb.A04) != null) {
                    InterfaceC17500kW interfaceC17500kWA00 = ((C27520Cwc) C273418w.A0D(((C25686C4b) c22378Ake.A03).A00)).A00((Context) c22378Ake.A01, (FbUserSession) c22378Ake.A02, str, null, false);
                    C22412AlC c22412AlCA00 = C22412AlC.A00(c22378Ake.A03, 116);
                    c22378Ake.A00 = 1;
                    objCollect2 = interfaceC17500kWA00.collect(c22412AlCA00, c22378Ake);
                    break;
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay4 = C0AY.A02;
                int i11 = c22378Ake.A00;
                if (i11 == 0) {
                    C0AX.A01(objA02);
                    c4d0 = (C4D0) c22378Ake.A01;
                    c25694C4p = (C25694C4p) c22378Ake.A03;
                    AISuggestedPromptsFetcher aISuggestedPromptsFetcher = AISuggestedPromptsFetcher.A00;
                    FbUserSession fbUserSession6 = c25694C4p.A01;
                    C273418w.A0G(c25694C4p.A02);
                    int iA08 = C18N.A08(C1CO.A0A(((C25694C4p) c22378Ake.A03).A01), 36602527346596123L);
                    Integer num2 = ((C25694C4p) c22378Ake.A03).A0C.A05;
                    if (num2 == null) {
                        num2 = C0RG.A0C;
                    }
                    c22378Ake.A01 = c4d0;
                    c22378Ake.A02 = c25694C4p;
                    c22378Ake.A00 = 1;
                    objA02 = aISuggestedPromptsFetcher.A00(fbUserSession6, num2, c22378Ake, iA08);
                    if (objA02 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c25694C4p = (C25694C4p) c22378Ake.A02;
                    c4d0 = (C4D0) c22378Ake.A01;
                    C0AX.A01(objA02);
                }
                c25694C4p.A0H = (List) objA02;
                AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22589Ao8(c22378Ake.A03, null, 17), c4d0, 2);
                C25W.A02(new AIBotSuggestedPromptsQueryEnd(((C25694C4p) c22378Ake.A03).A08));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay5 = C0AY.A02;
                int i12 = c22378Ake.A00;
                if (i12 == 0) {
                    C0AX.A01(objA02);
                    MetaAiRepository metaAiRepository = (MetaAiRepository) c22378Ake.A03;
                    MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) c22378Ake.A02;
                    Context context = (Context) c22378Ake.A01;
                    c22378Ake.A00 = 1;
                    objA02 = metaAiRepository.A02(context, mailboxThreadSourceKey, c22378Ake);
                    if (objA02 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                MetaAiRepository metaAiRepository2 = (MetaAiRepository) c22378Ake.A03;
                Uri uri2 = ((ThreadThemeInfo) objA02).A0W;
                if (uri2 != null) {
                    ((InterfaceC164697mc) C273418w.A0D(metaAiRepository2.A03)).CiJ(uri2, null, CallerContext.A0B("MetaAiViewModel"), "appjob");
                }
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                int i13 = c22378Ake.A00;
                if (i13 == 0) {
                    C0AX.A01(objA02);
                    c23153Ay5 = (C23153Ay5) c22378Ake.A03;
                    InterfaceC17470kT interfaceC17470kT2 = c23153Ay5.A05;
                    interfaceC17470kT = interfaceC17470kT2;
                    String str3 = c23153Ay5.A04;
                    c22378Ake.A01 = interfaceC17470kT2;
                    c22378Ake.A02 = c23153Ay5;
                    c22378Ake.A00 = 1;
                    objA02 = AbstractC42681u7.A00(c22378Ake, AbstractC22353AkE.A14(), new C22550AnU(c23153Ay5, str3, null, 33));
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                        return C0Es.A00;
                    }
                    c23153Ay5 = (C23153Ay5) c22378Ake.A02;
                    interfaceC17470kT = (InterfaceC12030Wt) c22378Ake.A01;
                    C0AX.A01(objA02);
                }
                C25780CCs c25780CCs = (C25780CCs) objA02;
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Bundle bundle = c23153Ay5.A00;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Iterator<String> it3 = setKeySet.iterator();
                    while (it3.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it3);
                        String string = bundle.getString(strA0h);
                        if (string != null) {
                            AbstractC22356AkH.A1V(strA0h, string, arrayListA0t3);
                        }
                    }
                }
                if (c25780CCs == null) {
                    bqx = C23153Ay5.A00(arrayListA0t3);
                } else {
                    Integer nullableInteger = c25780CCs.mResultSet.getNullableInteger(0, 5);
                    if (nullableInteger != null) {
                        AbstractC22356AkH.A1V("messageEphemeralityStatus", String.valueOf(nullableInteger.intValue()), arrayListA0t3);
                    }
                    String strA0x = AbstractC22357AkI.A0x(c25780CCs, 0);
                    if (strA0x != null) {
                        try {
                            strA0x = new JSONObject(strA0x).toString(2);
                        } catch (JSONException unused) {
                        }
                        if (strA0x != null) {
                            AbstractC22356AkH.A1V("readonlyMetadataDataclass", strA0x, arrayListA0t3);
                        }
                    }
                    String string2 = c25780CCs.mResultSet.getString(0, 27);
                    if (string2 != null) {
                        try {
                            string2 = new JSONObject(string2).toString(2);
                        } catch (JSONException unused2) {
                        }
                        if (string2 != null) {
                            AbstractC22356AkH.A1V("xmaDataclass", string2, arrayListA0t3);
                        }
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("threadId=");
                    sbA0k.append(AbstractC22353AkE.A06(c25780CCs));
                    sbA0k.append(", isCutoverMessage=");
                    sbA0k.append(c25780CCs.mResultSet.getBoolean(0, 30));
                    String string3 = sbA0k.toString();
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append(AbstractC165597oP.A00(664));
                    sbA0k2.append(c25780CCs.mResultSet.getString(0, 31));
                    sbA0k2.append(", messageContentType=");
                    sbA0k2.append(c25780CCs.mResultSet.getNullableInteger(0, 2));
                    sbA0k2.append(AbstractC93724aA.A00(540));
                    sbA0k2.append(AbstractC22357AkI.A02(c25780CCs, 0));
                    sbA0k2.append(", authoritativeTsMs=");
                    sbA0k2.append(c25780CCs.mResultSet.getNullableLong(0, 1));
                    sbA0k2.append(", deleteAuthoritativeTsMs=");
                    sbA0k2.append(c25780CCs.mResultSet.getNullableLong(0, 6));
                    sbA0k2.append(", expireAuthoritativeTsMs=");
                    sbA0k2.append(AbstractC22357AkI.A0h(c25780CCs, 0));
                    sbA0k2.append(", ephemeralDurationInSec=");
                    String strA0b = AnonymousClass001.A0b(c25780CCs.mResultSet.getNullableInteger(0, 7), sbA0k2);
                    Long nullableLong = c25780CCs.mResultSet.getNullableLong(0, 4);
                    String string4 = c25780CCs.mResultSet.getString(0, 13);
                    C24750yX.A0C(string4);
                    String strA0y = AbstractC22357AkI.A0y(c25780CCs, 0);
                    Long nullableLong2 = c25780CCs.mResultSet.getNullableLong(0, 15);
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("status=");
                    sbA0k3.append(c25780CCs.mResultSet.getNullableInteger(0, 9));
                    sbA0k3.append(", statusCount=");
                    sbA0k3.append(c25780CCs.mResultSet.getNullableInteger(0, 10));
                    sbA0k3.append(", isPlayable=");
                    String strA0b2 = AnonymousClass001.A0b(c25780CCs.mResultSet.getNullableBoolean(0, 11), sbA0k3);
                    String string5 = c25780CCs.mResultSet.getString(0, 19);
                    String string6 = c25780CCs.mResultSet.getString(0, 19);
                    if (string5 != null) {
                        uriA01 = Uri.parse(string6);
                        iA02 = AbstractC22361AkM.A02(c25780CCs.mResultSet, 23);
                        iA022 = AbstractC22361AkM.A02(c25780CCs.mResultSet, 22);
                        strA02 = C23153Ay5.A02(c25780CCs, null, null, c25780CCs.mResultSet.getNullableLong(0, 18), null, false);
                    } else {
                        c23928BRf = null;
                        c23928BRf = null;
                        if (string6 != null || (AbstractC22357AkI.A10(c25780CCs, 0) != null && c25780CCs.mResultSet.getString(0, 29) != null)) {
                            C27603CyQ c27603CyQ = c23153Ay5.A01;
                            String strA10 = AbstractC22357AkI.A10(c25780CCs, 0);
                            if (strA10 == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            long j = Long.parseLong(strA10);
                            String string7 = c25780CCs.mResultSet.getString(0, 29);
                            if (string7 == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            C23949BSm c23949BSmA01 = c27603CyQ.A01(string7, c25780CCs.mResultSet.getString(0, 28), j);
                            String str4 = c23949BSmA01.A01;
                            String str5 = c23949BSmA01.A02;
                            Integer num3 = (Integer) c23949BSmA01.A00;
                            boolean z = c23949BSmA01.A03;
                            Long lValueOf = null;
                            if (str4 != null && (path = Uri.parse(str4).getPath()) != null) {
                                lValueOf = Long.valueOf(AnonymousClass001.A0G(path).length());
                            }
                            Integer numA022 = str4 != null ? c27603CyQ.A02(str4) : null;
                            C123075qq c123075qq = c23153Ay5.A03;
                            String strA102 = AbstractC22357AkI.A10(c25780CCs, 0);
                            Long lA0c = strA102 != null ? C18O.A0c(strA102) : null;
                            String string8 = c25780CCs.mResultSet.getString(0, 29);
                            uriA01 = (lA0c == null || string8 == null) ? str4 != null ? Uri.parse(str4) : null : c123075qq.A01(null, string8, null, lA0c.longValue());
                            iA02 = AbstractC22361AkM.A02(c25780CCs.mResultSet, 23);
                            iA022 = AbstractC22361AkM.A02(c25780CCs.mResultSet, 22);
                            strA02 = C23153Ay5.A02(c25780CCs, numA022, num3, lValueOf, str5, z);
                        }
                        if (c25780CCs.mResultSet.getString(0, 20) == null) {
                            c23928BRf2 = new C23928BRf(Uri.parse(AbstractC93734aB.A16(c25780CCs, 0, 20)), C23153Ay5.A02(c25780CCs, null, null, c25780CCs.mResultSet.getNullableLong(0, 18), null, false), C17700kr.A00, AbstractC22361AkM.A02(c25780CCs.mResultSet, 25), AbstractC22361AkM.A02(c25780CCs.mResultSet, 24));
                        } else {
                            c23928BRf2 = null;
                            Uri uriA012 = null;
                            c23928BRf2 = null;
                            if (AbstractC22357AkI.A10(c25780CCs, 0) != null && c25780CCs.mResultSet.getString(0, 29) != null) {
                                C27603CyQ c27603CyQ2 = c23153Ay5.A01;
                                String strA103 = AbstractC22357AkI.A10(c25780CCs, 0);
                                if (strA103 == null) {
                                    throw AnonymousClass001.A0L("Required value was null.");
                                }
                                long j2 = Long.parseLong(strA103);
                                String string9 = c25780CCs.mResultSet.getString(0, 28);
                                if (string9 == null) {
                                    throw AnonymousClass001.A0L("Required value was null.");
                                }
                                C23949BSm c23949BSmA012 = c27603CyQ2.A01(string9, null, j2);
                                String str6 = c23949BSmA012.A01;
                                String str7 = c23949BSmA012.A02;
                                Integer num4 = (Integer) c23949BSmA012.A00;
                                boolean z2 = c23949BSmA012.A03;
                                if (str6 != null) {
                                    numA02 = c27603CyQ2.A02(str6);
                                    File fileA0G = AnonymousClass001.A0G(C0C4.A04(str6).getPath());
                                    if (fileA0G.exists()) {
                                        C2LK c2lk = new C2LK((C2DU) C273418w.A0D(c27603CyQ2.A01));
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0G));
                                        int length = (int) fileA0G.length();
                                        byte[] bArr = new byte[length];
                                        bufferedInputStream.read(bArr, 0, length);
                                        bufferedInputStream.close();
                                        int length2 = (int) fileA0G.length();
                                        int i14 = length2 / 10;
                                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                        C066307b c066307b = new C066307b(1, 10);
                                        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307b);
                                        Iterator it4 = c066307b.iterator();
                                        while (it4.hasNext()) {
                                            AbstractC22360AkL.A1T(Integer.valueOf(AbstractC22352AkD.A03(it4) * i14), arrayListA0t4, arrayListA1S);
                                        }
                                        if (length2 > i14 * 10) {
                                            AnonymousClass001.A1J(arrayListA0t4, length2);
                                        }
                                        A0t = AnonymousClass001.A0t();
                                        Iterator it5 = arrayListA0t4.iterator();
                                        while (it5.hasNext()) {
                                            C03R c03rA00 = C27603CyQ.A00(c2lk, c27603CyQ2, bArr, C18P.A08(it5));
                                            if (c03rA00 != null) {
                                                int iA04 = AbstractC22357AkI.A04(c03rA00);
                                                int iA042 = AbstractC22356AkH.A04(c03rA00);
                                                byte[] bArrA0Q = C14O.A0Q(bArr, 0, iA042);
                                                File fileA08 = ((L9S) C273418w.A0D(c27603CyQ2.A04)).A08(C0RG.A00, "msg_debug_menu", "jpg");
                                                if (fileA08 != null) {
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                                                        try {
                                                            fileOutputStream.write(bArrA0Q);
                                                            fileOutputStream.close();
                                                            A0t.add(new C0MK(Integer.valueOf(iA04), Integer.valueOf(iA042), fileA08));
                                                        } finally {
                                                            try {
                                                                break;
                                                            } catch (Throwable th3) {
                                                            }
                                                        }
                                                    } catch (IOException e) {
                                                        C18960nH.A0H("LoadAttachmentEnvironmentImpl", "Failed to write file", e);
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else {
                                        A0t = C17700kr.A00;
                                    }
                                    listA1R = AnonymousClass177.A1R(A0t);
                                    for (C0MK c0mk : A0t) {
                                        AbstractC22356AkH.A1V(AbstractC10760Rg.A0F(AnonymousClass001.A01(c0mk.first), "Scan: ", ", fileSize: ", C23153Ay5.A01(AnonymousClass001.A01(c0mk.second))), c0mk.third, listA1R);
                                    }
                                } else {
                                    numA02 = null;
                                    listA1R = C17700kr.A00;
                                }
                                Long lValueOf2 = null;
                                if (str6 != null && (path2 = Uri.parse(str6).getPath()) != null) {
                                    lValueOf2 = Long.valueOf(AnonymousClass001.A0G(path2).length());
                                }
                                C123075qq c123075qq2 = c23153Ay5.A03;
                                String strA104 = AbstractC22357AkI.A10(c25780CCs, 0);
                                Long lA0c2 = strA104 != null ? C18O.A0c(strA104) : null;
                                String string10 = c25780CCs.mResultSet.getString(0, 28);
                                if (lA0c2 != null && string10 != null) {
                                    uriA012 = c123075qq2.A01(null, string10, null, lA0c2.longValue());
                                } else if (str6 != null) {
                                    uriA012 = Uri.parse(str6);
                                }
                                c23928BRf2 = new C23928BRf(uriA012, C23153Ay5.A02(c25780CCs, numA02, num4, lValueOf2, str7, z2), listA1R, AbstractC22361AkM.A02(c25780CCs.mResultSet, 25), AbstractC22361AkM.A02(c25780CCs.mResultSet, 24));
                            }
                        }
                        C18P.A1I(string3, strA0b);
                        bqx = new BQX();
                        bqx.A07 = string3;
                        bqx.A04 = strA0b;
                        bqx.A03 = nullableLong;
                        bqx.A06 = string4;
                        bqx.A05 = strA0y;
                        bqx.A02 = nullableLong2;
                        bqx.A08 = strA0b2;
                        bqx.A01 = c23928BRf;
                        bqx.A00 = c23928BRf2;
                        bqx.A09 = arrayListA0t3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    c23928BRf = new C23928BRf(uriA01, strA02, C17700kr.A00, iA02, iA022);
                    if (c25780CCs.mResultSet.getString(0, 20) == null) {
                    }
                    C18P.A1I(string3, strA0b);
                    bqx = new BQX();
                    bqx.A07 = string3;
                    bqx.A04 = strA0b;
                    bqx.A03 = nullableLong;
                    bqx.A06 = string4;
                    bqx.A05 = strA0y;
                    bqx.A02 = nullableLong2;
                    bqx.A08 = strA0b2;
                    bqx.A01 = c23928BRf;
                    bqx.A00 = c23928BRf2;
                    bqx.A09 = arrayListA0t3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c22378Ake.A01 = null;
                c22378Ake.A02 = null;
                c22378Ake.A00 = 2;
                objCollect = interfaceC17470kT.emit(bqx, c22378Ake);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                objA00 = C0AY.A02;
                int i15 = c22378Ake.A00;
                i3 = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return obj;
                }
                C0AX.A01(objA02);
                F88 f88 = (F88) c22378Ake.A01;
                Db1 db1 = (Db1) c22378Ake.A03;
                mailboxFutureImplA01 = f88.A01((MailboxMSGOrcaPinnedMessages$LoadViewDataOptions) c22378Ake.A02, String.valueOf(db1.A01), 4096, db1.A00, true, false, false);
                c22378Ake.A00 = i3;
                objA002 = C2C2.A00(mailboxFutureImplA01, c22378Ake);
                if (objA002 == objA00) {
                    return objA002;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                objA00 = C0AY.A02;
                int i16 = c22378Ake.A00;
                i3 = 1;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return obj;
                }
                C0AX.A01(objA02);
                F88 f882 = (F88) c22378Ake.A01;
                C28455Db3 c28455Db3 = (C28455Db3) c22378Ake.A03;
                mailboxFutureImplA01 = f882.A01((MailboxMSGOrcaPinnedMessages$LoadViewDataOptions) c22378Ake.A02, String.valueOf(c28455Db3.A02), 0, c28455Db3.A01, false, true, false);
                c22378Ake.A00 = i3;
                objA002 = C2C2.A00(mailboxFutureImplA01, c22378Ake);
                if (objA002 == objA00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i17 = c22378Ake.A00;
                i2 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                interfaceC30139E9z = ((B6D) c22378Ake.A03).pinnedMessageRepository;
                if (interfaceC30139E9z != null) {
                    C24750yX.A0O("pinnedMessageRepository");
                    throw C0RU.createAndThrow();
                }
                E90 e90 = (E90) c22378Ake.A01;
                FbUserSession fbUserSession7 = (FbUserSession) c22378Ake.A02;
                c22378Ake.A00 = i2;
                objCollect = interfaceC30139E9z.APB(fbUserSession7, e90, c22378Ake);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (c22378Ake.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                InterfaceC30045E6i interfaceC30045E6i = (InterfaceC30045E6i) c22378Ake.A03;
                if (interfaceC30045E6i instanceof C23972BVl) {
                    C23972BVl c23972BVl = (C23972BVl) interfaceC30045E6i;
                    ((Function2) c22378Ake.A02).invoke(c23972BVl.A00, c23972BVl.A01);
                } else {
                    if (!(interfaceC30045E6i instanceof BVm)) {
                        throw C18N.A16();
                    }
                    BVm bVm = (BVm) interfaceC30045E6i;
                    ((Function3) c22378Ake.A01).invoke(bVm.A01, bVm.A00, bVm.A02);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay6 = C0AY.A02;
                int i18 = c22378Ake.A00;
                try {
                    if (i18 == 0) {
                        C0AX.A01(objA02);
                        SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A06(((TravelFolderClickHandlerImplementation) c22378Ake.A03).A01, 16586)).A06((C84793wt) c22378Ake.A02);
                        c22378Ake.A00 = 1;
                        objA02 = C5L7.A00(settableFutureA06, c22378Ake);
                        if (objA02 == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        if (i18 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                    }
                    GraphQLResult graphQLResult = (GraphQLResult) objA02;
                    String strA0t5 = (graphQLResult == null || (c23689BHy = (C23689BHy) ((AbstractC1519679d) graphQLResult).A03) == null) ? null : c23689BHy.A0t(2119255706);
                    if (strA0t5 != null) {
                        C0BN c0bn = (C0BN) c22378Ake.A01;
                        TravelFolderClickHandlerImplementation travelFolderClickHandlerImplementation = (TravelFolderClickHandlerImplementation) c22378Ake.A03;
                        c0bn.element = TravelFolderClickHandlerImplementation.A00(travelFolderClickHandlerImplementation.A00, travelFolderClickHandlerImplementation, strA0t5);
                    }
                } catch (Throwable th4) {
                    C78343kV.A03.A06("TravelFolderClickHandlerImpl", "Error fetching launch url from server", th4);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay7 = C0AY.A02;
                int i19 = c22378Ake.A00;
                try {
                    if (i19 == 0) {
                        C0AX.A01(objA02);
                        SettableFuture settableFutureA062 = C1O9.A02((FbUserSession) c22378Ake.A01).A06((C84793wt) c22378Ake.A02);
                        c22378Ake.A00 = 1;
                        objA02 = C5L7.A00(settableFutureA062, c22378Ake);
                        if (objA02 == c0ay7) {
                            return c0ay7;
                        }
                    } else {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                    }
                    GraphQLResult graphQLResult2 = (GraphQLResult) objA02;
                    TravelDrawerFolderImplementation travelDrawerFolderImplementation = (TravelDrawerFolderImplementation) c22378Ake.A03;
                    C24750yX.A0F(graphQLResult2);
                    List listA002 = TravelDrawerFolderImplementation.A00(graphQLResult2, travelDrawerFolderImplementation);
                    TravelDrawerFolderImplementation travelDrawerFolderImplementation2 = (TravelDrawerFolderImplementation) c22378Ake.A03;
                    travelDrawerFolderImplementation2.A01 = listA002;
                    travelDrawerFolderImplementation2.A00 = C0RG.A01;
                    ((AbstractC140106h3) travelDrawerFolderImplementation2.A03.A00).A1a();
                } catch (Throwable th5) {
                    C78343kV.A03.A06("TravelDrawerFolderImpl", "Error fetching oculus entitlement data from server", th5);
                }
                return C0Es.A00;
            case 44:
                C0AY c0ay8 = C0AY.A02;
                int i20 = c22378Ake.A00;
                if (i20 == 0) {
                    C0AX.A01(objA02);
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    UserKey userKey = (UserKey) c22378Ake.A02;
                    c1cpA0g.A01(userKey.type, userKey.f3830id);
                    User user = new User(c1cpA0g);
                    AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                    C22380Akg c22380Akg = new C22380Akg(user, c22378Ake.A03, (InterfaceC09350Kg) null, 37);
                    c22378Ake.A00 = 1;
                    objA02 = AbstractC42681u7.A00(c22378Ake, abstractC63382trA14, c22380Akg);
                    if (objA02 == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                DAH.A01((ThreadKey) objA02, (DAH) c22378Ake.A03, (CLL) c22378Ake.A01);
                return C0Es.A00;
            case 45:
                if (c22378Ake.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BT9 bt9 = (BT9) c22378Ake.A02;
                if (bt9 != null) {
                    C5K c5k = (C5K) c22378Ake.A03;
                    Integer num5 = (Integer) bt9.A01;
                    String string11 = (num5 == null || num5.intValue() == 0 || !AbstractC22360AkL.A1W(((D96) c5k).A02.A00)) ? AbstractC93744aC.A06(c5k.A05).getString(2132030306) : AbstractC93744aC.A0l(AbstractC93744aC.A06(c5k.A05), num5, 2132030307);
                    C24750yX.A0F(string11);
                    BTJ btj = new BTJ(CLL.A02, (CharSequence) string11, true);
                    C0WC c0wc2 = ((D96) c5k).A04;
                    BSb bSbA00 = BTS.A00(c0wc2);
                    C24750yX.A0G(bSbA00, 1);
                    AbstractC22356AkH.A1U(c0wc2, new BTS(btj, bSbA00));
                    C5K c5k2 = (C5K) c22378Ake.A03;
                    C0M4 c0m4 = ((D96) c5k2).A02.A00;
                    boolean zA1W = AbstractC22360AkL.A1W(c0m4);
                    if (zA1W) {
                        Map map2 = (Map) bt9.A00;
                        if (map2 == null) {
                            bSb = new BSb(null, null, C17700kr.A00, 2044, true, false, false, false, false);
                        } else {
                            c5k2.A07 = map2;
                            Collection collectionValues = map2.values();
                            if (collectionValues != null) {
                                arrayListA0t2 = AnonymousClass001.A0t();
                                Iterator it6 = collectionValues.iterator();
                                while (it6.hasNext()) {
                                    C23848BOb c23848BObA0w3 = ((C23849BOc) it6.next()).A0w();
                                    if (c23848BObA0w3 != null) {
                                        C23847BOa c23847BOaA0w2 = c23848BObA0w3.A0w();
                                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(c23848BObA0w3, BI5.class, 1901451744, 120188281, -901847266);
                                        if (c23847BOaA0w2 != null) {
                                            String strA0m5 = c23847BOaA0w2.A0m();
                                            if (strA0m5 != null && !strA0m5.equals(((FbUserSessionImpl) c5k2.A02).A02) && (strA0l3 = c23847BOaA0w2.A0l()) != null && !AbstractC29281Ij.A09(strA0l3)) {
                                                UserKey userKeyA0a = C18N.A0a(strA0m5);
                                                HT4 ht4A0J7 = C18N.A0J(c23847BOaA0w2, BI4.class, 1494191133, 1901965289);
                                                String strA0t6 = ht4A0J7 != null ? ht4A0J7.A0t(1837164432) : null;
                                                HT4 ht4A0J8 = C18N.A0J(c23847BOaA0w2, BI4.class, 1494191133, 1901965289);
                                                if (ht4A0J8 == null || (enumC25978CLy = (EnumC25978CLy) ht4A0J8.A0h(EnumC25978CLy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -915483449)) == null) {
                                                    num = C0RG.A0C;
                                                    BQ3 bq3 = new BQ3();
                                                    bq3.A01 = strA0t6;
                                                    bq3.A03 = null;
                                                    bq3.A02 = null;
                                                    bq3.A00 = num;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    int iIntValue = num.intValue();
                                                    Integer num6 = iIntValue == 0 ? iIntValue != 1 ? C0RG.A00 : C0RG.A01 : C0RG.A0C;
                                                    Map map3 = c5k2.A07;
                                                    HT4 ht4A0J9 = (map3 != null || (c23849BOc = (C23849BOc) map3.get(strA0m5)) == null || (c23848BObA0w = c23849BOc.A0w()) == null || (c23847BOaA0w = c23848BObA0w.A0w()) == null || (ht4A0K = AbstractC165647oU.A0K(c23847BOaA0w, BIJ.class, 1172569888, 740550984)) == null) ? null : C18N.A0J(ht4A0K, BII.class, 1568505326, -421286453);
                                                    CWn cWn = (CWn) C273418w.A0D(((D96) c5k2).A03);
                                                    C24750yX.A0F(userKeyA0a);
                                                    BI3 bi3A0w = c23847BOaA0w2.A0w();
                                                    EnumC25977CLx enumC25977CLxA012 = bi3A0w == null ? D96.A01(bi3A0w) : null;
                                                    String strA0t7 = c23847BOaA0w2.A0t(715085077);
                                                    BI3 bi3A0w2 = c23847BOaA0w2.A0w();
                                                    c51332OxA00 = cWn.A00(enumC25977CLxA012, userKeyA0a, num6, (bi3A0w2 != null || (strA0t3 = bi3A0w2.A0t(-223172897)) == null) ? null : C18O.A0c(strA0t3), strA0t7, zA1W);
                                                    if (c51332OxA00 != null) {
                                                        BI3 bi3A0w3 = c23847BOaA0w2.A0w();
                                                        if (bi3A0w3 == null || (enumC25977CLxA01 = D96.A01(bi3A0w3)) == null) {
                                                            enumC81763qp = EnumC81763qp.OFFLINE;
                                                            String strA0k2 = ht4A0J9 == null ? ht4A0J9.A0k() : null;
                                                            String strA0t8 = ht4A0J9 == null ? ht4A0J9.A0t(3575610) : null;
                                                            Double dValueOf = Double.valueOf(c23847BOaA0w2.getDoubleValue(-1716261559));
                                                            C24750yX.A0G(userKeyA0a, 1);
                                                            C23976BVw c23976BVwA02 = D96.A02(userKeyA0a, c51332OxA00, strA0l3, strA0k2, strA0t8);
                                                            c23976BVwA02.A01 = bq3;
                                                            c23976BVwA02.A00 = enumC81763qp;
                                                            c23976BVwA02.A06 = dValueOf;
                                                            c23976BVw = c23976BVwA02;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            arrayListA0t2.add(c23976BVw);
                                                        } else {
                                                            int iOrdinal = enumC25977CLxA01.ordinal();
                                                            if (iOrdinal == 1) {
                                                                enumC81763qp = EnumC81763qp.ACTIVE_NOW;
                                                            } else if (iOrdinal == 4) {
                                                                enumC81763qp = EnumC81763qp.RECENTLY_ACTIVE;
                                                            }
                                                            if (ht4A0J9 == null) {
                                                            }
                                                            if (ht4A0J9 == null) {
                                                            }
                                                            Double dValueOf2 = Double.valueOf(c23847BOaA0w2.getDoubleValue(-1716261559));
                                                            C24750yX.A0G(userKeyA0a, 1);
                                                            C23976BVw c23976BVwA022 = D96.A02(userKeyA0a, c51332OxA00, strA0l3, strA0k2, strA0t8);
                                                            c23976BVwA022.A01 = bq3;
                                                            c23976BVwA022.A00 = enumC81763qp;
                                                            c23976BVwA022.A06 = dValueOf2;
                                                            c23976BVw = c23976BVwA022;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            arrayListA0t2.add(c23976BVw);
                                                        }
                                                    }
                                                } else {
                                                    int iOrdinal2 = enumC25978CLy.ordinal();
                                                    if (iOrdinal2 == 2) {
                                                        num = C0RG.A00;
                                                    } else if (iOrdinal2 == 3) {
                                                        num = C0RG.A01;
                                                    }
                                                    BQ3 bq32 = new BQ3();
                                                    bq32.A01 = strA0t6;
                                                    bq32.A03 = null;
                                                    bq32.A02 = null;
                                                    bq32.A00 = num;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    int iIntValue2 = num.intValue();
                                                    if (iIntValue2 == 0) {
                                                    }
                                                    Map map32 = c5k2.A07;
                                                    if (map32 != null) {
                                                        CWn cWn2 = (CWn) C273418w.A0D(((D96) c5k2).A03);
                                                        C24750yX.A0F(userKeyA0a);
                                                        BI3 bi3A0w4 = c23847BOaA0w2.A0w();
                                                        if (bi3A0w4 == null) {
                                                        }
                                                        String strA0t72 = c23847BOaA0w2.A0t(715085077);
                                                        BI3 bi3A0w22 = c23847BOaA0w2.A0w();
                                                        if (bi3A0w22 != null) {
                                                            c51332OxA00 = cWn2.A00(enumC25977CLxA012, userKeyA0a, num6, (bi3A0w22 != null || (strA0t3 = bi3A0w22.A0t(-223172897)) == null) ? null : C18O.A0c(strA0t3), strA0t72, zA1W);
                                                            if (c51332OxA00 != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (ht4A0O2 != null && (strA0m2 = ht4A0O2.A0m()) != null) {
                                            String strValueOf = String.valueOf(ht4A0O2.A0l());
                                            if (!AbstractC29281Ij.A09(strValueOf)) {
                                                ThreadKey threadKeyA0A = ThreadKey.A0A(Long.parseLong(strA0m2));
                                                Map map4 = c5k2.A07;
                                                HT4 ht4A0J10 = (map4 == null || (c23849BOc2 = (C23849BOc) map4.get(strA0m2)) == null || (c23848BObA0w2 = c23849BOc2.A0w()) == null || (ht4A0O = AbstractC22353AkE.A0O(c23848BObA0w2, BI5.class, 1901451744, 120188281, -901847266)) == null || (ht4A0K2 = AbstractC165647oU.A0K(ht4A0O, BIJ.class, 1172569888, 740550984)) == null) ? null : C18N.A0J(ht4A0K2, BII.class, 1568505326, -421286453);
                                                CWn cWn3 = (CWn) C273418w.A0D(((D96) c5k2).A03);
                                                ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0O2, -705627768);
                                                C51332Ox c51332OxA0E = null;
                                                if (immutableListA0R.size() == 1) {
                                                    try {
                                                        uriA04 = C0C4.A04(C18N.A0w(immutableListA0R, 0));
                                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                                    }
                                                    if (uriA04 != null) {
                                                        c51332OxA0E = ((C36571hz) C273418w.A0D(cWn3.A02)).A0E(uriA04, EnumC51172Oe.A01);
                                                        if (c51332OxA0E != null) {
                                                            if (ht4A0J10 != null) {
                                                                strA0k = ht4A0J10.A0k();
                                                                strA0t4 = ht4A0J10.A0t(3575610);
                                                            } else {
                                                                strA0k = null;
                                                                strA0t4 = null;
                                                            }
                                                            EnumC81763qp enumC81763qp2 = EnumC81763qp.ACTIVE_NOW;
                                                            Double dValueOf3 = Double.valueOf(ht4A0O2.getDoubleValue(-1716261559));
                                                            C24750yX.A0G(strValueOf, 2);
                                                            ?? bVv = new BVv();
                                                            bVv.A01 = threadKeyA0A;
                                                            bVv.A04 = strValueOf;
                                                            bVv.A03 = strA0k;
                                                            bVv.A06 = strA0t4;
                                                            bVv.A02 = c51332OxA0E;
                                                            bVv.A00 = enumC81763qp2;
                                                            bVv.A05 = dValueOf3;
                                                            c23976BVw = bVv;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            arrayListA0t2.add(c23976BVw);
                                                        }
                                                    }
                                                } else if (immutableListA0R.size() >= 2 && (uriA042 = C0C4.A04(C18N.A0w(immutableListA0R, 0))) != null && (uriA043 = C0C4.A04(C18N.A0w(immutableListA0R, 1))) != null) {
                                                    C36571hz c36571hz = (C36571hz) C273418w.A0D(cWn3.A02);
                                                    EnumC51172Oe enumC51172Oe = EnumC51172Oe.A01;
                                                    C51162Od c51162OdA03 = C36571hz.A03(c36571hz);
                                                    c51162OdA03.A01(enumC51172Oe);
                                                    ImmutableList immutableListM412of = ImmutableList.m412of((Object) uriA042, (Object) uriA043);
                                                    C24750yX.A0G(immutableListM412of, 0);
                                                    c51162OdA03.A06 = immutableListM412of;
                                                    c51332OxA0E = c51162OdA03.A00();
                                                    if (c51332OxA0E != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                list2 = arrayListA0t2;
                            } else {
                                arrayListA0t2 = null;
                                list2 = C17700kr.A00;
                            }
                            boolean z3 = C24750yX.areEqual(bt9.A03, true) || (!C24750yX.areEqual(bt9.A02, true) && (arrayListA0t2 == null || arrayListA0t2.isEmpty()));
                            boolean z4 = false;
                            int iA03 = C18P.A03(arrayListA0t2 != null ? Integer.valueOf(arrayListA0t2.size()) : null);
                            C273418w.A0G(c5k2.A06);
                            boolean zA1W2 = AbstractC22357AkI.A1W(iA03, C18N.A1X(AbstractC93734aB.A0o(c5k2.A02, 0), 72342595184436138L) ? C18N.A08(C1CO.A03(), 72624070159828530L) : 0);
                            if (!C18N.A1X(AbstractC165617oR.A0Q(c5k2.A06), 72342595184436138L) || !C18N.A1X(C1CO.A03(), 72342595183846311L)) {
                                z4 = zA1W2;
                            } else if (zA1W2 && AbstractC22360AkL.A1W(c0m4)) {
                                z4 = true;
                            }
                            boolean z5 = bt9.A05;
                            Summary summary = (Summary) bt9.A04;
                            CWH cwh = new CWH();
                            cwh.A00 = summary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            bSb = new BSb(cwh, false, list2, 540, z3, z4, z5, false, bt9.A06);
                        }
                    } else {
                        C17700kr c17700kr = C17700kr.A00;
                        Summary summary2 = (Summary) bt9.A04;
                        CWH cwh2 = new CWH();
                        cwh2.A00 = summary2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bSb = new BSb(cwh2, true, c17700kr, 1564, false, false, false, false, false);
                    }
                    c5k2.A03(bSb);
                    if (C18O.A1Y(bt9.A02, true)) {
                        AbstractC22352AkD.A1R(c22378Ake.A01);
                    }
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i21 = c22378Ake.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C4KY c4ky = (C4KY) c22378Ake.A03;
                ((CBM) c22378Ake.A01).A00(C22463Am3.A00(c4ky, c22378Ake.A02, 61));
                c22378Ake.A00 = 1;
                objCollect = AbstractC85313yE.A00(c22378Ake, new C5U9(), c4ky);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i22 = c22378Ake.A00;
                i2 = 1;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet = (MsysPinnedMessagesListBottomSheet) c22378Ake.A03;
                CHG chg = MigBottomSheetDialogFragment.A00;
                interfaceC30139E9z = msysPinnedMessagesListBottomSheet.pinnedMessageRepository;
                if (interfaceC30139E9z != null) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i23 = c22378Ake.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                AbstractC272018e.A05(164229);
                FbUserSession fbUserSession8 = ((C24411BfM) c22378Ake.A03).A01;
                C24750yX.A0G(fbUserSession8, 1);
                C07290Ad c07290AdA12 = AbstractC22356AkH.A12(((C27788D4f) AbstractC22359AkK.A0y(fbUserSession8, 82734)).A05);
                C22376Akc c22376Akc2 = new C22376Akc(c22378Ake.A01, c22378Ake.A02, 35);
                c22378Ake.A00 = 1;
                objCollect = c07290AdA12.collect(c22376Akc2, c22378Ake);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 49:
                C0AY c0ay9 = C0AY.A02;
                int i24 = c22378Ake.A00;
                if (i24 == 0) {
                    C0AX.A01(objA02);
                    C273418w.A0G(((D3G) c22378Ake.A03).A02);
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22378Ake.A01;
                    C24750yX.A0G(anonymousClass473, 1);
                    C07290Ad c07290AdA122 = AbstractC22356AkH.A12(((C27788D4f) AbstractC22359AkK.A0y(anonymousClass473, 82734)).A05);
                    c22378Ake.A00 = 1;
                    objA02 = AbstractC12960b4.A02(c22378Ake, c07290AdA122);
                    if (objA02 == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C0X0 c0x0 = ((D3G) c22378Ake.A03).A00;
                List list4 = ((C23921BQy) objA02).A01;
                Function0 function0 = (Function0) c22378Ake.A02;
                C24750yX.A0H(list4, 1, function0);
                QuicksnapConsumptionOnboardingNuxBottomSheetFragment quicksnapConsumptionOnboardingNuxBottomSheetFragment = new QuicksnapConsumptionOnboardingNuxBottomSheetFragment();
                quicksnapConsumptionOnboardingNuxBottomSheetFragment.A00 = list4;
                quicksnapConsumptionOnboardingNuxBottomSheetFragment.A01 = function0;
                if (c0x0.A0a("QuicksnapConsumptionOnboardingNuxBottomSheetFragment") == null && !c0x0.A0B && !c0x0.A1S()) {
                    C0A7 c0a7 = new C0A7(c0x0);
                    c0a7.A0R(quicksnapConsumptionOnboardingNuxBottomSheetFragment, "QuicksnapConsumptionOnboardingNuxBottomSheetFragment");
                    c0a7.A07();
                }
                C273418w.A0G(((D3G) c22378Ake.A03).A03);
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) c22378Ake.A01;
                C24750yX.A0G(anonymousClass4732, 1);
                CX5 cx5 = (CX5) AbstractC22359AkK.A0y(anonymousClass4732, 82735);
                C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(cx5.A03)).A00("quicksnap_consumption_bottomsheet_nux");
                C18O.A1H(C273418w.A0A(cx5.A01), c28051CdA00, C18N.A05(C273418w.A0B(cx5.A01), c28051CdA00));
                return C0Es.A00;
        }
    }

    @NeverInline
    public static C22378Ake A0I(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C22378Ake(obj, obj2, interfaceC09350Kg, i, 42);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        int i2;
        C22378Ake c22378Ake;
        Object obj6;
        Object obj7;
        Object obj8;
        int i3;
        switch (this.f860$t) {
            case 0:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 0;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 1:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 1;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 2:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 2;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 3:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 3;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 4:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 4;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 5:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 5;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 6:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 6;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 7:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 7;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 8:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 8;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 9:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 9;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 10:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 10;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 11:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 11;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 12:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 12;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 13:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 13;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 14:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 14;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 15:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 15;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 16:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 16;
                c22378Ake = new C22378Ake(obj4, obj5, interfaceC09350Kg, i2, 42);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 17:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 17;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 18:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 18;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 19:
                obj8 = this.A01;
                obj6 = this.A03;
                obj7 = this.A02;
                i3 = 19;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 20:
                obj7 = this.A02;
                obj6 = this.A03;
                obj8 = this.A01;
                i3 = 20;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 21:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 21;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 22:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 22;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 23:
                return new C22378Ake(this.A01, this.A02, interfaceC09350Kg, 23);
            case 24:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 24;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 25:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 25;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 26:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 26;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 27:
                obj7 = this.A02;
                obj6 = this.A03;
                obj8 = this.A01;
                i3 = 27;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 28:
                obj7 = this.A02;
                obj6 = this.A03;
                obj8 = this.A01;
                i3 = 28;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 29:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 29;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 30:
                obj8 = this.A01;
                obj7 = this.A02;
                obj6 = this.A03;
                i3 = 30;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 31:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 31;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 32:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 32;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 33;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 34:
                C22378Ake c22378Ake2 = new C22378Ake(this.A03, interfaceC09350Kg, 34);
                c22378Ake2.A01 = obj;
                return c22378Ake2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 35;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 36:
                return new C22378Ake(this.A03, interfaceC09350Kg, 36);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj8 = this.A01;
                obj6 = this.A03;
                obj7 = this.A02;
                i3 = 37;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj8 = this.A01;
                obj6 = this.A03;
                obj7 = this.A02;
                i3 = 38;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 39;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 40;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 41;
                c22378Ake = new C22378Ake(obj4, obj5, interfaceC09350Kg, i2, 42);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj6 = this.A03;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 42;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj8 = this.A01;
                obj6 = this.A03;
                obj7 = this.A02;
                i3 = 43;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 44:
                obj7 = this.A02;
                obj6 = this.A03;
                obj8 = this.A01;
                i3 = 44;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case 45:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 45;
                c22378Ake = A0I(obj3, obj2, interfaceC09350Kg, i);
                c22378Ake.A02 = obj;
                return c22378Ake;
            case 46:
                C22378Ake c22378Ake3 = new C22378Ake(this.A01, this.A02, interfaceC09350Kg, 46);
                c22378Ake3.A03 = obj;
                return c22378Ake3;
            case 47:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 47;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 48;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
            default:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                i3 = 49;
                return new C22378Ake(obj8, obj7, obj6, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22378Ake) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f860$t;
        switch (i) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((FbSharedPreferences) this.A03).DH1((InterfaceC75403cz) this.A02, (C28051Cd) this.A01);
                break;
            case 1:
                return A04(obj, this);
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                DGL.A00((LifecycleOwner) this.A01, AbstractC22357AkI.A0U(((NuxLoadingViewData) this.A03).A0I).A04, new C29970E3l(34, this.A02, this.A03), 69);
                break;
            case 3:
                return A01(obj, this);
            case 4:
                return A0A(obj, this);
            case 5:
                return A00(obj, this);
            case 6:
                return A02(obj, this);
            case 7:
                return A09(obj, this);
            case 8:
                return A0G(obj, this);
            case 9:
                return A05(obj, this);
            case 10:
                return A03(obj, this);
            case 11:
                return A0F(obj, this);
            case 12:
                return A0E(obj, this);
            case 13:
            case 14:
                return A0B(obj, this);
            case 15:
                return A06(obj, this);
            case 16:
                C0AY c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    C4KY c4ky = (C4KY) this.A02;
                    ((MailboxObservable) this.A01).addResultCallback(C22463Am3.A00(c4ky, this.A03, 50));
                    C21742AZd c21742AZd = new C21742AZd(this.A01, 3);
                    this.A00 = 1;
                    if (AbstractC85313yE.A00(this, c21742AZd, c4ky) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    break;
                }
                break;
            case 17:
                return A0C(obj, this);
            case 18:
                return A0D(obj, this);
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Bundle bundle = (Bundle) this.A01;
                ((InterfaceC187018r0) this.A03).Ch1((View) this.A02, bundle == null ? new C209359xQ(null, null, AbstractC93724aA.A00(215)) : new C209359xQ(bundle, null, "xma_action_view_map"));
                break;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                new C113215Ss((C4GJ) AbstractC22353AkE.A0u(this.A02, 16585)).A00().addResultCallback(C22463Am3.A00(this.A01, this.A03, 55));
                break;
            case 21:
                return A08(obj, this);
            case 22:
                return A07(obj, this);
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                return A0H(obj, this, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC42681u7.A02(null, null, new C22380Akg(this.A01, this.A03, (InterfaceC09350Kg) null, 35), (C4D0) this.A02, 3);
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22378Ake(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f860$t = i;
        this.A01 = obj;
        this.A03 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22378Ake(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f860$t = i;
        this.A03 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22378Ake(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f860$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
