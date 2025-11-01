package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Alc */
/* loaded from: classes6.dex */
public final class C22438Alc extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f911$t;
    public int A00;
    public boolean A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22438Alc(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f911$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, int i, boolean z) {
        AbstractC42681u7.A02(null, null, new C22438Alc(obj, interfaceC09350Kg, i, z), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        boolean z;
        Object obj3;
        int i2;
        Object obj4;
        boolean z2;
        int i3;
        switch (this.f911$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                C22438Alc c22438Alc = new C22438Alc(obj2, interfaceC09350Kg, i);
                c22438Alc.A01 = AnonymousClass001.A1U(obj);
                return c22438Alc;
            case 1:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 1;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 2:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 2;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 3:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 3;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 4:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 4;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 5:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 5;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 6:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 6;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 7:
                obj2 = this.A02;
                i = 7;
                C22438Alc c22438Alc2 = new C22438Alc(obj2, interfaceC09350Kg, i);
                c22438Alc2.A01 = AnonymousClass001.A1U(obj);
                return c22438Alc2;
            case 8:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 8;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 9:
                obj2 = this.A02;
                i = 9;
                C22438Alc c22438Alc22 = new C22438Alc(obj2, interfaceC09350Kg, i);
                c22438Alc22.A01 = AnonymousClass001.A1U(obj);
                return c22438Alc22;
            case 10:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 10;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 11:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 11;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 12:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 12;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 13:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 13;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 14:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 14;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 15:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 15;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 16:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 16;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 17:
                z = this.A01;
                obj3 = this.A02;
                i2 = 17;
                return new C22438Alc(obj3, interfaceC09350Kg, i2, z);
            case 18:
                z = this.A01;
                obj3 = this.A02;
                i2 = 18;
                return new C22438Alc(obj3, interfaceC09350Kg, i2, z);
            case 19:
                return new C22438Alc(this.A02, interfaceC09350Kg, 19);
            case 20:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 20;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            case 21:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 21;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
            default:
                obj4 = this.A02;
                z2 = this.A01;
                i3 = 22;
                return new C22438Alc(obj4, interfaceC09350Kg, i3, z2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22438Alc) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:423:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x058f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0797 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        Object objA00;
        boolean zA1U;
        Object value;
        C22379Akf c22379Akf;
        boolean z;
        boolean z2;
        Set set;
        BTS bts;
        EnumC25901CIz enumC25901CIz;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        GoogleDriveViewData googleDriveViewData;
        FragmentActivity fragmentActivityRequireActivity;
        GoogleAuthController googleAuthController;
        boolean z6;
        Function0 function0A01;
        Object obj2;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel;
        Object objA01;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2;
        String str;
        C93844aN c93844aN;
        View view;
        Object c25860CHg;
        Object value2;
        C22456Alw c22456Alw;
        Object objA06 = obj;
        switch (this.f911$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
                AbstractC102744qu.A00((Context) this.A02, RescheduleReceiver.class, this.A01);
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA06);
                    AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A02;
                    BQF bqf = (BQF) aiBotCreationViewModel.A0b.getValue();
                    (this.A01 ? aiBotCreationViewModel.A0Z : aiBotCreationViewModel.A0a).D60(DK4.A00);
                    C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                    Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                    C22456Alw c22456Alw2 = bqf.A00;
                    BSa bSa = bqf.A01;
                    C23960BSx c23960BSx = bqf.A02;
                    BSd bSd = (BSd) aiBotCreationViewModel.A0L.getValue();
                    this.A00 = 1;
                    objA06 = c26186CWx.A00(contextA00, c22456Alw2, bSd, bSa, c23960BSx, this);
                    if (objA06 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA06);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA06);
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C29039Dm1 c29039Dm1 = new C29039Dm1(objA06, this.A02, null, 1, this.A01);
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c29039Dm1);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
                C0WC c0wc = ((AiBotCreationViewModel) this.A02).A0G;
                boolean z7 = this.A01;
                do {
                    value2 = c0wc.getValue();
                    c22456Alw = (C22456Alw) value2;
                } while (!c0wc.AH4(value2, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -67108865, 1, false, false, false, false, z7, false, false) : null));
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A02;
                C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA06 != null) {
                    AiBotImmersiveRepository aiBotImmersiveRepository = aiBotImmersivePreviewTabViewModel.A07;
                    boolean zA1I = AbstractC22357AkI.A0P(aiBotImmersivePreviewTabViewModel.A03).A1I(aiBotImmersivePreviewTabViewModel.A02, c23924BRbA06.A0B);
                    boolean z8 = this.A01;
                    this.A00 = 1;
                    objA00 = aiBotImmersiveRepository.A03(this, zA1I, z8);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA06);
                    AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) this.A02;
                    aiBotImmersiveRepository2.A06 = C18O.A0e();
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository2.A05;
                    Context context = FbInjector.A02;
                    C24750yX.A0C(context);
                    FbUserSession fbUserSession = aiBotImmersiveRepository2.A00;
                    String str2 = aiBotImmersiveRepository2.A06;
                    boolean z9 = this.A01;
                    this.A00 = 1;
                    objA06 = AiBotImmersivePreviewFetchService.A04(context, fbUserSession, aiBotImmersivePreviewFetchService, str2, this, z9);
                    if (objA06 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                }
                ((AiBotImmersiveRepository) this.A02).A04.A02((List) ((BTP) objA06).A00);
                return C0Es.A00;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA06);
                    CSB csb = (CSB) ((C23098Ax4) this.A02).A04.getValue();
                    boolean z10 = this.A01;
                    this.A00 = 1;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("client_mutation_id", C18P.A0i());
                    FbUserSession fbUserSession2 = csb.A01;
                    graphQlQueryParamSetA0U.A06("user_id", ((FbUserSessionImpl) fbUserSession2).A02);
                    graphQlQueryParamSetA0U.A04("should_see_in_feed", Boolean.valueOf(z10));
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23465B9i.class, "UpdateMeMuSettings", null, null, "fbandroid", 51455195, 0, 1942887038L, 1942887038L, false, true));
                    C24750yX.A0G(fbUserSession2, 0);
                    objA06 = C28018DIp.A00(c99824lLA02, AbstractC99564kv.A00(csb.A00, fbUserSession2, C0RG.A0C), AbstractC22360AkL.A0w(this), 10);
                    if (objA06 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA06);
                        c25860CHg = new C25860CHg(C0Es.A00);
                        if (!(c25860CHg instanceof C25860CHg)) {
                            if (!(c25860CHg instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            C18960nH.A0E("MemuSettingFragmentViewModel", "failed to update MEmu in Feed settings");
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA06);
                }
                c25860CHg = (JGU) objA06;
                boolean z11 = this.A01;
                Object obj3 = this.A02;
                if (!(c25860CHg instanceof C25860CHg)) {
                    if (!(c25860CHg instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    if (!(c25860CHg instanceof C25860CHg)) {
                    }
                    return C0Es.A00;
                }
                Object obj4 = ((C25860CHg) c25860CHg).A00;
                AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                C29039Dm1 c29039Dm12 = new C29039Dm1(obj4, obj3, null, 2, z11);
                this.A00 = 2;
                if (AbstractC42681u7.A00(this, abstractC63382trA002, c29039Dm12) == c0ay3) {
                    return c0ay3;
                }
                c25860CHg = new C25860CHg(C0Es.A00);
                if (!(c25860CHg instanceof C25860CHg)) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                C25726C6y c25726C6y = (C25726C6y) this.A02;
                AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = c25726C6y.A01;
                if (aiBotProactiveNudgingRepository == null) {
                    C24750yX.A0O("repository");
                    throw C0RU.createAndThrow();
                }
                boolean z12 = this.A01;
                Object objA012 = AbstractC069908w.A01(c25726C6y.requireArguments(), ThreadKey.class, "arg_thread_key");
                if (objA012 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0g = C18O.A0g((ThreadKey) objA012);
                this.A00 = 1;
                objA00 = aiBotProactiveNudgingRepository.A00(strA0g, this, z12);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                if (!this.A01) {
                    InterfaceC12030Wt interfaceC12030Wt = ((AvatarDetailActivityViewModel) this.A02).A0D;
                    CK4 ck4 = CK4.A02;
                    this.A00 = 1;
                    objA00 = interfaceC12030Wt.emit(ck4, this);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                InterfaceC164777mk interfaceC164777mk = (InterfaceC164777mk) ((StickerSuggestionsRepository) this.A02).A02.getValue();
                boolean z13 = this.A01;
                this.A00 = 1;
                objA00 = interfaceC164777mk.Cly(this, z13);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
                if (this.A01) {
                    Fragment fragment = (Fragment) this.A02;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    View view2 = fragment.mView;
                    Object parent = view2 != null ? view2.getParent() : null;
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(view);
                        C24750yX.A0C(bottomSheetBehaviorA02);
                        bottomSheetBehaviorA02.A0B(3);
                        bottomSheetBehaviorA02.A0W = true;
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = -1;
                        view.setLayoutParams(layoutParams);
                    }
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment = (GDriveSetupRestoreFragment) this.A02;
                FragmentActivity activity = gDriveSetupRestoreFragment.getActivity();
                if (activity != null && !activity.isFinishing()) {
                    boolean z14 = this.A01;
                    GoogleDriveViewData googleDriveViewDataA1b = gDriveSetupRestoreFragment.A1b();
                    GoogleAuthController googleAuthController2 = gDriveSetupRestoreFragment.A06;
                    if (googleAuthController2 == null) {
                        C24750yX.A0O("googleAuthController");
                        throw C0RU.createAndThrow();
                    }
                    C29687Dwg c29687DwgA01 = C29687Dwg.A01(gDriveSetupRestoreFragment, 37);
                    this.A00 = 1;
                    objA00 = googleDriveViewDataA1b.A08(activity, googleAuthController2, this, c29687DwgA01, z14);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C0AX.A01(objA06);
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                C22A c22aA0M = AbstractC22358AkJ.A0M(((C23080Awl) this.A02).A03);
                boolean z15 = this.A01;
                C22E c22e = c22aA0M.A01;
                C22I c22iA00 = C22I.A00();
                AnonymousClass229 anonymousClass229 = c22e.A03;
                HTW htw = new HTW(c22iA00, 11);
                L9C l9c = new L9C(c22iA00, 22);
                try {
                    Object objA0n = AbstractC93754aD.A0n(C27663CzY.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.statemanager.minosgraphql.EBUpdateMinosUploadEnabledMutation.BuilderForAllowSenderBackup");
                    C28028DIz c28028DIz = (C28028DIz) objA0n;
                    AbstractC22355AkG.A1A(c28028DIz.A01, "allow_sender_backup", z15);
                    C99824lL c99824lLA00 = C28028DIz.A00(c28028DIz);
                    c99824lLA00.setEnsureCacheWrite(false);
                    c99824lLA00.setRetryPolicy(1);
                    c99824lLA00.setNetworkTimeoutSeconds(15);
                    c99824lLA00.setRequestPurpose(2);
                    anonymousClass229.A02.ASc(new C28014DIl((Function1) l9c, 2), new C28018DIp(htw, 1), c99824lLA00, anonymousClass229.A06);
                    this.A00 = 1;
                    objA06 = CompletableFutureExtensionsKt.A01(c22iA00, this);
                    if (objA06 == c0ay) {
                        return c0ay;
                    }
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
                CP8 cp8 = (CP8) objA06;
                if ((cp8 instanceof C93844aN) && (c93844aN = (C93844aN) cp8) != null && AnonymousClass001.A1U(c93844aN.A00)) {
                    C23080Awl c23080Awl = (C23080Awl) this.A02;
                    AbstractC22355AkG.A1W(c23080Awl.A06, this.A01);
                    InterfaceC12030Wt interfaceC12030Wt2 = c23080Awl.A05;
                    Object obj5 = this.A01 ? D5A.A00 : D59.A00;
                    this.A00 = 2;
                    objA00 = interfaceC12030Wt2.emit(obj5, this);
                } else {
                    C18960nH.A0E("EbMinosSettingViewModel", "Failed to update automatic upload state");
                    InterfaceC12030Wt interfaceC12030Wt3 = ((C23080Awl) this.A02).A05;
                    Object obj6 = this.A01 ? D5C.A00 : D5B.A00;
                    this.A00 = 3;
                    objA00 = interfaceC12030Wt3.emit(obj6, this);
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                i = 1;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = (EbEvergreenRestoreNuxFragment) this.A02;
                googleDriveViewData = ebEvergreenRestoreNuxFragment.A02;
                if (googleDriveViewData != null) {
                    fragmentActivityRequireActivity = ebEvergreenRestoreNuxFragment.requireActivity();
                    googleAuthController = ebEvergreenRestoreNuxFragment.A01;
                    if (googleAuthController != null) {
                        z6 = this.A01;
                        function0A01 = C29671DwQ.A00(ebEvergreenRestoreNuxFragment, 21);
                        this.A00 = i;
                        objA00 = googleDriveViewData.A08(fragmentActivityRequireActivity, googleAuthController, this, function0A01, z6);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    str = "googleAuthController";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                i = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this.A02;
                googleDriveViewData = ebSetupMoreOptionFragment.A02;
                if (googleDriveViewData != null) {
                    googleAuthController = ebSetupMoreOptionFragment.A01;
                    if (googleAuthController != null) {
                        fragmentActivityRequireActivity = ebSetupMoreOptionFragment.requireActivity();
                        z6 = this.A01;
                        function0A01 = C29671DwQ.A00(ebSetupMoreOptionFragment, 39);
                        this.A00 = i;
                        objA00 = googleDriveViewData.A08(fragmentActivityRequireActivity, googleAuthController, this, function0A01, z6);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    str = "googleAuthController";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                C0AY c0ay4 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA06);
                    C5LH c5lh = (C5LH) C273418w.A0D(((EbOneTimeCodeRestoreViewModel) this.A02).A08);
                    C17700kr c17700kr = C17700kr.A00;
                    C24750yX.A0G(c17700kr, 0);
                    C22I c22iA002 = C22I.A00();
                    C22C c22c = c5lh.A00;
                    C22388Ako c22388AkoA00 = C22388Ako.A00(c22iA002, 11);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C56253Rz5(8, c22c, c17700kr, mailboxFutureImplA06), false);
                    this.A00 = 1;
                    objA06 = CompletableFutureExtensionsKt.A01(c22iA002, this);
                    if (objA06 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            C0AX.A01(objA06);
                            if (this.A01) {
                                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = (EbOneTimeCodeRestoreViewModel) this.A02;
                                if (!ebOneTimeCodeRestoreViewModel3.A0Y) {
                                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel3.A0I, C18N.A0g());
                                }
                            }
                            ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) this.A02;
                            if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel2.A07).A0H()) {
                                long jA00 = C273418w.A00(ebOneTimeCodeRestoreViewModel2.A06);
                                ebOneTimeCodeRestoreViewModel2.A0K.D60(Long.valueOf(jA00));
                                AbstractC42681u7.A02(null, null, new C29023Dll(ebOneTimeCodeRestoreViewModel2, null, 30, jA00), AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel2), 3);
                            }
                            AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel2.A0S, C18N.A0g());
                            return C0Es.A00;
                        }
                        C0AX.A01(objA06);
                        ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A02;
                        this.A00 = 3;
                        if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel.A07).A0F() || (objA01 = AbstractC43451vZ.A01(this, 2000L)) != c0ay4) {
                            objA01 = C0Es.A00;
                        }
                        if (objA01 == c0ay4) {
                            return c0ay4;
                        }
                        if (this.A01) {
                        }
                        ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) this.A02;
                        if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel2.A07).A0H()) {
                        }
                        AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel2.A0S, C18N.A0g());
                        return C0Es.A00;
                    }
                    C0AX.A01(objA06);
                }
                boolean z16 = objA06 instanceof C93844aN;
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel4 = (EbOneTimeCodeRestoreViewModel) this.A02;
                DMR dmrA0T = AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel4.A09);
                if (z16) {
                    dmrA0T.A08("OTC_RESTORE_NOTIFICATION_SENT_SUCCESSFUL_TOAST");
                    obj2 = C3U.A00;
                } else {
                    dmrA0T.A08("OTC_SEND_NOTIFICATION_FAILURE");
                    obj2 = C3V.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt4 = ebOneTimeCodeRestoreViewModel4.A0G;
                this.A00 = 2;
                if (interfaceC12030Wt4.emit(obj2, this) == c0ay4) {
                    return c0ay4;
                }
                ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A02;
                this.A00 = 3;
                if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel.A07).A0F()) {
                    objA01 = C0Es.A00;
                    if (objA01 == c0ay4) {
                    }
                    if (this.A01) {
                    }
                    ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) this.A02;
                    if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel2.A07).A0H()) {
                    }
                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel2.A0S, C18N.A0g());
                }
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = (EncryptedBackupsGdriveRestoreFailureFragment) this.A02;
                googleDriveViewData = encryptedBackupsGdriveRestoreFailureFragment.A02;
                if (googleDriveViewData != null) {
                    fragmentActivityRequireActivity = encryptedBackupsGdriveRestoreFailureFragment.requireActivity();
                    googleAuthController = encryptedBackupsGdriveRestoreFailureFragment.A01;
                    if (googleAuthController != null) {
                        z6 = this.A01;
                        function0A01 = C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment, 12);
                        this.A00 = i;
                        objA00 = googleDriveViewData.A08(fragmentActivityRequireActivity, googleAuthController, this, function0A01, z6);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    str = "googleAuthController";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 16:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                i = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = (HighFrictionRestoreIntroFragment) this.A02;
                googleDriveViewData = highFrictionRestoreIntroFragment.A02;
                if (googleDriveViewData != null) {
                    fragmentActivityRequireActivity = highFrictionRestoreIntroFragment.requireActivity();
                    googleAuthController = highFrictionRestoreIntroFragment.A01;
                    if (googleAuthController != null) {
                        z6 = this.A01;
                        function0A01 = C29690Dwj.A01(highFrictionRestoreIntroFragment, 37);
                        this.A00 = i;
                        objA00 = googleDriveViewData.A08(fragmentActivityRequireActivity, googleAuthController, this, function0A01, z6);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    str = "googleAuthController";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objA06);
                    if (this.A01) {
                        ((EncryptedBackupsSettingFragmentViewData) this.A02).A05(C44.A00);
                    }
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) this.A02;
                    C273418w.A0C(encryptedBackupsSettingFragmentViewData.A0F).markerStart(679423802);
                    InterfaceC880948m interfaceC880948mA05 = ((C21y) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0G)).A05("EncryptedBackupsSettingFragmentViewData");
                    this.A00 = 1;
                    if (interfaceC880948mA05.Bcs(this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i16 != 1) {
                        if (i16 == 2) {
                            C0AX.A01(objA06);
                            EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = (EncryptedBackupsSettingFragmentViewData) this.A02;
                            this.A00 = 3;
                            objA00 = EncryptedBackupsSettingFragmentViewData.A01((InterfaceC89114Dn) objA06, encryptedBackupsSettingFragmentViewData2, encryptedBackupsSettingFragmentViewData2, this);
                            if (objA00 == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA06);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA06);
                }
                C18A c18a = new C18A((InterfaceC17500kW) new C22479AmJ(AbstractC22361AkM.A0v(((EncryptedBackupsSettingFragmentViewData) this.A02).A0G), 13), 3);
                this.A00 = 2;
                objA06 = AbstractC12960b4.A02(this, c18a);
                if (objA06 == c0ay) {
                    return c0ay;
                }
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData22 = (EncryptedBackupsSettingFragmentViewData) this.A02;
                this.A00 = 3;
                objA00 = EncryptedBackupsSettingFragmentViewData.A01((InterfaceC89114Dn) objA06, encryptedBackupsSettingFragmentViewData22, encryptedBackupsSettingFragmentViewData22, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
                boolean z17 = this.A01;
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) this.A02;
                if (z17) {
                    EnumC25921CJt enumC25921CJt = EnumC25921CJt.A02;
                    C0WC c0wc2 = magicModBackdropFragmentViewModel.A0L;
                    do {
                        value = c0wc2.getValue();
                        c22379Akf = (C22379Akf) value;
                        BSY bsy = c22379Akf.A05;
                        z = bsy.A06;
                        z2 = bsy.A07;
                        set = bsy.A03;
                        bts = bsy.A00;
                        enumC25901CIz = bsy.A02;
                        z3 = bsy.A05;
                        z4 = bsy.A04;
                        z5 = bsy.A08;
                        C24750yX.A0G(set, 2);
                    } while (!c0wc2.AH4(value, C22379Akf.A01(null, null, null, null, c22379Akf, new BSY(bts, enumC25921CJt, enumC25901CIz, set, z, z2, z3, z4, z5), null, null, null, 2031, false, false)));
                } else {
                    MagicModBackdropFragmentViewModel.A04(magicModBackdropFragmentViewModel, "Failed to generate mask", true);
                }
                return C0Es.A00;
            case 19:
                C0AY c0ay5 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA06);
                    SearchPersistentStoreSync searchPersistentStoreSync = (SearchPersistentStoreSync) this.A02;
                    this.A00 = 1;
                    objA06 = searchPersistentStoreSync.A06(this, true);
                    if (objA06 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        zA1U = this.A01;
                        C0AX.A01(objA06);
                        return Boolean.valueOf(!zA1U && AnonymousClass001.A1U(objA06));
                    }
                    C0AX.A01(objA06);
                }
                zA1U = AnonymousClass001.A1U(objA06);
                SearchPersistentStoreSync searchPersistentStoreSync2 = (SearchPersistentStoreSync) this.A02;
                this.A01 = zA1U;
                this.A00 = 2;
                objA06 = searchPersistentStoreSync2.A05(this, true);
                if (objA06 == c0ay5) {
                    return c0ay5;
                }
                return Boolean.valueOf(!zA1U && AnonymousClass001.A1U(objA06));
            case 20:
                Object obj7 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA06);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A02;
                    this.A00 = 1;
                    Object objA002 = AbstractC184828mf.A00(metaAiRsysSdkRealTimeSession.A04.A04, this, E2G.A00, C21808Aaj.A00, 10000L);
                    if (objA002 != obj7) {
                        objA002 = C0Es.A00;
                    }
                    if (objA002 == obj7) {
                        return obj7;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                }
                ((MetaAiRsysSdkRealTimeSession) this.A02).A04.A01(new EnableAudioParameters(ConstantsKt.CAMERA_ID_FRONT, 9, this.A01));
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA06);
                    return C0Es.A00;
                }
                C0AX.A01(objA06);
                C37448Hqp c37448Hqp = (C37448Hqp) this.A02;
                C42021Jtx c42021Jtx = c37448Hqp.A01;
                AiStudioHomeParams aiStudioHomeParams = c37448Hqp.A02;
                EnumC39808IvF enumC39808IvF = aiStudioHomeParams.A04;
                EnumC39809IvG enumC39809IvG = aiStudioHomeParams.A05;
                int iOrdinal = enumC39808IvF.ordinal();
                int i20 = 10;
                if (iOrdinal != 1) {
                    i20 = 3;
                    if (iOrdinal != 3) {
                        i20 = 6;
                    }
                }
                Integer numA0k = AbstractC22352AkD.A0k(i20);
                int i21 = aiStudioHomeParams.A02;
                boolean z18 = this.A01;
                this.A00 = 1;
                objA00 = C42021Jtx.A00(c42021Jtx, enumC39808IvF, enumC39809IvG, numA0k, null, this, i21, z18, false);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
                C39563Ir4 c39563Ir4 = (C39563Ir4) this.A02;
                c39563Ir4.A02 = EnumC40068Izi.DISMISS_UPLOAD_SUCCESS;
                C42830KNb c42830KNb = new C42830KNb(this.A01 ? C42842KNn.A00 : C42843KNo.A00);
                C40961JZq c40961JZq = c39563Ir4.A09;
                if (c40961JZq == null) {
                    C24750yX.A0O("navigationManager");
                    throw C0RU.createAndThrow();
                }
                c40961JZq.A02(c42830KNb);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22438Alc(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f911$t = i;
        this.A02 = obj;
        this.A01 = z;
    }
}
