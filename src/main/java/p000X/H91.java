package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageFundraiserSticker;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.oauthaccountlinking.OAuthAccountLinkingActivityBase;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class H91 implements C4LW {

    /* renamed from: $t */
    public final int f2055$t;
    public boolean A00;
    public final Object A01;

    public H91(int i, Object obj, boolean z) {
        this.f2055$t = i;
        this.A01 = obj;
        this.A00 = z;
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 3;
        }
    }

    public static int A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return 7;
        }
    }

    public static String A02(Integer num) {
        int i;
        switch (num.intValue()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            default:
                i = 11;
                break;
        }
        return String.valueOf(i);
    }

    public static void A03(MontageStickerOverlayBounds montageStickerOverlayBounds, C2L6 c2l6) {
        c2l6.A0l(Property.ICON_TEXT_FIT_WIDTH, montageStickerOverlayBounds.A04);
        c2l6.A0l(Property.ICON_TEXT_FIT_HEIGHT, montageStickerOverlayBounds.A02);
        c2l6.A0l("rotation", montageStickerOverlayBounds.A03);
    }

    public static void A04(MontageStickerOverlayBounds montageStickerOverlayBounds, C2L6 c2l6) {
        c2l6.A0l("x", montageStickerOverlayBounds.A00);
        c2l6.A0l("y", montageStickerOverlayBounds.A01);
    }

    public static void A05(Integer num, JSONObject jSONObject) throws JSONException {
        jSONObject.put(String.valueOf(A01(num)), true);
    }

    public static boolean A06(Integer num, Object obj) {
        return C24750yX.areEqual(obj, JEL.A00(num));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00c7  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        QuickPerformanceLogger quickPerformanceLogger;
        int i;
        MontageBackgroundColor montageBackgroundColorA1X;
        boolean z;
        switch (this.f2055$t) {
            case 0:
                PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A01;
                PickMediaDialogFragment.A09(pickMediaDialogFragment);
                pickMediaDialogFragment.A0D = null;
                return;
            case 1:
                C42349K4c c42349K4c = (C42349K4c) this.A01;
                CallerContext callerContext = C42349K4c.A1j;
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                if (C6HW.A03(montageComposerFragment.A0A)) {
                    c42349K4c.A0Z.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(c42349K4c.A06, 0), 72341328169933604L)) {
                        c42349K4c.A11.A0k();
                        Context context = c42349K4c.A01;
                        C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(context, 67082);
                        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66204);
                        CanvasEditorView canvasEditorView = c42349K4c.A1J;
                        String string = context.getString(2132022353);
                        C24750yX.A0G(canvasEditorView, 0);
                        C18P.A1I(migColorScheme, string);
                        c93834aM.A02(canvasEditorView, null, migColorScheme, string, 0);
                    }
                }
                KDA kda = c42349K4c.A1L;
                kda.A0R.A01(false);
                c42349K4c.A1P.A00 = 0;
                int iIntValue = c42349K4c.A1L.A0Q.A0S.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        quickPerformanceLogger = ((AbstractC186918qp) c42349K4c.A0W.get()).A00;
                        i = 5505087;
                    }
                    C18960nH.A0H(AbstractC36434HSp.A00(36), "Error sending montage message", th);
                    ArrayList<? extends Parcelable> arrayListA02 = kda.A0G.A02();
                    montageBackgroundColorA1X = !(c42349K4c.A1G.A03() instanceof C37790HxW) ? ((C37790HxW) c42349K4c.A1G.A03()).A1X() : null;
                    C0M4 c0m4 = c42349K4c.A0b;
                    String str = ((JWB) c0m4.get()).A01;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelableArrayList("art_overlay", arrayListA02);
                    bundleA0G.putString("composition_session_id", str);
                    if (montageBackgroundColorA1X != null) {
                        bundleA0G.putString("montage_background_color", AbstractC93754aD.A0t(montageBackgroundColorA1X.toString()));
                    }
                    HashMap mapA03 = GR0.A03(bundleA0G);
                    z = this.A00;
                    mapA03.put("sent_to_montage", Boolean.toString(z));
                    ((C1079354x) c42349K4c.A0d.get()).A04(NavigationTrigger.A03(montageComposerFragment.A0A.name()), mapA03);
                    if (z) {
                        return;
                    }
                    GIA gia = (GIA) C272118f.A01(100974);
                    KD9 kd9 = kda.A0Q;
                    Integer num = kd9.A0S;
                    C6HV c6hv = montageComposerFragment.A0A;
                    int i2 = kd9.A00;
                    C24750yX.A0G(num, 2);
                    C24750yX.A0G(c6hv, 3);
                    C273418w.A0C(gia.A01).markerStart(481238019);
                    C273418w.A0C(gia.A01).markerPoint(481238019, "render_error", th != null ? th.getMessage() : null);
                    C273418w.A0C(gia.A01).markerAnnotate(481238019, AnonymousClass000.A00(10), th != null ? AbstractC22810u3.A00(th) : null);
                    C273418w.A0C(gia.A01).markerAnnotate(481238019, "media_type", JEH.A00(num));
                    C273418w.A0C(gia.A01).markerAnnotate(481238019, "entrypoint", c6hv.name());
                    C273418w.A0C(gia.A01).markerAnnotate(481238019, AbstractC44809L6o.A00(2), i2);
                    C273418w.A0C(gia.A01).markerEnd(481238019, (short) 3);
                    C33824FwL c33824FwL = (C33824FwL) c42349K4c.A0i.get();
                    String str2 = ((JWB) c0m4.get()).A01;
                    C6HV c6hv2 = montageComposerFragment.A0A;
                    Integer num2 = kda.A0Q.A0S;
                    C24750yX.A0G(c6hv2, 1);
                    C24750yX.A0G(num2, 2);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33824FwL.A00), "ls_montage_post_failure");
                    if (c62112rgA0A.isSampled()) {
                        ERH erh = new ERH();
                        ERI eri = new ERI();
                        erh.A03("sent_to_montage", true);
                        C17700kr c17700kr = C17700kr.A00;
                        erh.A08("recipient_ids", c17700kr);
                        erh.A08("background_color", c17700kr);
                        erh.A08("composition_info", c17700kr);
                        int i3 = num2 == C0RG.A0C ? 3 : 0;
                        eri.A07("bucket_id", "");
                        AbstractC165607oQ.A1I(eri, "error_reason", i3);
                        eri.A07("composition_session_id", str2);
                        AbstractC165607oQ.A1I(eri, "post_entry_point", GR0.A00(c6hv2));
                        AbstractC165607oQ.A1I(eri, TraceFieldType.ContentType, 0);
                        AbstractC165607oQ.A1I(eri, "message_source", 999);
                        c62112rgA0A.A7h(erh, "media");
                        c62112rgA0A.A7h(eri, "story");
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                quickPerformanceLogger = ((AbstractC186918qp) c42349K4c.A0W.get()).A00;
                i = 5505086;
                quickPerformanceLogger.markerEnd(i, (short) 4);
                C18960nH.A0H(AbstractC36434HSp.A00(36), "Error sending montage message", th);
                ArrayList<? extends Parcelable> arrayListA022 = kda.A0G.A02();
                if (!(c42349K4c.A1G.A03() instanceof C37790HxW)) {
                }
                C0M4 c0m42 = c42349K4c.A0b;
                String str3 = ((JWB) c0m42.get()).A01;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelableArrayList("art_overlay", arrayListA022);
                bundleA0G2.putString("composition_session_id", str3);
                if (montageBackgroundColorA1X != null) {
                }
                HashMap mapA032 = GR0.A03(bundleA0G2);
                z = this.A00;
                mapA032.put("sent_to_montage", Boolean.toString(z));
                ((C1079354x) c42349K4c.A0d.get()).A04(NavigationTrigger.A03(montageComposerFragment.A0A.name()), mapA032);
                if (z) {
                }
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MontageXpostSettingsManager", "error updating montage share settings", th);
                return;
            case 3:
                C24750yX.A0G(th, 0);
                if (this.A00) {
                    C81093pf c81093pf = (C81093pf) C273418w.A0D(((CZL) this.A01).A07);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    c81093pf.A0G("message_history_load_failed", message);
                    return;
                }
                return;
            case 4:
                C24750yX.A0G(th, 0);
                Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", th.getMessage()).putExtra("save_to_cart", this.A00);
                C24750yX.A0C(intentPutExtra);
                OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = (OAuthAccountLinkingActivityBase) this.A01;
                oAuthAccountLinkingActivityBase.setResult(0, intentPutExtra);
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0N, null, th.getMessage(), AbstractC22810u3.A00(th));
                oAuthAccountLinkingActivityBase.finish();
                return;
            case 5:
                synchronized (this) {
                    C24750yX.A0G(th, 0);
                    if (!this.A00) {
                        this.A00 = true;
                        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A01;
                        C39433Iox c39433Iox = new C39433Iox(new C25876CHw(th));
                        if (interfaceC89104Dm != null && interfaceC89104Dm.BV1()) {
                            interfaceC89104Dm.resumeWith(c39433Iox);
                        }
                    }
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:1041:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:1044:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:1047:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:1230:0x0be7  */
    /* JADX WARN: Removed duplicated region for block: B:1231:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:1244:0x0c4a  */
    /* JADX WARN: Removed duplicated region for block: B:1249:0x0c64  */
    /* JADX WARN: Removed duplicated region for block: B:1262:0x0cc0  */
    /* JADX WARN: Removed duplicated region for block: B:1288:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:1327:0x0f26 A[PHI: r28
      0x0f26: PHI (r28v2 java.lang.String) = (r28v1 java.lang.String), (r28v8 java.lang.String) binds: [B:1325:0x0f23, B:1340:0x0f43] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1332:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:1333:0x0f30 A[PHI: r21 r22 r28
      0x0f30: PHI (r21v5 java.lang.Integer) = (r21v7 java.lang.Integer), (r21v7 java.lang.Integer), (r21v8 java.lang.Integer) binds: [B:1346:0x0f55, B:1348:0x0f59, B:1331:0x0f2d] A[DONT_GENERATE, DONT_INLINE]
      0x0f30: PHI (r22v13 java.lang.Integer) = (r22v15 java.lang.Integer), (r22v15 java.lang.Integer), (r22v16 java.lang.Integer) binds: [B:1346:0x0f55, B:1348:0x0f59, B:1331:0x0f2d] A[DONT_GENERATE, DONT_INLINE]
      0x0f30: PHI (r28v3 java.lang.String) = (r28v5 java.lang.String), (r28v5 java.lang.String), (r28v6 java.lang.String) binds: [B:1346:0x0f55, B:1348:0x0f59, B:1331:0x0f2d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1344:0x0f4d A[Catch: NumberFormatException -> 0x0f92, TryCatch #9 {NumberFormatException -> 0x0f92, blocks: (B:1310:0x0ee3, B:1312:0x0eef, B:1313:0x0ef3, B:1317:0x0f10, B:1323:0x0f1d, B:1320:0x0f18, B:1334:0x0f33, B:1336:0x0f37, B:1338:0x0f3d, B:1351:0x0f88, B:1339:0x0f41, B:1341:0x0f45, B:1342:0x0f49, B:1345:0x0f51, B:1347:0x0f57, B:1349:0x0f5b, B:1350:0x0f5f, B:1344:0x0f4d, B:1352:0x0f8d, B:1353:0x0f91), top: B:1523:0x0ee1 }] */
    /* JADX WARN: Removed duplicated region for block: B:1347:0x0f57 A[Catch: NumberFormatException -> 0x0f92, TryCatch #9 {NumberFormatException -> 0x0f92, blocks: (B:1310:0x0ee3, B:1312:0x0eef, B:1313:0x0ef3, B:1317:0x0f10, B:1323:0x0f1d, B:1320:0x0f18, B:1334:0x0f33, B:1336:0x0f37, B:1338:0x0f3d, B:1351:0x0f88, B:1339:0x0f41, B:1341:0x0f45, B:1342:0x0f49, B:1345:0x0f51, B:1347:0x0f57, B:1349:0x0f5b, B:1350:0x0f5f, B:1344:0x0f4d, B:1352:0x0f8d, B:1353:0x0f91), top: B:1523:0x0ee1 }] */
    /* JADX WARN: Removed duplicated region for block: B:1360:0x0fb1  */
    /* JADX WARN: Removed duplicated region for block: B:1363:0x0ff0  */
    /* JADX WARN: Removed duplicated region for block: B:1369:0x1019  */
    /* JADX WARN: Removed duplicated region for block: B:1370:0x101c  */
    /* JADX WARN: Removed duplicated region for block: B:1371:0x101f  */
    /* JADX WARN: Removed duplicated region for block: B:1372:0x1022  */
    /* JADX WARN: Removed duplicated region for block: B:1373:0x1025  */
    /* JADX WARN: Removed duplicated region for block: B:1374:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:1375:0x102d  */
    /* JADX WARN: Removed duplicated region for block: B:1376:0x1031  */
    /* JADX WARN: Removed duplicated region for block: B:1377:0x1035  */
    /* JADX WARN: Removed duplicated region for block: B:1378:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:1384:0x105c  */
    /* JADX WARN: Removed duplicated region for block: B:1404:0x10ec  */
    /* JADX WARN: Removed duplicated region for block: B:1407:0x10f5  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x11e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1467:0x1226  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x1368  */
    /* JADX WARN: Removed duplicated region for block: B:1506:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1524:0x087d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1621:0x0644 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1630:0x05d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1643:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:854:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:887:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:889:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:928:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x029a  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess(Object obj) throws JSONException, NumberFormatException, IOException {
        Object obj2;
        String strA0t;
        String strA0t2;
        int iIntValue;
        Object obj3;
        String str;
        String strA01;
        InputStream inputStreamOpenInputStream;
        ArtItem artItem;
        String str2;
        EnumC32505FMz enumC32505FMz;
        String str3;
        C42041JuR c42041JuR;
        C4GG c4ggA0e;
        C4GG c4ggA0e2;
        ImmutableList immutableListBuild;
        String strValueOf;
        String str4;
        String str5;
        String str6;
        C2L6 c2l6A0w;
        C2L6 c2l6A0w2;
        String strA00;
        EJK ejk;
        boolean booleanValue;
        MusicData musicDataA0T;
        C6HV c6hv;
        MontageComposerFragmentParams montageComposerFragmentParams;
        String str7;
        MusicData musicData;
        Message message;
        C6HV c6hv2;
        HighlightsMomentData highlightsMomentData;
        C22710AqA c22710AqA;
        MontageBackgroundColor montageBackgroundColorA1X;
        String str8;
        ArrayList arrayListA02;
        int iIntValue2;
        String stringExtra;
        InterfaceC44588Kz8 interfaceC44588Kz8;
        C41801Jno c41801Jno;
        ImmutableList immutableList;
        C6HV c6hv3;
        C6HW c6hw;
        Integer numValueOf;
        Integer numValueOf2;
        Uri uri;
        int i;
        String str9;
        String str10;
        boolean z;
        switch (this.f2055$t) {
            case 0:
                if (!this.A00) {
                    PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A01;
                    PickMediaDialogParams pickMediaDialogParams = pickMediaDialogFragment.A09;
                    int iOrdinal = pickMediaDialogParams.A01.ordinal();
                    if (iOrdinal != 1) {
                        if (iOrdinal != 0) {
                            throw new IllegalArgumentException();
                        }
                        if (!C18P.A1Q(67385)) {
                            Intent intentA08 = AnonymousClass001.A08("android.intent.action.GET_CONTENT");
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (pickMediaDialogFragment.A09.A02.contains(C5VO.A0G)) {
                                arrayListA0t.add("image/*");
                            }
                            if (arrayListA0t.isEmpty()) {
                                PickMediaDialogFragment.A08(pickMediaDialogFragment);
                            } else {
                                intentA08.setType(Joiner.m405on(',').join(arrayListA0t));
                                pickMediaDialogFragment.A0A.A03().A0D(intentA08, pickMediaDialogFragment, 1);
                            }
                        } else if (pickMediaDialogFragment.isAdded()) {
                            C147906v1 c147906v1 = new C147906v1();
                            c147906v1.A0O = pickMediaDialogFragment.A09.A02.contains(C5VO.A0I);
                            PickMediaDialogParams pickMediaDialogParams2 = pickMediaDialogFragment.A09;
                            c147906v1.A0L = !pickMediaDialogParams2.A04;
                            c147906v1.A0H = pickMediaDialogParams2.A05;
                            MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
                            Intent intentA082 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                            AbstractC93734aB.A1H(intentA082, AbstractC76793hO.A00(464));
                            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                            C6HZ c6hz = C6HZ.A04;
                            builder.A04(ImmutableList.m411of((Object) c6hz));
                            builder.A0A = c6hz;
                            builder.A0D = C6HY.A02;
                            builder.A0E = C6HV.A0C;
                            builder.A02 = mediaPickerEnvironment;
                            intentA082.putExtra("fragment_params", builder.A00());
                            String str11 = pickMediaDialogFragment.A09.A03;
                            if (str11 != null) {
                                intentA082.putExtra(C18M.A00(1993), str11);
                            }
                            pickMediaDialogFragment.A0A.A06().A0D(intentA082, pickMediaDialogFragment, 5);
                        }
                    } else if (pickMediaDialogParams.A02.contains(C5VO.A0G)) {
                        try {
                            Intent intentA083 = AnonymousClass001.A08(AnonymousClass000.A00(59));
                            intentA083.putExtra("output", pickMediaDialogFragment.A01);
                            pickMediaDialogFragment.A0A.A03().A0D(intentA083, pickMediaDialogFragment, 2);
                        } catch (ActivityNotFoundException unused) {
                            PickMediaDialogFragment.A09(pickMediaDialogFragment);
                            AbstractC165617oR.A1T(pickMediaDialogFragment.A0C, 2132025455);
                        }
                    }
                }
                ((PickMediaDialogFragment) this.A01).A0D = null;
                return;
            case 1:
                Message message2 = (Message) obj;
                C42349K4c c42349K4c = (C42349K4c) this.A01;
                CallerContext callerContext = C42349K4c.A1j;
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                if (C6HW.A03(montageComposerFragment.A0A)) {
                    c42349K4c.A0Z.get();
                    if (C18N.A1X(C1CO.A05(c42349K4c.A06), 72341328169933604L)) {
                        c42349K4c.A11.A0k();
                    }
                }
                if (message2 == null) {
                    return;
                }
                KDA kda = c42349K4c.A1L;
                kda.A0R.A01(false);
                EnumC131556Ha enumC131556HaA0B = kda.A0Q.A0B();
                kda.A0G.A02();
                boolean zIsEmpty = kda.A0G.A02().isEmpty();
                C6HZ c6hzA04 = c42349K4c.A1G.A04();
                String str12 = null;
                if (c6hzA04 != null) {
                    int iOrdinal2 = c6hzA04.ordinal();
                    if (iOrdinal2 == 0) {
                        str12 = "montage_media_library";
                    } else if (iOrdinal2 == 1) {
                        str12 = "montage_camera";
                    } else if (iOrdinal2 == 2) {
                        str12 = "montage_composition";
                    }
                }
                C5QF c5qfA0k = ECF.A0k(message2);
                c5qfA0k.A1v = str12;
                HashMap map = new HashMap(message2.A1B);
                HashMap map2 = new HashMap(message2.A1C);
                map.put("media_camera_mode", enumC131556HaA0B.toString());
                if (C18N.A1X(C1CO.A08(), 36321052376384659L) && c42349K4c.A1L.A0Q.A00 == 8) {
                    str = "gen_ai_imagine";
                } else {
                    if (c42349K4c.A1L.A0Q.A00 != 9) {
                        str = null;
                        strA01 = C6HW.A01(montageComposerFragment.A0A);
                        map.put("entry_point", strA01);
                        if ("ai_ready_made_content".equals(str)) {
                            C40974Ja4 c40974Ja4 = (C40974Ja4) c42349K4c.A0z.get();
                            ImmutableList immutableListA01 = C4IA.A01(message2);
                            String str13 = C0DB.A01(immutableListA01) ? null : AbstractC93734aB.A0r(immutableListA01, 0).A0v;
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40974Ja4.A00), "messenger_story_creation");
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A0C();
                                C30563ESq c30563ESq = new C30563ESq();
                                AbstractC22360AkL.A14(C2KN.A0T, c30563ESq);
                                c30563ESq.A01(EnumC131656Hr.A0j, "entry_point");
                                c62112rgA0A.A7h(c30563ESq, "surface");
                                C30566ESt c30566ESt = new C30566ESt();
                                c30566ESt.A01(C2KS.A06, "type");
                                AbstractC22355AkG.A19(EnumC81693qi.A1h, new C30565ESs(), c30566ESt);
                                C30564ESr c30564ESr = new C30564ESr();
                                c30564ESr.A07("id", str13);
                                c30566ESt.A02(c30564ESr, "asset");
                                c62112rgA0A.A7h(c30566ESt, "target");
                                c62112rgA0A.A0D("ai_ready_made_content");
                                c62112rgA0A.Beo();
                            }
                        }
                        if (enumC131556HaA0B == EnumC131556Ha.A0A) {
                            try {
                                KDA kda2 = c42349K4c.A1L;
                                if (kda2.A0Q.A06 != null && (inputStreamOpenInputStream = c42349K4c.A01.getContentResolver().openInputStream(kda2.A0Q.A06)) != null) {
                                    String strA0W = new C54098Qox(inputStreamOpenInputStream).A0W(AbstractC50862Ofx.A00(163));
                                    inputStreamOpenInputStream.close();
                                    if (strA0W != null && strA0W.startsWith("rtc-capture-id:")) {
                                        String strSubstring = strA0W.substring(15);
                                        if (strSubstring != null) {
                                            map.put("rtc_capture_client_identifier", strSubstring);
                                        }
                                    }
                                }
                            } catch (IOException e) {
                                C18N.A0I(c42349K4c.A0I).softReport("rtc_snapshot_parsing", "Failed to parse image metadata", e);
                            }
                        }
                        if (zIsEmpty || this.A00) {
                            map.put("composition_session_id", ((JWB) c42349K4c.A0b.get()).A01);
                            if (!zIsEmpty) {
                                C7Rx c7Rx = kda.A05;
                                HashMap mapA0w = AnonymousClass001.A0w();
                                InterfaceC36407HRh interfaceC36407HRh = c7Rx.A04;
                                if (interfaceC36407HRh.BWd() || interfaceC36407HRh.Ba8()) {
                                    mapA0w.putAll(interfaceC36407HRh.AZY());
                                }
                                C42041JuR c42041JuR2 = c7Rx.A01;
                                if (c42041JuR2.A10()) {
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    int size = c42041JuR2.A0n.A06.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        Layer layerA01 = c42041JuR2.A0n.A01(i2);
                                        if (layerA01 instanceof StickerLayer) {
                                            str2 = ((StickerLayer) layerA01).A00.A0D;
                                            str3 = EnumC32505FMz.STICKER.name;
                                            if (str2 != null) {
                                                mapA0w2.put(str2, str3);
                                            }
                                        } else if ((layerA01 instanceof ImageLayer) && (artItem = layerA01.A06) != null && (str2 = artItem.A09) != null && ((enumC32505FMz = ((BaseItem) artItem).A03) == EnumC32505FMz.MASK_EFFECT || enumC32505FMz == EnumC32505FMz.FULL_BAKE || enumC32505FMz == EnumC32505FMz.STICKER)) {
                                            str3 = enumC32505FMz.name;
                                            mapA0w2.put(str2, str3);
                                        }
                                    }
                                    mapA0w.putAll(mapA0w2);
                                }
                                String string = mapA0w.isEmpty() ? null : new C47P().A0E(Collections.singletonMap("applied_art_items", mapA0w)).toString();
                                if (!TextUtils.isEmpty(string)) {
                                    map2.put("applied_art_data", string);
                                }
                            }
                        }
                        c42041JuR = c42349K4c.A11;
                        if (!c42041JuR.A0y() || C42041JuR.A02(c42041JuR) != null) {
                            ImmutableList immutableListA0V = c42041JuR.A0V();
                            c5qfA0k.A15 = immutableListA0V;
                            C24750yX.A0G(immutableListA0V, 0);
                            C38941mF c38941mF = C38941mF.A00;
                            C77173i9 c77173i9 = new C77173i9(c38941mF);
                            c4ggA0e = C18N.A0e(immutableListA0V);
                            while (c4ggA0e.hasNext()) {
                                MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) c4ggA0e.next();
                                MontageFeedbackPoll montageFeedbackPoll = montageFeedbackOverlay.A05;
                                if (montageFeedbackPoll != null) {
                                    C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
                                    MontageStickerOverlayBounds montageStickerOverlayBounds = montageFeedbackPoll.A02;
                                    c2l6A0w3.A0l("x", montageStickerOverlayBounds != null ? montageStickerOverlayBounds.A00 : 0.0d);
                                    c2l6A0w3.A0l("y", montageStickerOverlayBounds != null ? montageStickerOverlayBounds.A01 : 0.0d);
                                    c2l6A0w3.A0l(Property.ICON_TEXT_FIT_WIDTH, montageStickerOverlayBounds != null ? montageStickerOverlayBounds.A04 : 0.0d);
                                    c2l6A0w3.A0l(Property.ICON_TEXT_FIT_HEIGHT, montageStickerOverlayBounds != null ? montageStickerOverlayBounds.A02 : 0.0d);
                                    c2l6A0w3.A0l("rotation", montageStickerOverlayBounds != null ? montageStickerOverlayBounds.A03 : 0.0d);
                                    C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
                                    c2l6A0w4.A0r("text", montageFeedbackPoll.A05);
                                    C77173i9 c77173i92 = new C77173i9(c38941mF);
                                    C4GG c4ggA0e3 = C18N.A0e(montageFeedbackPoll.A03);
                                    while (c4ggA0e3.hasNext()) {
                                        c77173i92.A0i(((MontageFeedbackPollOption) c4ggA0e3.next()).A04);
                                    }
                                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                    c2l6A0w.A0i(c77173i92, "poll_options");
                                    c2l6A0w.A0r("style", montageFeedbackPoll.A06);
                                    c2l6A0w.A0i(c2l6A0w4, "question_text");
                                    c2l6A0w.A0i(c2l6A0w3, "voting_control_bounds");
                                    c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                    strA00 = AbstractC36434HSp.A00(54);
                                } else {
                                    MontageLinkSticker montageLinkSticker = montageFeedbackOverlay.A07;
                                    if (montageLinkSticker != null) {
                                        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = montageLinkSticker.A00();
                                        A04(montageStickerOverlayBoundsA00, c2l6A0w5);
                                        A03(montageStickerOverlayBoundsA00, c2l6A0w5);
                                        c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                        c2l6A0w.A0r("link_sticker_url", montageLinkSticker.A04);
                                        c2l6A0w.A0r("link_sticker_style", montageLinkSticker.A03);
                                        c2l6A0w.A0i(c2l6A0w5, "link_sticker_bounds");
                                        c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                        strA00 = "link_sticker";
                                    } else {
                                        MontageTagSticker montageTagSticker = montageFeedbackOverlay.A0D;
                                        if (montageTagSticker != null) {
                                            C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF);
                                            MontageStickerOverlayBounds montageStickerOverlayBoundsA002 = montageTagSticker.A00();
                                            C24750yX.A0C(montageStickerOverlayBoundsA002);
                                            A04(montageStickerOverlayBoundsA002, c2l6A0w6);
                                            A03(montageStickerOverlayBoundsA002, c2l6A0w6);
                                            C2L6 c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w7.A0r("tag_id", montageTagSticker.A02);
                                            c2l6A0w7.A0r("type", montageTagSticker.A03);
                                            c2l6A0w7.A0i(c2l6A0w6, "bounds");
                                            c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w2.A0i(c2l6A0w7, "tag_sticker");
                                            c77173i9.A0h(c2l6A0w2);
                                        } else {
                                            MontageReshareContentSticker montageReshareContentSticker = montageFeedbackOverlay.A0A;
                                            if (montageReshareContentSticker != null) {
                                                MontageStickerOverlayBounds montageStickerOverlayBounds2 = montageReshareContentSticker.A00;
                                                if (montageStickerOverlayBounds2 != null) {
                                                    C2L6 c2l6A0w8 = AbstractC93734aB.A0w(c38941mF);
                                                    c2l6A0w8.A0n("x", 0);
                                                    c2l6A0w8.A0n("y", 0);
                                                    c2l6A0w8.A0n(Property.ICON_TEXT_FIT_WIDTH, 0);
                                                    c2l6A0w8.A0n(Property.ICON_TEXT_FIT_HEIGHT, 0);
                                                    c2l6A0w8.A0n("rotation", 0);
                                                    C2L6 c2l6A0w9 = AbstractC93734aB.A0w(c38941mF);
                                                    c2l6A0w9.A0r("tag_id", montageReshareContentSticker.A01);
                                                    c2l6A0w9.A0r("type", "PEOPLE");
                                                    c2l6A0w9.A0i(c2l6A0w8, "bounds");
                                                    C2L6 c2l6A0w10 = AbstractC93734aB.A0w(c38941mF);
                                                    c2l6A0w10.A0i(c2l6A0w9, "tag_sticker");
                                                    c77173i9.A0h(c2l6A0w10);
                                                    C2L6 c2l6A0w11 = AbstractC93734aB.A0w(c38941mF);
                                                    A04(montageStickerOverlayBounds2, c2l6A0w11);
                                                    A03(montageStickerOverlayBounds2, c2l6A0w11);
                                                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                                    c2l6A0w.A0r("content_id", montageReshareContentSticker.A04);
                                                    c2l6A0w.A0i(c2l6A0w11, "bounds");
                                                    c2l6A0w.A0s("enable_reshare_attribution_link", true);
                                                    c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                                    strA00 = "reshared_content";
                                                }
                                            } else {
                                                MontageSliderSticker montageSliderSticker = montageFeedbackOverlay.A0C;
                                                if (montageSliderSticker != null) {
                                                    C2L6 c2l6A0w12 = AbstractC93734aB.A0w(c38941mF);
                                                    MontageStickerOverlayBounds montageStickerOverlayBoundsA003 = montageSliderSticker.A00();
                                                    if (montageStickerOverlayBoundsA003 != null) {
                                                        A04(montageStickerOverlayBoundsA003, c2l6A0w12);
                                                        A03(montageStickerOverlayBoundsA003, c2l6A0w12);
                                                        C2L6 c2l6A0w13 = AbstractC93734aB.A0w(c38941mF);
                                                        c2l6A0w13.A0r("text", montageSliderSticker.A05);
                                                        c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                                        c2l6A0w.A0r("slider_style", montageSliderSticker.A06);
                                                        c2l6A0w.A0i(c2l6A0w13, "question_text");
                                                        c2l6A0w.A0i(c2l6A0w12, "voting_control_bounds");
                                                        c2l6A0w.A0r("emoji", montageSliderSticker.A04);
                                                        c2l6A0w.A0r("question_text_color", montageSliderSticker.A07);
                                                        c2l6A0w.A0r("background_color", montageSliderSticker.A03);
                                                        c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                                        strA00 = "slider_poll_sticker";
                                                    }
                                                } else {
                                                    MontageFundraiserSticker montageFundraiserSticker = montageFeedbackOverlay.A06;
                                                    if (montageFundraiserSticker != null) {
                                                        C2L6 c2l6A0w14 = AbstractC93734aB.A0w(c38941mF);
                                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA004 = montageFundraiserSticker.A00();
                                                        C24750yX.A0C(montageStickerOverlayBoundsA004);
                                                        A04(montageStickerOverlayBoundsA004, c2l6A0w14);
                                                        A03(montageStickerOverlayBoundsA004, c2l6A0w14);
                                                        c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                                        c2l6A0w.A0o("fundraiser_id", AbstractC93734aB.A09(montageFundraiserSticker.A08));
                                                        c2l6A0w.A0n(AbstractC50862Ofx.A00(85), 2);
                                                        String str14 = montageFundraiserSticker.A0A;
                                                        if (str14 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        c2l6A0w.A0r("fundraiser_sticker_style", C24750yX.A04(str14));
                                                        c2l6A0w.A0r("fundraiser_creation_source", AbstractC50862Ofx.A00(44));
                                                        c2l6A0w.A0i(c2l6A0w14, "bounds");
                                                        c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                                        strA00 = "fundraiser_sticker";
                                                    } else {
                                                        MontageMusicSticker montageMusicSticker = montageFeedbackOverlay.A08;
                                                        if (montageMusicSticker != null) {
                                                            MusicData musicData2 = montageMusicSticker.A05;
                                                            if (musicData2 != null) {
                                                                C2L6 c2l6A0w15 = AbstractC93734aB.A0w(c38941mF);
                                                                MontageStickerOverlayBounds montageStickerOverlayBounds3 = montageMusicSticker.A03;
                                                                if (montageStickerOverlayBounds3 != null) {
                                                                    A04(montageStickerOverlayBounds3, c2l6A0w15);
                                                                    A03(montageStickerOverlayBounds3, c2l6A0w15);
                                                                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                                                    c2l6A0w.A0r("song_title", musicData2.A0C);
                                                                    c2l6A0w.A0r("album_title", musicData2.A0B);
                                                                    c2l6A0w.A0s("is_explicit", musicData2.A0E);
                                                                    c2l6A0w.A0r("cover_artwork", musicData2.A09);
                                                                    c2l6A0w.A0l("scale_factor", 1.0d);
                                                                    c2l6A0w.A0n("style", 1);
                                                                    c2l6A0w._children.put("bounds", c2l6A0w15);
                                                                    c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                                                    strA00 = "music_sticker";
                                                                }
                                                            }
                                                        } else {
                                                            MontageAddYoursSticker montageAddYoursSticker = montageFeedbackOverlay.A00;
                                                            if (montageAddYoursSticker != null && (ejk = montageAddYoursSticker.A00) != null) {
                                                                C2L6 c2l6A0w16 = AbstractC93734aB.A0w(c38941mF);
                                                                C58462jc c58462jcA0K = C18N.A0K(ejk, 1900313591, 1291861580);
                                                                if (c58462jcA0K != null) {
                                                                    ECG.A1G(c58462jcA0K, c2l6A0w16, "x", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                                                                    ECG.A1G(c58462jcA0K, c2l6A0w16, "y", 121);
                                                                    ECG.A1G(c58462jcA0K, c2l6A0w16, Property.ICON_TEXT_FIT_WIDTH, 113126854);
                                                                    ECG.A1G(c58462jcA0K, c2l6A0w16, Property.ICON_TEXT_FIT_HEIGHT, -1221029593);
                                                                    ECG.A1G(c58462jcA0K, c2l6A0w16, "rotation", -40300674);
                                                                    C2L6 c2l6A0w17 = AbstractC93734aB.A0w(c38941mF);
                                                                    String strA0t3 = ejk.A0t(1634460456);
                                                                    if (strA0t3 != null) {
                                                                        c2l6A0w17.A0r("text", strA0t3);
                                                                        HT4 ht4A0J = C18N.A0J(ejk, C58462jc.class, -979805852, -1956241102);
                                                                        if (ht4A0J != null) {
                                                                            String str15 = montageAddYoursSticker.A01;
                                                                            if (str15 != null) {
                                                                                c2l6A0w17.A0r("prompt_id", ht4A0J.A0m());
                                                                                c2l6A0w17.A0r(AbstractC50862Ofx.A00(103), str15);
                                                                            }
                                                                            booleanValue = ht4A0J.getBooleanValue(-464089615);
                                                                        } else {
                                                                            booleanValue = false;
                                                                        }
                                                                        c2l6A0w17.A0s("is_disabled", booleanValue);
                                                                        c2l6A0w17.A0s("hide_attribution", false);
                                                                        c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                                                        c2l6A0w.A0i(c2l6A0w17, "sticker_prompt_info");
                                                                        c2l6A0w._children.put("sticker_bounds", c2l6A0w16);
                                                                        c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                                                        strA00 = "add_yours_sticker";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            c77173i9.A0h(c2l6A0w2);
                                        }
                                    }
                                }
                                c2l6A0w2.A0i(c2l6A0w, strA00);
                                c77173i9.A0h(c2l6A0w2);
                            }
                            map2.put("montage_overlays", C24750yX.A03(c77173i9));
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            c4ggA0e2 = C18N.A0e(immutableListA0V);
                            int i3 = 0;
                            while (c4ggA0e2.hasNext()) {
                                MontageFeedbackOverlay montageFeedbackOverlay2 = (MontageFeedbackOverlay) c4ggA0e2.next();
                                MontageFeedbackPoll montageFeedbackPoll2 = montageFeedbackOverlay2.A05;
                                if (montageFeedbackPoll2 != null) {
                                    MontageFeedbackPoll.LoggingData loggingData = montageFeedbackPoll2.A01;
                                    map.put("did_edit_poll", loggingData != null ? Boolean.valueOf(loggingData.A02).toString() : null);
                                    map.put("poll_bounds", loggingData != null ? loggingData.A01 : null);
                                    map.put("poll_scale", loggingData != null ? Float.valueOf(loggingData.A00).toString() : null);
                                    i3++;
                                    strValueOf = String.valueOf(i3);
                                    str4 = "sticker_poll_count";
                                } else {
                                    MontageLinkSticker montageLinkSticker2 = montageFeedbackOverlay2.A07;
                                    if (montageLinkSticker2 != null) {
                                        map.put("link_sticker_url", montageLinkSticker2.A04);
                                        strValueOf = montageLinkSticker2.A03;
                                        str4 = "link_sticker_style";
                                    } else {
                                        MontageTagSticker montageTagSticker2 = montageFeedbackOverlay2.A0D;
                                        if (montageTagSticker2 == null) {
                                            MontageReshareContentSticker montageReshareContentSticker2 = montageFeedbackOverlay2.A0A;
                                            if (montageReshareContentSticker2 != null && montageReshareContentSticker2.A01() == FKS.A03 && (str6 = montageReshareContentSticker2.A04) != null) {
                                                map.put(AbstractC93724aA.A00(1551), str6);
                                                str5 = montageReshareContentSticker2.A01;
                                                if (str5 == null) {
                                                }
                                            }
                                        } else if ("PEOPLE".equals(montageTagSticker2.A03)) {
                                            str5 = montageTagSticker2.A02;
                                            if (str5 == null) {
                                                builderA0x.add((Object) str5);
                                            }
                                        }
                                    }
                                }
                                map.put(str4, strValueOf);
                            }
                            immutableListBuild = builderA0x.build();
                            if (!immutableListBuild.isEmpty()) {
                                map.put(AbstractC93724aA.A00(169), String.valueOf(immutableListBuild.size()));
                            }
                            if (map.containsKey(AbstractC93724aA.A00(169))) {
                                map.put("mention_allow_reshare", ((C34193GBw) c42349K4c.A0Q.get()).A00());
                            }
                        }
                        musicDataA0T = c42041JuR.A0T();
                        if (musicDataA0T != null) {
                            long j = musicDataA0T.A01;
                            C38941mF c38941mF2 = C38941mF.A00;
                            C2L6 c2l6A0w18 = AbstractC93734aB.A0w(c38941mF2);
                            c2l6A0w18.A0r("music_song_id", String.valueOf(j));
                            c2l6A0w18.A0n("music_song_start_time_in_ms", 0);
                            c2l6A0w18.A0n("derived_content_start_time_in_ms", 0);
                            c2l6A0w18.A0n("overlap_duration_in_ms", 15000);
                            C77173i9 c77173i93 = new C77173i9(c38941mF2);
                            c77173i93.A0h(c2l6A0w18);
                            C2L6 c2l6A0w19 = AbstractC93734aB.A0w(c38941mF2);
                            c2l6A0w19.A0r(AbstractC50862Ofx.A00(222), "messenger_story");
                            c2l6A0w19.A0r("derived_content_id", "1256000639181102");
                            c2l6A0w19.A0r("product", AbstractC22351AkC.A00(348));
                            c2l6A0w19._children.put("music_songs_used", c77173i93);
                            map2.put("music_usage_metadata", C24750yX.A03(c2l6A0w19));
                        }
                        c6hv = c42349K4c.A16.A01.A0A;
                        if (C6HW.A03(c6hv)) {
                            C0M4 c0m4 = c42349K4c.A0m;
                            c0m4.get();
                            FbUserSession fbUserSession = c42349K4c.A06;
                            if (C18N.A1X(C1CO.A05(fbUserSession), 72341783434043075L)) {
                                IFA ifa = ((G9a) c0m4.get()).A00;
                                if (!ifa.A04 || ifa.A01) {
                                    z = false;
                                    map2.put("should_trigger_xpost_to_ig", String.valueOf(z));
                                } else {
                                    c0m4.get();
                                    z = true;
                                    if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341783434108612L)) {
                                    }
                                    map2.put("should_trigger_xpost_to_ig", String.valueOf(z));
                                }
                            }
                        }
                        GF7.A01(map2);
                        montageComposerFragmentParams = montageComposerFragment.A0B;
                        str7 = montageComposerFragmentParams.A0R;
                        if (str7 != null) {
                            c5qfA0k.A1k = str7;
                        }
                        ImmutableList immutableList2 = message2.A18;
                        if (montageComposerFragmentParams.A03 != null) {
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            C4GG it = immutableList2.iterator();
                            while (it.hasNext()) {
                                MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                                Comparator comparator = MediaResource.A1H;
                                C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
                                c5vsA01.A0w = montageComposerFragment.A0B.A03.A1f;
                                ECG.A1O(c5vsA01, builder2);
                            }
                            c5qfA0k.A0H(builder2.build());
                            c5qfA0k.A0G = MessageRepliedTo.A00(montageComposerFragment.A0B.A03, EnumC182988jL.A03);
                        }
                        musicData = kda.A0X;
                        if (musicData != null) {
                            long j2 = kda.A01;
                            long j3 = kda.A00;
                            if (!immutableList2.isEmpty()) {
                                C40974Ja4 c40974Ja42 = (C40974Ja4) c42349K4c.A0z.get();
                                C24750yX.A0G(c6hv, 0);
                                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c40974Ja42.A00), "messenger_story_creation");
                                if (c62112rgA0A2.isSampled()) {
                                    c62112rgA0A2.A0C();
                                    C30563ESq c30563ESq2 = new C30563ESq();
                                    ECF.A1M(C2KN.A0T, c30563ESq2);
                                    c30563ESq2.A01(C2KO.A1C, "minor_surface");
                                    c30563ESq2.A01(C6HW.A00(c6hv), "entry_point");
                                    c62112rgA0A2.A7h(c30563ESq2, "surface");
                                    C30566ESt c30566ESt2 = new C30566ESt();
                                    c30566ESt2.A01(C2KS.A06, "type");
                                    AbstractC22355AkG.A19(EnumC81693qi.A1h, new C30565ESs(), c30566ESt2);
                                    c62112rgA0A2.A7h(c30566ESt2, "target");
                                    c62112rgA0A2.Beo();
                                }
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                C4GG it2 = immutableList2.iterator();
                                while (it2.hasNext()) {
                                    MediaResource mediaResourceA0q2 = AbstractC93734aB.A0q(it2);
                                    Comparator comparator2 = MediaResource.A1H;
                                    C5VS c5vsA012 = C5VS.A01(mediaResourceA0q2);
                                    c5vsA012.A0L = musicData;
                                    c5vsA012.A0B = j2;
                                    c5vsA012.A0A = j2 + j3;
                                    ECG.A1O(c5vsA012, builder3);
                                }
                                c5qfA0k.A0H(builder3.build());
                            }
                        }
                        message = montageComposerFragment.A0B.A04;
                        if (message != null && !AbstractC29281Ij.A0A(message.A1f)) {
                            map.put(AbstractC93724aA.A00(1473), montageComposerFragment.A0B.A04.A1f);
                        }
                        map.put("montage_offline_threading_id", message2.A1q);
                        c6hv2 = montageComposerFragment.A0A;
                        if ((c6hv2 != C6HV.A0E || c6hv2 == C6HV.A0L || c6hv2 == C6HV.A0J) && (highlightsMomentData = montageComposerFragment.A0B.A01) != null && highlightsMomentData.A0F != AnonymousClass636.A09) {
                            c22710AqA = (C22710AqA) AbstractC272018e.A05(83095);
                            String str16 = highlightsMomentData.A0O;
                            synchronized (c22710AqA) {
                                AbstractC93754aD.A14(c22710AqA.A05);
                                C22710AqA.A07(c22710AqA, new C22481AmL(str16, c22710AqA, 18), 21);
                            }
                            AnonymousClass636 anonymousClass636 = highlightsMomentData.A0F;
                            c5qfA0k.A0r = new HighlightsTabMetadata(null, anonymousClass636, null, AbstractC22357AkI.A1Z(anonymousClass636));
                        }
                        c5qfA0k.A0J(map);
                        c5qfA0k.A0K(map2);
                        Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                        ArrayList<? extends Parcelable> arrayListA022 = kda.A0G.A02();
                        montageBackgroundColorA1X = !(c42349K4c.A1G.A03() instanceof C37790HxW) ? ((C37790HxW) c42349K4c.A1G.A03()).A1X() : null;
                        C0M4 c0m42 = c42349K4c.A0b;
                        String str17 = ((JWB) c0m42.get()).A01;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelableArrayList("art_overlay", arrayListA022);
                        bundleA0G.putString("composition_session_id", str17);
                        if (montageBackgroundColorA1X != null) {
                            bundleA0G.putString("montage_background_color", AbstractC93754aD.A0t(montageBackgroundColorA1X.toString()));
                        }
                        str8 = c42349K4c.A1c;
                        if (str8 != null) {
                            bundleA0G.putString("montage_composition_end_trigger", str8);
                        }
                        bundleA0G.putBoolean(AbstractC165597oP.A00(97), c42349K4c.A1i);
                        FwO fwO = (FwO) c42349K4c.A0P.get();
                        FbUserSession fbUserSession2 = c42349K4c.A06;
                        arrayListA02 = kda.A0G.A02();
                        String str18 = ((JWB) c0m42.get()).A01;
                        String str19 = messageA0g.A1q;
                        String str20 = immutableList2.isEmpty() ? AbstractC93734aB.A0r(immutableList2, 0).A0y : null;
                        C24750yX.A0G(fbUserSession2, 0);
                        if (!arrayListA02.isEmpty()) {
                            C0M4 c0m43 = fwO.A00.A00;
                            if (!((C40850JVc) c0m43.get()).A00(fbUserSession2)) {
                                C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1495));
                                if (c62112rgA0A3.isSampled()) {
                                    EQT eqt = new EQT();
                                    eqt.A07("id", str18);
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    Iterator it3 = arrayListA02.iterator();
                                    while (it3.hasNext()) {
                                        CompositionInfo compositionInfo = (CompositionInfo) it3.next();
                                        if (((C40850JVc) c0m43.get()).A00) {
                                            String str21 = compositionInfo.A0D;
                                            Integer num = C0RG.A01;
                                            if (A06(num, str21)) {
                                                try {
                                                    A05(C0RG.A00, jSONObjectA15);
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    str9 = "Failed to add doodle info to composition json.";
                                                    C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                }
                                            } else {
                                                Integer num2 = C0RG.A0C;
                                                if (A06(num2, str21)) {
                                                    try {
                                                        A05(num, jSONObjectA15);
                                                    } catch (JSONException e3) {
                                                        e = e3;
                                                        str9 = "Failed to add text info to composition json.";
                                                        C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                    }
                                                } else if (A06(C0RG.A0j, str21)) {
                                                    try {
                                                        A05(num2, jSONObjectA15);
                                                    } catch (JSONException e4) {
                                                        e = e4;
                                                        str9 = "Failed to add video trimmer info to composition json.";
                                                        C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                    }
                                                } else {
                                                    Integer num3 = C0RG.A0N;
                                                    if (A06(num3, str21)) {
                                                        try {
                                                            A05(num3, jSONObjectA15);
                                                        } catch (JSONException e5) {
                                                            e = e5;
                                                            str9 = "Failed to add crop info to composition json.";
                                                            C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                        }
                                                    } else {
                                                        Integer num4 = C0RG.A0u;
                                                        if (A06(num4, str21)) {
                                                            try {
                                                                A05(num4, jSONObjectA15);
                                                            } catch (JSONException e6) {
                                                                e = e6;
                                                                str9 = "Failed to add mute to composition json.";
                                                                C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                            }
                                                        } else {
                                                            Integer num5 = C0RG.A0Y;
                                                            if (A06(num5, str21)) {
                                                                A05(C0RG.A15, jSONObjectA15);
                                                            } else {
                                                                Integer[] numArrA00 = C0RG.A00(7);
                                                                ArrayList arrayListA0u = AnonymousClass001.A0u(numArrA00.length);
                                                                for (Integer num6 : numArrA00) {
                                                                    arrayListA0u.add(JEL.A00(num6));
                                                                }
                                                                if (!arrayListA0u.contains(str21)) {
                                                                    try {
                                                                        A05(num5, jSONObjectA15);
                                                                    } catch (JSONException e7) {
                                                                        e = e7;
                                                                        str9 = "Failed to add effect id info to composition json.";
                                                                        C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str9);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            String str22 = compositionInfo.A0D;
                                            Integer num7 = C0RG.A01;
                                            if (!A06(num7, str22)) {
                                                Integer num8 = C0RG.A0C;
                                                if (A06(num8, str22)) {
                                                    try {
                                                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                        if (compositionInfo.A09 != 0) {
                                                            jSONObjectA152.put(A02(num7), compositionInfo.A09);
                                                        }
                                                        if (compositionInfo.A0A != -1) {
                                                            jSONObjectA152.put(A02(C0RG.A0u), compositionInfo.A0A);
                                                        }
                                                        jSONObjectA15.put(String.valueOf(A01(num7)), jSONObjectA152);
                                                    } catch (JSONException e8) {
                                                        e = e8;
                                                        str10 = "Failed to add text info to composition json.";
                                                        C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str10);
                                                    }
                                                } else if (A06(C0RG.A0j, str22)) {
                                                    A05(num8, jSONObjectA15);
                                                } else {
                                                    Integer num9 = C0RG.A0N;
                                                    if (A06(num9, str22)) {
                                                        A05(num9, jSONObjectA15);
                                                    } else {
                                                        Integer num10 = C0RG.A0u;
                                                        if (A06(num10, str22)) {
                                                            A05(num10, jSONObjectA15);
                                                        } else {
                                                            Integer num11 = C0RG.A0Y;
                                                            if (!A06(num11, str22)) {
                                                                Integer[] numArrA002 = C0RG.A00(7);
                                                                ArrayList arrayListA0u2 = AnonymousClass001.A0u(numArrA002.length);
                                                                for (Integer num12 : numArrA002) {
                                                                    arrayListA0u2.add(JEL.A00(num12));
                                                                }
                                                                if (!arrayListA0u2.contains(str22)) {
                                                                    jSONObjectA15.put(String.valueOf(A01(num11)), str22);
                                                                }
                                                            } else if (compositionInfo.A08 != -1) {
                                                                try {
                                                                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                                                                    jSONObjectA153.put(A02(C0RG.A1G), compositionInfo.A01);
                                                                    jSONObjectA153.put(A02(C0RG.A1O), compositionInfo.A02);
                                                                    jSONObjectA153.put(A02(C0RG.A02), compositionInfo.A03);
                                                                    jSONObjectA153.put(A02(C0RG.A03), compositionInfo.A04);
                                                                    jSONObjectA15.put(String.valueOf(A01(C0RG.A15)), jSONObjectA153);
                                                                } catch (JSONException e9) {
                                                                    C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e9, "Failed to add color adjustments info to composition json.");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (compositionInfo.A0E != null) {
                                                try {
                                                    JSONObject jSONObjectA154 = AnonymousClass001.A15();
                                                    String str23 = compositionInfo.A0E;
                                                    if (str23 != null) {
                                                        switch (str23.hashCode()) {
                                                            case 79097:
                                                                if (str23.equals("PEN")) {
                                                                    Integer num13 = C0RG.A00;
                                                                    jSONObjectA154.put(A02(num13), String.valueOf(A00(num13)));
                                                                    break;
                                                                }
                                                                break;
                                                            case 62553065:
                                                                if (str23.equals("ARROW")) {
                                                                    jSONObjectA154.put(A02(C0RG.A00), String.valueOf(A00(C0RG.A0N)));
                                                                    break;
                                                                }
                                                                break;
                                                            case 66095142:
                                                                if (str23.equals("EMOJI")) {
                                                                    jSONObjectA154.put(A02(C0RG.A00), String.valueOf(A00(num7)));
                                                                    break;
                                                                }
                                                                break;
                                                            case 2053158540:
                                                                if (str23.equals("ERASER")) {
                                                                    jSONObjectA154.put(A02(C0RG.A00), String.valueOf(A00(C0RG.A0C)));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    if (compositionInfo.A05 != 0) {
                                                        jSONObjectA154.put(A02(num7), compositionInfo.A05);
                                                    }
                                                    if (compositionInfo.A07 != -1) {
                                                        jSONObjectA154.put(A02(C0RG.A0C), compositionInfo.A07);
                                                    }
                                                    if (compositionInfo.A06 != -1) {
                                                        jSONObjectA154.put(A02(C0RG.A0N), compositionInfo.A06);
                                                    }
                                                    jSONObjectA15.put(String.valueOf(A01(C0RG.A00)), jSONObjectA154);
                                                } catch (JSONException e10) {
                                                    e = e10;
                                                    str10 = "Failed to add doodle info to composition json.";
                                                    C18960nH.A0Q("MEDIA_EDITS_FALCO_LOGGER", e, str10);
                                                }
                                            }
                                        }
                                    }
                                    eqt.A07("info", C24750yX.A03(jSONObjectA15));
                                    EQU equ = new EQU();
                                    if (str19 == null) {
                                        str19 = "";
                                    }
                                    equ.A07("optimistic_client_id", str19);
                                    if (str20 == null) {
                                        str20 = "";
                                    }
                                    equ.A07("mime_type", str20);
                                    EQV eqv = new EQV();
                                    eqv.A07("type", ((C40850JVc) c0m43.get()).A00 ? "AdvancedCrypto" : "Other");
                                    c62112rgA0A3.A7h(eqt, "composition");
                                    c62112rgA0A3.A7h(equ, "message");
                                    AbstractC93744aC.A19(eqv, c62112rgA0A3);
                                }
                            }
                        }
                        c42349K4c.A0f.get();
                        iIntValue2 = c42349K4c.A1L.A0Q.A0S.intValue();
                        if (iIntValue2 != 1) {
                            ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505086, (short) 2);
                        } else if (iIntValue2 == 2) {
                            ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505087, (short) 2);
                        }
                        c0m42.get();
                        if (this.A00) {
                            if ("ShareType.montage_composition_end_trigger_route".equals(c42349K4c.A1c)) {
                                MediaResource mediaResource = montageComposerFragment.A0B.A0G;
                                if (montageComposerFragment.getContext() != null && (interfaceC44588Kz8 = montageComposerFragment.A07) != null) {
                                    interfaceC44588Kz8.CR9(bundleA0G, messageA0g, mediaResource);
                                }
                            } else if (montageComposerFragment.getContext() != null) {
                                FragmentActivity activity = montageComposerFragment.getActivity();
                                if ((activity instanceof MontageComposerActivity) && (stringExtra = ((FbFragmentActivity) activity).getIntent().getStringExtra(AbstractC93724aA.A00(859))) != null && !stringExtra.trim().isEmpty()) {
                                    bundleA0G.putString("STANDALONE_PICKER_TEXT_CONTENT", stringExtra);
                                }
                                InterfaceC44588Kz8 interfaceC44588Kz82 = montageComposerFragment.A07;
                                if (interfaceC44588Kz82 != null) {
                                    interfaceC44588Kz82.CFp(bundleA0G, messageA0g, montageComposerFragment.A0C);
                                }
                                C6HV c6hv4 = C6HV.A17;
                                C6HV c6hv5 = montageComposerFragment.A0A;
                                if (c6hv4.equals(c6hv5) || C6HV.A0B.equals(c6hv5)) {
                                    Context context = montageComposerFragment.getContext();
                                    C24750yX.A0G(context, 0);
                                    while (context instanceof ContextWrapper) {
                                        context = ((ContextWrapper) context).getBaseContext();
                                    }
                                    if (context != null) {
                                        AbstractC165607oQ.A1G(context, context.getString(R.string._name_removed__res_0x7f1400f2), 0);
                                    }
                                }
                            }
                            c42349K4c.A1P.A00 = 2;
                            if (c6hzA04 == C6HZ.A02 && !C6HW.A05(montageComposerFragment.A0A) && C868642i.A00((C868642i) c42349K4c.A0j.get()).Ac7(C57782iL.A02, false) && C18N.A1X(C81463qK.A00((C81463qK) c42349K4c.A0Z.get()), 2342157112320598121L)) {
                                ImmutableList immutableListA012 = C4IA.A01(messageA0g);
                                if (!C0DB.A01(immutableListA012)) {
                                    E e11 = immutableListA012.get(0);
                                    C137366cA c137366cA = (C137366cA) c42349K4c.A0O.get();
                                    FbUserSession fbUserSession3 = c42349K4c.A06;
                                    ListenableFuture listenableFutureA09 = C1E6.A09(e11);
                                    CallerContext callerContext2 = C42349K4c.A1j;
                                    Context context2 = c42349K4c.A01;
                                    InterfaceC165107nL interfaceC165107nL = c42349K4c.A1W;
                                    C24750yX.A0G(fbUserSession3, 0);
                                    AbstractC93764aE.A0k(2, callerContext2, context2, interfaceC165107nL);
                                    c137366cA.A03(context2, fbUserSession3, callerContext2, interfaceC165107nL, listenableFutureA09, null, false);
                                }
                            }
                        } else {
                            C0M4 c0m44 = c42349K4c.A0h;
                            c0m44.get();
                            if (ThreadKey.A0p(messageA0g.A0V) && !messageA0g.A18.isEmpty()) {
                                c0m44.get();
                                messageA0g = C34388GLh.A00(messageA0g);
                            }
                            c0m44.get();
                            if (C34388GLh.A01(fbUserSession2, messageA0g) && C18N.A1X(C1CO.A09(c0m44), 36316924900356008L)) {
                                c0m44.get();
                                C4GG c4ggA0e4 = C18N.A0e(messageA0g.A18);
                                while (c4ggA0e4.hasNext()) {
                                    ((C117495fe) C1C7.A02(null, fbUserSession2, 132626)).A01(GLD.A00(AbstractC93734aB.A0q(c4ggA0e4)));
                                }
                            }
                            GIA gia = (GIA) C272118f.A01(100974);
                            if (((C1MV) C272118f.A01(66303)).A06() != null) {
                                int iA06 = C18P.A06(messageA0g.A1q);
                                C0M4 c0m45 = gia.A00.A00;
                                ((MontageQuickPerformanceLogger) c0m45.get()).A02(fbUserSession2, 481238019, iA06);
                                MediaResource mediaResource2 = (MediaResource) ECF.A1C(messageA0g.A18);
                                if (mediaResource2 != null) {
                                    ((MontageQuickPerformanceLogger) c0m45.get()).A03(mediaResource2, 481238019, iA06);
                                }
                                C273418w.A0C(((MontageQuickPerformanceLogger) c0m45.get()).A01).markerAnnotate(481238019, iA06, "entry_point", AbstractC165607oQ.A1A(messageA0g.A1B, "entry_point"));
                            }
                            GSn gSn = c42349K4c.A1U;
                            c42349K4c.A1R.A01();
                            String str24 = messageA0g.A1q;
                            if (str24 != null) {
                                HashMap map3 = gSn.A04;
                                if (!map3.containsKey(str24)) {
                                    MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = GSn.A00(gSn);
                                    new HashSet();
                                    C2N6.A06(montagePostReliabilityLoggingA00);
                                    String str25 = montagePostReliabilityLoggingA00.A03;
                                    String str26 = montagePostReliabilityLoggingA00.A04;
                                    String str27 = montagePostReliabilityLoggingA00.A05;
                                    C6HV c6hv6 = montagePostReliabilityLoggingA00.A00;
                                    String str28 = montagePostReliabilityLoggingA00.A06;
                                    Integer num14 = montagePostReliabilityLoggingA00.A02;
                                    String str29 = montagePostReliabilityLoggingA00.A08;
                                    String str30 = montagePostReliabilityLoggingA00.A09;
                                    String str31 = montagePostReliabilityLoggingA00.A0A;
                                    HashSet hashSetA0y = C18N.A0y(montagePostReliabilityLoggingA00.A0C);
                                    ImmutableList immutableList3 = messageA0g.A18;
                                    C24750yX.A0C(immutableList3);
                                    MontagePostReliabilityLogging montagePostReliabilityLogging = new MontagePostReliabilityLogging(c6hv6, GSn.A01(immutableList3), num14, str25, str26, str27, str28, str24, str29, str30, str31, "story", hashSetA0y);
                                    gSn.A03 = montagePostReliabilityLogging;
                                    C6HV c6hv7 = montagePostReliabilityLogging.A00;
                                    if (c6hv7 != null && (C6HV.A00.A09(c6hv7) || c6hv7 == C6HV.A0H)) {
                                        MontagePostReliabilityLogging montagePostReliabilityLoggingA002 = GSn.A00(gSn);
                                        C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(381));
                                        if (c62112rgA0A4.isSampled()) {
                                            GSn.A03(c62112rgA0A4, gSn, montagePostReliabilityLoggingA002);
                                            c62112rgA0A4.A7f("target_id", montagePostReliabilityLoggingA002.A00());
                                            c62112rgA0A4.A7f("camera_post_source", montagePostReliabilityLoggingA002.A04);
                                            c62112rgA0A4.A7f("composer_entry_picker", montagePostReliabilityLoggingA002.A03);
                                            c62112rgA0A4.A6Z("payload", montagePostReliabilityLoggingA002.A01);
                                            c62112rgA0A4.A0E("is_edit_composer");
                                            c62112rgA0A4.A7f("edited_story_id", null);
                                            c62112rgA0A4.A0D("is_homebase");
                                            c62112rgA0A4.A0D("is_visual_composer");
                                            c62112rgA0A4.Beo();
                                            GSn.A05(gSn, C0RG.A00);
                                        }
                                        montagePostReliabilityLogging = GSn.A00(gSn);
                                    }
                                    map3.put(str24, montagePostReliabilityLogging);
                                    C62112rg c62112rgA0A5 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1177));
                                    Integer num15 = montagePostReliabilityLogging.A02;
                                    if (num15 != C0RG.A00) {
                                        boolean z2 = num15 == C0RG.A01;
                                        if (c62112rgA0A5.isSampled() && z2) {
                                            GSn.A03(c62112rgA0A5, gSn, montagePostReliabilityLogging);
                                            String strA002 = montagePostReliabilityLogging.A00();
                                            c62112rgA0A5.A7f("target_id", strA002);
                                            c62112rgA0A5.A6Z("payload", montagePostReliabilityLogging.A01);
                                            c62112rgA0A5.A7f("camera_post_source", montagePostReliabilityLogging.A04);
                                            c62112rgA0A5.A7f("composer_entry_picker", montagePostReliabilityLogging.A03);
                                            c62112rgA0A5.A0E("is_edit_composer");
                                            c62112rgA0A5.A7f("edited_story_id", null);
                                            c62112rgA0A5.A0D("is_eligible_for_my_story");
                                            c62112rgA0A5.A0E("is_news_feed_selected");
                                            c62112rgA0A5.A0E("is_reels_selected");
                                            c62112rgA0A5.A7f("payload_attachment_format", null);
                                            c62112rgA0A5.A7f("payload_attachment_source", null);
                                            c62112rgA0A5.A6X("posting_as_page_id", null);
                                            c62112rgA0A5.A7f("viewer_id", strA002);
                                            c62112rgA0A5.Beo();
                                            GSn.A05(gSn, C0RG.A0C);
                                        }
                                    }
                                }
                            }
                            Fw1 fw1 = montageComposerFragment.A02;
                            if (fw1 != null) {
                                MediaViewFragment mediaViewFragment = fw1.A00;
                                InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment.A0O;
                                if (interfaceC36397HQx != null) {
                                    interfaceC36397HQx.CFH();
                                }
                                MediaViewFragment.A0C(mediaViewFragment);
                            }
                            GRQ grq = (GRQ) c42349K4c.A0R.get();
                            C6HV c6hv8 = montageComposerFragment.A0A;
                            Message message3 = montageComposerFragment.A0B.A04;
                            String str32 = message3 != null ? message3.A1f : null;
                            HashMap mapA03 = GR0.A03(bundleA0G);
                            if (str32 != null) {
                                ((C57792iM) C1C7.A04(fbUserSession2, 99542)).A02(str32);
                            }
                            if (C18N.A1X(C1CO.A04(grq.A00), 72341693239795184L)) {
                                ((G86) C273418w.A0D(((G87) C272118f.A01(98417)).A00)).A00(GRQ.A00(messageA0g));
                            }
                            G0Z g0z = (G0Z) C1C7.A04(fbUserSession2, 99072);
                            try {
                            } catch (NumberFormatException e12) {
                                C18960nH.A05(G0Z.class, "Failure for story optimistic create. ", e12);
                            }
                            if (str24 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C4GG c4ggA0e5 = C18N.A0e(messageA0g.A18);
                            MediaResource mediaResourceA0q3 = c4ggA0e5.hasNext() ? AbstractC93734aB.A0q(c4ggA0e5) : null;
                            C2TU c2tu = (C2TU) C273418w.A0D(g0z.A00);
                            String str33 = g0z.A01;
                            long j4 = Long.parseLong(str33);
                            long j5 = Long.parseLong(str24);
                            long j6 = Long.parseLong(str33);
                            Integer numValueOf3 = null;
                            if (mediaResourceA0q3 != null) {
                                C5VO c5vo = mediaResourceA0q3.A0R;
                                if (c5vo != C5VO.A0G) {
                                    i = c5vo == C5VO.A0I ? 2 : 1;
                                }
                                numValueOf3 = Integer.valueOf(i);
                            }
                            if (mediaResourceA0q3 == null) {
                                numValueOf = null;
                                if (mediaResourceA0q3 != null) {
                                    int i4 = mediaResourceA0q3.A00;
                                    numValueOf2 = i4 <= 0 ? Integer.valueOf(i4) : null;
                                    String string2 = (mediaResourceA0q3.A0R != C5VO.A0I || (uri = mediaResourceA0q3.A0G) == null) ? null : uri.toString();
                                    String strA003 = G0Z.A00(mediaResourceA0q3);
                                    String strA004 = G0Z.A00(mediaResourceA0q3);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c2tu, 0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59103TiG(mailboxFutureImplA04, c2tu, numValueOf3, numValueOf, numValueOf2, numValueOf, numValueOf2, numValueOf, numValueOf2, str24, strA00, string2, strA003, strA004, j4, j5, j6), false);
                                    String string3 = c6hv8.toString();
                                    switch (c6hv8.ordinal()) {
                                        case 1:
                                            string3 = "InboxCamera";
                                            break;
                                        case 2:
                                            string3 = "InboxMontageCamera";
                                            break;
                                        case 3:
                                            string3 = "ChatheadMontageCamera";
                                            break;
                                        case 12:
                                            string3 = "ComposerCamera";
                                            break;
                                        case 13:
                                            string3 = "ThreadCameraUpsell";
                                            break;
                                        case 27:
                                            string3 = "ThreadMediaViewerEditor";
                                            break;
                                        case 31:
                                            string3 = "MontageViewerEndCard";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            string3 = "ContactsTabMontageCamera";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            string3 = "HighlightsTabMontageCamera";
                                            break;
                                    }
                                    C5QF c5qfA0k2 = ECF.A0k(messageA0g);
                                    immutableList = messageA0g.A18;
                                    if (!immutableList.isEmpty()) {
                                        c5qfA0k2.A1v = AbstractC93734aB.A0r(immutableList, 0).A0Z.A01.analyticsName;
                                    }
                                    Message messageA0g2 = AbstractC93734aB.A0g(c5qfA0k2);
                                    NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(string3);
                                    GRQ.A01(fbUserSession2, C5QV.A0r, messageA0g2, grq, navigationTriggerA03, string3);
                                    mapA03.put("sent_to_montage", Boolean.toString(true));
                                    ((C1079354x) grq.A01.get()).A03(messageA0g2, navigationTriggerA03, mapA03);
                                    c6hv3 = montageComposerFragment.A0A;
                                    c6hw = C6HV.A00;
                                    if (c6hw.A08(c6hv3) && ((C34581eE) c42349K4c.A0l.get()).A00()) {
                                        AbstractC165617oR.A1T(ECF.A10(c42349K4c.A0s), 2132027108);
                                        FragmentActivity activity2 = montageComposerFragment.getActivity();
                                        if (activity2 != null) {
                                            activity2.setResult(-1);
                                        }
                                        C42349K4c.A09(c42349K4c);
                                    } else if (c6hw.A09(montageComposerFragment.A0A) && ((C34581eE) c42349K4c.A0l.get()).A00()) {
                                        AbstractC165617oR.A1T(ECF.A10(c42349K4c.A0s), 2132027108);
                                        return;
                                    }
                                }
                                if (mediaResourceA0q3 != null) {
                                    if (mediaResourceA0q3.A0R != C5VO.A0I) {
                                    }
                                }
                                String strA0032 = G0Z.A00(mediaResourceA0q3);
                                String strA0042 = G0Z.A00(mediaResourceA0q3);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c2tu, 0);
                                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C59103TiG(mailboxFutureImplA042, c2tu, numValueOf3, numValueOf, numValueOf2, numValueOf, numValueOf2, numValueOf, numValueOf2, str24, strA00, string2, strA0032, strA0042, j4, j5, j6), false);
                                String string32 = c6hv8.toString();
                                switch (c6hv8.ordinal()) {
                                    case 1:
                                        break;
                                    case 2:
                                        break;
                                    case 3:
                                        break;
                                    case 12:
                                        break;
                                    case 13:
                                        break;
                                    case 27:
                                        break;
                                    case 31:
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                        break;
                                }
                                C5QF c5qfA0k22 = ECF.A0k(messageA0g);
                                immutableList = messageA0g.A18;
                                if (!immutableList.isEmpty()) {
                                }
                                Message messageA0g22 = AbstractC93734aB.A0g(c5qfA0k22);
                                NavigationTrigger navigationTriggerA032 = NavigationTrigger.A03(string32);
                                GRQ.A01(fbUserSession2, C5QV.A0r, messageA0g22, grq, navigationTriggerA032, string32);
                                mapA03.put("sent_to_montage", Boolean.toString(true));
                                ((C1079354x) grq.A01.get()).A03(messageA0g22, navigationTriggerA032, mapA03);
                                c6hv3 = montageComposerFragment.A0A;
                                c6hw = C6HV.A00;
                                if (c6hw.A08(c6hv3)) {
                                    if (c6hw.A09(montageComposerFragment.A0A)) {
                                        AbstractC165617oR.A1T(ECF.A10(c42349K4c.A0s), 2132027108);
                                        return;
                                    }
                                }
                            } else {
                                Uri uri2 = mediaResourceA0q3.A0G;
                                strA00 = uri2 != null ? mediaResourceA0q3.A0R == C5VO.A0I ? G0Z.A00(mediaResourceA0q3) : uri2.toString() : null;
                                int i5 = mediaResourceA0q3.A04;
                                if (i5 > 0) {
                                    numValueOf = Integer.valueOf(i5);
                                }
                                int i42 = mediaResourceA0q3.A00;
                                if (i42 <= 0) {
                                    if (mediaResourceA0q3 != null) {
                                    }
                                    String strA00322 = G0Z.A00(mediaResourceA0q3);
                                    String strA00422 = G0Z.A00(mediaResourceA0q3);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P22 = C18N.A0P(c2tu, 0);
                                    MailboxFutureImpl mailboxFutureImplA0422 = AbstractC62092re.A04(interfaceExecutorC879147rA0P22);
                                    C18P.A1A(mailboxFutureImplA0422, interfaceExecutorC879147rA0P22, new C59103TiG(mailboxFutureImplA0422, c2tu, numValueOf3, numValueOf, numValueOf2, numValueOf, numValueOf2, numValueOf, numValueOf2, str24, strA00, string2, strA00322, strA00422, j4, j5, j6), false);
                                    String string322 = c6hv8.toString();
                                    switch (c6hv8.ordinal()) {
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 12:
                                            break;
                                        case 13:
                                            break;
                                        case 27:
                                            break;
                                        case 31:
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            break;
                                    }
                                    C5QF c5qfA0k222 = ECF.A0k(messageA0g);
                                    immutableList = messageA0g.A18;
                                    if (!immutableList.isEmpty()) {
                                    }
                                    Message messageA0g222 = AbstractC93734aB.A0g(c5qfA0k222);
                                    NavigationTrigger navigationTriggerA0322 = NavigationTrigger.A03(string322);
                                    GRQ.A01(fbUserSession2, C5QV.A0r, messageA0g222, grq, navigationTriggerA0322, string322);
                                    mapA03.put("sent_to_montage", Boolean.toString(true));
                                    ((C1079354x) grq.A01.get()).A03(messageA0g222, navigationTriggerA0322, mapA03);
                                    c6hv3 = montageComposerFragment.A0A;
                                    c6hw = C6HV.A00;
                                    if (c6hw.A08(c6hv3)) {
                                    }
                                }
                                if (mediaResourceA0q3.A0R != C5VO.A0I) {
                                }
                            }
                        }
                        C42349K4c.A0A(c42349K4c);
                        if (kda.BYn()) {
                            kda.A04();
                        }
                        c41801Jno = c42041JuR.A0R;
                        if (c41801Jno == null) {
                            c41801Jno.A0H.execute(new KUW(c42041JuR.A0G, c41801Jno));
                            return;
                        }
                        return;
                    }
                    str = "ai_ready_made_content";
                }
                strA01 = str;
                map.put("entry_point", strA01);
                if ("ai_ready_made_content".equals(str)) {
                }
                if (enumC131556HaA0B == EnumC131556Ha.A0A) {
                }
                if (zIsEmpty) {
                    map.put("composition_session_id", ((JWB) c42349K4c.A0b.get()).A01);
                    if (!zIsEmpty) {
                    }
                }
                c42041JuR = c42349K4c.A11;
                if (!c42041JuR.A0y()) {
                    ImmutableList immutableListA0V2 = c42041JuR.A0V();
                    c5qfA0k.A15 = immutableListA0V2;
                    C24750yX.A0G(immutableListA0V2, 0);
                    C38941mF c38941mF3 = C38941mF.A00;
                    C77173i9 c77173i94 = new C77173i9(c38941mF3);
                    c4ggA0e = C18N.A0e(immutableListA0V2);
                    while (c4ggA0e.hasNext()) {
                    }
                    map2.put("montage_overlays", C24750yX.A03(c77173i94));
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    c4ggA0e2 = C18N.A0e(immutableListA0V2);
                    int i32 = 0;
                    while (c4ggA0e2.hasNext()) {
                    }
                    immutableListBuild = builderA0x2.build();
                    if (!immutableListBuild.isEmpty()) {
                    }
                    if (map.containsKey(AbstractC93724aA.A00(169))) {
                    }
                }
                musicDataA0T = c42041JuR.A0T();
                if (musicDataA0T != null) {
                }
                c6hv = c42349K4c.A16.A01.A0A;
                if (C6HW.A03(c6hv)) {
                }
                GF7.A01(map2);
                montageComposerFragmentParams = montageComposerFragment.A0B;
                str7 = montageComposerFragmentParams.A0R;
                if (str7 != null) {
                }
                ImmutableList immutableList22 = message2.A18;
                if (montageComposerFragmentParams.A03 != null) {
                }
                musicData = kda.A0X;
                if (musicData != null) {
                }
                message = montageComposerFragment.A0B.A04;
                if (message != null) {
                    map.put(AbstractC93724aA.A00(1473), montageComposerFragment.A0B.A04.A1f);
                }
                map.put("montage_offline_threading_id", message2.A1q);
                c6hv2 = montageComposerFragment.A0A;
                if (c6hv2 != C6HV.A0E) {
                    c22710AqA = (C22710AqA) AbstractC272018e.A05(83095);
                    String str162 = highlightsMomentData.A0O;
                    synchronized (c22710AqA) {
                    }
                } else {
                    c22710AqA = (C22710AqA) AbstractC272018e.A05(83095);
                    String str1622 = highlightsMomentData.A0O;
                    synchronized (c22710AqA) {
                    }
                }
                c5qfA0k.A0J(map);
                c5qfA0k.A0K(map2);
                Message messageA0g3 = AbstractC93734aB.A0g(c5qfA0k);
                ArrayList<? extends Parcelable> arrayListA0222 = kda.A0G.A02();
                if (!(c42349K4c.A1G.A03() instanceof C37790HxW)) {
                }
                C0M4 c0m422 = c42349K4c.A0b;
                String str172 = ((JWB) c0m422.get()).A01;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelableArrayList("art_overlay", arrayListA0222);
                bundleA0G2.putString("composition_session_id", str172);
                if (montageBackgroundColorA1X != null) {
                }
                str8 = c42349K4c.A1c;
                if (str8 != null) {
                }
                bundleA0G2.putBoolean(AbstractC165597oP.A00(97), c42349K4c.A1i);
                FwO fwO2 = (FwO) c42349K4c.A0P.get();
                FbUserSession fbUserSession22 = c42349K4c.A06;
                arrayListA02 = kda.A0G.A02();
                String str182 = ((JWB) c0m422.get()).A01;
                String str192 = messageA0g3.A1q;
                if (immutableList22.isEmpty()) {
                }
                C24750yX.A0G(fbUserSession22, 0);
                if (!arrayListA02.isEmpty()) {
                }
                c42349K4c.A0f.get();
                iIntValue2 = c42349K4c.A1L.A0Q.A0S.intValue();
                if (iIntValue2 != 1) {
                }
                c0m422.get();
                if (this.A00) {
                }
                C42349K4c.A0A(c42349K4c);
                if (kda.BYn()) {
                }
                c41801Jno = c42041JuR.A0R;
                if (c41801Jno == null) {
                }
                break;
            case 2:
                G9a g9a = (G9a) this.A01;
                IFA ifa2 = g9a.A00;
                boolean z3 = this.A00;
                boolean z4 = ifa2.A02;
                String str34 = ifa2.A00;
                boolean z5 = ifa2.A01;
                C24750yX.A0G(str34, 3);
                g9a.A00 = new IFA(str34, z4, z3, z3, z5);
                return;
            case 3:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                CZL czl = (CZL) this.A01;
                list.get(0);
                if (this.A00) {
                    C81093pf c81093pf = (C81093pf) C273418w.A0D(czl.A07);
                    c81093pf.A0D("message_history_loaded");
                    C81093pf.A01(c81093pf);
                    return;
                }
                return;
            case 4:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = (OAuthAccountLinkingActivityBase) this.A01;
                Integer numA0q = null;
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A04, null, null, null);
                if (interfaceC50532OXf != null && (obj3 = (InterfaceC50653Oc7) interfaceC50532OXf.BAr()) != null) {
                    obj2 = (InterfaceC50652Oc6) ((HT4) obj3).A0L(-1898430299, C31691Eqs.class, 1313740521);
                    if (obj2 != null) {
                        HT4 ht4 = (HT4) obj2;
                        strA0t = ht4.A0t(-1938933922);
                        numA0q = ECH.A0q(ht4, 476403289);
                        strA0t2 = ht4.A0t(-1153075697);
                        if (strA0t2 == null) {
                        }
                        if (obj2 == null || strA0t == null || numA0q == null || (iIntValue = numA0q.intValue()) == 0) {
                            oAuthAccountLinkingActivityBase.setResult(0, AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", "NULL_ACCESS_TOKEN_OR_EXPIRY").putExtra("save_to_cart", this.A00));
                            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0N, null, "NULL_ACCESS_TOKEN_OR_EXPIRY", null);
                        } else {
                            Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("access_token", strA0t).putExtra(AbstractC44809L6o.A00(295), iIntValue).putExtra("external_id", strA0t2).putExtra("save_to_cart", this.A00);
                            C24750yX.A0C(intentPutExtra);
                            oAuthAccountLinkingActivityBase.setResult(-1, intentPutExtra);
                            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0N, C18N.A0l(iIntValue), null, null);
                        }
                        oAuthAccountLinkingActivityBase.finish();
                        return;
                    }
                    strA0t2 = "";
                    if (obj2 == null) {
                        oAuthAccountLinkingActivityBase.setResult(0, AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", "NULL_ACCESS_TOKEN_OR_EXPIRY").putExtra("save_to_cart", this.A00));
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0N, null, "NULL_ACCESS_TOKEN_OR_EXPIRY", null);
                    }
                    oAuthAccountLinkingActivityBase.finish();
                    return;
                }
                obj2 = null;
                strA0t = null;
                strA0t2 = "";
                if (obj2 == null) {
                }
                oAuthAccountLinkingActivityBase.finish();
                return;
            case 5:
                synchronized (this) {
                    if (!this.A00) {
                        this.A00 = true;
                        if (obj == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A01;
                        JGU jguA00 = AbstractC41827JoK.A00(obj, C43658Kj2.A00);
                        if (interfaceC89104Dm != null && interfaceC89104Dm.BV1()) {
                            interfaceC89104Dm.resumeWith(jguA00);
                        }
                    }
                }
                return;
            default:
                return;
        }
    }

    public H91(InterfaceC89104Dm interfaceC89104Dm) {
        this.f2055$t = 5;
        this.A01 = interfaceC89104Dm;
    }

    public H91(int i) {
        this.f2055$t = i;
    }
}
