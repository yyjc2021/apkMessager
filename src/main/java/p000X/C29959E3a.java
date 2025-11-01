package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.msys.plugins.storiesthreadviewdata.StoriesThreadViewData;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEndCallClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineSentEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ephemeralitytype.EphemeralityTypeMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E3a */
/* loaded from: classes6.dex */
public final class C29959E3a extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1551$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29959E3a(Object obj, int i) {
        super(1);
        this.f1551$t = i;
        this.A00 = obj;
    }

    public static C49332Fj A00(Object obj, int i) {
        return new C49332Fj(new C29959E3a(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x03bb  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        StringBuilder sbA0k;
        Object objA0Y;
        UserKey userKey;
        boolean z;
        Function0 function0;
        List list;
        String str;
        Function1 function1;
        Object obj2;
        C4b5 c4b5A0F;
        View.OnClickListener onClickListener;
        C170877yM c170877yM;
        C24850BmR c24850BmR;
        HeterogeneousMap heterogeneousMapB06;
        EphemeralityTypeMetadata ephemeralityTypeMetadata;
        switch (this.f1551$t) {
            case 0:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                Function1 function12 = (Function1) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(iterable);
                function12.invoke(C1C4.A01(builder));
                return C0Es.A00;
            case 1:
            case 3:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 2:
                C48U c48u = (C48U) AbstractC22358AkJ.A0v(obj);
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (c48u instanceof C78453ki) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("friends_");
                    User userA04 = ((C78453ki) c48u).A04();
                    if (userA04 == null || (userKey = userA04.A0n) == null || (objA0Y = userKey.f3830id) == null) {
                        objA0Y = C18O.A0Y(c48u);
                    }
                    sbA0k.append(objA0Y);
                } else {
                    boolean z2 = c48u instanceof C56512ft;
                    sbA0k = AnonymousClass001.A0k();
                    if (z2) {
                        sbA0k.append("close_connection_");
                        C56512ft c56512ft = (C56512ft) c48u;
                        Object objA0Y2 = c56512ft.A03.A0n.f3830id;
                        if (objA0Y2 == null) {
                            objA0Y2 = C18O.A0Y(c56512ft);
                        }
                        sbA0k.append(objA0Y2);
                    } else {
                        sbA0k.append("item_");
                        sbA0k.append(c48u.hashCode());
                    }
                }
                return sbA0k.toString();
            case 4:
                StoriesThreadViewData storiesThreadViewData = (StoriesThreadViewData) this.A00;
                if (storiesThreadViewData.A03.get()) {
                    storiesThreadViewData.A02.A03(null, AbstractC165597oP.A00(386));
                }
                return C0Es.A00;
            case 5:
                function0 = ((C24849BmQ) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 6:
                C23927BRe c23927BRe = (C23927BRe) obj;
                C24750yX.A0G(c23927BRe, 0);
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment = (AddYoursParticipationViewerFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C23097Ax3 c23097Ax3 = (C23097Ax3) addYoursParticipationViewerFragment.A03.getValue();
                final C0X0 parentFragmentManager = addYoursParticipationViewerFragment.getParentFragmentManager();
                BRG brg = c23097Ax3.A01;
                if (brg != null && (list = brg.A06) != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            String str2 = ((BTM) next).A02;
                            String str3 = c23927BRe.A01;
                            if (C24750yX.areEqual(str2, str3)) {
                                if (next != null) {
                                    final C26109CSc c26109CSc = (C26109CSc) C273418w.A0D(c23097Ax3.A05);
                                    final FbUserSession fbUserSession = c23097Ax3.A00;
                                    if (fbUserSession != null) {
                                        final String str4 = c23097Ax3.A02;
                                        if (str4 != null) {
                                            final ListenableFuture listenableFutureBeC = ((AnonymousClass443) C1C7.A04(fbUserSession, 65739)).BeC(str3);
                                            listenableFutureBeC.addListener(new Runnable() { // from class: X.DiF
                                                public static final String __redex_internal_original_name = "MontageViewerLauncherImpl$$ExternalSyntheticLambda0";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C26109CSc c26109CSc2 = c26109CSc;
                                                    ListenableFuture listenableFuture = listenableFutureBeC;
                                                    FbUserSession fbUserSession2 = fbUserSession;
                                                    C0X0 c0x0 = parentFragmentManager;
                                                    String str5 = str4;
                                                    if (listenableFuture.isDone()) {
                                                        try {
                                                            String strValueOf = String.valueOf(((MontageBucketInfo) listenableFuture.get()).A01);
                                                            C34365GKb c34365GKbA02 = ((C145666r4) AbstractC272018e.A07(c26109CSc2.A00, 82787)).A02(fbUserSession2, EnumC143056mU.A04);
                                                            c34365GKbA02.A0K = ImmutableList.m411of((Object) strValueOf);
                                                            c34365GKbA02.A0B = str5;
                                                            c34365GKbA02.A02(c0x0);
                                                        } catch (Exception e) {
                                                            C18960nH.A0H("MontageViewerLauncherImpl", "Error fetching montage bucket info", e);
                                                        }
                                                    }
                                                }
                                            }, (Executor) c26109CSc.A01.get());
                                        } else {
                                            str = "promptId";
                                        }
                                    }
                                }
                            }
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 7:
                MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) musicStickerViewerPopupBottomSheetFragment.A03.getValue();
                if (messengerStoryViewerLoggerData != null) {
                    C34351GJl.A00(null, C2KN.A05, C2KO.A04, C2KS.A0V, null, (C34351GJl) C273418w.A0D(((FwR) C273418w.A0D(musicStickerViewerPopupBottomSheetFragment.A00)).A00), messengerStoryViewerLoggerData);
                }
                return C0Es.A00;
            case 8:
                C24750yX.A0G(obj, 0);
                ((C25174Brf) this.A00).A05.invoke(obj);
                return C0Es.A00;
            case 9:
                C24947Bo0 c24947Bo0 = (C24947Bo0) this.A00;
                if (!c24947Bo0.A03) {
                    function1 = c24947Bo0.A02;
                    obj2 = c24947Bo0.A01;
                    function1.invoke(obj2);
                }
                return C0Es.A00;
            case 10:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C24616Bif) this.A00).A00;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 11:
                MontageCard montageCard = (MontageCard) obj;
                if (montageCard != null) {
                    z = ((C6GH) this.A00).A0I(montageCard) ? false : true;
                }
                return Boolean.valueOf(z);
            case 12:
                InterfaceC76573fZ interfaceC76573fZ = (InterfaceC76573fZ) ((C03G) this.A00).element;
                if (interfaceC76573fZ != null) {
                    interfaceC76573fZ.ChI();
                }
                return C0Es.A00;
            case 13:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 14:
                String strA0v = AbstractC22356AkH.A0v(obj);
                FhG fhG = ((C25691C4m) this.A00).A06;
                if (fhG != null) {
                    fhG.A09(C5QV.A0x, strA0v);
                }
                return C0Es.A00;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 25:
            default:
                c170877yM = (C170877yM) obj;
                c24850BmR = (C24850BmR) this.A00;
                C24750yX.A0F(c170877yM);
                AbstractC167517se.A02(c24850BmR.A05, c170877yM.A01());
                return C0Es.A00;
            case 21:
            case 23:
            case 24:
                c170877yM = (C170877yM) obj;
                C24750yX.A0G(c170877yM, 0);
                c24850BmR = (C24850BmR) this.A00;
                AbstractC167517se.A02(c24850BmR.A05, c170877yM.A01());
                return C0Es.A00;
            case 26:
            case 28:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C24617Big) this.A00).A00;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 27:
                ((C24617Big) this.A00).A02.Buc();
                return C0Es.A00;
            case 29:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C31900EvR) this.A00).A00;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 30:
                ((C31900EvR) this.A00).A02.Buc();
                return C0Es.A00;
            case 31:
                C25693C4o.A02((C25693C4o) this.A00);
                return C0Es.A00;
            case 32:
                C22642Ap4 c22642Ap4 = (C22642Ap4) obj;
                C24750yX.A0G(c22642Ap4, 0);
                InterfaceC30115E9b interfaceC30115E9b = ((C30318EHz) this.A00).A00;
                if (interfaceC30115E9b != null) {
                    interfaceC30115E9b.BvW(c22642Ap4.A02.A06);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((C24391Bf2) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 34:
                ((AbstractC62992t9) this.A00).set(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Number number = (Number) ((MailboxNullable) obj).value;
                if (number != null) {
                    return ((C51S) AbstractC165617oR.A0o(this.A00)).A02(number.longValue());
                }
                throw AnonymousClass001.A0P("AdvancedCrypto : Mailbox callback is null for fetchThreadIdWithMsysThreadPK");
            case 36:
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary != null) {
                    ((F4R) this.A00).A03 = threadSummary.A1P;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ImmutableMap immutableMap = ((CSR) obj).A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(immutableMap.size());
                Iterator it2 = immutableMap.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayListA0u.add(((UserKey) AnonymousClass001.A13(it2).getKey()).f3830id);
                }
                B67 b67 = (B67) this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj3 : arrayListA0u) {
                    FbUserSession fbUserSession2 = b67.A00;
                    if (fbUserSession2 == null) {
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (!AbstractC22355AkG.A1Z(fbUserSession2, obj3)) {
                        arrayListA0t.add(obj3);
                    }
                }
                String str5 = (String) C18N.A0p(arrayListA0t);
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce = AbstractC28041Cc.A0B;
                C28061Ce c28061CeA06 = c28061Ce.A06("key_transparency_persisted_verification_result");
                FbUserSession fbUserSession3 = b67.A00;
                if (fbUserSession3 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C28061Ce c28061CeA03 = c28081Cg.A03(c28061CeA06, AbstractC10760Rg.A0b(((FbUserSessionImpl) fbUserSession3).A00, str5, '/'));
                C0M4 c0m4 = b67.A0B.A00;
                Integer numA01 = B67.A01(C18N.A0R(c0m4).BGH(c28061CeA03));
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28061Ce c28061CeA062 = c28061Ce.A06("key_transparency_last_verification_timestamp_ms");
                FbUserSession fbUserSession4 = b67.A00;
                if (fbUserSession4 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                long jAxM = fbSharedPreferencesA0R.AxM(c28081Cg.A03(c28061CeA062, AbstractC10760Rg.A0b(((FbUserSessionImpl) fbUserSession4).A00, str5, '/')), -1L);
                if (numA01 != C0RG.A0C || jAxM == -1) {
                    B67.A04(b67, str5, arrayListA0u);
                } else {
                    B67.A02(b67, numA01, Long.valueOf(jAxM), str5, arrayListA0u);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C27234Cr8 c27234Cr8 = ((C24113BaY) this.A00).A01.A02;
                B67 b672 = c27234Cr8.A00;
                C27591CyC c27591CyC = b672.A03;
                if (c27591CyC == null) {
                    str = "keyVerificationLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "verify_e2ee_verify_again_click");
                Integer num = C0RG.A00;
                List list2 = c27234Cr8.A02;
                String str6 = c27234Cr8.A01;
                B67.A02(b672, num, null, str6, list2);
                B67.A04(b672, str6, list2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                C76 c76 = (C76) this.A00;
                int iA07 = threadSummary2 != null ? (int) AbstractC93734aB.A07(threadSummary2.A0F) : 0;
                c76.A00 = iA07;
                c76.A01 = iA07;
                Integer num2 = null;
                Integer num3 = (threadSummary2 == null || (heterogeneousMapB06 = threadSummary2.B06()) == null || (ephemeralityTypeMetadata = (EphemeralityTypeMetadata) heterogeneousMapB06.A00(EphemeralityTypeMetadata.A01)) == null) ? null : ephemeralityTypeMetadata.A00;
                if (c76.A00 > 0) {
                    int iA00 = AbstractC113385To.A00(C0RG.A0C);
                    if (num3 != null && num3.intValue() == iA00) {
                        C273418w.A0G(c76.A0B);
                        FbUserSession fbUserSession5 = c76.A03;
                        if (fbUserSession5 != null) {
                            if (!C113375Tn.A01(fbUserSession5)) {
                            }
                            num2 = num3;
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    num3 = null;
                    num2 = num3;
                    return C0Es.A00;
                }
                c76.A06 = num2;
                c76.A05 = num2;
                c76.A1d();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Number number2 = (Number) AbstractC22359AkK.A0z(obj);
                if (number2 == null) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Got null thread PK for thread ID: ", ((ThreadKey) this.A00).A04));
                }
                long jLongValue = number2.longValue();
                if (jLongValue > 0) {
                    return ((ThreadKey) this.A00).A1F() ? ThreadKey.A02(jLongValue) : ThreadKey.A01(jLongValue);
                }
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Got invalid thread PK for thread ID: ", ((ThreadKey) this.A00).A04));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(147595);
                throw AnonymousClass001.A0R("fbUserSession");
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                throw AnonymousClass001.A0R("canEnqueueComposerEvent");
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C9KJ c9kj = (C9KJ) this.A00;
                function1 = c9kj.A02;
                obj2 = c9kj.A01;
                function1.invoke(obj2);
                return C0Es.A00;
            case 44:
                C9MQ c9mq = (C9MQ) this.A00;
                InterfaceC30163EAx interfaceC30163EAx = c9mq.A08;
                if (interfaceC30163EAx != null) {
                    interfaceC30163EAx.Bfb();
                }
                AbstractC167517se.A02(c9mq.A09, new AiVoiceComposerEndCallClickEvent());
                return C0Es.A00;
            case 45:
                function0 = ((C25067Bpw) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 46:
                function0 = ((C24950Bo3) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 47:
                AbstractC167517se.A02((C137236bs) this.A00, new ImagineSentEvent());
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                AbstractC167517se.A02((C137236bs) this.A00, new SendRemoteMediaEvent(mediaResource));
                return C0Es.A00;
        }
    }
}
