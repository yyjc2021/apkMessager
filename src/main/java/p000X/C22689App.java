package p000X;

import android.app.Activity;
import android.content.Context;
import android.media.Ringtone;
import android.os.Handler;
import android.provider.Settings;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.viewmodel.SilverstoneSocialProofRepository;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.p096ui.nux.controller.NotesNuxController;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.plugins.thread.threadsubtitledata.NotesThreadSubtitleData;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.p095ui.NotesSettingsCreationController;
import com.facebook.rtc.plugins.calllifecycle.voicemail.VoicemailCallLifecycle;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.security.detectkitv2.DetectKitV2;
import com.facebook.security.detectkitv2.NativeCodeModification;
import com.facebook.security.detectkitv2.m4a.DetectController;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.App */
/* loaded from: classes6.dex */
public final class C22689App extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1002$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22689App(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1002$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C22689App c22689App) {
        C0AX.A01(obj);
        return c22689App.A01;
    }

    public static void A01(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22689App(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        switch (this.f1002$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                break;
            case 1:
                obj2 = this.A01;
                i = 1;
                break;
            case 2:
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                i = 8;
                break;
            case 9:
                obj2 = this.A01;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                i = 14;
                break;
            case 15:
                obj2 = this.A01;
                i = 15;
                break;
            case 16:
                obj2 = this.A01;
                i = 16;
                break;
            case 17:
                obj2 = this.A01;
                i = 17;
                break;
            case 18:
                obj2 = this.A01;
                i = 18;
                break;
            case 19:
                obj2 = this.A01;
                i = 19;
                break;
            case 20:
                obj2 = this.A01;
                i = 20;
                break;
            case 21:
                obj2 = this.A01;
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i = 22;
                break;
            case 23:
                obj2 = this.A01;
                i = 23;
                break;
            case 24:
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj2 = this.A01;
                i = 25;
                break;
            case 26:
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj2 = this.A01;
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i = 28;
                break;
            case 29:
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj2 = this.A01;
                i = 30;
                break;
            case 31:
                obj2 = this.A01;
                i = 31;
                break;
            case 32:
                obj2 = this.A01;
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A01;
                i = 33;
                break;
            case 34:
                obj2 = this.A01;
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                i = 35;
                break;
            case 36:
                obj2 = this.A01;
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A01;
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A01;
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = null;
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = null;
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A01;
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A01;
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                i = 43;
                break;
            case 44:
                obj2 = this.A01;
                i = 44;
                break;
            case 45:
                obj2 = this.A01;
                i = 45;
                break;
            case 46:
                obj2 = this.A01;
                i = 46;
                break;
            case 47:
                obj2 = this.A01;
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A01;
                i = 48;
                break;
            default:
                obj2 = this.A01;
                i = 49;
                break;
        }
        return new C22689App(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22689App) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1075:0x0a4d, code lost:
    
        if (r0 != r1) goto L1104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:804:0x0500, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72343956687628565L) != false) goto L805;
     */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x0a3a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x0a4f A[PHI: r1
      0x0a4f: PHI (r1v90 X.0AY) = (r1v34 X.0AY), (r1v57 X.0AY), (r1v91 X.0AY) binds: [B:1072:0x0a38, B:777:0x0479, B:1075:0x0a4d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:608:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:839:0x05a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:978:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x08e2 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        C40818JTt c40818JTt;
        InterfaceC09350Kg interfaceC09350Kg;
        AbstractC63382tr abstractC63382trA14;
        int i;
        Object objA00;
        Object objA002;
        int i2;
        InterfaceC880948m interfaceC880948m;
        C78333kU c78333kU;
        String str;
        String str2;
        FbFragmentActivity fbFragmentActivity;
        int i3;
        String strA0t;
        int i4;
        String str3;
        C23353B4z c23353B4z;
        ImmutableList immutableListBuild;
        C0Es c0Es;
        C51240OoF c51240OoF;
        SUPToggleState updatedStatusIndicatorAttributes;
        Object c23943BRu = obj;
        switch (this.f1002$t) {
            case 0:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C0AX.A01(c23943BRu);
                InterfaceC12090Wz interfaceC12090Wz = ((HeraMessengerPluginImplementation) this.A01).A0d;
                this.A00 = 1;
                objA002 = C0B1.A01(this, interfaceC12090Wz);
                break;
            case 1:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C0AX.A01(c23943BRu);
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.A01;
                this.A00 = 1;
                objA002 = heraMessengerPluginImplementation.A06(this);
                break;
            case 2:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                Object objA003 = A00(c23943BRu, this);
                C07400Ar c07400Ar = new C07400Ar(new C29047Dm9(objA003, null, 6, 1000L));
                C187378rg c187378rg = new C187378rg(objA003, 5);
                this.A00 = 1;
                objA002 = c07400Ar.collect(c187378rg, this);
                break;
            case 3:
                C0AY c0ay2 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(c23943BRu);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 3000L) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                c51240OoF = (C51240OoF) this.A01;
                updatedStatusIndicatorAttributes = c51240OoF.A00.getUpdatedStatusIndicatorAttributes(C18N.A0g(), null, null, null, null);
                if (updatedStatusIndicatorAttributes != null) {
                    c51240OoF.A05(updatedStatusIndicatorAttributes);
                    C51240OoF.A01(c51240OoF);
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay3 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(c23943BRu);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 2000L) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                c51240OoF = (C51240OoF) this.A01;
                updatedStatusIndicatorAttributes = c51240OoF.A00.getUpdatedStatusIndicatorAttributes(null, null, true, null, null);
                if (updatedStatusIndicatorAttributes != null) {
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) A00(c23943BRu, this);
                List list = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                ((C140926iV) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A07)).A0L(readOnlyFeatureLimitHintCardImplementation.A00, AbstractC93734aB.A0G("https://transparency.meta.com/policies/community-standards/"), readOnlyFeatureLimitHintCardImplementation.A01, EnumC93794aH.A1V);
                return C0Es.A00;
            case 6:
                C0AY c0ay4 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C171157yr c171157yr = (C171157yr) A00(c23943BRu, this);
                    AnonymousClass289 anonymousClass289 = C171157yr.A0B;
                    C0WF c0wf = ((A5v) C273418w.A0D(c171157yr.A02)).A05;
                    C187378rg c187378rg2 = new C187378rg(c171157yr, 6);
                    this.A00 = 1;
                    if (c0wf.collect(c187378rg2, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                throw AbstractC22352AkD.A0t();
            case 7:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                NudityModelDownloadManager nudityModelDownloadManager = (NudityModelDownloadManager) A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = NudityModelDownloadManager.A00(nudityModelDownloadManager, "nudity_detection_model_loading", this);
                break;
            case 8:
                C0AY c0ay5 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(c23943BRu);
                    MailboxFutureImpl mailboxFutureImplA00 = ((C123625ru) AbstractC29061Hl.A06(((C3UJ) this.A01).A01, 98356)).A00(((C48272Au) C272118f.A01(68574)).A00("631623624109513"));
                    this.A00 = 1;
                    c23943BRu = C2C2.A00(mailboxFutureImplA00, this);
                    if (c23943BRu == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                ECS ecsA0e = AbstractC22352AkD.A0e(c23943BRu);
                if (ecsA0e != null) {
                    ecsA0e.mResultSet.getCount();
                }
                C5TT c5tt = (C5TT) C272118f.A01(67604);
                c5tt.A02();
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
                    int iA04 = C18N.A04(ecsA0e);
                    int i13 = 0;
                    while (true) {
                        if (i13 < iA04) {
                            ecsA0e.mResultSet.getInteger(i13, 1);
                            String strA00 = AbstractC202559jC.A00(ecsA0e.mResultSet.getInteger(i13, 1));
                            long j = ecsA0e.mResultSet.getLong(i13, 0);
                            if (!C24750yX.areEqual(strA00, AbstractC165597oP.A00(717)) || j <= 0) {
                                i13++;
                            } else {
                                c5tt.A03(strA00, j);
                                ((C208979wU) AbstractC272018e.A05(69326)).A00(strA00, j);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                Activity activity = ((C27342Ct1) A00(c23943BRu, this)).A01;
                if (activity != null) {
                    activity.finish();
                }
                return C0Es.A00;
            case 10:
                C0AY c0ay6 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C23135Axm c23135Axm = (C23135Axm) A00(c23943BRu, this);
                    int dimensionPixelSize = c23135Axm.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                    SilverstoneSocialProofRepository silverstoneSocialProofRepository = (SilverstoneSocialProofRepository) C273418w.A0D(c23135Axm.A02);
                    FbUserSession fbUserSession = c23135Axm.A01;
                    this.A00 = 1;
                    c23943BRu = silverstoneSocialProofRepository.A00(fbUserSession, this, dimensionPixelSize);
                    if (c23943BRu == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                Object c25860CHg = (JGU) c23943BRu;
                C23135Axm c23135Axm2 = (C23135Axm) this.A01;
                if (c25860CHg instanceof C25860CHg) {
                    Object obj2 = ((C25860CHg) c25860CHg).A00;
                    c23135Axm2.A03.A01(CDM.A00);
                    if (obj2 != null) {
                        c23135Axm2.A04.A01.postValue(obj2);
                        c0Es = C0Es.A00;
                    } else {
                        c0Es = null;
                    }
                    c25860CHg = new C25860CHg(c0Es);
                } else if (!(c25860CHg instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (!(c25860CHg instanceof C25860CHg)) {
                    if (!(c25860CHg instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C23105AxC c23105AxC = c23135Axm2.A03;
                    c23105AxC.A01(CDL.A00);
                    c23105AxC.A09.DBI("OxygenInstallSDK_Error", "failed to fetch c50 social proof data");
                }
                return C0Es.A00;
            case 11:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22352AkD.A1Q(A00(c23943BRu, this));
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                AiNotesLoader aiNotesLoader = (AiNotesLoader) A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = AiNotesLoader.A00(aiNotesLoader, this);
                break;
            case 13:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(c23943BRu, this);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C22416AlG c22416AlG = new C22416AlG(fragment, null, 2);
                this.A00 = 1;
                objA002 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22416AlG, this);
                break;
            case 14:
                C0AY c0ay7 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(c23943BRu);
                    NotesThreadSubtitleData notesThreadSubtitleData = (NotesThreadSubtitleData) this.A01;
                    EB7 eb7 = (EB7) AbstractC29061Hl.A06(notesThreadSubtitleData.A01, 65623);
                    long j2 = notesThreadSubtitleData.A02.A02;
                    this.A00 = 1;
                    c23943BRu = eb7.ATk(this, j2);
                    if (c23943BRu == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                NotesThreadSubtitleData notesThreadSubtitleData2 = (NotesThreadSubtitleData) this.A01;
                if (notesThreadSubtitleData2.A05.get()) {
                    notesThreadSubtitleData2.A03.A03(c23943BRu, "note");
                }
                return C0Es.A00;
            case 15:
                C0AY c0ay8 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C23353B4z c23353B4z2 = (C23353B4z) A00(c23943BRu, this);
                    int i19 = C23353B4z.A0H;
                    EB7 eb72 = c23353B4z2.A07;
                    if (eb72 == null) {
                        C24750yX.A0O("notesRepository");
                        throw C0RU.createAndThrow();
                    }
                    NotesAudienceControlType notesAudienceControlType = c23353B4z2.A09;
                    if (notesAudienceControlType == null) {
                        C24750yX.A0O("selectedOptionTag");
                        throw C0RU.createAndThrow();
                    }
                    NotesAudienceListType notesAudienceListType = notesAudienceControlType == NotesAudienceControlType.A03 ? NotesAudienceListType.A02 : NotesAudienceListType.A03;
                    this.A00 = 1;
                    c23943BRu = eb72.ATX(notesAudienceListType, this);
                    if (c23943BRu == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                List list2 = (List) c23943BRu;
                if (list2 != null) {
                    c23353B4z = (C23353B4z) this.A01;
                    int i20 = C23353B4z.A0H;
                    Context context = c23353B4z.A00;
                    if (context != null) {
                        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ThreadKey threadKeyA02 = c51s.A02(AnonymousClass001.A07(it.next()));
                            if (threadKeyA02 != null) {
                                builder.add((Object) threadKeyA02);
                            }
                        }
                        immutableListBuild = builder.build();
                        Function1 function1 = c23353B4z.A0B;
                        if (function1 == null) {
                            C24750yX.A0O("savePreselectedUsersCallback");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0F(immutableListBuild);
                        function1.invoke(immutableListBuild);
                    }
                    C24750yX.A0O("context");
                    throw C0RU.createAndThrow();
                }
                c23353B4z = (C23353B4z) this.A01;
                immutableListBuild = ImmutableList.builder().build();
                C23353B4z.A02(c23353B4z, immutableListBuild);
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                B55 b55 = (B55) A00(c23943BRu, this);
                NotesNuxController notesNuxController = b55.A0G;
                if (notesNuxController == null) {
                    C24750yX.A0O("notesNuxController");
                    throw C0RU.createAndThrow();
                }
                CJB cjb = CJB.A02;
                this.A00 = 1;
                objA002 = notesNuxController.A01(b55, cjb, null, this, null);
                break;
            case 17:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C27561Cxa c27561Cxa = (C27561Cxa) A00(c23943BRu, this);
                C273418w.A0G(c27561Cxa.A06);
                FbUserSession fbUserSession2 = c27561Cxa.A03;
                String strValueOf = String.valueOf(c27561Cxa.A09.A01);
                this.A00 = 1;
                C06T c06tA02 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strValueOf, "prompt_response_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
                if (C5L7.A00(AbstractC22361AkM.A0h(fbUserSession2, graphQlQueryParamSetA0E, new C84803wu(BMB.class, "MessengerNotesPromptResponseDeletionMutation", null, null, "fbandroid", 1904479807, 0, 1398198666L, 1398198666L, false, true)), this) != c0ay) {
                    objA002 = C0Es.A00;
                    break;
                }
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) A00(c23943BRu, this);
                Context context2 = notesCreationFragment.A00;
                if (context2 != null) {
                    String strA0t2 = C18N.A0t(context2, 2132029259);
                    AbstractC272018e.A05(83299);
                    Context context3 = notesCreationFragment.A00;
                    if (context3 != null) {
                        D16.A00(context3, strA0t2);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O("context");
                throw C0RU.createAndThrow();
            case 19:
                C0AY c0ay9 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) A00(c23943BRu, this);
                    NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment2.A0G;
                    if (notesSettingsCreationController == null) {
                        str3 = "notesSettingsCreationController";
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    Context context4 = notesCreationFragment2.A00;
                    if (context4 != null) {
                        this.A00 = 1;
                        C273418w.A0G(notesSettingsCreationController.A06);
                        boolean zA1X = C18N.A1X(C1CO.A0A(notesSettingsCreationController.A02), 36320077410680829L);
                        NotesAudienceControlType notesAudienceControlTypeA01 = ((C126815yE) C273418w.A0D(notesSettingsCreationController.A07)).A01();
                        int iA00 = ((C126815yE) C273418w.A0D(notesSettingsCreationController.A07)).A00();
                        int iOrdinal = notesAudienceControlTypeA01.ordinal();
                        if (iOrdinal == 0) {
                            i3 = 2132029273;
                        } else if (iOrdinal == 1) {
                            strA0t = C18N.A0t(context4, 2132029266);
                            i4 = 2132029310;
                            if (zA1X) {
                                i4 = 2132029309;
                            }
                            c23943BRu = new C23943BRu(strA0t, C18N.A0t(context4, i4), iA00, 1);
                            if (c23943BRu == c0ay9) {
                            }
                        } else if (iOrdinal == 2) {
                            c23943BRu = NotesSettingsCreationController.A00(context4, notesSettingsCreationController, this, iA00, zA1X);
                            if (c23943BRu == c0ay9) {
                                return c0ay9;
                            }
                        } else if (iOrdinal == 3) {
                            i3 = 2132029277;
                        } else {
                            if (iOrdinal != 4) {
                                throw C18N.A16();
                            }
                            i3 = 2132029280;
                        }
                        strA0t = C18N.A0t(context4, i3);
                        i4 = 2132029312;
                        if (zA1X) {
                            i4 = 2132029311;
                        }
                        c23943BRu = new C23943BRu(strA0t, C18N.A0t(context4, i4), iA00, 1);
                        if (c23943BRu == c0ay9) {
                        }
                    }
                    C24750yX.A0O("context");
                    throw C0RU.createAndThrow();
                }
                if (i23 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(c23943BRu);
                C23943BRu c23943BRu2 = (C23943BRu) c23943BRu;
                NotesCreationFragment notesCreationFragment3 = (NotesCreationFragment) this.A01;
                BSc bSc = notesCreationFragment3.A0C;
                if (bSc != null) {
                    NotesCreationFragment.A06(BSc.A00(c23943BRu2, bSc, null, 2046, false, false, false, false), notesCreationFragment3);
                    return C0Es.A00;
                }
                str3 = "viewDataModel";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 20:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                NotesCreationFragment notesCreationFragment4 = (NotesCreationFragment) A00(c23943BRu, this);
                C0K4 c0k4 = notesCreationFragment4.A0a;
                c0k4.getValue();
                str3 = "fbUserSession";
                if (notesCreationFragment4.A05 != null) {
                    if (C18N.A1X(C1CO.A03(), 72340576551638540L)) {
                        c0k4.getValue();
                        if (notesCreationFragment4.A05 != null) {
                            if (!C18N.A1X(C1CO.A03(), 72340576554128923L)) {
                                c0k4.getValue();
                                if (notesCreationFragment4.A05 != null) {
                                    break;
                                }
                            }
                            FbUserSession fbUserSession3 = notesCreationFragment4.A05;
                            if (fbUserSession3 != null) {
                                NoteEasterEggManager noteEasterEggManager = (NoteEasterEggManager) C1C7.A05(fbUserSession3, 82484);
                                if (notesCreationFragment4.A00 != null) {
                                    this.A00 = 1;
                                    objA002 = noteEasterEggManager.A01(this);
                                    break;
                                }
                                C24750yX.A0O("context");
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = ((NotesCreationFragment) A00(c23943BRu, this)).A0I;
                if (notesCreationScreenInfoManager == null) {
                    C24750yX.A0O("notesCreationScreenInfoManager");
                    throw C0RU.createAndThrow();
                }
                notesCreationScreenInfoManager.A03(NotesAudienceControlType.A06);
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                DUV duv = (DUV) A00(c23943BRu, this);
                C07400Ar c07400Ar2 = new C07400Ar(new C22471AmB(C0B4.A00(C0RG.A00, duv.A05, -1), (InterfaceC09350Kg) null, duv, 26));
                C22418AlI c22418AlI = new C22418AlI(duv, 31);
                this.A00 = 1;
                objA002 = c07400Ar2.collect(c22418AlI, this);
                break;
            case 23:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C4BV c4bv = (C4BV) A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = c4bv.AAi(this);
                break;
            case 24:
                C0AY c0ay10 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C0AX.A01(c23943BRu);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 3000L) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                ((C2JG) this.A01).A02();
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C26171CVt c26171CVt = (C26171CVt) A00(c23943BRu, this);
                int i28 = c26171CVt.A00 + 1;
                c26171CVt.A00 = i28;
                if (i28 == 1) {
                    C78333kU.A00.A04("SessionAudioLevelsProvider", "Starting audio level updates", null);
                    InterfaceC880948m interfaceC880948m2 = c26171CVt.A06;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C22471AmB(c03gA0x, (InterfaceC09350Kg) null, c26171CVt, 29), c26171CVt.A05, 3);
                    c03gA0x.element = c42701u9A02;
                    c26171CVt.A06 = c42701u9A02;
                }
                return C0Es.A00;
            case 26:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C26171CVt c26171CVt2 = (C26171CVt) A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = C22471AmB.A00(c26171CVt2, this);
                break;
            case 27:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27372Ctf c27372Ctf = (C27372Ctf) A00(c23943BRu, this);
                Boolean bool = c27372Ctf.A00;
                if (bool != null && !bool.equals(c27372Ctf.A01)) {
                    C78333kU.A00.A03("SessionAudioStateProvider", "Optimistic override timeout for bot audio state. Falling back to rsys value.");
                    c27372Ctf.A01 = bool;
                    AbstractC22356AkH.A1U(c27372Ctf.A05, bool);
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 == 1) {
                        C0AX.A01(c23943BRu);
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C0AX.A01(c23943BRu);
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, 500L) == c0ay) {
                    return c0ay;
                }
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                C22689App c22689App = new C22689App(this.A01, null, 27);
                this.A00 = 2;
                objA002 = AbstractC42681u7.A00(this, abstractC75223cg, c22689App);
                break;
            case 29:
                C0AY c0ay11 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) A00(c23943BRu, this);
                    C0WF c0wf2 = ((A10) C273418w.A0D(messengerMetaAiRealTimeSessionController.A06)).A04;
                    C22418AlI c22418AlI2 = new C22418AlI(messengerMetaAiRealTimeSessionController, 32);
                    this.A00 = 1;
                    if (c0wf2.collect(c22418AlI2, this) == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                throw AbstractC22352AkD.A0t();
            case 30:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return obj;
                }
                Function1 function12 = ((CEW) ((CUs) A00(c23943BRu, this))).A01;
                this.A00 = 1;
                objA00 = function12.invoke(this);
                return objA00 != c0ay ? objA00 : c0ay;
            case 31:
                C0AY c0ay12 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) A00(c23943BRu, this);
                    InterfaceC12090Wz interfaceC12090Wz2 = (InterfaceC12090Wz) metaAiRsysSdkRealTimeSession.A0F.getValue();
                    C22418AlI c22418AlI3 = new C22418AlI(metaAiRsysSdkRealTimeSession, 33);
                    this.A00 = 1;
                    if (interfaceC12090Wz2.collect(c22418AlI3, this) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                throw AbstractC22352AkD.A0t();
            case 32:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                C0AX.A01(c23943BRu);
                C070909i c070909iA0M = C18O.A0M();
                C43021uj c43021uj = (C43021uj) this.A01;
                C0WF c0wf3 = c43021uj.A0R;
                C22471AmB c22471AmB = new C22471AmB(c070909iA0M, (InterfaceC09350Kg) null, c43021uj, 32);
                this.A00 = 1;
                objA002 = C0B1.A00(this, c22471AmB, c0wf3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27350CtC c27350CtC = (C27350CtC) A00(c23943BRu, this);
                C194979Hm c194979Hm = (C194979Hm) c27350CtC.A07.getValue();
                if (c194979Hm != null && c194979Hm.A00) {
                    Function0 function0 = c27350CtC.A01;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    c27350CtC.A01 = null;
                }
                return C0Es.A00;
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27350CtC c27350CtC2 = (C27350CtC) A00(c23943BRu, this);
                if (c27350CtC2.A03.incrementAndGet() == 1) {
                    C23012AvR c23012AvR = new C23012AvR(AnonymousClass001.A09(), c27350CtC2, c27350CtC2.A05);
                    c27350CtC2.A00 = c23012AvR;
                    c27350CtC2.A02.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c23012AvR);
                    C22449Alp c22449Alp = new C22449Alp(46, c23012AvR, c27350CtC2);
                    Activity activityA0D = ((C1GO) C272118f.A01(65725)).A0D();
                    C22688Apo c22688Apo = null;
                    if (!(activityA0D instanceof FbFragmentActivity) || (fbFragmentActivity = (FbFragmentActivity) activityA0D) == null) {
                        c78333kU = C78333kU.A00;
                        str = "MessengerAndroidKeyEventDelegate";
                        str2 = "Activity is not FbFragmentActivity. Key event delegate not set up.";
                    } else if (fbFragmentActivity.isFinishing() || fbFragmentActivity.isDestroyed()) {
                        c78333kU = C78333kU.A00;
                        str = "MessengerAndroidKeyEventDelegate";
                        str2 = "Don't add a listener if the Activity is about to be destroyed.";
                    } else {
                        C36747Hcb c36747Hcb = new C36747Hcb(fbFragmentActivity, c22449Alp, 1);
                        fbFragmentActivity.A5G(c36747Hcb);
                        c22688Apo = new C22688Apo(22, fbFragmentActivity, c36747Hcb);
                        c27350CtC2.A01 = c22688Apo;
                        if (c22688Apo == null) {
                            C78333kU.A00.A03("AndroidVolumeChangeObserver", "Failed to register key event listener");
                        }
                    }
                    c78333kU.A04(str, str2, null);
                    c27350CtC2.A01 = c22688Apo;
                    if (c22688Apo == null) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                i2 = 1;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                interfaceC880948m = ((SurfaceViewVideoViewController) A00(c23943BRu, this)).A0F;
                if (interfaceC880948m != null) {
                    return null;
                }
                this.A00 = i2;
                objA002 = interfaceC880948m.Bcs(this);
                break;
            case 36:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                i2 = 1;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                interfaceC880948m = ((SurfaceViewVideoViewController) A00(c23943BRu, this)).A0E;
                if (interfaceC880948m != null) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay13 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    C0AX.A01(c23943BRu);
                    this.A00 = 1;
                    if (AbstractC22357AkI.A0m(this) == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                ((Runnable) this.A01).run();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(c23943BRu);
                AbstractC39001IeZ.A00();
                throw null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C176438Lq c176438Lq = (C176438Lq) A00(c23943BRu, this);
                c176438Lq.A01 = null;
                C176448Lr c176448Lr = c176438Lq.A05;
                Handler handler = c176448Lr.A05;
                handler.removeCallbacks(c176448Lr.A08);
                handler.removeCallbacks(c176448Lr.A07);
                if (c176448Lr.A09.compareAndSet(true, false)) {
                    Ringtone ringtone = c176448Lr.A01;
                    if (ringtone != null) {
                        ringtone.stop();
                    }
                    c176448Lr.A01 = null;
                    c176448Lr.A02 = null;
                }
                c176448Lr.A00 = 0;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i38 = this.A00;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = metaAiRsysSdkRealTimeSession2.A00(null, this);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay14 = C0AY.A02;
                int i39 = this.A00;
                if (i39 == 0) {
                    long jA0C = AbstractC22358AkJ.A0C(((VoicemailCallLifecycle) A00(c23943BRu, this)).A04);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jA0C) == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                }
                C209019wb c209019wb = (C209019wb) C273418w.A0D(((VoicemailCallLifecycle) this.A01).A03);
                EnumC198229Yc[] enumC198229YcArr = c209019wb.A02;
                int i40 = 0;
                boolean z = true;
                do {
                    if (c209019wb.A00(enumC198229YcArr[i40].fileDescriptor)) {
                        z = z;
                        i40++;
                    }
                    return C0Es.A00;
                } while (i40 < 9);
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                int i41 = this.A00;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                CastToFriendsDialog castToFriendsDialog = (CastToFriendsDialog) A00(c23943BRu, this);
                InterfaceC17500kW interfaceC17500kW = ((C23123AxZ) castToFriendsDialog.A03.getValue()).A04;
                C22416AlG c22416AlG2 = new C22416AlG(castToFriendsDialog, null, 22);
                this.A00 = 1;
                objA002 = C0B1.A00(this, c22416AlG2, interfaceC17500kW);
                break;
            case 45:
                c0ay = C0AY.A02;
                int i42 = this.A00;
                if (i42 != 0) {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return C0Es.A00;
                }
                Object objA004 = A00(c23943BRu, this);
                this.A00 = 1;
                objA002 = AbstractC42831uN.A00(this, new C22416AlG(objA004, null, 28));
                break;
            case 46:
                c0ay = C0AY.A02;
                int i43 = this.A00;
                if (i43 != 0) {
                    if (i43 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return obj;
                }
                c40818JTt = ((C23123AxZ) A00(c23943BRu, this)).A02;
                this.A00 = 1;
                interfaceC09350Kg = null;
                abstractC63382trA14 = AbstractC22353AkE.A14();
                i = 26;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA14, new C22416AlG(c40818JTt, interfaceC09350Kg, i));
                if (objA00 != c0ay) {
                }
                break;
            case 47:
                c0ay = C0AY.A02;
                int i44 = this.A00;
                if (i44 != 0) {
                    if (i44 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c23943BRu);
                    return obj;
                }
                c40818JTt = ((C23123AxZ) A00(c23943BRu, this)).A02;
                this.A00 = 1;
                interfaceC09350Kg = null;
                abstractC63382trA14 = AbstractC22353AkE.A14();
                i = 24;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA14, new C22416AlG(c40818JTt, interfaceC09350Kg, i));
                if (objA00 != c0ay) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay15 = C0AY.A02;
                int i45 = this.A00;
                if (i45 != 0 && i45 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(c23943BRu);
                do {
                    DetectController detectController = (DetectController) this.A01;
                    AtomicBoolean atomicBoolean = detectController.A05;
                    if (atomicBoolean.get()) {
                        DetectKitV2 detectKitV2 = detectController.A04;
                        if (detectKitV2.isLibraryQueueEmpty()) {
                            C5HX c5hxA00 = AbstractC156507Vk.A00();
                            C5HX c5hx = detectController.A00;
                            C24750yX.A0G(c5hx, 0);
                            Instant instant = c5hxA00.A00;
                            long epochSecond = instant.getEpochSecond();
                            Instant instant2 = c5hx.A00;
                            long jA06 = C065606s.A06(AbstractC065506r.A03(C06q.A08, epochSecond - instant2.getEpochSecond()), AbstractC065506r.A02(C06q.A07, instant.getNano() - instant2.getNano()));
                            long j3 = detectController.A02;
                            if (C065606s.A03(jA06, j3) < 0) {
                                C065606s.A08(C065606s.A05(j3, jA06));
                            } else {
                                detectController.A00 = c5hxA00;
                            }
                        }
                        for (NativeCodeModification nativeCodeModification : detectKitV2.runLibraryScan(false)) {
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(detectController.A03), C18M.A00(2106));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("library_name", nativeCodeModification.libraryName);
                                c62112rgA0A.A6X("hook_offset", AbstractC22352AkD.A0l(nativeCodeModification.offset));
                                c62112rgA0A.A7f(AbstractC93724aA.A00(152), nativeCodeModification.name);
                                c62112rgA0A.Beo();
                            }
                        }
                        this.A00 = 1;
                    }
                    atomicBoolean.compareAndSet(true, false);
                    return C0Es.A00;
                } while (AbstractC43261vF.A00(this) != c0ay15);
                return c0ay15;
            case 49:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((R8C) A00(c23943BRu, this)).A05();
                return C0Es.A00;
        }
    }
}
