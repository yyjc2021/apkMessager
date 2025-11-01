package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.bluetooth.BluetoothGatt;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.mutator.NotePromptMutator;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.AuthenticityUploadMedium;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.stickers.model.Sticker;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.storyreply.sender.StoryReplyMessageSender;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.facebook.xapp.messaging.storyreply.model.Story;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.common.monad.railway.Result;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlG */
/* loaded from: classes6.dex */
public final class C22416AlG extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f895$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22416AlG(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f895$t = i;
        this.A02 = obj;
    }

    public static Rect A00(int i, int i2, int i3, int i4) {
        int iMin = Math.min((int) ((i - i2) * 0.2f), (int) (0.2f * (i3 - i4)));
        return new Rect(Math.max(i2 - iMin, 0), Math.max(i4 - iMin, 0), i + iMin, i3 + iMin);
    }

    public static Object A01(Object obj, C22416AlG c22416AlG) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        String str2 = "context";
        if (i == 0) {
            C0AX.A01(obj);
            NotesCreationFragment notesCreationFragment = (NotesCreationFragment) c22416AlG.A02;
            notesCreationFragment.A0W.getValue();
            if (notesCreationFragment.A00 != null) {
                FbUserSession fbUserSession = notesCreationFragment.A05;
                if (fbUserSession == null) {
                    str2 = "fbUserSession";
                } else {
                    C23946BRx c23946BRx = (C23946BRx) c22416AlG.A01;
                    c22416AlG.A00 = 1;
                    String strA00 = AbstractC26562Cfl.A00((NotesAudienceControlType) c23946BRx.A01);
                    NotesAudienceListType notesAudienceListType = (NotesAudienceListType) c23946BRx.A02;
                    if (notesAudienceListType != null) {
                        int iOrdinal = notesAudienceListType.ordinal();
                        if (iOrdinal == 0) {
                            str = "ALLOWLIST";
                        } else {
                            if (iOrdinal != 1) {
                                throw C18N.A16();
                            }
                            str = "BLOCKLIST";
                        }
                    } else {
                        str = null;
                    }
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(c23946BRx.A00);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, ECE.A00(434));
                    C06T.A00(c06tA0Q, Integer.valueOf(seconds), "duration_in_seconds");
                    C06T.A00(c06tA0Q, strA00, "privacy_setting");
                    String str3 = c23946BRx.A03;
                    C24750yX.A0G(str3, 0);
                    C06T.A00(c06tA0Q, str3, AbstractC165597oP.A00(55));
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, C18O.A0e(), ECE.A00(13));
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                    if (C5L7.A00(AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BML.class, "MessengerNotesPromptsCreationMutation", null, null, "fbandroid", -715462794, 0, 3895664819L, 3895664819L, false, true)), c22416AlG) == c0ay) {
                        return c0ay;
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) c22416AlG.A02;
        NotePromptsLoader notePromptsLoader = (NotePromptsLoader) notesCreationFragment2.A0V.getValue();
        if (notesCreationFragment2.A00 != null) {
            NotePromptsLoader.A01(notePromptsLoader.A01, notePromptsLoader);
            return C0Es.A00;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static Object A02(Object obj, C22416AlG c22416AlG) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            NotesCreationFragment notesCreationFragment = (NotesCreationFragment) c22416AlG.A02;
            ((Dialog) notesCreationFragment.A0d.getValue()).show();
            notesCreationFragment.A0W.getValue();
            if (notesCreationFragment.A00 == null) {
                str = "context";
            } else {
                FbUserSession fbUserSession = notesCreationFragment.A05;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    String strValueOf = String.valueOf(((NotePrompt) c22416AlG.A01).A03);
                    c22416AlG.A00 = 1;
                    if (NotePromptMutator.A00(fbUserSession, strValueOf, c22416AlG) == c0ay) {
                        return c0ay;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC09530Lf interfaceC09530Lf = (InterfaceC09530Lf) ((BTS) c22416AlG.A01).A00;
            C22689App c22689App = new C22689App(c22416AlG.A02, null, 35);
            c22416AlG.A00 = 1;
            if (AbstractC42681u7.A00(c22416AlG, interfaceC09530Lf, c22689App) == c0ay) {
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
        SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) c22416AlG.A02;
        InterfaceC09530Lf interfaceC09530Lf2 = (InterfaceC09530Lf) ((BTS) c22416AlG.A01).A00;
        c22416AlG.A00 = 2;
        if (SurfaceViewVideoViewController.A00(surfaceViewVideoViewController, c22416AlG, interfaceC09530Lf2) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C27365CtU c27365CtU = (C27365CtU) c22416AlG.A02;
            Context context = c27365CtU.A00;
            User user = ((NotePromptResponse) c22416AlG.A01).A03;
            c22416AlG.A00 = 1;
            obj = C5L7.A00(((C112695Px) C273318u.A05(context, 82912)).A04(c27365CtU.A03, user, false), c22416AlG);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        ThreadKey threadKey = (ThreadKey) obj;
        C27365CtU c27365CtU2 = (C27365CtU) c22416AlG.A02;
        InterfaceC875145m interfaceC875145m = c27365CtU2.A04;
        NotePromptResponse notePromptResponse = (NotePromptResponse) c22416AlG.A01;
        NoteViewerDataModel noteViewerDataModel = c27365CtU2.A07;
        C18Q.A0J(1, interfaceC875145m, notePromptResponse, threadKey, noteViewerDataModel);
        C23346B4r c23346B4r = new C23346B4r();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("note_prompt_response", new OpaqueParcelable(notePromptResponse));
        AbstractC22364AkP.A0o(bundleA0G, threadKey);
        bundleA0G.putParcelable("note_viewer_data_model", new OpaqueParcelable(noteViewerDataModel));
        c23346B4r.setArguments(bundleA0G);
        AbstractC22352AkD.A19(c23346B4r, interfaceC875145m, C23346B4r.__redex_internal_original_name);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C22416AlG c22416AlG) {
        if (c22416AlG.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        int streamVolume = ((AudioManager) ((C27350CtC) c22416AlG.A01).A04.getValue()).getStreamVolume(0);
        C23012AvR c23012AvR = (C23012AvR) c22416AlG.A02;
        int i = c23012AvR.A00;
        if (streamVolume != i) {
            if (i != -1) {
                boolean z = streamVolume > i;
                c23012AvR.A00 = streamVolume;
                int streamMinVolume = ((AudioManager) ((C27350CtC) c22416AlG.A01).A04.getValue()).getStreamMinVolume(0);
                C78333kU c78333kU = C78333kU.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("voice stream changed: ");
                sbA0k.append(streamVolume);
                sbA0k.append(" | min: ");
                sbA0k.append(streamMinVolume);
                sbA0k.append(" | was increased: ");
                sbA0k.append(z);
                c78333kU.A03("AndroidVolumeChangeObserver", sbA0k.toString());
                AbstractC22356AkH.A1U(((C27350CtC) c22416AlG.A01).A07, new C194979Hm(streamVolume == streamMinVolume || streamVolume == 0, z, 8));
            }
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22416AlG c22416AlG) {
        NotesAudienceListType notesAudienceListType;
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            B52 b52 = (B52) c22416AlG.A02;
            FbUserSession fbUserSession = b52.A06;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                EB7 eb7 = (EB7) C1C7.A05(fbUserSession, 65623);
                NotesAudienceControlType notesAudienceControlType = b52.A09;
                if (notesAudienceControlType == null) {
                    str = "selectedAudienceOptionTag";
                } else {
                    notesAudienceListType = notesAudienceControlType == NotesAudienceControlType.A03 ? NotesAudienceListType.A02 : NotesAudienceListType.A03;
                    c22416AlG.A01 = notesAudienceListType;
                    c22416AlG.A00 = 1;
                    obj = eb7.ATX(notesAudienceListType, c22416AlG);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        notesAudienceListType = (NotesAudienceListType) c22416AlG.A01;
        C0AX.A01(obj);
        List list = (List) obj;
        B52 b522 = (B52) c22416AlG.A02;
        if (list != null) {
            B52.A02(b522, list.size());
            C126815yE c126815yE = b522.A0B;
            if (c126815yE == null) {
                str = "notesSharedPreferences";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            c126815yE.A03(notesAudienceListType, list.size());
        } else {
            B52.A02(b522, 0);
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            String str = ((MetaAiRsysSdkRealTimeSession) c22416AlG.A02).A04.A04;
            E2E e2e = E2E.A00;
            E2F e2f = E2F.A00;
            c22416AlG.A00 = 1;
            if (AbstractC184828mf.A00(str, c22416AlG, e2e, e2f, 10000L) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) c22416AlG.A02;
        InterfaceC09530Lf interfaceC09530Lf = metaAiRsysSdkRealTimeSession.A0J;
        Context context = (Context) c22416AlG.A01;
        C24750yX.A0J(interfaceC09530Lf, context);
        C26162CUt c26162CUt = new C26162CUt();
        c26162CUt.A01 = metaAiRsysSdkRealTimeSession;
        c26162CUt.A04 = interfaceC09530Lf;
        c26162CUt.A00 = context;
        Integer num = C0RG.A0C;
        c26162CUt.A03 = AbstractC22363AkO.A0t(num, c26162CUt, 26);
        c26162CUt.A02 = AbstractC22363AkO.A0t(num, c26162CUt, 25);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0B1.A03((C4D0) c26162CUt.A02.getValue(), C29057DmO.A01(c26162CUt, (InterfaceC17500kW) c26162CUt.A01.A0D.getValue(), ((C27350CtC) c26162CUt.A03.getValue()).A06, 17));
        metaAiRsysSdkRealTimeSession.A06 = c26162CUt;
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            String str = ((MetaAiRsysSdkRealTimeSession) c22416AlG.A02).A04.A04;
            E2C e2c = E2C.A00;
            E2D e2d = E2D.A00;
            c22416AlG.A00 = 1;
            if (AbstractC184828mf.A00(str, c22416AlG, e2c, e2d, 10000L) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) c22416AlG.A02;
        Object systemService = ((Context) c22416AlG.A01).getSystemService("audio");
        C24750yX.A0K(systemService, AbstractC93724aA.A00(45));
        AudioManager audioManager = (AudioManager) systemService;
        AG2 ag2 = new AG2();
        C24750yX.A0G(audioManager, 0);
        AnonymousClass924 anonymousClass924 = AnonymousClass924.A07;
        if (anonymousClass924 == null) {
            anonymousClass924 = new AnonymousClass924(audioManager, ag2);
            AnonymousClass924.A07 = anonymousClass924;
        }
        anonymousClass924.A01((Function1) metaAiRsysSdkRealTimeSession.A0C.getValue());
        metaAiRsysSdkRealTimeSession.A07 = anonymousClass924;
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C27368CtZ c27368CtZ = (C27368CtZ) c22416AlG.A02;
            NotePromptMutator notePromptMutator = (NotePromptMutator) C273418w.A0D(c27368CtZ.A05);
            FbUserSession fbUserSession = c27368CtZ.A03;
            BT1 bt1 = (BT1) c22416AlG.A01;
            NotePrompt notePrompt = c27368CtZ.A07;
            c22416AlG.A00 = 1;
            obj = notePromptMutator.A01(fbUserSession, bt1, notePrompt, c22416AlG);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("mutation_result_response", AbstractC08260Ek.A00((NotePromptResponse) obj));
        C27368CtZ c27368CtZ2 = (C27368CtZ) c22416AlG.A02;
        C27368CtZ.A00(bundleA0G, c27368CtZ2);
        AbstractC272018e.A05(83299);
        Context context = c27368CtZ2.A00;
        D16.A00(context, C18N.A0t(context, 2132031124));
        return C0Es.A00;
    }

    public static Object A0A(Object obj, C22416AlG c22416AlG) {
        C0Es c0Es;
        C27600CyN c27600CyN;
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            String strAwk = ((InterfaceC186928qq) c22416AlG.A01).Awk();
            E2A e2a = E2A.A00;
            E2B e2b = E2B.A00;
            c22416AlG.A00 = 1;
            if (AbstractC184828mf.A00(strAwk, c22416AlG, e2a, e2b, Long.MIN_VALUE) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) c22416AlG.A02;
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) c22416AlG.A01;
        synchronized (metaAiRsysSdk) {
            Set set = metaAiRsysSdk.A05;
            String strAwk2 = interfaceC186928qq.Awk();
            set.remove(strAwk2);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = metaAiRsysSdk.A0A;
            if (C24750yX.areEqual((metaAiRsysSdkRealTimeSession == null || (c27600CyN = metaAiRsysSdkRealTimeSession.A04) == null) ? null : c27600CyN.A04, strAwk2)) {
                metaAiRsysSdk.A0A = null;
                metaAiRsysSdk.A00 = null;
            }
            c0Es = C0Es.A00;
        }
        return c0Es;
    }

    public static Object A0B(Object obj, C22416AlG c22416AlG) {
        C0AY c0ay = C0AY.A02;
        int i = c22416AlG.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) c22416AlG.A01;
            J77 j77 = (J77) c22416AlG.A02;
            c4ky.DGA(j77.A00());
            NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addCapability(12);
            builderAddCapability.addCapability(16);
            NetworkRequest networkRequestBuild = builderAddCapability.build();
            C37142HjD c37142HjD = new C37142HjD(j77, c4ky);
            j77.A00.registerNetworkCallback(networkRequestBuild, c37142HjD);
            C29679DwY c29679DwYA00 = C29679DwY.A00(j77, c37142HjD, 33);
            c22416AlG.A00 = 1;
            if (AbstractC85313yE.A00(c22416AlG, c29679DwYA00, c4ky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:478:0x0178, code lost:
    
        if (r1 == r11) goto L479;
     */
    /* JADX WARN: Removed duplicated region for block: B:476:0x015a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x017a A[PHI: r11
      0x017a: PHI (r11v21 X.0AY) = (r11v14 X.0AY), (r11v22 X.0AY) binds: [B:478:0x0178, B:475:0x0158] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x04df A[Catch: IOException -> 0x05f0, TryCatch #7 {IOException -> 0x05f0, blocks: (B:582:0x043c, B:584:0x0453, B:586:0x045b, B:587:0x045d, B:590:0x0470, B:592:0x0474, B:593:0x047a, B:594:0x047e, B:595:0x048a, B:597:0x0490, B:602:0x049f, B:603:0x04a1, B:605:0x04b1, B:606:0x04b7, B:607:0x04d9, B:609:0x04df, B:611:0x0507, B:612:0x050b, B:614:0x051d, B:616:0x055a, B:617:0x0570, B:619:0x0574, B:620:0x0582, B:622:0x0586, B:623:0x05a3, B:624:0x05a8, B:629:0x05db, B:631:0x05e9, B:632:0x05ef, B:625:0x05b8, B:627:0x05c9, B:628:0x05d8), top: B:818:0x043c, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x05c9 A[Catch: all -> 0x05e8, TryCatch #5 {all -> 0x05e8, blocks: (B:625:0x05b8, B:627:0x05c9, B:628:0x05d8), top: B:814:0x05b8, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0a5d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0ad4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, C22416AlG c22416AlG, int i) throws Throwable {
        String str;
        C0AY c0ay;
        AbstractC63382tr abstractC63382tr;
        Function2 c36563HYq;
        int i2;
        Object objA00;
        Map map;
        MHS mhs;
        String strA03;
        InterfaceC17470kT interfaceC17470kT;
        InterfaceC17470kT interfaceC17470kT2;
        CWX cwx;
        ImmutableList immutableListA00;
        C27071CoO c27071CoO;
        ImmutableList.Builder builder;
        Iterator<E> it;
        int i3;
        Iterator<E> it2;
        SQLiteDatabase sQLiteDatabase;
        ContentValues contentValues;
        Object obj2;
        Object value;
        ArrayList arrayListA0t;
        Object obj3;
        C0AY c0ay2;
        Object objA02;
        Object obj4 = obj;
        switch (i) {
            case 21:
                C0AY c0ay3 = C0AY.A02;
                int i4 = c22416AlG.A00;
                if (i4 == 0) {
                    C0AX.A01(obj4);
                    InterfaceC09530Lf interfaceC09530Lf = (InterfaceC09530Lf) ((BTS) c22416AlG.A01).A00;
                    C22689App c22689App = new C22689App(c22416AlG.A02, null, 36);
                    c22416AlG.A00 = 1;
                    if (AbstractC42681u7.A00(c22416AlG, interfaceC09530Lf, c22689App) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj4);
                        SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) c22416AlG.A02;
                        VideoRenderSurface videoRenderSurface = (VideoRenderSurface) surfaceViewVideoViewController.A07.getValue();
                        str = surfaceViewVideoViewController.A06;
                        if (str != null) {
                            throw AnonymousClass001.A0O();
                        }
                        videoRenderSurface.removeRenderItem(str, new StreamInfo(1, null));
                        return C0Es.A00;
                    }
                    C0AX.A01(obj4);
                }
                SurfaceViewVideoViewController surfaceViewVideoViewController2 = (SurfaceViewVideoViewController) c22416AlG.A02;
                surfaceViewVideoViewController2.A02().removeOnLayoutChangeListener(surfaceViewVideoViewController2.A00);
                surfaceViewVideoViewController2.A02().A00();
                InterfaceC09530Lf interfaceC09530Lf2 = (InterfaceC09530Lf) ((BTS) c22416AlG.A01).A00;
                AWo aWo = new AWo(4, null);
                c22416AlG.A00 = 2;
                if (AbstractC42681u7.A00(c22416AlG, interfaceC09530Lf2, aWo) == c0ay3) {
                    return c0ay3;
                }
                SurfaceViewVideoViewController surfaceViewVideoViewController3 = (SurfaceViewVideoViewController) c22416AlG.A02;
                VideoRenderSurface videoRenderSurface2 = (VideoRenderSurface) surfaceViewVideoViewController3.A07.getValue();
                str = surfaceViewVideoViewController3.A06;
                if (str != null) {
                }
            case 22:
                if (c22416AlG.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj4);
                C26126CSx c26126CSx = (C26126CSx) c22416AlG.A01;
                CastToFriendsDialog castToFriendsDialog = (CastToFriendsDialog) c22416AlG.A02;
                LithoView lithoView = castToFriendsDialog.A00;
                if (lithoView != null) {
                    FbUserSession fbUserSession = castToFriendsDialog.A01;
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(castToFriendsDialog.A02);
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(castToFriendsDialog, 119);
                    C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(castToFriendsDialog, 60);
                    C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(castToFriendsDialog, 61);
                    C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(castToFriendsDialog, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                    C18P.A1I(fbUserSession, migColorSchemeA0o);
                    C24750yX.A0G(c26126CSx, 5);
                    C24707Bk8 c24707Bk8 = new C24707Bk8();
                    c24707Bk8.A00 = fbUserSession;
                    c24707Bk8.A01 = migColorSchemeA0o;
                    c24707Bk8.A03 = c22615AoZA0w;
                    c24707Bk8.A05 = c22433AlXA0v;
                    c24707Bk8.A02 = c26126CSx;
                    c24707Bk8.A06 = c22433AlXA0v2;
                    c24707Bk8.A04 = c22615AoZA0w2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24707Bk8);
                }
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i5 = c22416AlG.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                C40818JTt c40818JTt = (C40818JTt) c22416AlG.A02;
                c22416AlG.A01 = c40818JTt;
                c22416AlG.A00 = 1;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22416AlG);
                long j = C40818JTt.A06;
                ((C36051h5) c40818JTt.A04.getValue()).A01 = new EXm(c42811uKA0w, c40818JTt, 4);
                ((C36051h5) c40818JTt.A04.getValue()).A0A();
                objA02 = c42811uKA0w.A0F();
                return objA02 != c0ay2 ? objA02 : c0ay2;
            case 24:
                c0ay2 = C0AY.A02;
                int i6 = c22416AlG.A00;
                if (i6 == 0) {
                    C0AX.A01(obj4);
                    Object obj5 = c22416AlG.A01;
                    long j2 = C40818JTt.A06;
                    C22416AlG c22416AlG2 = new C22416AlG(c22416AlG.A02, null, 23);
                    c22416AlG.A01 = obj5;
                    c22416AlG.A00 = 1;
                    Object objA01 = C5U2.A01(c22416AlG, c22416AlG2, AbstractC43451vZ.A00(j2));
                    obj3 = objA01;
                    break;
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    obj3 = obj4;
                }
                if (obj3 == null) {
                    C78343kV.A03.A08("CastToFriendsRepository", "fetchFriends: Operation timed out", C18N.A1Z());
                    return C17700kr.A00;
                }
                return obj3;
            case 25:
                c0ay2 = C0AY.A02;
                int i7 = c22416AlG.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                C40818JTt c40818JTt2 = (C40818JTt) c22416AlG.A02;
                c22416AlG.A01 = c40818JTt2;
                c22416AlG.A00 = 1;
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(c22416AlG);
                long j3 = C40818JTt.A06;
                ((C37061is) C18N.A0q(c40818JTt2.A05)).A03 = new EGY(c40818JTt2, c42811uKA0w2, 6);
                ((C37061is) C18N.A0q(c40818JTt2.A05)).A0A(c40818JTt2.A03);
                objA02 = c42811uKA0w2.A0F();
                if (objA02 != c0ay2) {
                }
                break;
            case 26:
                C0AY c0ay4 = C0AY.A02;
                int i8 = c22416AlG.A00;
                if (i8 == 0) {
                    C0AX.A01(obj4);
                    Object obj6 = c22416AlG.A01;
                    long j4 = C40818JTt.A06;
                    C22416AlG c22416AlG3 = new C22416AlG(c22416AlG.A02, null, 25);
                    c22416AlG.A01 = obj6;
                    c22416AlG.A00 = 1;
                    Object objA012 = C5U2.A01(c22416AlG, c22416AlG3, AbstractC43451vZ.A00(j4));
                    obj3 = objA012;
                    if (objA012 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    obj3 = obj4;
                }
                if (obj3 == null) {
                    C78343kV.A03.A08("CastToFriendsRepository", "fetchThreads: Operation timed out", C18N.A1Z());
                    return C17700kr.A00;
                }
                return obj3;
            case 27:
                C0AY c0ay5 = C0AY.A02;
                int i9 = c22416AlG.A00;
                if (i9 == 0) {
                    C0AX.A01(obj4);
                    long j5 = C40818JTt.A06;
                    C29049DmB c29049DmB = new C29049DmB(c22416AlG.A02, c22416AlG.A01, null, 30);
                    c22416AlG.A00 = 1;
                    Object objA013 = C5U2.A01(c22416AlG, c29049DmB, AbstractC43451vZ.A00(j5));
                    obj3 = objA013;
                    if (objA013 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    obj3 = obj4;
                }
                if (obj3 == null) {
                    return C17700kr.A00;
                }
                return obj3;
            case 28:
                C0AY c0ay6 = C0AY.A02;
                int i10 = c22416AlG.A00;
                if (i10 == 0) {
                    C0AX.A01(obj4);
                    C4D0 c4d0 = (C4D0) c22416AlG.A01;
                    C23123AxZ c23123AxZ = (C23123AxZ) c22416AlG.A02;
                    C0WC c0wc = c23123AxZ.A06;
                    while (!c0wc.AH4(c0wc.getValue(), true)) {
                    }
                    C22689App c22689App2 = new C22689App(c23123AxZ, null, 46);
                    C0AR c0ar = C0AR.A00;
                    Integer num = C0RG.A00;
                    C4BV[] c4bvArr = {AbstractC42681u7.A01(num, c0ar, c22689App2, c4d0), AbstractC42681u7.A01(num, c0ar, new C22689App(c23123AxZ, null, 47), c4d0)};
                    c22416AlG.A00 = 1;
                    Object objA002 = new C126945yW(c4bvArr).A00(c22416AlG);
                    obj2 = objA002;
                    if (objA002 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    obj2 = obj4;
                }
                List list = (List) obj2;
                Collection collection = (Collection) list.get(0);
                Iterable iterable = (Iterable) list.get(1);
                C23123AxZ c23123AxZ2 = (C23123AxZ) c22416AlG.A02;
                C0WC c0wc2 = c23123AxZ2.A05;
                do {
                    value = c0wc2.getValue();
                    ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterable, collection);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator it3 = arrayListA0e.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (hashSetA0x.add(((BTE) next).A02)) {
                            arrayListA0t.add(next);
                        }
                    }
                } while (!c0wc2.AH4(value, arrayListA0t));
                C0WC c0wc3 = c23123AxZ2.A06;
                while (!c0wc3.AH4(c0wc3.getValue(), false)) {
                }
                return C0Es.A00;
            case 29:
                if (c22416AlG.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj4);
                InterfaceC55868RrM interfaceC55868RrM = (InterfaceC55868RrM) c22416AlG.A01;
                EnumC52163Pdr enumC52163Pdr = ((R8C) c22416AlG.A02).A03;
                IdCaptureActivity idCaptureActivity = (IdCaptureActivity) interfaceC55868RrM;
                C24750yX.A0G(enumC52163Pdr, 0);
                AbstractC22355AkG.A0B(idCaptureActivity).post(new RRJ(enumC52163Pdr, idCaptureActivity));
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                try {
                } catch (FileNotFoundException e) {
                    R8C r8c = (R8C) c22416AlG.A02;
                    R8C.A03(r8c, e);
                    abstractC63382tr = r8c.A0L;
                    c36563HYq = new C36563HYq(r8c, null, 2);
                    i2 = 5;
                    c22416AlG.A00 = i2;
                    objA00 = AbstractC42681u7.A00(c22416AlG, abstractC63382tr, c36563HYq);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                } catch (IOException e2) {
                    R8C r8c2 = (R8C) c22416AlG.A02;
                    R8C.A03(r8c2, e2);
                    abstractC63382tr = r8c2.A0L;
                    c36563HYq = new C36563HYq(r8c2, null, 3);
                    i2 = 6;
                    c22416AlG.A00 = i2;
                    objA00 = AbstractC42681u7.A00(c22416AlG, abstractC63382tr, c36563HYq);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                switch (c22416AlG.A00) {
                    case 0:
                        C0AX.A01(obj4);
                        R8C r8c3 = (R8C) c22416AlG.A02;
                        InterfaceC55868RrM interfaceC55868RrM2 = (InterfaceC55868RrM) r8c3.A0I.get();
                        if (interfaceC55868RrM2 == null) {
                            abstractC63382tr = r8c3.A0L;
                            c36563HYq = new C22689App(r8c3, null, 49);
                            c22416AlG.A00 = 1;
                            objA00 = AbstractC42681u7.A00(c22416AlG, abstractC63382tr, c36563HYq);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        IdCaptureConfig idCaptureConfig = r8c3.A09;
                        String strA00 = Q7Z.A00(r8c3.A03, idCaptureConfig);
                        AuthenticityUploadMedium authenticityUploadMedium = r8c3.A04 == CaptureState.CAPTURING_AUTOMATIC ? AuthenticityUploadMedium.SC_V2_AUTO : AuthenticityUploadMedium.CAMERA_MANUAL;
                        int iOrdinal = r8c3.A03.ordinal();
                        if (iOrdinal == 0) {
                            map = r8c3.A0J;
                            mhs = MHS.A03;
                        } else {
                            if (iOrdinal != 1) {
                                throw C18N.A16();
                            }
                            map = r8c3.A0J;
                            mhs = MHS.A02;
                        }
                        map.put(mhs, authenticityUploadMedium);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        byte[] bArr = (byte[]) ((C53732QZv) c22416AlG.A01).A01(C53732QZv.A0a);
                        if (bArr == null) {
                            AbstractC63382tr abstractC63382tr2 = r8c3.A0L;
                            C36563HYq c36563HYq2 = new C36563HYq(r8c3, null, 0);
                            c22416AlG.A00 = 2;
                            if (AbstractC42681u7.A00(c22416AlG, abstractC63382tr2, c36563HYq2) == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        int length = bArr.length;
                        BitmapFactory.decodeByteArray(bArr, 0, length, options);
                        Object objA003 = ((C53732QZv) c22416AlG.A01).A00(C53732QZv.A0P);
                        C24750yX.A0C(objA003);
                        Rect rect = (Rect) objA003;
                        int i11 = r8c3.A01;
                        IdCaptureActivity idCaptureActivity2 = (IdCaptureActivity) interfaceC55868RrM2;
                        InterfaceC55967RtP interfaceC55967RtP = idCaptureActivity2.A02;
                        C24750yX.A0F(interfaceC55967RtP);
                        int iBBJ = interfaceC55967RtP.BBJ(i11);
                        int iWidth = rect.width();
                        int iHeight = rect.height();
                        FrameLayout frameLayout = idCaptureActivity2.A01;
                        C24750yX.A0F(frameLayout);
                        int width = frameLayout.getWidth();
                        FrameLayout frameLayout2 = idCaptureActivity2.A01;
                        C24750yX.A0F(frameLayout2);
                        int height = frameLayout2.getHeight();
                        int i12 = options.outWidth;
                        int i13 = options.outHeight;
                        boolean zA1W = AbstractC165627oS.A1W(i13, i12);
                        float f = C18O.A08(idCaptureActivity2).density;
                        DocumentType documentType = r8c3.A06;
                        if (documentType == null) {
                            documentType = r8c3.A07;
                        }
                        C24750yX.A0G(documentType, 1);
                        int i14 = (int) (16.0f * f);
                        int widthToHeightRatio = (int) ((height / 2.0f) - (((width - (i14 * 2)) * (1.0f / documentType.getWidthToHeightRatio())) / 2.0f));
                        Rect rect2 = new Rect(i14, widthToHeightRatio, width - i14, height - widthToHeightRatio);
                        Rect rect3 = new Rect();
                        AbstractC54009Qli.A02(rect3, iWidth, iHeight, i12, i13);
                        int iWidth2 = rect3.width();
                        int iHeight2 = rect3.height();
                        Rect rect4 = new Rect();
                        AbstractC54009Qli.A02(rect4, width, height, iWidth2, iHeight2);
                        float fWidth = rect4.width() / width;
                        int i15 = rect3.left;
                        int i16 = rect4.left;
                        float f2 = rect2.left * fWidth;
                        int i17 = (int) (i15 + i16 + f2);
                        int i18 = rect3.top;
                        int i19 = rect4.top;
                        float f3 = rect2.top * fWidth;
                        int i20 = (int) (i18 + i19 + f3);
                        int i21 = (int) ((rect3.right - i16) - f2);
                        int i22 = (int) ((rect3.bottom - i19) - f3);
                        Rect rectA00 = zA1W ? A00(i21, i17, i22, i20) : A00(i22, i20, i13 - i17, i13 - i21);
                        int i23 = 90;
                        if (AbstractC53799QbV.A00(bArr) <= 0) {
                            int i24 = (450 - iBBJ) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                            if (zA1W) {
                                i23 = (i24 == 90 || i24 == 270) ? 0 : i24;
                            } else if (i24 != 0 && i24 != 180) {
                            }
                            return C0Es.A00;
                        }
                        BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, length, true);
                        C24750yX.A0C(bitmapRegionDecoderNewInstance);
                        Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rectA00, null);
                        C24750yX.A0C(bitmapDecodeRegion);
                        if (i23 != 0) {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(i23);
                            Runtime runtime = Runtime.getRuntime();
                            if (runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) < bitmapDecodeRegion.getAllocationByteCount()) {
                                throw new IOException("Source bitmap null or not enough memory to allocate rotated bitmap");
                            }
                            int width2 = bitmapDecodeRegion.getWidth();
                            int height2 = bitmapDecodeRegion.getHeight();
                            AbstractC11090Sv.A00(bitmapDecodeRegion);
                            bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, width2, height2, matrix, true);
                        }
                        if (bitmapDecodeRegion == null) {
                            AbstractC63382tr abstractC63382tr3 = r8c3.A0L;
                            C36563HYq c36563HYq3 = new C36563HYq(r8c3, null, 1);
                            c22416AlG.A00 = 3;
                            if (AbstractC42681u7.A00(c22416AlG, abstractC63382tr3, c36563HYq3) == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        long j6 = idCaptureConfig.A01;
                        FileOutputStream fileOutputStream = new FileOutputStream(strA00);
                        try {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                            bitmapDecodeRegion.compress(compressFormat, 90, fileOutputStream);
                            fileOutputStream.close();
                            int width3 = bitmapDecodeRegion.getWidth();
                            int height3 = bitmapDecodeRegion.getHeight();
                            long length2 = AnonymousClass001.A0G(strA00).length();
                            int i25 = 0;
                            while (j6 > 0 && length2 > j6) {
                                i25++;
                                AnonymousClass001.A0G(strA00).delete();
                                width3 = (int) (width3 * 0.95f);
                                height3 = (int) (height3 * 0.95f);
                                AbstractC11090Sv.A00(bitmapDecodeRegion);
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeRegion, width3, height3, true);
                                C24750yX.A0C(bitmapCreateScaledBitmap);
                                FileOutputStream fileOutputStream2 = new FileOutputStream(strA00);
                                try {
                                    bitmapCreateScaledBitmap.compress(compressFormat, 90, fileOutputStream2);
                                    fileOutputStream2.close();
                                    bitmapCreateScaledBitmap.recycle();
                                    length2 = AnonymousClass001.A0G(strA00).length();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        C0GM.A00(fileOutputStream2, th);
                                        throw th2;
                                    }
                                }
                            }
                            InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry = r8c3.A0B.addEntry("cropped_bitmap_info");
                            logEntryBuilderAddEntry.put("resize_count", i25);
                            logEntryBuilderAddEntry.put(Property.ICON_TEXT_FIT_WIDTH, width3);
                            logEntryBuilderAddEntry.put(Property.ICON_TEXT_FIT_HEIGHT, height3);
                            logEntryBuilderAddEntry.put("size", Long.valueOf(length2));
                            logEntryBuilderAddEntry.submit();
                            C53732QZv c53732QZv = (C53732QZv) c22416AlG.A01;
                            C54098Qox c54098Qox = new C54098Qox(strA00);
                            Object objA004 = c53732QZv.A00(C53732QZv.A0O);
                            C24750yX.A0C(objA004);
                            Rect rect5 = (Rect) objA004;
                            if (rect5.width() > rect5.height()) {
                                c54098Qox.A0Y(AbstractC36434HSp.A00(2), String.valueOf(6));
                            }
                            String strA0Z = AbstractC10760Rg.A0Z(r8c3.A09.A0G, AnonymousClass000.A00(50));
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                byte[] bytes = strA0Z.getBytes(AnonymousClass062.A05);
                                C24750yX.A0C(bytes);
                                messageDigest.update(bytes);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                for (byte b : messageDigest.digest()) {
                                    String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
                                    C24750yX.A0C(str2);
                                    sbA0k.append(str2);
                                }
                                strA03 = C24750yX.A03(sbA0k);
                            } catch (NoSuchAlgorithmException e3) {
                                r8c3.A0A.logError("Error in getting MessageDigest for submission hash", e3);
                                strA03 = "";
                            }
                            c54098Qox.A0Y("UserComment", strA03);
                            c54098Qox.A0X();
                            AbstractC63382tr abstractC63382tr4 = r8c3.A0L;
                            C22416AlG c22416AlG4 = new C22416AlG(interfaceC55868RrM2, r8c3, null, 29);
                            c22416AlG.A00 = 4;
                            objA00 = AbstractC42681u7.A00(c22416AlG, abstractC63382tr4, c22416AlG4);
                            if (objA00 == c0ay) {
                            }
                            return C0Es.A00;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                C0GM.A00(fileOutputStream, th3);
                                throw th4;
                            }
                        }
                    case 1:
                    default:
                        C0AX.A01(obj4);
                        return C0Es.A00;
                    case 2:
                        C0AX.A01(obj4);
                        return C0Es.A00;
                    case 3:
                        C0AX.A01(obj4);
                        return C0Es.A00;
                    case 4:
                        C0AX.A01(obj4);
                        return C0Es.A00;
                }
            case 31:
                c0ay = C0AY.A02;
                int i26 = c22416AlG.A00;
                if (i26 == 0) {
                    C0AX.A01(obj4);
                    interfaceC17470kT2 = (InterfaceC17470kT) c22416AlG.A01;
                    Boolean boolA0g = C18N.A0g();
                    c22416AlG.A01 = interfaceC17470kT2;
                    c22416AlG.A00 = 1;
                    if (interfaceC17470kT2.emit(boolA0g, c22416AlG) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i26 != 1) {
                        if (i26 != 2) {
                            if (i26 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(obj4);
                            return C0Es.A00;
                        }
                        interfaceC17470kT2 = (InterfaceC17470kT) c22416AlG.A01;
                        C0AX.A01(obj4);
                        c22416AlG.A01 = null;
                        c22416AlG.A00 = 3;
                        objA00 = interfaceC17470kT2.emit(true, c22416AlG);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    interfaceC17470kT2 = (InterfaceC17470kT) c22416AlG.A01;
                    C0AX.A01(obj4);
                }
                C41998JtT c41998JtT = (C41998JtT) c22416AlG.A02;
                C273418w.A0G(c41998JtT.A0A);
                long jA02 = AbstractC065506r.A02(C06q.A05, C18N.A08(C1CO.A0A(c41998JtT.A09), 36598958224708329L));
                c22416AlG.A01 = interfaceC17470kT2;
                c22416AlG.A00 = 2;
                if (AbstractC43451vZ.A02(c22416AlG, jA02) == c0ay) {
                    return c0ay;
                }
                c22416AlG.A01 = null;
                c22416AlG.A00 = 3;
                objA00 = interfaceC17470kT2.emit(true, c22416AlG);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 32:
                c0ay = C0AY.A02;
                int i27 = c22416AlG.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return C0Es.A00;
                }
                C0AX.A01(obj4);
                C4D0 c4d02 = (C4D0) c22416AlG.A01;
                C41998JtT c41998JtT2 = (C41998JtT) c22416AlG.A02;
                C07400Ar c07400Ar = new C07400Ar(new C22416AlG(c41998JtT2, null, 31));
                AbstractC22363AkO.A1Z(c41998JtT2, c4d02, 4);
                C0BC c0bcA01 = C0BB.A01(new C43338Kdf(new C0BN(), c41998JtT2, null, 0), c07400Ar, C41998JtT.A00(c41998JtT2).A01(c41998JtT2.A00));
                c22416AlG.A00 = 1;
                objA00 = C0B1.A01(c22416AlG, c0bcA01);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i28 = c22416AlG.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return C0Es.A00;
                }
                C0AX.A01(obj4);
                InterfaceC12030Wt interfaceC12030Wt = ((C23011AvP) c22416AlG.A02).A01;
                Result resultA01 = AbstractC42006Jte.A01(c22416AlG.A01);
                c22416AlG.A00 = 1;
                objA00 = interfaceC12030Wt.emit(resultA01, c22416AlG);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i29 = c22416AlG.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return C0Es.A00;
                }
                C0AX.A01(obj4);
                InterfaceC12030Wt interfaceC12030Wt2 = ((C23011AvP) c22416AlG.A02).A01;
                Result resultA02 = AbstractC42006Jte.A02(c22416AlG.A01);
                c22416AlG.A00 = 1;
                objA00 = interfaceC12030Wt2.emit(resultA02, c22416AlG);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay2 = C0AY.A02;
                int i30 = c22416AlG.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                GattReader2 gattReader2 = (GattReader2) c22416AlG.A02;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) c22416AlG.A01;
                c22416AlG.A00 = 1;
                objA02 = GattReader2.A00(bluetoothGatt, gattReader2, c22416AlG);
                if (objA02 != c0ay2) {
                }
                break;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
            default:
                c0ay2 = C0AY.A02;
                int i31 = c22416AlG.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                StoryReplyMessageSender storyReplyMessageSender = (StoryReplyMessageSender) c22416AlG.A02;
                Story story = (Story) c22416AlG.A01;
                c22416AlG.A00 = 1;
                objA02 = StoryReplyMessageSender.A01(storyReplyMessageSender, story, c22416AlG);
                if (objA02 != c0ay2) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay7 = C0AY.A02;
                int i32 = c22416AlG.A00;
                if (i32 == 0) {
                    C0AX.A01(obj4);
                    C0WF c0wf = ((CX7) c22416AlG.A02).A03;
                    C22418AlI c22418AlI = new C22418AlI(c22416AlG.A01, 40);
                    c22416AlG.A00 = 1;
                    if (c0wf.collect(c22418AlI, c22416AlG) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay2 = C0AY.A02;
                int i33 = c22416AlG.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                StoryReplyMessageSender storyReplyMessageSender2 = (StoryReplyMessageSender) c22416AlG.A02;
                long j7 = Long.parseLong(((Story) c22416AlG.A01).A05);
                c22416AlG.A00 = 1;
                C42811uK c42811uKA0w3 = AbstractC22360AkL.A0w(c22416AlG);
                ((C112715Pz) C273418w.A0D(storyReplyMessageSender2.A03)).A03(C22388Ako.A00(c42811uKA0w3, 155), j7);
                objA02 = c42811uKA0w3.A0F();
                if (objA02 != c0ay2) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay2 = C0AY.A02;
                int i34 = c22416AlG.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                StoryReplyMessageSender storyReplyMessageSender3 = (StoryReplyMessageSender) c22416AlG.A02;
                Sticker sticker = ((C113935Wc) c22416AlG.A01).A00;
                if (sticker == null) {
                    throw AnonymousClass001.A0O();
                }
                c22416AlG.A00 = 1;
                objA02 = StoryReplyMessageSender.A00(sticker, storyReplyMessageSender3, c22416AlG);
                if (objA02 != c0ay2) {
                }
                break;
            case 45:
                c0ay = C0AY.A02;
                int i35 = c22416AlG.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return C0Es.A00;
                }
                C0AX.A01(obj4);
                C27857DAn c27857DAn = (C27857DAn) c22416AlG.A02;
                c27857DAn.A0D.BeW();
                C0BC c0bcA012 = ((C40979Ja9) C273418w.A0D(c27857DAn.A05)).A01((ThreadKey) c22416AlG.A01);
                C22418AlI c22418AlI2 = new C22418AlI(c27857DAn, 41);
                c22416AlG.A00 = 1;
                objA00 = c0bcA012.collect(c22418AlI2, c22416AlG);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i36 = c22416AlG.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return C0Es.A00;
                }
                C0AX.A01(obj4);
                J3A j3a = ((DZW) c22416AlG.A02).A00;
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) c22416AlG.A01;
                c22416AlG.A00 = 1;
                J3B j3b = j3a.A01;
                if (messengerExternalMediaResource != null) {
                    try {
                        cwx = j3b.A01;
                        immutableListA00 = cwx.A00();
                        c27071CoO = (C27071CoO) AbstractC29061Hl.A06(j3b.A00, 115625);
                    } catch (IOException unused) {
                    }
                    try {
                        if (!immutableListA00.isEmpty()) {
                            MessengerExternalMediaResource messengerExternalMediaResource2 = (MessengerExternalMediaResource) C18N.A0p(immutableListA00);
                            if (C24750yX.areEqual(String.valueOf(messengerExternalMediaResource2 != null ? messengerExternalMediaResource2.A06 : null), String.valueOf(messengerExternalMediaResource.A06))) {
                                if (c27071CoO.A00 == null) {
                                    c27071CoO.A00 = ImmutableList.copyOf((Collection) immutableListA00);
                                }
                                objA00 = C0Es.A00;
                                if (objA00 == c0ay) {
                                }
                            }
                        }
                        while (it.hasNext()) {
                            MessengerExternalMediaResource messengerExternalMediaResource3 = (MessengerExternalMediaResource) it.next();
                            if (i3 >= 20) {
                                ImmutableList immutableListBuild = builder.build();
                                C24750yX.A0F(immutableListBuild);
                                C24750yX.A0G(immutableListBuild, 0);
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableListBuild);
                                C24750yX.A0F(immutableListCopyOf);
                                C24750yX.A0G(immutableListCopyOf, 0);
                                C38941mF c38941mF = C38941mF.A00;
                                C77173i9 c77173i9 = new C77173i9(c38941mF);
                                it2 = immutableListCopyOf.iterator();
                                while (it2.hasNext()) {
                                    MessengerExternalMediaResource messengerExternalMediaResource4 = (MessengerExternalMediaResource) it2.next();
                                    C24750yX.A0G(messengerExternalMediaResource4, 0);
                                    C2L6 c2l6 = new C2L6(c38941mF);
                                    c2l6.A0r("resultId", messengerExternalMediaResource4.A06);
                                    c2l6.A0r("appId", messengerExternalMediaResource4.A04);
                                    c2l6.A0r("appName", messengerExternalMediaResource4.A05);
                                    Uri uri = messengerExternalMediaResource4.A01;
                                    c2l6.A0r("previewUrl", uri != null ? uri.toString() : null);
                                    ImmutableList immutableList = messengerExternalMediaResource4.A03;
                                    C24750yX.A0C(immutableList);
                                    MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(immutableList);
                                    if (mediaResource != null) {
                                        c2l6.A0r("mediaUrl", mediaResource.A0G.toString());
                                        c2l6.A0n(Property.ICON_TEXT_FIT_WIDTH, mediaResource.A04);
                                        c2l6.A0n(Property.ICON_TEXT_FIT_HEIGHT, mediaResource.A00);
                                        c2l6.A0o(TraceFieldType.Duration, mediaResource.A08);
                                        c2l6.A0r("mimeType", mediaResource.A0y);
                                        c2l6.A0r("accessibilityLabel", mediaResource.A0i);
                                        c2l6.A0r("mediaResourceType", mediaResource.A0R.name());
                                        MediaResourceSendSource mediaResourceSendSource = mediaResource.A0Z;
                                        if (mediaResourceSendSource != null) {
                                            c2l6.A0r("sendSourceInterface", mediaResourceSendSource.A00.name());
                                            c2l6.A0r("sendSourceType", mediaResourceSendSource.A01.name());
                                        }
                                        ContentAppAttribution contentAppAttribution = mediaResource.A0J;
                                        if (contentAppAttribution != null) {
                                            c2l6.A0r("contentAppAttributionAppId", contentAppAttribution.A04);
                                            c2l6.A0r("contentAppAttributionAppName", contentAppAttribution.A06);
                                        }
                                    }
                                    MediaResource mediaResource2 = messengerExternalMediaResource4.A02;
                                    if (mediaResource2 != null) {
                                        c2l6.A0r("sourceUri", mediaResource2.A0G.toString());
                                        c2l6.A0r("sourceMimeType", mediaResource2.A0y);
                                        c2l6.A0r("sourceType", mediaResource2.A0R.name());
                                    }
                                    c77173i9.A0h(c2l6);
                                }
                                String strA032 = C24750yX.A03(c77173i9);
                                sQLiteDatabase = cwx.A01.get();
                                AbstractC058503g.A01(sQLiteDatabase, -367864237);
                                contentValues = new ContentValues();
                                contentValues.put("list", strA032);
                                if (sQLiteDatabase.update("recent_gif", contentValues, null, null) == 0) {
                                    AbstractC058503g.A00(-96181729);
                                    sQLiteDatabase.insertOrThrow("recent_gif", null, contentValues);
                                    AbstractC058503g.A00(-1252584963);
                                }
                                sQLiteDatabase.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabase, 843804181);
                                c27071CoO.A00 = ImmutableList.copyOf((Collection) immutableListBuild);
                                objA00 = C0Es.A00;
                                if (objA00 == c0ay) {
                                }
                            } else if (!C24750yX.areEqual(String.valueOf(messengerExternalMediaResource3 != null ? messengerExternalMediaResource3.A06 : null), String.valueOf(messengerExternalMediaResource.A06))) {
                                builder.add((Object) messengerExternalMediaResource3);
                                i3++;
                            }
                        }
                        contentValues = new ContentValues();
                        contentValues.put("list", strA032);
                        if (sQLiteDatabase.update("recent_gif", contentValues, null, null) == 0) {
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabase, 843804181);
                        c27071CoO.A00 = ImmutableList.copyOf((Collection) immutableListBuild);
                        objA00 = C0Es.A00;
                        if (objA00 == c0ay) {
                        }
                    } catch (Throwable th5) {
                        AbstractC058503g.A03(sQLiteDatabase, -1092021906);
                        throw th5;
                    }
                    builder = ImmutableList.builder();
                    builder.add((Object) messengerExternalMediaResource);
                    it = immutableListA00.iterator();
                    i3 = 1;
                    ImmutableList immutableListBuild2 = builder.build();
                    C24750yX.A0F(immutableListBuild2);
                    C24750yX.A0G(immutableListBuild2, 0);
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) immutableListBuild2);
                    C24750yX.A0F(immutableListCopyOf2);
                    C24750yX.A0G(immutableListCopyOf2, 0);
                    C38941mF c38941mF2 = C38941mF.A00;
                    C77173i9 c77173i92 = new C77173i9(c38941mF2);
                    it2 = immutableListCopyOf2.iterator();
                    while (it2.hasNext()) {
                    }
                    String strA0322 = C24750yX.A03(c77173i92);
                    sQLiteDatabase = cwx.A01.get();
                    AbstractC058503g.A01(sQLiteDatabase, -367864237);
                } else {
                    objA00 = C0Es.A00;
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 47:
                c0ay2 = C0AY.A02;
                int i37 = c22416AlG.A00;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj4);
                    return obj;
                }
                C0AX.A01(obj4);
                C07400Ar c07400Ar2 = new C07400Ar(new C22416AlG(c22416AlG.A02, null, 48));
                c22416AlG.A00 = 1;
                objA02 = AbstractC12960b4.A02(c22416AlG, c07400Ar2);
                if (objA02 != c0ay2) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i38 = c22416AlG.A00;
                if (i38 == 0) {
                    C0AX.A01(obj4);
                    interfaceC17470kT = (InterfaceC17470kT) c22416AlG.A01;
                    J3A j3a2 = ((DZW) c22416AlG.A02).A00;
                    c22416AlG.A01 = interfaceC17470kT;
                    c22416AlG.A00 = 1;
                    J3B j3b2 = j3a2.A01;
                    try {
                        C27071CoO c27071CoO2 = (C27071CoO) AbstractC29061Hl.A06(j3b2.A00, 115625);
                        ImmutableList immutableList2 = c27071CoO2.A00;
                        obj4 = immutableList2;
                        if (immutableList2 == null) {
                            ImmutableList immutableListA002 = j3b2.A01.A00();
                            c27071CoO2.A00 = ImmutableList.copyOf((Collection) immutableListA002);
                            obj4 = immutableListA002;
                        }
                    } catch (IOException unused2) {
                        obj4 = C17700kr.A00;
                    }
                    if (obj4 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i38 != 1) {
                        if (i38 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj4);
                        return C0Es.A00;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) c22416AlG.A01;
                    C0AX.A01(obj4);
                }
                c22416AlG.A01 = null;
                c22416AlG.A00 = 2;
                objA00 = interfaceC17470kT.emit(obj4, c22416AlG);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 49:
                if (c22416AlG.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj4);
                AbstractC22363AkO.A1Z(c22416AlG.A02, (C4D0) c22416AlG.A01, 18);
                return C0Es.A00;
        }
    }

    public static void A0D(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22416AlG(obj, obj2, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        Object obj7;
        int i4;
        switch (this.f895$t) {
            case 0:
                obj7 = this.A02;
                i4 = 0;
                C22416AlG c22416AlG = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG.A01 = obj;
                return c22416AlG;
            case 1:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 1;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 2:
                obj7 = this.A02;
                i4 = 2;
                C22416AlG c22416AlG2 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG2.A01 = obj;
                return c22416AlG2;
            case 3:
                obj4 = this.A02;
                i2 = 3;
                return new C22416AlG(obj4, interfaceC09350Kg, i2);
            case 4:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 4;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 5:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 5;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 6:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 6;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 7:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 7;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 8:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 8;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 9:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 9;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 10:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 10;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 11:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 11;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 12:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 12;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 13:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 13;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 14:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 14;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 15:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 15;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 16:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 16;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 17:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 17;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 18:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 18;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 19:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 19;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 20:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 20;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 21:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 21;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 22:
                obj7 = this.A02;
                i4 = 22;
                C22416AlG c22416AlG22 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG22.A01 = obj;
                return c22416AlG22;
            case 23:
                obj4 = this.A02;
                i2 = 23;
                return new C22416AlG(obj4, interfaceC09350Kg, i2);
            case 24:
                obj7 = this.A02;
                i4 = 24;
                C22416AlG c22416AlG222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG222.A01 = obj;
                return c22416AlG222;
            case 25:
                obj4 = this.A02;
                i2 = 25;
                return new C22416AlG(obj4, interfaceC09350Kg, i2);
            case 26:
                obj7 = this.A02;
                i4 = 26;
                C22416AlG c22416AlG2222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG2222.A01 = obj;
                return c22416AlG2222;
            case 27:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 27;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 28:
                obj7 = this.A02;
                i4 = 28;
                C22416AlG c22416AlG22222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG22222.A01 = obj;
                return c22416AlG22222;
            case 29:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 29;
                return new C22416AlG(obj2, obj3, interfaceC09350Kg, i);
            case 30:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 30;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 31:
                obj7 = this.A02;
                i4 = 31;
                C22416AlG c22416AlG222222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG222222.A01 = obj;
                return c22416AlG222222;
            case 32:
                obj7 = this.A02;
                i4 = 32;
                C22416AlG c22416AlG2222222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG2222222.A01 = obj;
                return c22416AlG2222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 33;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 34:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 34;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 35;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 36:
                obj7 = this.A02;
                i4 = 36;
                C22416AlG c22416AlG22222222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG22222222.A01 = obj;
                return c22416AlG22222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 37;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 38;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 39;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 40;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 41;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 42;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 43;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 44:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 44;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 45:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 45;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 46:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 46;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case 47:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 47;
                return new C22416AlG(obj6, obj5, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj7 = this.A02;
                i4 = 48;
                C22416AlG c22416AlG222222222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG222222222.A01 = obj;
                return c22416AlG222222222;
            default:
                obj7 = this.A02;
                i4 = 49;
                C22416AlG c22416AlG2222222222 = new C22416AlG(obj7, interfaceC09350Kg, i4);
                c22416AlG2222222222.A01 = obj;
                return c22416AlG2222222222;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22416AlG) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0148 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C27600CyN c27600CyN;
        C187868si c187868si;
        InterfaceC186928qq interfaceC186928qq;
        C78333kU c78333kU;
        Throwable th;
        String str;
        String str2;
        C0AY c0ay;
        Object objA00;
        Activity activity;
        C31727ErS c31727ErS;
        String str3;
        int i = this.f895$t;
        switch (i) {
            case 0:
                return A0B(obj, this);
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                EB7 eb7 = (EB7) this.A01;
                this.A00 = 1;
                objA00 = eb7.ATm(this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC42681u7.A02(null, null, new C22471AmB(this.A02, null, 22), (C4D0) this.A01, 3);
                return C0Es.A00;
            case 3:
                return A06(obj, this);
            case 4:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                B55 b55 = (B55) this.A02;
                EB7 eb72 = (EB7) b55.A0Z.getValue();
                Note note = b55.A0A;
                if (note == null) {
                    str3 = "note";
                } else {
                    long j = note.A05;
                    C81433qH c81433qH = b55.A0B;
                    if (c81433qH != null) {
                        String str4 = c81433qH.A02;
                        EnumC25957CLd enumC25957CLd = (EnumC25957CLd) this.A01;
                        this.A00 = 1;
                        objA00 = eb72.D1p(enumC25957CLd, str4, this, j);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    str3 = "notesLogger";
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 5:
                return A04(obj, this);
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Context context = (Context) this.A01;
                if (context != null) {
                    AbstractC272018e.A05(83299);
                    D16.A00(context, C18N.A0t(context, 2132029256));
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                activity = (Activity) this.A01;
                c31727ErS = ((C32309FAl) ((AbstractC32579FQd) this.A02)).A01;
                if (activity != null && !activity.isFinishing()) {
                    AbstractC33472FqB.A00(activity, c31727ErS);
                }
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                activity = (Activity) this.A01;
                c31727ErS = ((C32311FAn) ((AbstractC32580FQe) this.A02)).A00;
                if (activity != null) {
                    AbstractC33472FqB.A00(activity, c31727ErS);
                    break;
                }
                return C0Es.A00;
            case 9:
                return A01(obj, this);
            case 10:
                return A02(obj, this);
            case 11:
                return A09(obj, this);
            case 12:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = (NotesCreationScreenInfoManager) this.A02;
                NotesAudienceControlType notesAudienceControlType = (NotesAudienceControlType) this.A01;
                this.A00 = 1;
                objA00 = NotesCreationScreenInfoManager.A00(notesAudienceControlType, notesCreationScreenInfoManager, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC22355AkG.A1V((C133746Pz) AbstractC165627oS.A12((Context) this.A01, 49494), (CharSequence) this.A02);
                return C0Es.A00;
            case 14:
                return A0A(obj, this);
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A02).A04;
                Object obj2 = this.A01;
                C24750yX.A0G(obj2, 0);
                c187868si = new C187868si(obj2, 0);
                interfaceC186928qq = c27600CyN.A02;
                if (interfaceC186928qq == null) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    str = "MetaAiRsysSdkCall";
                    str2 = "sendPsiUpdate called before call object is available. Caching the action to execute later";
                    c78333kU.A04(str, str2, th);
                    c27600CyN.A00.A01.add(c187868si);
                    return C0Es.A00;
                }
                c187868si.invoke(interfaceC186928qq);
                return C0Es.A00;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A02).A04;
                Object obj3 = this.A01;
                C24750yX.A0G(obj3, 0);
                c187868si = new C187868si(obj3, 1);
                interfaceC186928qq = c27600CyN.A02;
                if (interfaceC186928qq == null) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    str = "MetaAiRsysSdkCall";
                    str2 = "sendSummarizeUnreadToolResponse called before call object is available. Caching the action to execute later";
                    c78333kU.A04(str, str2, th);
                    c27600CyN.A00.A01.add(c187868si);
                    return C0Es.A00;
                }
                c187868si.invoke(interfaceC186928qq);
                return C0Es.A00;
            case 17:
                return A08(obj, this);
            case 18:
                return A07(obj, this);
            case 19:
                return A05(obj, this);
            case 20:
                return A03(obj, this);
            case 21:
            case 22:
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
            default:
                return A0C(obj, this, i);
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((AnonymousClass794) this.A02).A09(this.A01);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22416AlG(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f895$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
