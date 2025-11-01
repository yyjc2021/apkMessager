package p000X;

import android.bluetooth.BluetoothGatt;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.ipc.model.FacebookPhonebookContact;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.prefetcher.AiBotConversationHistoryPrefetcher;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing;
import com.facebook.messenger.neue.settings.avatar.plugins.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.service.MetaAICallDismissalService;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.music.lyrics.LyricSuggestionsFetcher;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.note.p096ui.creation.inspiration.NoteCreationInspirationFetcher;
import com.facebook.presence.note.p096ui.nux.model.NuxStatus;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.tooltip.QPTooltipImpl;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rtc.screenshare.casttofriends.StartCastCallUseCase;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.wearable.mediastream.p118ul.voltron.loader.impl.MediaStreamLibraryLoaderImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.AmB */
/* loaded from: classes6.dex */
public final class C22471AmB extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f936$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22471AmB(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f936$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0072 A[PHI: r2
      0x0072: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:59:0x0043, B:66:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(C26171CVt c26171CVt, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        int audioLevel;
        long j;
        CallParticipant callParticipant;
        AudioApi audioApi;
        if (C23000AvB.A01(21, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(interfaceC09350Kg);
            }
        }
        Object obj = c23000AvB.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c26171CVt = (C26171CVt) c23000AvB.A01;
        }
        C0AX.A01(obj);
        do {
            InterfaceC186928qq interfaceC186928qq = c26171CVt.A02.A02;
            int audioLevel2 = 0;
            if (interfaceC186928qq != null && (audioApi = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qq)) != null) {
                audioLevel2 = audioApi.getAudioLevel(ConstantsKt.CAMERA_ID_FRONT, 9);
            }
            String str = c26171CVt.A04;
            if (str != null) {
                InterfaceC186928qq interfaceC186928qq2 = c26171CVt.A02.A02;
                audioLevel = 0;
                if (interfaceC186928qq2 != null) {
                    AudioApi audioApi2 = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qq2);
                    if (audioApi2 != null) {
                        audioLevel = audioApi2.getAudioLevel(str, 1);
                    }
                } else {
                    audioLevel = 0;
                }
            } else {
                CallModel callModelA0i = AbstractC165637oT.A0i(c26171CVt.A03);
                str = (callModelA0i == null || (callParticipant = callModelA0i.selfParticipant) == null) ? null : callParticipant.userId;
                c26171CVt.A04 = str;
                if (str == null) {
                }
            }
            AbstractC22356AkH.A1U(c26171CVt.A08, new IFC(audioLevel2, audioLevel, 7));
            j = c26171CVt.A01;
            c23000AvB.A01 = c26171CVt;
            c23000AvB.A00 = 1;
        } while (AbstractC43451vZ.A01(c23000AvB, j) != c0ay);
        return c0ay;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        Object obj5;
        int i2;
        C22471AmB c22471AmB;
        Object obj6;
        Object obj7;
        int i3;
        Object obj8;
        Object obj9;
        int i4;
        C22471AmB c22471AmB2;
        switch (this.f936$t) {
            case 0:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 0;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 1;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 2:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 2;
                c22471AmB2 = new C22471AmB(obj7, interfaceC09350Kg, obj6, i3);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 3:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 3;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 4:
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 4;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 5:
                obj4 = this.A02;
                obj2 = this.A03;
                obj3 = this.A01;
                i = 5;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 6:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 6;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 7:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 7;
                c22471AmB2 = new C22471AmB(obj8, interfaceC09350Kg, obj9, i4);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 8:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 8;
                c22471AmB2 = new C22471AmB(obj8, interfaceC09350Kg, obj9, i4);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 9:
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 9;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 10:
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 10;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 11:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 11;
                c22471AmB2 = new C22471AmB(obj7, interfaceC09350Kg, obj6, i3);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 12:
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 12;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 13:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 13;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 14:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 14;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 15:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 15;
                c22471AmB2 = new C22471AmB(obj7, interfaceC09350Kg, obj6, i3);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 16:
                obj4 = this.A02;
                obj2 = this.A03;
                obj3 = this.A01;
                i = 16;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 17:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 17;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 18:
                obj3 = this.A01;
                obj2 = this.A03;
                obj4 = this.A02;
                i = 18;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 19:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 19;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 20:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 20;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 21:
                obj3 = this.A01;
                obj2 = this.A03;
                obj4 = this.A02;
                i = 21;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 22:
                obj5 = this.A03;
                i2 = 22;
                return new C22471AmB(obj5, interfaceC09350Kg, i2);
            case 23:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 23;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 24:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 24;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 25:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 25;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 26:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 26;
                c22471AmB2 = new C22471AmB(obj8, interfaceC09350Kg, obj9, i4);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 27:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 27;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 28:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 28;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 29:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 29;
                c22471AmB2 = new C22471AmB(obj7, interfaceC09350Kg, obj6, i3);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 30:
                obj4 = this.A02;
                obj2 = this.A03;
                obj3 = this.A01;
                i = 30;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 31:
                obj3 = this.A01;
                obj4 = this.A02;
                obj2 = this.A03;
                i = 31;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 32:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 32;
                c22471AmB2 = new C22471AmB(obj8, interfaceC09350Kg, obj9, i4);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 33;
                c22471AmB2 = new C22471AmB(obj8, interfaceC09350Kg, obj9, i4);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
            case 34:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 34;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj4 = this.A02;
                obj2 = this.A03;
                obj3 = this.A01;
                i = 35;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 36:
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 36;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj5 = this.A03;
                i2 = 37;
                return new C22471AmB(obj5, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 38;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 39;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c22471AmB = new C22471AmB(this.A01, this.A02, interfaceC09350Kg, 40);
                c22471AmB.A03 = obj;
                return c22471AmB;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A01;
                obj2 = this.A03;
                obj4 = this.A02;
                i = 41;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 42;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 43;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 44:
                obj3 = this.A01;
                obj2 = this.A03;
                obj4 = this.A02;
                i = 44;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 45:
                obj4 = this.A02;
                obj3 = this.A01;
                obj2 = this.A03;
                i = 45;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 46:
                c22471AmB = new C22471AmB(this.A01, this.A02, interfaceC09350Kg, 46);
                c22471AmB.A03 = obj;
                return c22471AmB;
            case 47:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 47;
                return new C22471AmB(obj4, obj3, obj2, interfaceC09350Kg, i);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C22471AmB(interfaceC09350Kg, (InterfaceC43091uq) this.A01);
            default:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 49;
                c22471AmB2 = new C22471AmB(obj7, interfaceC09350Kg, obj6, i3);
                c22471AmB2.A02 = obj;
                return c22471AmB2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22471AmB) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1313:0x0ca2, code lost:
    
        if (r5.collect(r2, r45) == r1) goto L1314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:856:0x0140, code lost:
    
        if (r4 == r3) goto L857;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1253:0x0aa3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1272:0x0b26  */
    /* JADX WARN: Removed duplicated region for block: B:1291:0x0bb5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1311:0x0c86 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1314:0x0ca4 A[PHI: r1
      0x0ca4: PHI (r1v322 java.lang.Object) = (r1v119 java.lang.Object), (r1v266 java.lang.Object), (r1v323 java.lang.Object) binds: [B:1310:0x0c84, B:907:0x02c3, B:1313:0x0ca2] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1412:0x0f35  */
    /* JADX WARN: Removed duplicated region for block: B:1414:0x0f4b  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x0fcd  */
    /* JADX WARN: Removed duplicated region for block: B:1469:0x1110  */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x1142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1484:0x116b A[PHI: r2 r3 r4
      0x116b: PHI (r2v6 X.AxH) = (r2v4 X.AxH), (r2v61 X.AxH) binds: [B:1480:0x1159, B:1444:0x1025] A[DONT_GENERATE, DONT_INLINE]
      0x116b: PHI (r3v5 boolean) = (r3v2 boolean), (r3v9 boolean) binds: [B:1480:0x1159, B:1444:0x1025] A[DONT_GENERATE, DONT_INLINE]
      0x116b: PHI (r4v7 X.0WC) = (r4v6 X.0WC), (r4v20 X.0WC) binds: [B:1480:0x1159, B:1444:0x1025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:816:0x0096 A[Catch: all -> 0x00b1, TryCatch #6 {all -> 0x00b1, blocks: (B:807:0x0071, B:810:0x0080, B:814:0x0090, B:816:0x0096, B:821:0x00ab, B:813:0x008d, B:809:0x007c), top: B:1501:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:821:0x00ab A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #6 {all -> 0x00b1, blocks: (B:807:0x0071, B:810:0x0080, B:814:0x0090, B:816:0x0096, B:821:0x00ab, B:813:0x008d, B:809:0x007c), top: B:1501:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:916:0x02ee A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.8rQ] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v150 */
    /* JADX WARN: Type inference failed for: r4v151 */
    /* JADX WARN: Type inference failed for: r4v166 */
    /* JADX WARN: Type inference failed for: r4v167 */
    /* JADX WARN: Type inference failed for: r4v168 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:817:0x00a6 -> B:810:0x0080). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        Object obj2;
        C23110AxH c23110AxH;
        C0WC c0wc;
        BSW bsw;
        Integer num;
        Object obj3;
        Object obj4;
        C23923BRa c23923BRaA01;
        C0WC c0wc2;
        boolean z2;
        C27846D9n c27846D9n;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        Object obj5;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        Object value;
        ImmutableList immutableList;
        boolean z3;
        Object obj6;
        Object value2;
        ImmutableList immutableList2;
        boolean z4;
        ImmutableList immutableListA0c;
        Object value3;
        BTC btc;
        ImmutableList immutableList3;
        List<String> list;
        C0AY c0ay;
        Object objA0F;
        C0AY c0ay2;
        Object objA00;
        C03G c03g;
        C0AY c0ay3;
        Object objA01;
        String str;
        String str2;
        ECD ecd;
        Object obj7;
        LyricSuggestionsFetcher lyricSuggestionsFetcher;
        MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment;
        Object obj8;
        Object obj9;
        NotesAudienceControlType notesAudienceControlType;
        CMM cmm;
        InterfaceC17500kW interfaceC17500kWA01;
        InterfaceC17470kT c187218rP;
        Object obj10;
        Uri uriA04;
        InputStream inputStreamOpenInputStream;
        boolean z5;
        Object obj11;
        C0Es c0Es;
        Object obj12;
        C0AY c0ay4;
        Object objCollect;
        Object objA02;
        Object obj13;
        MediaStreamLibraryLoaderImpl mediaStreamLibraryLoaderImpl;
        C48M c48m;
        C4CZ c4cz;
        C43161ux c43161uxBcq;
        Object obj14;
        C2JG c2jg;
        Object f;
        ?? A04 = obj;
        switch (this.f936$t) {
            case 0:
                C0AY c0ay5 = C0AY.A02;
                int i = this.A00;
                z = true;
                if (i == 0) {
                    C0AX.A01(A04);
                    C27165Cpw c27165Cpw = (C27165Cpw) ((C23110AxH) this.A03).A09.getValue();
                    String strA0i = C18P.A0i();
                    String str3 = ((MsgrQuicksnapAudienceList) this.A01).A02;
                    this.A00 = 1;
                    Object objA022 = ((MsgrQuicksnapAudienceRepositoryImpl) C273418w.A0D(c27165Cpw.A00)).A02(strA0i, str3, this);
                    obj2 = objA022;
                    if (objA022 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj2 = A04;
                }
                boolean zA1U = AnonymousClass001.A1U(obj2);
                c23110AxH = (C23110AxH) this.A03;
                c0wc = c23110AxH.A0E;
                if (zA1U) {
                    c23110AxH.A04 = z;
                    bsw = (BSW) this.A02;
                    num = C0RG.A0j;
                } else {
                    bsw = (BSW) this.A02;
                    num = C0RG.A0Y;
                }
                BSW.A01(bsw, num, bsw.A02, bsw.A03, c0wc);
                return C0Es.A00;
            case 1:
                C0AY c0ay6 = C0AY.A02;
                z = true;
                if (this.A00 == 0) {
                    C0AX.A01(A04);
                    if (((BSW) this.A02).A06 || this.A01 == null) {
                        C23110AxH c23110AxH2 = (C23110AxH) this.A03;
                        c23110AxH2.A05 = true;
                        D8H.A00(EnumC26020CNu.CREATE_BUTTON, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.FRIEND_SELECTOR, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(c23110AxH2.A07));
                        C27243CrH c27243CrH = (C27243CrH) ((C23110AxH) this.A03).A08.getValue();
                        String strA0i2 = C18P.A0i();
                        BSW bsw2 = (BSW) this.A02;
                        String strA0r = (bsw2.A05 || bsw2.A00 <= 1) ? "" : AbstractC93744aC.A0r(bsw2.A03);
                        String str4 = ((BSW) this.A02).A02;
                        List listA0m = AbstractC12100Xa.A0m(C23110AxH.A00((C23110AxH) this.A03));
                        this.A00 = 1;
                        A04 = AbstractC165627oS.A0y(c27243CrH.A00).BcV(str4) ? ((MsgrQuicksnapAudienceRepositoryImpl) C273418w.A0D(c27243CrH.A01)).A01(strA0i2, strA0r, str4, listA0m, this) : C18N.A0g();
                        if (A04 == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        D8H.A00(EnumC26020CNu.SAVE_BUTTON, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.FRIEND_SELECTOR, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(((C23110AxH) this.A03).A07));
                        C27244CrI c27244CrI = (C27244CrI) ((C23110AxH) this.A03).A0A.getValue();
                        String strA0i3 = C18P.A0i();
                        String str5 = ((MsgrQuicksnapAudienceList) this.A01).A02;
                        BSW bsw3 = (BSW) this.A02;
                        String strA0r2 = (bsw3.A05 || bsw3.A00 <= 1) ? "" : AbstractC93744aC.A0r(bsw3.A03);
                        String str6 = ((BSW) this.A02).A02;
                        List listA0m2 = AbstractC12100Xa.A0m(C23110AxH.A00((C23110AxH) this.A03));
                        C23110AxH c23110AxH3 = (C23110AxH) this.A03;
                        Set set = c23110AxH3.A03;
                        if (set == null) {
                            C24750yX.A0O("initialSelectedUsers");
                            throw C0RU.createAndThrow();
                        }
                        List listA0m3 = AbstractC12100Xa.A0m(AbstractC061104s.A02((Iterable) c23110AxH3.A0G.getValue(), set));
                        this.A00 = 2;
                        if (AbstractC165627oS.A0y(c27244CrI.A00).BcV(str6)) {
                            A04 = ((MsgrQuicksnapAudienceRepositoryImpl) C273418w.A0D(c27244CrI.A01)).A00(strA0i3, str5, strA0r2, str6, listA0m2, listA0m3, this);
                        }
                        if (A04 == c0ay6) {
                        }
                    }
                    BSW.A01(bsw, num, bsw.A02, bsw.A03, c0wc);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                boolean zA1U2 = AnonymousClass001.A1U(A04);
                c23110AxH = (C23110AxH) this.A03;
                c0wc = c23110AxH.A0E;
                if (!zA1U2) {
                    bsw = (BSW) this.A02;
                    num = C0RG.A0N;
                }
                BSW.A01(bsw, num, bsw.A02, bsw.A03, c0wc);
                return C0Es.A00;
            case 2:
                C0AY c0ay7 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(A04);
                    Object obj15 = this.A02;
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) ((C23087Awt) ((MsgrQuicksnapComposerFragment) this.A03).A0O.getValue()).A06.getValue();
                    C28965Djj c28965Djj = new C28965Djj(8, this.A01, this.A03, obj15);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(c28965Djj, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                }
                throw AbstractC22352AkD.A0t();
            case 3:
                C0AY c0ay8 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(A04);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 1500L) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                }
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A03;
                ViewGroup viewGroup = (ViewGroup) this.A01;
                FbFrameLayout fbFrameLayout = (FbFrameLayout) this.A02;
                C24750yX.A0F(fbFrameLayout);
                MsgrQuicksnapComposerFragment.A09(viewGroup, msgrQuicksnapComposerFragment, fbFrameLayout);
                return C0Es.A00;
            case 4:
                C0AY c0ay9 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(A04);
                    FbUserSession fbUserSession = ((CUA) this.A02).A00;
                    this.A00 = 1;
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                    ((S0M) AbstractC29061Hl.A06(fbUserSession, 66310)).A02(new DI8(c42811uKA0w, 2), null, null, "MG_PrivateSharingMetadata");
                    Object objA0F2 = c42811uKA0w.A0F();
                    obj3 = objA0F2;
                    if (objA0F2 == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i4 != 1) {
                        C0AX.A01(A04);
                        obj4 = A04;
                        HT4 ht4 = (HT4) ((AbstractC1519679d) obj4).A03;
                        c23923BRaA01 = AbstractC27710D0v.A01((ht4 != null || (ht4A0J = C18N.A0J(ht4, BN3.class, 308773152, -59921941)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BN1.class, -227809387, 343594153)) == null) ? null : (BN0) AbstractC165607oQ.A0H(ht4A0J2, BN0.class, 364537178, -342330206));
                        C27846D9n c27846D9n2 = (C27846D9n) this.A03;
                        if (c23923BRaA01 == null) {
                            AbstractC22356AkH.A1U(c27846D9n2.A04, C24750yX.A07(c23923BRaA01));
                            c27846D9n = (C27846D9n) this.A03;
                            C27846D9n.A01(c27846D9n, (CUA) this.A02);
                            return C0Es.A00;
                        }
                        c0wc2 = c27846D9n2.A02;
                        z2 = false;
                        AbstractC22356AkH.A1U(c0wc2, z2);
                        return C0Es.A00;
                    }
                    C0AX.A01(A04);
                    obj3 = A04;
                }
                C92434Tx c92434Tx = (C92434Tx) obj3;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                String str7 = ((CUA) this.A02).A02;
                if (str7 == null) {
                    throw AnonymousClass001.A0O();
                }
                graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str7);
                graphQlQueryParamSetA0U.A03("include_story");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BN4.class, null, "VideoXMADeidentifiedQuery", null, "fbandroid", null, -1546785457, 1536, 3735277496L, 3735277496L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                C92434Tx.A00(c92434Tx, c84793wtA0F);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(((CUA) this.A02).A00, c84793wtA0F);
                this.A00 = 2;
                Object objA002 = C5L7.A00(settableFutureA0T, this);
                obj4 = objA002;
                if (objA002 == c0ay9) {
                    return c0ay9;
                }
                HT4 ht42 = (HT4) ((AbstractC1519679d) obj4).A03;
                if (ht42 != null) {
                    c23923BRaA01 = AbstractC27710D0v.A01((ht42 != null || (ht4A0J = C18N.A0J(ht42, BN3.class, 308773152, -59921941)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BN1.class, -227809387, 343594153)) == null) ? null : (BN0) AbstractC165607oQ.A0H(ht4A0J2, BN0.class, 364537178, -342330206));
                    C27846D9n c27846D9n22 = (C27846D9n) this.A03;
                    if (c23923BRaA01 == null) {
                    }
                }
                return C0Es.A00;
            case 5:
                C0AY c0ay10 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(A04);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    String str8 = ((CUA) this.A02).A02;
                    if (str8 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    graphQlQueryParamSetA0U2.A06(TraceFieldType.VideoId, str8);
                    graphQlQueryParamSetA0U2.A05("scale", new Double(2.0d));
                    graphQlQueryParamSetA0U2.A06("render_location", "fb_shorts_tab");
                    graphQlQueryParamSetA0U2.A05("first_frame_thumbnail_width", AbstractC22352AkD.A0k((int) (AbstractC22356AkH.A0D().widthPixels * 0.5f)));
                    graphQlQueryParamSetA0U2.A05("first_frame_thumbnail_height", AbstractC22352AkD.A0k((int) (AbstractC22356AkH.A0D().heightPixels * 0.5f)));
                    C84783ws c84783ws = new C84783ws(BK8.class, null, "MessengerReelsRootVideoQuery", null, "fbandroid", null, 1420010514, 0, 1146278938L, 1146278938L, false, true);
                    AbstractC22362AkN.A1K(graphQlQueryParamSetA0U2, c84783ws);
                    C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
                    AbstractC93754aD.A1B(c84793wtA07, false);
                    SettableFuture settableFutureA0T2 = AbstractC93744aC.A0T(((CUA) this.A02).A00, c84793wtA07);
                    this.A00 = 1;
                    Object objA003 = C5L7.A00(settableFutureA0T2, this);
                    obj5 = objA003;
                    if (objA003 == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj5 = A04;
                }
                HT4 ht43 = (HT4) ((AbstractC1519679d) obj5).A03;
                C23923BRa c23923BRaA00 = AbstractC27710D0v.A00((ht43 == null || (ht4A0J3 = C18N.A0J(ht43, BK7.class, 112202875, -1914415906)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, BK6.class, -227809387, 1633464055)) == null) ? null : (BKO) AbstractC165607oQ.A0H(ht4A0J4, BKO.class, 174456963, -371200809));
                C27846D9n c27846D9n3 = (C27846D9n) this.A03;
                if (c23923BRaA00 != null) {
                    AbstractC22356AkH.A1U(c27846D9n3.A04, C24750yX.A07(c23923BRaA00));
                    c27846D9n = (C27846D9n) this.A03;
                    C27846D9n.A01(c27846D9n, (CUA) this.A02);
                    return C0Es.A00;
                }
                c0wc2 = c27846D9n3.A02;
                z2 = false;
                AbstractC22356AkH.A1U(c0wc2, z2);
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C27414Cue c27414Cue = (C27414Cue) C273418w.A0D(((C125125um) this.A03).A08);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A02;
                C24750yX.A0G(fbUserSession2, 0);
                if (threadKey == null || !ThreadKey.A0Y(threadKey)) {
                    return null;
                }
                return c27414Cue.A00(fbUserSession2, threadKey.A01).get();
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C4D0 c4d0 = (C4D0) this.A02;
                C22556Anb.A00(this.A01, this.A03, c4d0, 9);
                C22556Anb.A00(this.A01, this.A03, c4d0, 10);
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C4D0 c4d02 = (C4D0) this.A02;
                C22556Anb.A00(this.A01, this.A03, c4d02, 12);
                C22556Anb.A00(this.A01, this.A03, c4d02, 13);
                return C0Es.A00;
            case 9:
                C0AY c0ay11 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(A04);
                    C0WC c0wc3 = ((C23145Axw) this.A03).A03;
                    do {
                        value = c0wc3.getValue();
                        BTC btc2 = (BTC) value;
                        immutableList = (ImmutableList) btc2.A02;
                        z3 = btc2.A01;
                        C24750yX.A0G(immutableList, 0);
                    } while (!c0wc3.AH4(value, new BTC(immutableList, z3, true)));
                    Cn7 cn7 = ((C23145Axw) this.A03).A01;
                    Object obj16 = this.A02;
                    Object obj17 = this.A01;
                    this.A00 = 1;
                    Object objA004 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22471AmB(obj16, obj17, cn7, null, 10));
                    obj6 = objA004;
                    if (objA004 == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj6 = A04;
                }
                AbstractC26050CPt abstractC26050CPt = (AbstractC26050CPt) obj6;
                boolean z6 = abstractC26050CPt instanceof C5b;
                C23145Axw c23145Axw = (C23145Axw) this.A03;
                if (z6) {
                    List<FacebookPhonebookContact> list2 = ((C5b) abstractC26050CPt).A00;
                    if (list2 == null || list2.isEmpty()) {
                        immutableListA0c = C18N.A0c();
                    } else {
                        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                        for (FacebookPhonebookContact facebookPhonebookContact : list2) {
                            if (facebookPhonebookContact != null && (list = facebookPhonebookContact.A01) != null) {
                                for (String str9 : list) {
                                    String str10 = facebookPhonebookContact.name;
                                    if (str10 == null) {
                                        str10 = str9;
                                    }
                                    C24750yX.A0F(str10);
                                    C24750yX.A0F(str9);
                                    linkedHashSetA1B.add(new C23951BSo(str10, str9, C23145Axw.A00(str9), 8, 4));
                                }
                            }
                        }
                        immutableListA0c = AbstractC07670Bu.A00(linkedHashSetA1B);
                    }
                    c23145Axw.A00 = immutableListA0c;
                    C23145Axw c23145Axw2 = (C23145Axw) this.A03;
                    C0WC c0wc4 = c23145Axw2.A03;
                    do {
                        value3 = c0wc4.getValue();
                        btc = (BTC) value3;
                        immutableList3 = c23145Axw2.A00;
                        if (immutableList3 == null) {
                            C24750yX.A0O("_phoneContacts");
                            throw C0RU.createAndThrow();
                        }
                    } while (!c0wc4.AH4(value3, new BTC(immutableList3, btc.A01, false)));
                } else {
                    C0WC c0wc5 = c23145Axw.A03;
                    do {
                        value2 = c0wc5.getValue();
                        BTC btc3 = (BTC) value2;
                        immutableList2 = (ImmutableList) btc3.A02;
                        z4 = btc3.A00;
                        C24750yX.A0G(immutableList2, 0);
                    } while (!c0wc5.AH4(value2, new BTC(immutableList2, true, z4)));
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return obj;
                }
                C0AX.A01(A04);
                C273418w.A0G(((Cn7) this.A03).A00);
                Context context = (Context) this.A01;
                this.A00 = 1;
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                C42658KGc c42658KGc = new C42658KGc(c42811uKA0w2, 3);
                C24750yX.A0G(context, 0);
                C51q c51qA00 = AbstractC22359AkK.A0p().A00(context);
                String[] strArr = {AnonymousClass000.A00(0)};
                C6F3 c6f3 = new C6F3();
                c6f3.A00 = 1;
                c51qA00.AHe(new RequestPermissionsConfig(c6f3), new C42658KGc(c42658KGc, 2), strArr);
                objA0F = c42811uKA0w2.A0F();
                return objA0F != c0ay ? c0ay : objA0F;
            case 11:
                C0AY c0ay12 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(A04);
                    C4D0 c4d03 = (C4D0) this.A02;
                    C22411AlB c22411AlB = new C22411AlB(this.A03, null, 33);
                    C0AR c0ar = C0AR.A00;
                    Integer num2 = C0RG.A00;
                    C4BV[] c4bvArr = {AbstractC42681u7.A01(num2, c0ar, c22411AlB, c4d03), AbstractC42681u7.A01(num2, c0ar, new C22411AlB(this.A03, null, 32), c4d03)};
                    this.A00 = 1;
                    if (new C126945yW(c4bvArr).A00(this) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                }
                ((SearchPersistentStoreSync) this.A03).A08 = C0RG.A01;
                C34437GRw c34437GRwA00 = SearchPersistentStoreSync.A00((SearchPersistentStoreSync) this.A03);
                C34437GRw.A00(c34437GRwA00).markerEnd(628368671, (short) 2);
                C34437GRw.A02(c34437GRwA00);
                AbstractC22352AkD.A1R(this.A01);
                return C0Es.A00;
            case 12:
                c0ay2 = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                CUF cuf = (CUF) this.A03;
                C23948BRz c23948BRz = (C23948BRz) this.A02;
                Context context2 = (Context) this.A01;
                this.A00 = 1;
                objA00 = AbstractC42831uN.A00(this, new C29034Dlw(context2, c23948BRz, cuf, null));
                if (objA00 != c0ay2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return obj;
                }
                C0AX.A01(A04);
                CUF cuf2 = (CUF) this.A03;
                long j = Long.parseLong(((C23948BRz) this.A02).A05);
                this.A00 = 1;
                C42811uK c42811uKA0u = AbstractC22361AkM.A0u(this);
                ((C112715Pz) AbstractC29061Hl.A06(cuf2.A00, 66406)).A03(C22388Ako.A00(c42811uKA0u, 124), j);
                objA0F = c42811uKA0u.A0F();
                if (objA0F != c0ay) {
                }
                break;
            case 14:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                A04 = C0C4.A04("https://www.facebook.com/help/messenger-app/3636790753301830?cms_platform=android-app&helpref=platform_switcher&ref=learn_more");
                if (A04 != 0) {
                    ((C187228rQ) AbstractC165617oR.A0o(this.A03)).A04((Context) this.A01, A04, (FbUserSession) this.A02, EnumC93794aH.A0S);
                }
                return C0Es.A00;
            case 15:
                C0AY c0ay13 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(A04);
                    C4D0 c4d04 = (C4D0) this.A02;
                    ((HeraMessengerPluginImplementation) this.A03).A0Q.AAa("initial_device_discovery");
                    c03g = new C03G();
                    C03G c03g2 = new C03G();
                    LinkedDeviceManager linkedDeviceManager = (LinkedDeviceManager) this.A01;
                    C22707Aq7 c22707Aq7 = new C22707Aq7(linkedDeviceManager, c03g2, c03g);
                    linkedDeviceManager.addOnDeviceStateChangedListener(c22707Aq7);
                    c03g2.element = c22707Aq7;
                    c03g.element = AbstractC42681u7.A02(null, null, new C22689App(this.A03, null, 0), c4d04, 3);
                    this.A02 = c03g;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c03g = (C03G) this.A02;
                    C0AX.A01(A04);
                }
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g.element;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c03g.element = null;
                ((HeraMessengerPluginImplementation) this.A03).A0Q.AO7("initial_device_discovery");
                return C0Es.A00;
            case 16:
                c0ay3 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                MessengerNudityProtectionODMLInferencing messengerNudityProtectionODMLInferencing = (MessengerNudityProtectionODMLInferencing) this.A02;
                String str11 = ((RunnableC28566Dcu) this.A03).A02;
                byte[] bArr = (byte[]) this.A01;
                this.A00 = 1;
                objA01 = messengerNudityProtectionODMLInferencing.A01(null, str11, this, bArr);
                if (objA01 == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 17:
                c0ay3 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                MessengerNudityProtectionODMLInferencing messengerNudityProtectionODMLInferencing2 = (MessengerNudityProtectionODMLInferencing) this.A02;
                Bitmap bitmap = (Bitmap) ((C03G) this.A01).element;
                String str12 = ((RunnableC28567Dcv) this.A03).A02;
                this.A00 = 1;
                objA01 = messengerNudityProtectionODMLInferencing2.A01(bitmap, str12, this, null);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 18:
                C0AY c0ay14 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(A04);
                    FbUserSession fbUserSession3 = ((ThreadSettingsAvatarVersionKeyDataLoader) this.A03).A01;
                    long jA0B = AbstractC22358AkJ.A0B((User) this.A02);
                    this.A00 = 1;
                    Object objA023 = ((AvatarArtifactMsys) AbstractC29061Hl.A06(fbUserSession3, 82623)).A02(this, jA0B);
                    obj7 = objA023;
                    if (objA023 == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj7 = A04;
                }
                String str13 = (String) obj7;
                if (str13 != null && ((ThreadSettingsAvatarVersionKeyDataLoader) this.A03).A03.get()) {
                    ((ThreadSettingsAvatarVersionKeyDataLoader) this.A03).A02.A00(new C5TR(str13), null);
                }
                return C0Es.A00;
            case 19:
                c0ay3 = C0AY.A02;
                int i15 = this.A00;
                try {
                } catch (Throwable th) {
                    th = th;
                    str = "CustomizeNamojiHandler";
                    str2 = "Error removing namoji on server";
                    C18960nH.A0H(str, str2, th);
                    return C0Es.A00;
                }
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                SettableFuture settableFutureA06 = C1O9.A02(((C21370AJa) this.A03).A00).A06((C99824lL) this.A02);
                this.A00 = 1;
                objA01 = C5L7.A00(settableFutureA06, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 20:
                c0ay3 = C0AY.A02;
                int i16 = this.A00;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    str = "CustomizeNamojiHandler";
                    str2 = "Error setting namoji on server";
                    C18960nH.A0H(str, str2, th);
                    return C0Es.A00;
                }
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                SettableFuture settableFutureA062 = C1O9.A02(((C21370AJa) this.A03).A00).A06((C99824lL) this.A02);
                this.A00 = 1;
                objA01 = C5L7.A00(settableFutureA062, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 21:
                c0ay3 = C0AY.A02;
                int i17 = this.A00;
                try {
                } catch (Throwable th3) {
                    InAppPurchasesPrefetchCache inAppPurchasesPrefetchCache = (InAppPurchasesPrefetchCache) this.A03;
                    C104524v2 c104524v2 = inAppPurchasesPrefetchCache.A01;
                    if (c104524v2 != null) {
                        String str14 = inAppPurchasesPrefetchCache.A03;
                        Integer num3 = C0RG.A1O;
                        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(MJX.A0G.value, str14));
                        AbstractC48715NMr.A02(th3, linkedHashMapA07);
                        AbstractC26547CfV.A00(c104524v2, num3, linkedHashMapA07);
                    }
                    InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro = (InAppPurchasesPrefetchCacheCoro) this.A03;
                    if (C24750yX.areEqual(this.A02, inAppPurchasesPrefetchCacheCoro.A02) && (ecd = inAppPurchasesPrefetchCacheCoro.A00) != null) {
                        ecd.AH8(th3);
                    }
                }
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                Function2 function2 = (Function2) this.A01;
                C29978E3t c29978E3tA00 = C29978E3t.A00(this.A02, (InAppPurchasesPrefetchCacheCoro) this.A03, 16);
                this.A00 = 1;
                objA01 = function2.invoke(c29978E3tA00, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 22:
                C0AY c0ay15 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(A04);
                    BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A03;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    lyricSuggestionsFetcher = (LyricSuggestionsFetcher) AbstractC22353AkE.A0r(baseMigBottomSheetDialogFragment, 83148);
                    Context contextA0C = AbstractC22353AkE.A0C(this.A03);
                    MusicData musicData = ((MusicNotesSnippetEditorFragment) this.A03).A02;
                    if (musicData != null) {
                        long j2 = musicData.A01;
                        this.A01 = lyricSuggestionsFetcher;
                        this.A02 = contextA0C;
                        this.A00 = 1;
                        if (lyricSuggestionsFetcher.A00(this, j2) == c0ay15) {
                            return c0ay15;
                        }
                    }
                    C24750yX.A0O("musicData");
                    throw C0RU.createAndThrow();
                }
                if (i18 != 1) {
                    musicNotesSnippetEditorFragment = (MusicNotesSnippetEditorFragment) this.A01;
                    C0AX.A01(A04);
                    obj8 = A04;
                    musicNotesSnippetEditorFragment.A05 = (List) obj8;
                    MusicNotesSnippetEditorFragment.A06((MusicNotesSnippetEditorFragment) this.A03);
                    return C0Es.A00;
                }
                lyricSuggestionsFetcher = (LyricSuggestionsFetcher) this.A01;
                C0AX.A01(A04);
                musicNotesSnippetEditorFragment = (MusicNotesSnippetEditorFragment) this.A03;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                MusicData musicData2 = musicNotesSnippetEditorFragment.A02;
                if (musicData2 != null) {
                    long j3 = musicData2.A01;
                    this.A01 = musicNotesSnippetEditorFragment;
                    this.A02 = null;
                    this.A00 = 2;
                    Object objA012 = lyricSuggestionsFetcher.A01(this, j3);
                    obj8 = objA012;
                    if (objA012 == c0ay15) {
                        return c0ay15;
                    }
                    musicNotesSnippetEditorFragment.A05 = (List) obj8;
                    MusicNotesSnippetEditorFragment.A06((MusicNotesSnippetEditorFragment) this.A03);
                    return C0Es.A00;
                }
                C24750yX.A0O("musicData");
                throw C0RU.createAndThrow();
            case 23:
                C0AY c0ay16 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(A04);
                    NotesReactionsManager notesReactionsManager = (NotesReactionsManager) this.A02;
                    String string = this.A01.toString();
                    this.A00 = 1;
                    Object objA005 = notesReactionsManager.A00(string, this);
                    obj11 = objA005;
                    if (objA005 == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj11 = A04;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = ((Iterable) obj11).iterator();
                while (it.hasNext()) {
                    AbstractC11850Vz.A05(((LightweightInteractions) it.next()).A01, arrayListA0t);
                }
                List listA00 = C22559Ane.A00(arrayListA0t, 16);
                C126815yE c126815yE = (C126815yE) C273418w.A0D(((C122775qE) this.A03).A04);
                C28061Ce c28061Ce = C126815yE.A05;
                int iA05 = C18N.A05(C273418w.A0B(c126815yE.A01), C126815yE.A07);
                C122775qE c122775qE = (C122775qE) this.A03;
                synchronized (c122775qE.A06) {
                    List list3 = c122775qE.A07;
                    list3.clear();
                    if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
                        Iterator it2 = listA00.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Reaction) it2.next()).A00 > iA05) {
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    for (Object obj18 : listA00) {
                                        if (((Reaction) obj18).A00 > iA05) {
                                            arrayListA0t2.add(obj18);
                                        }
                                    }
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                    for (Object obj19 : arrayListA0t2) {
                                        if (hashSetA0x.add(((Reaction) obj19).A01)) {
                                            arrayListA0t3.add(obj19);
                                        }
                                    }
                                    list3.addAll(AbstractC12100Xa.A0p(arrayListA0t3, 3));
                                }
                            }
                        }
                    }
                    c0Es = C0Es.A00;
                }
                C122775qE c122775qE2 = (C122775qE) this.A03;
                c122775qE2.A08.set(C273418w.A00(c122775qE2.A01));
                return c0Es;
            case 24:
                C0AY c0ay17 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C0AX.A01(A04);
                    NoteCreationInspirationFetcher noteCreationInspirationFetcher = (NoteCreationInspirationFetcher) AbstractC165617oR.A0o(this.A02);
                    AbstractC480329m.A00((InterfaceC881248q) this.A03);
                    this.A00 = 1;
                    Object objA006 = noteCreationInspirationFetcher.A00(this);
                    obj12 = objA006;
                    if (objA006 == c0ay17) {
                        return c0ay17;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj12 = A04;
                }
                AbstractC22352AkD.A1U(this.A01, obj12);
                return C0Es.A00;
            case 25:
                c0ay2 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 == 1) {
                        C0AX.A01(A04);
                        obj9 = A04;
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = (NotesCreationScreenInfoManager) this.A03;
                List list4 = (List) this.A01;
                this.A00 = 1;
                Object objA013 = NotesCreationScreenInfoManager.A01(notesCreationScreenInfoManager, list4, this);
                obj9 = objA013;
                if (objA013 == c0ay2) {
                    return c0ay2;
                }
                HT4 ht44 = (HT4) obj9;
                ArrayList arrayListA1R = null;
                if (ht44 == null || (cmm = (CMM) ht44.A0h(CMM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1292112211)) == null) {
                    notesAudienceControlType = null;
                    if (ht44 != null) {
                    }
                    Function3 function3 = (Function3) this.A02;
                    this.A00 = 2;
                    objA00 = function3.invoke(notesAudienceControlType, arrayListA1R, this);
                    if (objA00 == c0ay2) {
                    }
                    return C0Es.A00;
                }
                int iOrdinal = cmm.ordinal();
                notesAudienceControlType = iOrdinal != 5 ? iOrdinal != 3 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 4 ? null : NotesAudienceControlType.A05 : NotesAudienceControlType.A03 : NotesAudienceControlType.A02 : NotesAudienceControlType.A04 : NotesAudienceControlType.A06;
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht44, C23784BLp.class, 826712334, -811084242);
                arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                Iterator it3 = immutableListA0x.iterator();
                while (it3.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                    arrayListA1R.add(new NuxStatus(Integer.valueOf(ht4A0V.getIntValue(83594556)), ht4A0V.A0t(392829670), ht4A0V.hasFieldValue(83594556)));
                }
                Function3 function32 = (Function3) this.A02;
                this.A00 = 2;
                objA00 = function32.invoke(notesAudienceControlType, arrayListA1R, this);
                if (objA00 == c0ay2) {
                }
                return C0Es.A00;
            case 26:
                c0ay4 = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                Object obj20 = this.A02;
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
                C22376Akc c22376Akc = new C22376Akc(obj20, this.A03, 55);
                this.A00 = 1;
                objCollect = interfaceC17500kW.collect(c22376Akc, this);
                if (objCollect == c0ay4) {
                    return c0ay4;
                }
                return C0Es.A00;
            case 27:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C24750yX.A0C(C18O.A0e());
                C273418w.A0G(((QPTooltipImpl) this.A03).A03);
                C18960nH.A0E("QpTooltip", "Current app has no tooltip support");
                C18960nH.A0E("QpTooltip", "QP tooltip controller was not returned");
                return null;
            case 28:
                C0AY c0ay18 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return obj;
                }
                C0AX.A01(A04);
                NNN nnn = (NNN) this.A03;
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                C49364Nmo c49364Nmo = (C49364Nmo) this.A02;
                this.A00 = 1;
                objA0F = NNN.A00(fbUserSession4, c49364Nmo, nnn, this);
                if (objA0F == c0ay18) {
                    return c0ay18;
                }
                break;
            case 29:
                C0AY c0ay19 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C0AX.A01(A04);
                    C22689App.A01(this.A03, (C4D0) this.A02, 26);
                    String str15 = ((C26171CVt) this.A03).A02.A04;
                    E24 e24 = E24.A00;
                    E25 e25 = E25.A00;
                    this.A00 = 1;
                    if (AbstractC184828mf.A00(str15, this, e24, e25, Long.MIN_VALUE) == c0ay19) {
                        return c0ay19;
                    }
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                }
                C78333kU.A00.A04("SessionAudioLevelsProvider", "Call ended. Stopping audio level updates.", null);
                InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) ((C03G) this.A01).element;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
                return C0Es.A00;
            case 30:
                c0ay4 = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                AnonymousClass188 anonymousClass188 = new AnonymousClass188(new C29060DmT(0, null), new InterfaceC17500kW[]{(InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A02).A0D.getValue(), (InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A02).A0F.getValue(), AbstractC22355AkG.A0h((MetaAiRsysSdkRealTimeSession) this.A02).A08, AbstractC22355AkG.A0h((MetaAiRsysSdkRealTimeSession) this.A02).A07}, 3);
                C28965Djj c28965Djj2 = new C28965Djj(9, this.A02, this.A03, this.A01);
                this.A00 = 1;
                objCollect = anonymousClass188.collect(c28965Djj2, this);
                if (objCollect == c0ay4) {
                }
                return C0Es.A00;
            case 31:
                objA02 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C0AX.A01(A04);
                    String strAwk = ((InterfaceC186928qq) this.A01).Awk();
                    E28 e28 = E28.A00;
                    E29 e29 = E29.A00;
                    this.A00 = 1;
                    Object objA007 = AbstractC184828mf.A00(strAwk, this, e28, e29, Long.MIN_VALUE);
                    obj13 = objA007;
                    break;
                } else {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    obj13 = A04;
                }
                if (obj13 instanceof C184838mg) {
                    ((MetaAiRsysSdkRealTimeSession) this.A02).A03((Context) this.A03);
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay20 = C0AY.A02;
                int i27 = this.A00;
                try {
                    if (i27 == 0) {
                        C0AX.A01(A04);
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A02;
                        if (metaAiRsysSdkRealTimeSession != null) {
                            C43021uj c43021uj = (C43021uj) this.A03;
                            C070909i c070909i = (C070909i) this.A01;
                            Context context3 = c43021uj.A06;
                            String str16 = metaAiRsysSdkRealTimeSession.A09;
                            C24750yX.A0G(str16, 1);
                            Intent intentPutExtra = C18N.A0E(context3, MetaAICallDismissalService.class).putExtra(AnonymousClass000.A00(276), str16);
                            C24750yX.A0C(intentPutExtra);
                            c070909i.A0E(c43021uj.A06, intentPutExtra);
                            this.A00 = 1;
                            if (AbstractC43451vZ.A01(this, Long.MAX_VALUE) == c0ay20) {
                                return c0ay20;
                            }
                        }
                        ((C10C) this.A01).A0J(((C43021uj) this.A03).A06, C18N.A0E(((C43021uj) this.A03).A06, MetaAICallDismissalService.class));
                        return C0Es.A00;
                    }
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    ((C10C) this.A01).A0J(((C43021uj) this.A03).A06, C18N.A0E(((C43021uj) this.A03).A06, MetaAICallDismissalService.class));
                    return C0Es.A00;
                } catch (Throwable th4) {
                    ((C10C) this.A01).A0J(((C43021uj) this.A03).A06, C18N.A0E(((C43021uj) this.A03).A06, MetaAICallDismissalService.class));
                    throw th4;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay3 = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                Object obj21 = this.A02;
                interfaceC17500kWA01 = (InterfaceC17500kW) this.A01;
                c187218rP = new C187218rP(obj21, this.A03, 6);
                this.A00 = 1;
                objA01 = interfaceC17500kWA01.collect(c187218rP, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 34:
                c0ay3 = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                Iterable iterable = (Iterable) ((C23123AxZ) this.A03).A05.getValue();
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                for (Object obj22 : iterable) {
                    if (((BTE) obj22).A04) {
                        arrayListA0t4.add(obj22);
                    }
                }
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                Iterator it4 = arrayListA0t4.iterator();
                while (it4.hasNext()) {
                    AbstractC11850Vz.A05((Iterable) ((BTE) it4.next()).A01, arrayListA0t5);
                }
                StartCastCallUseCase startCastCallUseCase = (StartCastCallUseCase) C273418w.A0D(((C23123AxZ) this.A03).A01);
                FbUserSession fbUserSession5 = ((C23123AxZ) this.A03).A00;
                Context context4 = (Context) this.A01;
                C0X0 c0x0 = (C0X0) this.A02;
                this.A00 = 1;
                objA01 = startCastCallUseCase.A02(context4, c0x0, fbUserSession5, arrayListA0t5, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay3 = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                interfaceC17500kWA01 = ((C40979Ja9) this.A02).A01((ThreadKey) this.A03);
                c187218rP = new HT9(this.A01, 2);
                this.A00 = 1;
                objA01 = interfaceC17500kWA01.collect(c187218rP, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case 36:
                C0AY c0ay21 = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return obj;
                }
                C0AX.A01(A04);
                GattReader2 gattReader2 = (GattReader2) this.A03;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.A02;
                InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                this.A00 = 1;
                objA02 = GattReader2.A02(bluetoothGatt, gattReader2, this, interfaceC17500kW2);
                return objA02 == c0ay21 ? c0ay21 : objA02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay22 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C0AX.A01(A04);
                    mediaStreamLibraryLoaderImpl = (MediaStreamLibraryLoaderImpl) this.A03;
                    c48m = mediaStreamLibraryLoaderImpl.A04;
                    this.A01 = c48m;
                    this.A02 = mediaStreamLibraryLoaderImpl;
                    this.A00 = 1;
                    if (c48m.Bej(this) == c0ay22) {
                        return c0ay22;
                    }
                } else {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    mediaStreamLibraryLoaderImpl = (MediaStreamLibraryLoaderImpl) this.A02;
                    c48m = (C48M) this.A01;
                    C0AX.A01(A04);
                }
                try {
                    List list5 = mediaStreamLibraryLoaderImpl.A03;
                    if (!list5.isEmpty()) {
                        AbstractC12100Xa.A0U(list5);
                        list5.clear();
                    }
                    return C0Es.A00;
                } finally {
                    c48m.DGa(null);
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay3 = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                MediaStreamLibraryLoaderImpl mediaStreamLibraryLoaderImpl2 = (MediaStreamLibraryLoaderImpl) this.A03;
                FbUserSession fbUserSession6 = (FbUserSession) this.A01;
                C60942pY c60942pY = (C60942pY) this.A02;
                this.A00 = 1;
                objA01 = MediaStreamLibraryLoaderImpl.A00(fbUserSession6, c60942pY, mediaStreamLibraryLoaderImpl2, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay3 = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                AiBotConversationHistoryPrefetcher aiBotConversationHistoryPrefetcher = AiBotConversationHistoryPrefetcher.A00;
                FbUserSession fbUserSession7 = (FbUserSession) this.A02;
                ThreadKey threadKey2 = (ThreadKey) this.A03;
                this.A00 = 1;
                objA01 = aiBotConversationHistoryPrefetcher.A00(fbUserSession7, threadKey2, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                InterfaceC44357KvK interfaceC44357KvK = (InterfaceC44357KvK) this.A03;
                if (interfaceC44357KvK instanceof C5RI) {
                    AbstractC22352AkD.A1T(this.A02);
                    C5RI c5ri = (C5RI) interfaceC44357KvK;
                    c2jg = (C2JG) this.A01;
                    f = new Float(c5ri.A00 / c5ri.A02);
                } else {
                    if (!(interfaceC44357KvK instanceof C5RG) && !(interfaceC44357KvK instanceof C672732y)) {
                        throw C18N.A16();
                    }
                    c2jg = (C2JG) this.A02;
                    f = false;
                }
                c2jg.A03(f);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C1075453g c1075453g = (C1075453g) this.A01;
                c1075453g.A01(new BTC((C6F9) ((BTC) AbstractC22352AkD.A0m(c1075453g)).A02, true));
                C187348rc.A05((C273418w) this.A02, (C1075453g) this.A01, (C9O0) this.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                A04 = C0C4.A04("https://www.facebook.com/help/messenger-app/3636790753301830?cms_platform=android-app&helpref=platform_switcher&ref=learn_more");
                if (A04 != 0) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                try {
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(((C25004Bov) this.A03).A01);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                } catch (FileNotFoundException unused2) {
                }
                if (uriA04 != null && (inputStreamOpenInputStream = ((ContentResolver) this.A01).openInputStream(uriA04)) != null) {
                    try {
                        byte[] bArr2 = new byte[inputStreamOpenInputStream.available()];
                        inputStreamOpenInputStream.read(bArr2);
                        Charset charsetForName = Charset.forName("UTF-8");
                        C24750yX.A0C(charsetForName);
                        String str17 = new String(bArr2, charsetForName);
                        inputStreamOpenInputStream.close();
                        try {
                            C37991kY.A00().A0F(str17);
                            z5 = true;
                        } catch (IOException unused3) {
                            z5 = false;
                        }
                        if (z5) {
                            AbstractC22352AkD.A1U(this.A02, str17);
                        }
                        return C0Es.A00;
                    } finally {
                    }
                }
                return C0Es.A00;
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(A04);
                C0BN c0bn = (C0BN) this.A01;
                if (!c0bn.element) {
                    c0bn.element = true;
                    long j4 = ((DAw) this.A03).A00;
                    ThreadKey threadKey3 = (ThreadKey) this.A02;
                    C24750yX.A0G(threadKey3, 2);
                    PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "210592065166328");
                    C24750yX.A0C(privacyContextNewPrivacyContextNative);
                    String str18 = ((DAw) this.A03).A05;
                    long j5 = threadKey3.A1A() ? 16L : 15L;
                    Long lValueOf = Long.valueOf(j4 == 2 ? 120L : j4 == 4 ? 119L : j4 == 10 ? 118L : 999L);
                    Long lValueOf2 = Long.valueOf(j5);
                    Object[] objArr = new Object[40];
                    Long lA0Z = C18O.A0Z();
                    Integer numA11 = AbstractC165607oQ.A11();
                    System.arraycopy(new Object[]{22, lA0Z, (byte) 0, 1L, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, str18, 22, lA0Z, (byte) 0, lValueOf, 24, lA0Z, (byte) 0, true, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                    System.arraycopy(new Object[]{null, numA11, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0, lValueOf2, 22, lA0Z, (byte) 0, 97L}, 0, objArr, 27, 13);
                    TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, 0, false, 10, objArr, AbstractC26661ChV.A00);
                }
                return C0Es.A00;
            case 45:
                int i35 = this.A00;
                if (i35 == 0) {
                    C0AX.A01(A04);
                    this.A00 = 1;
                    return C17700kr.A00;
                }
                if (i35 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0AX.A01(A04);
                return obj;
            case 46:
                C0AY c0ay23 = C0AY.A02;
                int i36 = this.A00;
                if (i36 == 0) {
                    C0AX.A01(A04);
                    C4D0 c4d05 = (C4D0) this.A03;
                    Set setA0A = AbstractC272018e.A0A(233);
                    C24750yX.A0C(setA0A);
                    if (setA0A.isEmpty()) {
                        return C17700kr.A00;
                    }
                    Object obj23 = this.A01;
                    Object obj24 = this.A02;
                    ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(setA0A, 10));
                    Iterator it5 = setA0A.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C22471AmB(it5.next(), obj23, obj24, null, 45), c4d05));
                    }
                    this.A00 = 1;
                    Object objA008 = AbstractC126935yV.A00(arrayList, this);
                    obj10 = objA008;
                    if (objA008 == c0ay23) {
                        return c0ay23;
                    }
                } else {
                    if (i36 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C0AX.A01(A04);
                    obj10 = A04;
                }
                return AnonymousClass177.A1T((Iterable) obj10);
            case 47:
                c0ay3 = C0AY.A02;
                int i37 = this.A00;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                    return C0Es.A00;
                }
                C0AX.A01(A04);
                AnonymousClass189 anonymousClass189 = new AnonymousClass189(this.A01, ((J8X) this.A03).A02, 3);
                C22418AlI c22418AlI = new C22418AlI(this.A02, 44);
                this.A00 = 1;
                objA01 = anonymousClass189.collect(c22418AlI, this);
                if (objA01 == c0ay3) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay24 = C0AY.A02;
                int i38 = this.A00;
                try {
                    if (i38 != 0) {
                        c43161uxBcq = (C43161ux) this.A03;
                        c4cz = (C4CZ) this.A02;
                        if (i38 != 1) {
                            C0AX.A01(A04);
                        } else {
                            C0AX.A01(A04);
                            obj14 = A04;
                            if (AnonymousClass001.A1U(obj14)) {
                                C0Es c0Es2 = C0Es.A00;
                                AbstractC111445Km.A00(null, c4cz);
                                return c0Es2;
                            }
                            InterfaceC880948m interfaceC880948m3 = (InterfaceC880948m) c43161uxBcq.A00();
                            this.A02 = c4cz;
                            this.A03 = c43161uxBcq;
                            this.A00 = 2;
                            if (interfaceC880948m3.Bcs(this) == c0ay24) {
                                return c0ay24;
                            }
                        }
                    } else {
                        C0AX.A01(A04);
                        c4cz = (C4CZ) this.A01;
                        c43161uxBcq = c4cz.Bcq();
                    }
                    this.A02 = c4cz;
                    this.A03 = c43161uxBcq;
                    this.A00 = 1;
                    Object objA014 = c43161uxBcq.A01(this);
                    obj14 = objA014;
                    if (objA014 == c0ay24) {
                        return c0ay24;
                    }
                    if (AnonymousClass001.A1U(obj14)) {
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC111445Km.A00(th5, c4cz);
                        throw th6;
                    }
                }
            default:
                objA0F = C0AY.A02;
                int i39 = this.A00;
                if (i39 == 0) {
                    C0AX.A01(A04);
                    Object obj25 = this.A02;
                    InterfaceC12090Wz interfaceC12090Wz2 = ((MDCoreDeltaHandlingOrchestrator) this.A03).A08.A03;
                    C43258Kbm c43258Kbm = new C43258Kbm(this.A01, obj25, 0);
                    this.A00 = 1;
                    break;
                } else {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(A04);
                }
                throw AbstractC22352AkD.A0t();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22471AmB(InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        super(2, interfaceC09350Kg);
        this.f936$t = 48;
        this.A01 = interfaceC43091uq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22471AmB(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f936$t = i;
        this.A03 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22471AmB(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2, int i) {
        super(2, interfaceC09350Kg);
        this.f936$t = i;
        this.A01 = obj;
        this.A03 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22471AmB(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f936$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
