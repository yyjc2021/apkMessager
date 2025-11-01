package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.format.DateUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$layout.C01932;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stickers.model.Sticker;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.powerups.events.OnTapPowerUpInThread;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aku */
/* loaded from: classes6.dex */
public final class C22394Aku extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f874$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22394Aku(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f874$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22394Aku c22394Aku) {
        Paint paint;
        Matrix matrix = (Matrix) obj;
        C24750yX.A0G(matrix, 0);
        BW9 bw9 = (BW9) c22394Aku.A02;
        float f = bw9.A00;
        if (f == 1.0f && bw9.A01 == 3) {
            paint = null;
        } else {
            C41722JmS c41722JmS = (C41722JmS) c22394Aku.A01;
            paint = c41722JmS.A01;
            if (paint == null) {
                paint = new Paint(7);
                c41722JmS.A01 = paint;
            }
            BW9 bw92 = c41722JmS.A04;
            if (bw92 != null) {
                float f2 = bw92.A00;
                if (Float.valueOf(f2) == null || f != f2) {
                    int i = (int) (f * 255.0f);
                    if (paint.getAlpha() != i) {
                        paint.setAlpha(i);
                    }
                }
                int i2 = bw9.A01;
                BW9 bw93 = c41722JmS.A04;
                if (bw93 == null || i2 != bw93.A01) {
                    TRV.A01(i2, paint);
                }
                c41722JmS.A04 = bw9;
            }
        }
        Canvas canvas = (Canvas) c22394Aku.A00;
        C41722JmS c41722JmS2 = (C41722JmS) c22394Aku.A01;
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            long j = bw9.A02;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + 0.0f, C41735Jmg.A00(j) + 0.0f, paint, 31);
            try {
                IFp iFp = bw9.A03;
                int i3 = 0;
                if (iFp != null) {
                    Path pathA00 = c41722JmS2.A00(iFp, null);
                    iSave = canvas.save();
                    canvas.clipPath(pathA00);
                    try {
                        List list = bw9.A04;
                        int size = list.size();
                        while (i3 < size) {
                            ((InterfaceC30089E8a) list.get(i3)).APS(canvas, c41722JmS2);
                            i3++;
                        }
                        canvas.restoreToCount(iSave);
                    } finally {
                    }
                } else {
                    List list2 = bw9.A04;
                    int size2 = list2.size();
                    while (i3 < size2) {
                        ((InterfaceC30089E8a) list2.get(i3)).APS(canvas, c41722JmS2);
                        i3++;
                    }
                }
                canvas.restoreToCount(iSave);
                return C0Es.A00;
            } finally {
                canvas.restoreToCount(iSaveLayer);
            }
        } finally {
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0072: INVOKE (r5v1 ?? I:android.graphics.Canvas), (r3 I:int) VIRTUAL call: android.graphics.Canvas.restoreToCount(int):void A[Catch: all -> 0x0090, MD:(int):void (c)], block:B:49:0x0072 */
    public static Object A01(Object obj, C22394Aku c22394Aku) {
        int iRestoreToCount;
        int iSave;
        Matrix matrix = (Matrix) obj;
        C24750yX.A0G(matrix, 0);
        Canvas canvas = (Canvas) c22394Aku.A00;
        C38293IFd c38293IFd = (C38293IFd) c22394Aku.A02;
        C41722JmS c41722JmS = (C41722JmS) c22394Aku.A01;
        int iSave2 = canvas.save();
        canvas.concat(matrix);
        try {
            IFp iFp = c38293IFd.A01;
            int i = 0;
            try {
                if (iFp != null) {
                    Path pathA00 = c41722JmS.A00(iFp, null);
                    iSave = canvas.save();
                    canvas.clipPath(pathA00);
                    List list = c38293IFd.A03;
                    int size = list.size();
                    while (i < size) {
                        ((InterfaceC30089E8a) list.get(i)).APS(canvas, c41722JmS);
                        i++;
                    }
                } else {
                    if (!c38293IFd.A04) {
                        List list2 = c38293IFd.A03;
                        int size2 = list2.size();
                        while (i < size2) {
                            ((InterfaceC30089E8a) list2.get(i)).APS(canvas, c41722JmS);
                            i++;
                        }
                        canvas.restoreToCount(iSave2);
                        return C0Es.A00;
                    }
                    long j = c38293IFd.A00;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    float fA00 = C41735Jmg.A00(j);
                    iSave = canvas.save();
                    canvas.clipRect(0.0f, 0.0f, fIntBitsToFloat, fA00);
                    List list3 = c38293IFd.A03;
                    int size3 = list3.size();
                    while (i < size3) {
                        ((InterfaceC30089E8a) list3.get(i)).APS(canvas, c41722JmS);
                        i++;
                    }
                }
                canvas.restoreToCount(iSave);
                canvas.restoreToCount(iSave2);
                return C0Es.A00;
            } catch (Throwable th) {
                canvas.restoreToCount(iRestoreToCount);
                throw th;
            }
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave2);
            throw th2;
        }
    }

    public static Object A02(Object obj, C22394Aku c22394Aku) {
        C89744Gn c89744Gn;
        C7Z6 c7z6;
        Integer num;
        C24750yX.A0G(obj, 0);
        C22553AnY c22553AnY = (C22553AnY) c22394Aku.A02;
        if (!((C34631eO) AbstractC22352AkD.A0n(c22394Aku.A00)).A00() && (c89744Gn = c22553AnY.A03) != null) {
            Emoji emoji = c22553AnY.A05;
            if (emoji == null) {
                String strA00 = AbstractC93724aA.A00(19);
                c7z6 = new C7Z6();
                c7z6.A03 = strA00;
            } else {
                String strA002 = emoji.A00();
                C24750yX.A0G(strA002, 0);
                c7z6 = new C7Z6();
                c7z6.A02 = strA002;
                if (c22553AnY.A07) {
                    String strA003 = emoji.A00();
                    C57152hC c57152hC = InterfaceC77103i2.A00;
                    if (!C24750yX.areEqual(strA003, C57152hC.A01) && !C24750yX.areEqual(strA003, C57152hC.A00)) {
                        num = C0RG.A00;
                    }
                    c7z6.A01 = num;
                    C170877yM c170877yM = new C170877yM();
                    c7z6.A04 = AbstractC93744aC.A0j();
                    c170877yM.A02(new HotLikeSendEvent(c7z6));
                    c89744Gn.A00(c170877yM);
                }
            }
            num = c22553AnY.A06;
            c7z6.A01 = num;
            C170877yM c170877yM2 = new C170877yM();
            c7z6.A04 = AbstractC93744aC.A0j();
            c170877yM2.A02(new HotLikeSendEvent(c7z6));
            c89744Gn.A00(c170877yM2);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22394Aku c22394Aku) {
        C24750yX.A0G(obj, 0);
        C81433qH c81433qH = (C81433qH) c22394Aku.A01;
        C24748Bkn c24748Bkn = (C24748Bkn) c22394Aku.A02;
        Note note = (Note) c22394Aku.A00;
        long j = note.A05;
        NoteTypeEnum noteTypeEnum = note.A0C;
        C24750yX.A0G(noteTypeEnum, 2);
        c81433qH.A01 = Long.valueOf(j);
        c81433qH.A00 = noteTypeEnum;
        C81433qH.A04(EnumC81683qh.RESHARE, c81433qH, false, null, 0, 3, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        BRQ brq = c24748Bkn.A02;
        EnumC131656Hr enumC131656Hr = brq.A01;
        EnumC56827SXp enumC56827SXp = brq.A02;
        boolean z = brq.A09;
        long jA0B = AbstractC22358AkJ.A0B(brq.A06);
        long j2 = note.A02;
        EnumC53342Zk enumC53342Zk = brq.A05;
        boolean z2 = brq.A08;
        int i = brq.A00;
        C18O.A1O(enumC131656Hr, 0, enumC53342Zk);
        C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
        c81433qH.A0D(EnumC81693qi.A1W, enumC131656Hr, AbstractC22354AkF.A05(z ? 1 : 0), C2KO.A05, enumC56827SXp, c81433qH.A07(enumC53342Zk, false), C2KS.A06, c2kl, i, j, jA0B, j2, z2);
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22394Aku c22394Aku) {
        C24750yX.A0G(obj, 0);
        C24748Bkn c24748Bkn = (C24748Bkn) c22394Aku.A02;
        EB0 eb0 = c24748Bkn.A04;
        if (eb0 != null) {
            eb0.ByS(String.valueOf(((Note) c22394Aku.A00).A09));
        }
        C81433qH c81433qH = (C81433qH) c22394Aku.A01;
        C81433qH.A03(EnumC81683qh.RESHARE, null, c81433qH, null, 0, true, true);
        BRQ brq = c24748Bkn.A02;
        EnumC131656Hr enumC131656Hr = brq.A01;
        EnumC56827SXp enumC56827SXp = brq.A02;
        boolean z = brq.A09;
        Note note = (Note) c22394Aku.A00;
        long j = note.A05;
        long jA0B = AbstractC22358AkJ.A0B(brq.A06);
        long j2 = note.A02;
        EnumC53342Zk enumC53342Zk = brq.A05;
        int i = brq.A00;
        boolean z2 = brq.A08;
        C18O.A1O(enumC131656Hr, 0, enumC53342Zk);
        C2KN c2knA05 = AbstractC22354AkF.A05(z ? 1 : 0);
        C2KO c2ko = C2KO.A05;
        C2KS c2ks = C2KS.A06;
        C81433qH.A02(EnumC81693qi.A1W, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, c81433qH.A07(enumC53342Zk, false), c2ks, c81433qH, Integer.valueOf(i), Long.valueOf(j), jA0B, j2, z2);
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22394Aku c22394Aku) {
        C170877yM c170877yM = (C170877yM) obj;
        C24750yX.A0G(c170877yM, 0);
        ComposerEvent composerEventA01 = c170877yM.A01();
        if (composerEventA01 instanceof StickerClickEvent) {
            C27857DAn c27857DAn = (C27857DAn) c22394Aku.A01;
            Sticker sticker = ((StickerClickEvent) composerEventA01).A00;
            C24750yX.A0G(sticker, 0);
            C273418w.A0G(c27857DAn.A0A);
            if (C174048Ar.A01(sticker)) {
                C273418w.A0G(c27857DAn.A09);
                FbUserSession fbUserSession = c27857DAn.A04;
                ThreadKey threadKey = c27857DAn.A0C;
                C18O.A1K(fbUserSession, 0, threadKey);
                ((C141246jD) C1C7.A05(fbUserSession, 67785)).A00(DisclaimerTriggerSource.StickerSend.A00, threadKey);
            }
            InterfaceC30135E9v interfaceC30135E9v = ((C24861Bmc) c22394Aku.A02).A0D;
            if (interfaceC30135E9v != null) {
                interfaceC30135E9v.AGj();
            }
        }
        ((C4H5) c22394Aku.A00).ARf(composerEventA01);
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22394Aku c22394Aku, int i) {
        C2JG c2jg;
        Object elapsedTime;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C4b5 c4b5 = (C4b5) obj;
                String strA03 = ((C6J9) c22394Aku.A00).A03();
                C167327sI c167327sIA06 = AbstractC165627oS.A0z().A06(((C188218tu) c22394Aku.A02).A06, strA03);
                int iAhp = c167327sIA06 != null ? c167327sIA06.Ahp() : 0;
                C22546AnQ c22546AnQ = (C22546AnQ) c22394Aku.A01;
                View viewA00 = c4b5.A00();
                C22545AnP c22545AnP = c22546AnQ.A00;
                Integer numValueOf = Integer.valueOf(iAhp);
                c22545AnP.A00 = viewA00;
                c22545AnP.A02 = strA03;
                c22545AnP.A01 = numValueOf;
                c22545AnP.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c22394Aku.A0B((View) obj);
                return C0Es.A00;
            case 44:
            case 45:
            default:
                C479229a c479229a = (C479229a) c22394Aku.A01;
                c2jg = (C2JG) c22394Aku.A00;
                if (!AbstractC165627oS.A1Y(c2jg)) {
                    AbstractC1072652a.A00(C0A0.A00(C41681s6.A00(c479229a.A06)));
                    elapsedTime = true;
                    c2jg.A03(elapsedTime);
                }
                return C0Es.A00;
            case 46:
                C9XF.A00(((C4b5) obj).A00(), (InterfaceC1519178w) ((C7pU) c22394Aku.A01).A00.A00, (C113955Wf) c22394Aku.A00, (C9XF) c22394Aku.A02);
                return C0Es.A00;
            case 47:
                long jA07 = AnonymousClass001.A07(obj);
                c2jg = (C2JG) c22394Aku.A00;
                if (((C9KC) c22394Aku.A02).A01.A01) {
                    elapsedTime = "";
                } else {
                    elapsedTime = jA07 > 0 ? DateUtils.formatElapsedTime(jA07) : DateUtils.formatElapsedTime(0L);
                    C24750yX.A0C(elapsedTime);
                }
                c2jg.A03(elapsedTime);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                IQE iqe = (IQE) c22394Aku.A02;
                long j = IQE.A08;
                if (!iqe.A06 || !AbstractC165627oS.A1Y((C2JG) c22394Aku.A01)) {
                    return null;
                }
                EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
                C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "META_AI_THREAD_SUMMARY_INBOX_PILL_ANIMATION_KEY");
                AnonymousClass488[] anonymousClass488Arr = C2IU.A09;
                c51932RwA00.A06((AnonymousClass488[]) Arrays.copyOf(anonymousClass488Arr, 4));
                InterfaceC89594Fw interfaceC89594Fw = (InterfaceC89594Fw) c22394Aku.A00;
                c51932RwA00.A02 = interfaceC89594Fw;
                C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "IMAGE_ANIMATION_KEY");
                c51932RwA002.A06((AnonymousClass488[]) Arrays.copyOf(anonymousClass488Arr, 4));
                c51932RwA002.A02 = interfaceC89594Fw;
                return AbstractC22357AkI.A0K(c51932RwA00, c51932RwA002);
            case 49:
                NPO npo = (NPO) obj;
                if (NPO.A07(npo) || NPO.A05(npo)) {
                    ((MediatorLiveData) c22394Aku.A02).removeSource((LiveData) c22394Aku.A01);
                }
                Observer observer = (Observer) c22394Aku.A00;
                C24750yX.A0F(npo);
                observer.onChanged(npo);
                return C0Es.A00;
        }
    }

    public static Object A07(C22394Aku c22394Aku) {
        C206459ql c206459ql = (C206459ql) c22394Aku.A00;
        C24158BbH c24158BbH = (C24158BbH) c22394Aku.A02;
        Integer num = c24158BbH.A01;
        C24750yX.A0G(num, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c206459ql.A00), C18M.A00(1008));
        C23231AzP c23231AzP = new C23231AzP();
        c23231AzP.A07("referrer_surface", "message_thread");
        c23231AzP.A07("ui_component", num.intValue() == 2 ? "star_tab_tray" : "avatar_sticker_tray");
        AbstractC22364AkP.A0u(c23231AzP, c62112rgA0A);
        Context contextA0A = AbstractC22353AkE.A0A(c22394Aku.A01);
        Integer num2 = c24158BbH.A01;
        C24750yX.A0G(num2, 1);
        Map mapA0z = AbstractC165637oT.A0z("referral_source", D1A.A00(num2), C18N.A17("is_first_screen", true), C18N.A17("logging_parameters", AbstractC165637oT.A0z("mechanism", AbstractC76793hO.A00(90), C18N.A17("session_id", C18P.A0i()), C18N.A17("surface", AbstractC50862Ofx.A00(44)))));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHM.A03);
        }
        DHM dhm = new DHM(true, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 0L);
        HYA hyaA0u = AbstractC22362AkN.A0u(contextA0A);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num3 = C0RG.A0C;
        LFq lFq = LFq.A04;
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A03;
        LG4 lg4A03 = L7U.A03(mja, mj6, num3);
        C24750yX.A0G(lg4A03, 2);
        dhm.A02.A01(contextA0A, lg4A03, hyaA0u);
        return C0Es.A00;
    }

    public static Object A08(C22394Aku c22394Aku) {
        E8U e8u;
        C23105AxC c23105AxC;
        QR8 cdg;
        IPQ ipq = (IPQ) c22394Aku.A02;
        Context contextA03 = AbstractC22354AkF.A03(c22394Aku.A00);
        InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) c22394Aku.A01;
        if (interfaceC30055E6s instanceof C25806CDs) {
            C0FP c0fpA0A = C09a.A00().A0A();
            PackageManager packageManager = contextA03.getPackageManager();
            c0fpA0A.A0B(contextA03, packageManager != null ? packageManager.getLaunchIntentForPackage(ipq.A02.A08.A00()) : null);
            c23105AxC = ipq.A02;
            cdg = new CDG(C0RG.A0j, C05A.A0E());
        } else {
            if (!(interfaceC30055E6s instanceof EC6)) {
                if (interfaceC30055E6s instanceof EC4) {
                    ipq.A02.A02(ipq.A04);
                } else {
                    ipq.A02.A01(new CDZ(C05A.A0E()));
                    if ((interfaceC30055E6s instanceof EC3) && (e8u = (E8U) interfaceC30055E6s) != null) {
                        e8u.DG2();
                    }
                    C2JG c2jg = ipq.A01;
                    if (c2jg != null) {
                        c2jg.A02();
                    }
                }
                return C0Es.A00;
            }
            ErrorType errorTypeAmm = ((EC6) interfaceC30055E6s).Amm();
            if (errorTypeAmm == ErrorType.INTERNAL_UNRECOVERABLE || errorTypeAmm == ErrorType.UNKNOWN) {
                C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                C34415GQg c34415GQg = ipq.A03;
                c111455Kn.A07(contextA03, AnonymousClass000.A00(65), c34415GQg.A04, c34415GQg.A00, c34415GQg.A03);
            } else {
                ipq.A02.A02(ipq.A04);
            }
            c23105AxC = ipq.A02;
            cdg = CDV.A00;
        }
        c23105AxC.A01(cdg);
        return C0Es.A00;
    }

    public static Object A09(C22394Aku c22394Aku) {
        C206459ql c206459ql = (C206459ql) c22394Aku.A00;
        BQK bqk = (BQK) ((BTS) c22394Aku.A01).A00;
        Integer num = ((C25052Bph) c22394Aku.A02).A02;
        C24750yX.A0I(bqk, num);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c206459ql.A00), C18M.A00(1019));
        C23235AzT c23235AzT = new C23235AzT();
        c23235AzT.A07("ui_component", AbstractC22364AkP.A0c(c23235AzT, num));
        c23235AzT.A07("quest_id", bqk.A02);
        c23235AzT.A07("quest_name", bqk.A05);
        c23235AzT.A03("quest_completed", Boolean.valueOf(bqk.A06));
        AbstractC22364AkP.A0u(c23235AzT, c62112rgA0A);
        return C0Es.A00;
    }

    private final void A0A(View view) {
        C24750yX.A0G(view, 0);
        InterfaceC875945w interfaceC875945w = ((ANU) this.A02).A01;
        EnumC113145Sj enumC113145Sj = ((C131036Em) this.A01).A01;
        C24750yX.A0G(enumC113145Sj, 1);
        OnTapPowerUpInThread onTapPowerUpInThread = new OnTapPowerUpInThread();
        onTapPowerUpInThread.A00 = enumC113145Sj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(onTapPowerUpInThread);
        ((InterfaceC22206Ahh) this.A00).ChK(AbstractC93734aB.A0B(view));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0B(View view) {
        ViewGroup viewGroupA16;
        Window window;
        View decorView;
        boolean zA1V;
        int i;
        Pair pair;
        String str;
        C24750yX.A0G(view, 0);
        C188218tu c188218tu = (C188218tu) this.A02;
        C479229a c479229a = (C479229a) this.A01;
        C6J9 c6j9 = (C6J9) this.A00;
        Context context = c479229a.A06.A0C;
        ORO oro = (ORO) AnonymousClass039.A00(context, ORO.class);
        ViewGroup viewGroup = null;
        if (oro != null) {
            C56319S0n c56319S0n = ((ChatHeadService) oro).A06;
            viewGroupA16 = c56319S0n != null ? c56319S0n.A16() : null;
        } else {
            viewGroupA16 = null;
        }
        if (!(viewGroupA16 instanceof ViewGroup)) {
            viewGroupA16 = null;
        }
        if (c188218tu.A0K) {
            if (viewGroupA16 == null) {
                View rootView = view.getRootView();
                C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroupA16 = (ViewGroup) rootView;
                if (viewGroupA16 != null) {
                }
            }
            viewGroup = viewGroupA16;
        } else if (viewGroupA16 != null) {
            C24750yX.A0C(context);
            Activity activityA00 = C0A0.A00(context);
            if (activityA00 != null && (window = activityA00.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                viewGroup = (ViewGroup) decorView.findViewById(R.id.content);
            }
        } else {
            viewGroup = viewGroupA16;
        }
        if (viewGroup == null) {
            str = "Rootview was null when trying to open video to fullscreen";
        } else {
            if (viewGroup.isAttachedToWindow()) {
                C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
                String strA03 = c6j9.A03();
                c131276FwA0z.A0E();
                PlayerOrigin playerOrigin = c188218tu.A06;
                C24750yX.A0G(playerOrigin, 1);
                C02M.A05("VideoStateManager.startNewTransition", -1135140440);
                try {
                    C167207rt c167207rt = new C167207rt(playerOrigin, strA03);
                    C167227rv c167227rvA08 = c131276FwA0z.A08(c167207rt);
                    boolean z = true;
                    FbUserSession fbUserSession = C19p.A07;
                    if (C18N.A1X(AbstractC93734aB.A0o(C273418w.A04(c131276FwA0z.A0C), 0), 72339885073894845L) && c167227rvA08.A0U == C0RG.A01) {
                        Iterator itA0z = C18N.A0z(c131276FwA0z.A0G);
                        while (true) {
                            if (!itA0z.hasNext()) {
                                z = false;
                                break;
                            } else if (((C167207rt) ((Pair) C18N.A0o(itA0z)).first).equals(c167207rt)) {
                                break;
                            }
                        }
                        C09D c09d = new C09D(C09D.A01(AbstractC93724aA.A00(280), AbstractC10760Rg.A0Z("Transition already opened", StringFormatUtil.formatStrLocaleSafe(" vid [%s], playerOrigin [%s], usingRVP [%s]. isInTransitionList [%s]", strA03, playerOrigin.toString(), false, Boolean.valueOf(z)))));
                        C6G0 c6g0 = c131276FwA0z.A02;
                        if (c6g0 != null) {
                            c6g0.A02(c09d, strA03);
                        }
                        i = -803548735;
                    } else {
                        Integer num = C0RG.A01;
                        C24750yX.A0G(num, 0);
                        c167227rvA08.A0U = num;
                        LinkedList linkedList = c131276FwA0z.A0G;
                        if (!linkedList.isEmpty() && (pair = (Pair) AbstractC12100Xa.A0X(linkedList)) != null && strA03.equals(((C167207rt) pair.first).A01)) {
                            c131276FwA0z.A0M(c167227rvA08);
                        }
                        linkedList.add(new Pair(c167207rt, c167227rvA08));
                        c131276FwA0z.A0D.A04(new C167207rt(playerOrigin, strA03));
                        C115585c8 c115585c8 = c131276FwA0z.A00;
                        C24750yX.A0G(c115585c8, 1);
                        C167327sI c167327sIA04 = c167227rvA08.A04();
                        if (c167327sIA04 != null && c167327sIA04.isPlaying()) {
                            c167227rvA08.A0i = true;
                        }
                        Boolean boolValueOf = null;
                        if (c115585c8.A0G()) {
                            C167327sI c167327sIA042 = c167227rvA08.A04();
                            c167227rvA08.A0Q = c167327sIA042 != null ? Float.valueOf(c167327sIA042.A0w()) : null;
                        }
                        c167227rvA08.A0a = true;
                        if (c115585c8.A3z) {
                            zA1V = c115585c8.A3y;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36313463157628113L);
                            c115585c8.A3y = zA1V;
                            c115585c8.A3z = true;
                        }
                        if (zA1V) {
                            C167327sI c167327sIA043 = c167227rvA08.A04();
                            if (c167327sIA043 != null) {
                                C132016Je c132016Je = c167327sIA043.A0F;
                                if (c132016Je != null) {
                                    synchronized (c132016Je) {
                                        if (c132016Je.A1C) {
                                            z = false;
                                        } else {
                                            c132016Je.A1C = true;
                                        }
                                    }
                                    boolValueOf = Boolean.valueOf(z);
                                } else {
                                    z = false;
                                    boolValueOf = Boolean.valueOf(z);
                                }
                            }
                            c167227rvA08.A0N = boolValueOf;
                        }
                        C7ZN c7zn = (C7ZN) C273418w.A0D(c131276FwA0z.A0B);
                        String str2 = c167207rt.A01;
                        String string = c167207rt.A00.toString();
                        String hexString = Integer.toHexString(c167227rvA08.hashCode());
                        if (AbstractC131976Ja.A00()) {
                            C273418w.A0C(c7zn.A00).markEventBuilder(1900625, "start_transition").annotate(TraceFieldType.VideoId, str2).annotate(AbstractC93724aA.A00(439), string).annotate(AbstractC93724aA.A00(482), hexString).report();
                        }
                        C131276Fw.A02(c167207rt, c131276FwA0z);
                        i = 1250648420;
                    }
                    C02M.A00(i);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int i2 = iArr[0];
                    int i3 = iArr[1];
                    int width = view.getWidth();
                    int height = view.getHeight();
                    float f = i2;
                    float f2 = i3;
                    C207799ta c207799ta = new C207799ta(c131276FwA0z, c6j9, c188218tu);
                    C24750yX.A0C(context);
                    VideoAttachment videoAttachment = c188218tu.A09;
                    C24750yX.A0G(videoAttachment, 2);
                    AH1 ah1 = new AH1();
                    ah1.A00 = context;
                    ah1.A01 = videoAttachment;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C9W0 c9w0 = new C9W0(context);
                    c9w0.A0F = true;
                    c9w0.A07 = C273318u.A00(49282);
                    c9w0.A00 = -1.0f;
                    c9w0.A01 = -1.0f;
                    c9w0.setId(C8AS.A00);
                    c9w0.A0D(C01932._name_removed__res_0x7f1e0272);
                    c9w0.A06 = (ImageView) c9w0.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0980);
                    c9w0.A05 = c9w0.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0981);
                    c9w0.A08 = (LithoView) c9w0.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b097f);
                    ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(AbstractC22353AkE.A03(context, EnumC41571rt.A15));
                    c9w0.A04 = colorDrawableA06;
                    colorDrawableA06.setAlpha(0);
                    c9w0.setBackground(colorDrawableA06);
                    C9Ut c9Ut = new C9Ut(c9w0);
                    c9w0.A0D = c9Ut;
                    C113475Ty c113475Ty = new C113475Ty((C113465Tw) C273418w.A0D(c9w0.A07));
                    c113475Ty.A09(C865641e.A03(45.0d, 7.0d));
                    c113475Ty.A05 = true;
                    c113475Ty.A0A(c9Ut);
                    c9w0.A09 = c113475Ty;
                    c9w0.setOnTouchListener(DFX.A00);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    List list = c188218tu.A0G;
                    C6BA c6ba = c188218tu.A04;
                    C24750yX.A0G(list, 0);
                    C24750yX.A0G(c6ba, 6);
                    c9w0.A0B = ah1;
                    c9w0.A0A = c131276FwA0z;
                    c9w0.A0C = c207799ta;
                    LithoView lithoView = c9w0.A08;
                    C188268tz c188268tz = new C188268tz(lithoView.A0A, new C188188tq());
                    C9V3 c9v3 = new C9V3() { // from class: X.9V2
                        {
                            A03(EnumC105054wK.A04, false);
                            this.A03 = true;
                        }
                    };
                    C188188tq c188188tq = c188268tz.A01;
                    c188188tq.A05 = c9v3;
                    BitSet bitSet = c188268tz.A02;
                    bitSet.set(1);
                    boolean z2 = c9w0.A0F;
                    CFR cfr = new CFR();
                    cfr.A02 = z2;
                    cfr.A00 = c207799ta;
                    cfr.A01 = AbstractC93734aB.A1C(c9w0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c188188tq.A06 = cfr;
                    c188188tq.A03 = playerOrigin;
                    bitSet.set(3);
                    c188188tq.A02 = C6I3.A09;
                    c188188tq.A0C = list;
                    bitSet.set(0);
                    c188188tq.A0F = true;
                    bitSet.set(5);
                    c188188tq.A07 = c6j9;
                    bitSet.set(4);
                    bitSet.set(2);
                    c188188tq.A01 = c6ba;
                    c188188tq.A00 = ah1.getAspectRatio();
                    bitSet.set(6);
                    c188188tq.A0I = true;
                    lithoView.A10(c188268tz.A2N());
                    c9w0.A0E = false;
                    c207799ta.A00 = AbstractC93734aB.A1C(c9w0);
                    AbstractC22359AkK.A19(c9w0);
                    viewGroup.addView(c9w0);
                    c9w0.A02 = height;
                    c9w0.A03 = width;
                    c9w0.A00 = f;
                    c9w0.A01 = f2;
                    View view2 = c9w0.A05;
                    view2.setX(f);
                    view2.setY(f2);
                    AbstractC36478HUu.A00(view2, width, height);
                    c9w0.A09.A04();
                    ImageView imageView = c9w0.A06;
                    imageView.setOnClickListener(new ViewOnClickListenerC27913DEm(c9w0, 18));
                    imageView.setVisibility(0);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-1191188348);
                    throw th;
                }
            }
            str = "Rootview is not attached to window when trying to open video to fullscreen";
        }
        C18960nH.A0G("VideoMessageGrootComponent", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A0C(C206519qr c206519qr) {
        C170877yM c170877yM;
        ComposerEvent composerEvent;
        C170877yM c170877yM2;
        HotLikeSendComposerEvent hotLikeSendComposerEvent;
        C24750yX.A0G(c206519qr, 0);
        C9M3 c9m3 = (C9M3) this.A02;
        InterfaceC77103i2 interfaceC77103i2 = c9m3.A03;
        Emoji emoji = (Emoji) this.A00;
        Integer num = c206519qr.A00;
        if (num == null) {
            C24750yX.A0O("type");
            throw C0RU.createAndThrow();
        }
        C89744Gn c89744Gn = c9m3.A02;
        if (c89744Gn != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    C170877yM c170877yM3 = new C170877yM();
                    HotLikeSendComposerEvent hotLikeSendComposerEvent2 = new HotLikeSendComposerEvent();
                    hotLikeSendComposerEvent2.A00 = emoji;
                    hotLikeSendComposerEvent = hotLikeSendComposerEvent2;
                    c170877yM2 = c170877yM3;
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    C170877yM c170877yM4 = new C170877yM();
                    HotLikeCancelComposerEvent hotLikeCancelComposerEvent = new HotLikeCancelComposerEvent();
                    hotLikeCancelComposerEvent.A00 = emoji;
                    hotLikeSendComposerEvent = hotLikeCancelComposerEvent;
                    c170877yM2 = c170877yM4;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerEvent = hotLikeSendComposerEvent;
                c170877yM = c170877yM2;
            } else {
                C170877yM c170877yM5 = new C170877yM();
                Drawable drawableAbQ = interfaceC77103i2.AbQ(emoji);
                HotLikeStartComposerEvent hotLikeStartComposerEvent = new HotLikeStartComposerEvent();
                hotLikeStartComposerEvent.A01 = emoji;
                hotLikeStartComposerEvent.A00 = drawableAbQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerEvent = hotLikeStartComposerEvent;
                c170877yM = c170877yM5;
            }
            c170877yM.A02(composerEvent);
            c89744Gn.A00(c170877yM);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0069  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zOnTouchEvent;
        C4b5 c4b5A0F;
        InterfaceC22181AhA interfaceC22181AhA;
        Function1 function1;
        Object objA00;
        AnonymousClass706 anonymousClass706;
        int i;
        C5W3 c5w3;
        C1508570e c1508570eA02;
        List listB24;
        AnonymousClass709 anonymousClass709;
        InterfaceC44631Kzp c168077td;
        C187348rc c187348rc;
        AnonymousClass469 anonymousClass469;
        Runnable runnableC28665Deo;
        C5WZ c5wz;
        C81653qe c81653qe;
        C1GB c1gbA00;
        List list;
        NotePresentation notePresentation;
        NotePresentationDecoration notePresentationDecoration;
        int i2 = this.f874$t;
        switch (i2) {
            case 0:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                c2h4.A00((C1GB) this.A00);
                C81543qS c81543qS = (C81543qS) this.A02;
                Note note = c81543qS.A04;
                if (note == null || (notePresentation = note.A0D) == null || (notePresentationDecoration = notePresentation.A01) == null || !notePresentationDecoration.A01()) {
                    if ((note == null || note.A0D == null) && (c81653qe = (C81653qe) this.A01) != null) {
                        c1gbA00 = C4TW.A00(c2h4, c81653qe);
                    }
                    list = c81543qS.A07;
                    if (list != null) {
                        c2h4.A00(C81543qS.A07(c81543qS.A00, c2h4, list));
                    }
                    return C0Es.A00;
                }
                c1gbA00 = new C24891Bn6(c81543qS.A00, notePresentationDecoration);
                c2h4.A00(c1gbA00);
                list = c81543qS.A07;
                if (list != null) {
                }
                return C0Es.A00;
            case 1:
                return A03(obj, this);
            case 2:
                return A04(obj, this);
            case 3:
                return A01(obj, this);
            case 4:
                return A00(obj, this);
            case 5:
                String str = (String) obj;
                LT8 lt8 = (LT8) this.A02;
                if (str == null) {
                    InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
                    if (interfaceC50565OYz != null) {
                        interfaceC50565OYz.CvA(MJD.A0B);
                    }
                } else {
                    InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
                    if (interfaceC50565OYz2 != null) {
                        interfaceC50565OYz2.CvB(MJD.A0B, new JSONObject(str));
                    }
                }
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    C48215Mw4 c48215Mw4 = ((N3O) this.A01).A01;
                    String str2 = c48215Mw4 != null ? c48215Mw4.A0f : null;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("app", str2);
                    np2.A0C(EnumC46668MKu.A0h, mapA0w);
                }
                return C0Es.A00;
            case 6:
                C38512IOf c38512IOf = (C38512IOf) this.A02;
                InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
                FbUserSession fbUserSession = c38512IOf.A01;
                C41681s6 c41681s6 = ((C479229a) this.A01).A06;
                C140926iV c140926iV = (C140926iV) AbstractC165617oR.A0o(this.A00);
                try {
                    Uri uriA04 = C0C4.A04(AbstractC10760Rg.A0Z(C33651cP.A1C, "gaming"));
                    if (uriA04 != null) {
                        c140926iV.A0L(C41681s6.A00(c41681s6), uriA04, fbUserSession, EnumC93794aH.A13);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                return C0Es.A00;
            case 7:
                return A08(this);
            case 8:
                new C40711JPe((String) ((C03G) this.A01).element, new C22477AmH(38, this.A02, this.A00));
                return C0Es.A00;
            case 9:
                C139376fn c139376fn = (C139376fn) obj;
                C24750yX.A0G(c139376fn, 0);
                C116475dj.A09((VpsEventCallback) this.A01, c139376fn, (C116475dj) this.A02, (C9HY) this.A00, false);
                return C0Es.A00;
            case 10:
                Map mapA0y = AbstractC22355AkG.A0y(obj);
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A02;
                if ((interfaceC164647mX instanceof C5WZ) && (c5wz = (C5WZ) interfaceC164647mX) != null) {
                    c5wz.A00 = null;
                }
                InterfaceC44356KvJ interfaceC44356KvJ = ((C209489xe) this.A00).A07;
                if (interfaceC44356KvJ != null) {
                    interfaceC44356KvJ.Bnd(EnumC39805IvC.A04, mapA0y);
                }
                anonymousClass469 = (AnonymousClass469) C272118f.A01(16434);
                runnableC28665Deo = new RunnableC28664Den((OWE) this.A01);
                anonymousClass469.submit(runnableC28665Deo);
                return C0Es.A00;
            case 11:
                Map mapA0y2 = AbstractC22355AkG.A0y(obj);
                C209489xe c209489xe = (C209489xe) this.A00;
                OWE owe = (OWE) this.A01;
                InterfaceC44356KvJ interfaceC44356KvJ2 = c209489xe.A07;
                if (interfaceC44356KvJ2 != null) {
                    interfaceC44356KvJ2.Bnd(EnumC39805IvC.A04, mapA0y2);
                }
                if (owe != null) {
                    anonymousClass469 = (AnonymousClass469) C272118f.A01(16434);
                    runnableC28665Deo = new RunnableC28665Deo(owe);
                    anonymousClass469.submit(runnableC28665Deo);
                }
                return C0Es.A00;
            case 12:
                return A09(this);
            case 13:
                return A07(this);
            case 14:
                A0C((C206519qr) obj);
                return C0Es.A00;
            case 15:
            case 16:
                C9M3 c9m3 = (C9M3) this.A02;
                Emoji emoji = (Emoji) this.A00;
                C89744Gn c89744Gn = c9m3.A02;
                if (c89744Gn != null) {
                    AbstractC22364AkP.A12(c89744Gn, emoji);
                }
                return C0Es.A00;
            case 17:
                C25087BqG c25087BqG = (C25087BqG) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                FbUserSession fbUserSession2 = c25087BqG.A01;
                Emoji emoji2 = c25087BqG.A05;
                zOnTouchEvent = C25087BqG.A05(fbUserSession2, (C57162hE) this.A00, c479229a, c25087BqG.A04, emoji2, c25087BqG, c25087BqG.A06, c25087BqG.A07, c25087BqG.A00, c25087BqG.A08);
                return Boolean.valueOf(zOnTouchEvent);
            case 18:
                C24855BmW c24855BmW = (C24855BmW) this.A02;
                if (c24855BmW.A0F && AbstractC22360AkL.A1X((C1075453g) this.A00)) {
                    C169037vG.A0A(((C479229a) this.A01).A06, c24855BmW.A09);
                } else {
                    ((C1075453g) this.A00).A00();
                    InterfaceC30135E9v interfaceC30135E9v = c24855BmW.A0B;
                    if (interfaceC30135E9v != null) {
                        interfaceC30135E9v.ASp();
                    }
                }
                return C0Es.A00;
            case 19:
                return A05(obj, this);
            case 20:
                return A02(obj, this);
            case 21:
                C25092BqL c25092BqL = (C25092BqL) this.A02;
                C120855mo c120855mo = (C120855mo) this.A00;
                int i3 = ((BS2) this.A01).A00;
                AbstractC165627oS.A0N().A04(new RunnableC28780Dgf(c120855mo, i3));
                function1 = c25092BqL.A07;
                objA00 = Integer.valueOf(i3);
                function1.invoke(objA00);
                return C0Es.A00;
            case 22:
                JXZ jxz = (JXZ) AbstractC272018e.A05(115572);
                Integer num = C0RG.A0C;
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) this.A01);
                jxz.A01(EnumC39761IuU.A02, EnumC39821IvS.A05, num, fbUserSessionImpl.A00);
                C25237Bso c25237Bso = (C25237Bso) this.A02;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                if (C25237Bso.A08(c25237Bso)) {
                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36326468317437044L)) {
                        D8w.A00.A02(contextA03, fbUserSessionImpl.A02, "sticker_tray_favourite_tab", "sticker_tray_viewer_button");
                    }
                }
                return C0Es.A00;
            case 23:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                list2.add(C186848qi.A03(new C167677sv(), new C187348rc(18, this.A01, this.A00, this.A02)));
                return C0Es.A00;
            case 24:
                anonymousClass706 = (AnonymousClass706) obj;
                i = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0Z;
                anonymousClass709 = AnonymousClass709.A0G;
                c168077td = new C168037tZ();
                c187348rc = new C187348rc(20, this.A01, this.A00, this.A02);
                c1508570eA02 = C186848qi.A02(anonymousClass709, c168077td, c187348rc);
                anonymousClass706.A00(c5w3, c1508570eA02, new InterfaceC22152Agc[i]);
                return C0Es.A00;
            case 25:
                AnonymousClass706 anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                anonymousClass7062.A04(C5W3.A0I, new C187348rc(21, this.A01, this.A00, this.A02));
                return C0Es.A00;
            case 26:
                anonymousClass706 = (AnonymousClass706) obj;
                i = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0Z;
                anonymousClass709 = AnonymousClass709.A0V;
                c168077td = new C168077td();
                c187348rc = new C187348rc(24, this.A01, this.A00, this.A02);
                c1508570eA02 = C186848qi.A02(anonymousClass709, c168077td, c187348rc);
                anonymousClass706.A00(c5w3, c1508570eA02, new InterfaceC22152Agc[i]);
                return C0Es.A00;
            case 27:
                C1508770g c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0Y;
                C140626hx c140626hx = (C140626hx) this.A02;
                ThreadKey threadKeyBIw = c140626hx.BIw();
                if (threadKeyBIw.A15()) {
                    final C4H5 c4h5Adn = c140626hx.Adn();
                    InterfaceC22181AhA interfaceC22181AhA2 = new InterfaceC22181AhA(c4h5Adn) { // from class: X.7tt
                        public final C4H5 A00;

                        {
                            C24750yX.A0G(c4h5Adn, 1);
                            this.A00 = c4h5Adn;
                        }

                        @Override // p000X.InterfaceC22181AhA
                        public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
                            return 2132017781;
                        }

                        @Override // p000X.InterfaceC22181AhA
                        public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                            String str3;
                            C24750yX.A0G(interfaceC21908AcS, 0);
                            StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WU.A00);
                            return (stickerPackMetadata == null || (str3 = stickerPackMetadata.A05) == null || AbstractC188278uD.A00(str3) || str3.equals("2191329907595522") || str3.equals("930215145186465") || str3.equals("1107390527603029")) ? false : true;
                        }

                        @Override // p000X.InterfaceC22181AhA
                        public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
                            C24750yX.A0G(interfaceC21908AcS, 2);
                            StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
                            this.A00.ARf(new OpenToStickerPackEvent(null, null, null, stickerPackMetadataA0r != null ? stickerPackMetadataA0r.A05 : null));
                        }
                    };
                    InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx.Ar1();
                    C167657st c167657st = new C167657st(interfaceC22181AhA2, new C168247tu(threadKeyBIw, (C146676sx) this.A00, (C146646su) this.A01, interfaceC90084IgAr1), new C168257tv(c140626hx.Ao0(), threadKeyBIw, c4h5Adn, interfaceC90084IgAr1), new C168267tw(c140626hx.Ao4(), c4h5Adn));
                    C0K4 c0k4AzG = c140626hx.AzG();
                    List listSingletonList = Collections.singletonList(new C7r6(c167657st, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, false, false, true));
                    C24750yX.A0C(listSingletonList);
                    listB24 = AbstractC12100Xa.A0e(((InterfaceC22255Aib) c140626hx.A08()).B24(), listSingletonList);
                } else {
                    boolean zA16 = threadKeyBIw.A16();
                    InterfaceC22255Aib interfaceC22255Aib = (InterfaceC22255Aib) c140626hx.A08();
                    listB24 = zA16 ? interfaceC22255Aib.B24() : interfaceC22255Aib.AjF();
                }
                c1508770g.A01(anonymousClass7092, listB24);
                AnonymousClass709 anonymousClass7093 = AnonymousClass709.A0a;
                List listSingletonList2 = Collections.singletonList(((InterfaceC22255Aib) c140626hx.A08()).BO1());
                C24750yX.A0C(listSingletonList2);
                InterfaceC22255Aib interfaceC22255Aib2 = (InterfaceC22255Aib) c140626hx.A08();
                c1508770g.A01(anonymousClass7093, AbstractC12100Xa.A0e(threadKeyBIw.A15() ? interfaceC22255Aib2.AjF() : interfaceC22255Aib2.B24(), listSingletonList2));
                return C0Es.A00;
            case 28:
                anonymousClass706 = (AnonymousClass706) obj;
                i = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0Q;
                c1508570eA02 = C186848qi.A02(AnonymousClass709.A0d, C149366xb.A00, new C187348rc(25, this.A01, this.A00, this.A02));
                anonymousClass706.A00(c5w3, c1508570eA02, new InterfaceC22152Agc[i]);
                return C0Es.A00;
            case 29:
                AnonymousClass706 anonymousClass7063 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7063, 0);
                anonymousClass7063.A03(C5W3.A0U, new C187348rc(27, this.A01, this.A00, this.A02));
                return C0Es.A00;
            case 30:
                C2QO c2qo = (C2QO) obj;
                C24750yX.A0G(c2qo, 0);
                C25223Bsa c25223Bsa = (C25223Bsa) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                Object obj2 = c2qo.A01;
                C24750yX.A0B(obj2);
                return C25223Bsa.A06(fbUserSession3, c479229a2, (Sticker) obj2, c25223Bsa, c2qo.A00);
            case 31:
                List listA01 = ((C146606sq) this.A00).A01();
                C169037vG.A0D(((C2H4) this.A01).A00, ((C24827Bm4) this.A02).A02, C18N.A0w(listA01, new Random().nextInt(listA01.size())));
                return C0Es.A00;
            case 32:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                boolean zA02 = ((C146606sq) this.A00).A02();
                C24827Bm4 c24827Bm4 = (C24827Bm4) this.A02;
                if (!zA02) {
                    c24827Bm4.A08.invoke(((C2H4) this.A01).A00, c27484Cvt.A00());
                    return C0Es.A00;
                }
                function1 = c24827Bm4.A07;
                objA00 = c27484Cvt.A00();
                function1.invoke(objA00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Runnable runnableA10 = AbstractC22359AkK.A10(this.A01);
                if (runnableA10 != null) {
                    ((C9OK) this.A02).A01.postDelayed(runnableA10, 4000L);
                }
                Runnable runnableA102 = AbstractC22359AkK.A10(this.A00);
                if (runnableA102 != null) {
                    ((C9OK) this.A02).A01.postDelayed(runnableA102, 20L);
                }
                return C0Es.A00;
            case 34:
                A0A((View) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C94M c94m = (C94M) this.A02;
                long j = C94M.A0F;
                if (c94m.A0C) {
                    c4b5A0F2.A00().performHapticFeedback(3);
                }
                ((C22726AqW) this.A00).A06.invoke();
                InterfaceC22142AgS interfaceC22142AgS = c94m.A03;
                if (interfaceC22142AgS == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC22142AgS.CNv(((C479229a) this.A01).A06, c94m.A06, c94m.A05, c94m.A01, c94m.A0B);
                return C0Es.A00;
            case 36:
                C52052Sj eventTrigger = C1GB.getEventTrigger(((C479229a) this.A01).A06, -162684467, (C57162hE) this.A00);
                if (eventTrigger != null) {
                    AbstractC165617oR.A1N(eventTrigger, new C26609CgY());
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                C1730486d c1730486d = (C1730486d) this.A02;
                long j2 = C1730486d.A03;
                interfaceC22181AhA = c1730486d.A01;
                if (interfaceC22181AhA != null) {
                    interfaceC22181AhA.Bud(AbstractC22354AkF.A03(this.A00), c4b5A0F.A00(), (InterfaceC21908AcS) this.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C21446ANa c21446ANa = (C21446ANa) this.A02;
                C149226xN c149226xN = c21446ANa.A01;
                if (c149226xN != null) {
                    C149226xN.A00(c21446ANa.A00, c149226xN, (InterfaceC164647mX) this.A01, "edit_history_impression", "message_actions", 0L);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                interfaceC22181AhA = ((C21435AMp) this.A02).A01;
                interfaceC22181AhA.Bud(AbstractC22354AkF.A03(this.A00), c4b5A0F.A00(), (InterfaceC21908AcS) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C188218tu c188218tu = (C188218tu) this.A02;
                C24750yX.A0F(c112665Pu);
                String strA03 = ((C6J9) this.A00).A03();
                C22546AnQ c22546AnQ = (C22546AnQ) this.A01;
                C167327sI c167327sIA06 = AbstractC165627oS.A0z().A06(c188218tu.A06, strA03);
                int iAhp = c167327sIA06 != null ? c167327sIA06.Ahp() : 0;
                View viewA01 = c112665Pu.A01();
                MotionEvent motionEventA00 = c112665Pu.A00();
                C22545AnP c22545AnP = c22546AnQ.A00;
                Integer numValueOf = Integer.valueOf(iAhp);
                c22545AnP.A00 = viewA01;
                c22545AnP.A02 = strA03;
                c22545AnP.A01 = numValueOf;
                zOnTouchEvent = c22546AnQ.onTouchEvent(motionEventA00);
                return Boolean.valueOf(zOnTouchEvent);
            default:
                return A06(obj, this, i2);
        }
    }
}
