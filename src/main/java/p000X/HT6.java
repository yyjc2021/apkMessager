package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.bloks.messenger.hosting.screenqueries.MSGBloksScreenQueryBottomSheetHostFragment;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.connectionquality.ConnectionQualityImplementation;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rtc.localmediashare.p106ui.LmsNuxBottomSheetFragment;
import com.facebook.rtc.localmediashare.p106ui.LocalMediaShareMirrorView;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HT6 extends C0RQ implements Function3 {

    /* renamed from: $t */
    public final int f2101$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HT6(Object obj, int i) {
        super(3);
        this.f2101$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A00(Object obj, Object obj2, Object obj3, HT6 ht6) {
        Drawable drawableAKA;
        Drawable drawableAKA2;
        Drawable drawableAKA3;
        Resources resources = (Resources) obj3;
        C4LQ c4lq = (C4LQ) obj2;
        C53F c53f = (C53F) obj;
        boolean zA1a = AbstractC22361AkM.A1a(resources, c4lq, c53f);
        K7W k7w = (K7W) ht6.A00;
        boolean zA04 = C2B6.A04();
        Boolean boolValueOf = Boolean.valueOf(zA1a);
        C37952I1w c37952I1wA00 = null;
        if (!zA04) {
            InterfaceC162187iK interfaceC162187iK = c53f.A0G;
            if (interfaceC162187iK == null || (drawableAKA3 = interfaceC162187iK.AKA(resources, c53f, c4lq)) == null) {
                if (c4lq instanceof C2D5) {
                    Bitmap bitmap = ((C2D5) c4lq).A04;
                    C24750yX.A0C(bitmap);
                    boolean zEquals = boolValueOf.equals(c4lq.Anh().get("is_rounded"));
                    C37951I1v c37951I1v = new C37951I1v();
                    c37951I1v.A02 = bitmap;
                    c37951I1v.A03 = zEquals;
                    c37951I1v.A01 = bitmap.getWidth();
                    c37951I1v.A00 = bitmap.getHeight();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c37951I1v;
                }
                InterfaceC162187iK interfaceC162187iK2 = k7w.A06;
                if (interfaceC162187iK2 == null || (drawableAKA3 = interfaceC162187iK2.AKA(resources, c53f, c4lq)) == null) {
                    AbstractC36441HSw.A0j(c53f, "Could not create Drawable for CloseableImage: ");
                    return null;
                }
            }
            return K7W.A00(drawableAKA3, c53f);
        }
        C2B6.A03("KFrescoController#imageToDataModelMapper");
        try {
            InterfaceC162187iK interfaceC162187iK3 = c53f.A0G;
            if (interfaceC162187iK3 != null && (drawableAKA2 = interfaceC162187iK3.AKA(resources, c53f, c4lq)) != null) {
                c37952I1wA00 = K7W.A00(drawableAKA2, c53f);
            } else if (c4lq instanceof C2D5) {
                Bitmap bitmap2 = ((C2D5) c4lq).A04;
                C24750yX.A0C(bitmap2);
                boolean zEquals2 = boolValueOf.equals(c4lq.Anh().get("is_rounded"));
                C37951I1v c37951I1v2 = new C37951I1v();
                c37951I1v2.A02 = bitmap2;
                c37951I1v2.A03 = zEquals2;
                c37951I1v2.A01 = bitmap2.getWidth();
                c37951I1v2.A00 = bitmap2.getHeight();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37952I1wA00 = c37951I1v2;
            } else {
                InterfaceC162187iK interfaceC162187iK4 = k7w.A06;
                if (interfaceC162187iK4 == null || (drawableAKA = interfaceC162187iK4.AKA(resources, c53f, c4lq)) == null) {
                    AbstractC36441HSw.A0j(c53f, "Could not create Drawable for CloseableImage: ");
                } else {
                    c37952I1wA00 = K7W.A00(drawableAKA, c53f);
                }
            }
            return c37952I1wA00;
        } finally {
            C2B6.A02();
        }
    }

    public static Object A01(Object obj, Object obj2, Object obj3, HT6 ht6) {
        String str;
        boolean zA1U = AnonymousClass001.A1U(obj3);
        if (!AnonymousClass001.A1U(obj2)) {
            if (zA1U) {
                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = ((C24785BlO) ht6.A00).A01.A00;
                DMR dmr = ebOneTimeCodeWaitFragment.A00;
                if (dmr != null) {
                    ebOneTimeCodeWaitFragment.A1b();
                    dmr.A08("OTC_DEVICE_LIST_ENTER_CODE_CLICK");
                    NL1 nl1 = ebOneTimeCodeWaitFragment.A05;
                    if (nl1 == null) {
                        str = "intentBuilder";
                    } else {
                        Intent intentA02 = nl1.A02(ebOneTimeCodeWaitFragment.A1a(), ebOneTimeCodeWaitFragment.A1b(), ebOneTimeCodeWaitFragment, EnumC26000CMu.A0H.key, ebOneTimeCodeWaitFragment.A1n());
                        if (intentA02 != null) {
                            ebOneTimeCodeWaitFragment.A1Y(intentA02);
                        }
                    }
                } else {
                    str = "restoreFlowLogger";
                }
            } else if (obj == null) {
                Cr2 cr2 = ((C24785BlO) ht6.A00).A01;
                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment2 = cr2.A00;
                DMR dmr2 = ebOneTimeCodeWaitFragment2.A00;
                if (dmr2 != null) {
                    ebOneTimeCodeWaitFragment2.A1b();
                    dmr2.A08("OTC_DEVICE_LIST_SEND_CODE_CLICK");
                    cr2.A01.A08(true);
                }
                str = "restoreFlowLogger";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, Object obj2, Object obj3, HT6 ht6) {
        PauseChatBottomSheetParams pauseChatBottomSheetParams;
        Map mapA0x;
        String str;
        String str2;
        String str3;
        PauseDuration pauseDuration = (PauseDuration) obj3;
        PausedReasonData pausedReasonData = (PausedReasonData) obj2;
        EnumC25893CIn enumC25893CIn = (EnumC25893CIn) obj;
        boolean zA1a = AbstractC22361AkM.A1a(pauseDuration, pausedReasonData, enumC25893CIn);
        PauseChatBottomSheet pauseChatBottomSheet = (PauseChatBottomSheet) ht6.A00;
        C26331Cbi c26331Cbi = PauseChatBottomSheet.A05;
        pauseChatBottomSheet.A00 = pauseDuration;
        pauseChatBottomSheet.A04 = pausedReasonData;
        int iOrdinal = enumC25893CIn.ordinal();
        if (iOrdinal == 0) {
            pauseChatBottomSheetParams = pauseChatBottomSheet.A01;
            if (pauseChatBottomSheetParams != null) {
                mapA0x = C18O.A0x(AbstractC22351AkC.A00(675), AbstractC10760Rg.A09('h', pauseDuration.durationHr));
                str = "pause_chat_duration_sheet";
                str2 = "duration_options";
                str3 = "choose_pause_chat_duration";
                PauseChatBottomSheet.A06(pauseChatBottomSheetParams, str, str2, str3, mapA0x);
                return C0Es.A00;
            }
            C24750yX.A0O("pauseChatBottomSheetParams");
            throw C0RU.createAndThrow();
        }
        if (iOrdinal != zA1a) {
            throw C18N.A16();
        }
        pauseChatBottomSheetParams = pauseChatBottomSheet.A01;
        if (pauseChatBottomSheetParams != null) {
            mapA0x = null;
            str = "pause_chat_add_reason_sheet";
            str2 = "reason_input";
            str3 = "input_pause_chat_reason";
            PauseChatBottomSheet.A06(pauseChatBottomSheetParams, str, str2, str3, mapA0x);
            return C0Es.A00;
        }
        C24750yX.A0O("pauseChatBottomSheetParams");
        throw C0RU.createAndThrow();
    }

    public static Object A03(Object obj, Object obj2, Object obj3, HT6 ht6) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
        if ((AbstractC22360AkL.A06(obj, obj3) & 17) == 16 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4V;
            long j = ((CWC) interfaceC10960Sg.AHs(AbstractC57789SvB.A00)).A0S;
            AbstractC57477SoA.A00(interfaceC10960Sg, AbstractC57350Slq.A00(TUN.A02(UCC.A00, 24.0f), null, (Function0) ht6.A00, true), C58508TKc.A01, enumC34131dQ, null, null, 24582, 40, j);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A04(Object obj, Object obj2, Object obj3, HT6 ht6, int i) {
        int iA01;
        int iA06;
        Function3 function3;
        Function1 function1;
        C42828KMz c42828KMz;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((Number) obj3).longValue();
                AbstractC22352AkD.A1R(ht6.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((Number) obj3).longValue();
                Function1 function12 = ((C37301Hmq) ht6.A00).A01;
                if (function12 != null) {
                    function12.invoke(obj);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA01 = AnonymousClass001.A01(obj2);
                iA06 = AbstractC22360AkL.A06(obj, obj3);
                function3 = ((IRA) ht6.A00).A0G;
                function3.invoke(obj3, Integer.valueOf(iA01), Integer.valueOf(iA06));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                SpotlightItem spotlightItem = (SpotlightItem) obj3;
                int iA012 = AnonymousClass001.A01(obj2);
                int iA013 = AnonymousClass001.A01(obj);
                C24750yX.A0G(spotlightItem, 0);
                Function1 function13 = ((C38482INb) ht6.A00).A04;
                boolean zA1W = C18O.A1W(((ImagineSuggestion) AbstractC12100Xa.A0U(spotlightItem.A02)).A03, EnumC39849Ivu.A0B);
                C42792KLp c42792KLp = new C42792KLp();
                c42792KLp.A02 = spotlightItem;
                c42792KLp.A00 = iA012;
                c42792KLp.A01 = iA013;
                c42792KLp.A03 = zA1W;
                c42828KMz = c42792KLp;
                function1 = function13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c42828KMz);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA01 = AnonymousClass001.A01(obj2);
                iA06 = AbstractC22360AkL.A06(obj, obj3);
                function3 = ((IRN) ht6.A00).A0D;
                function3.invoke(obj3, Integer.valueOf(iA01), Integer.valueOf(iA06));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                SpotlightItem spotlightItem2 = (SpotlightItem) obj3;
                int iA014 = AnonymousClass001.A01(obj2);
                int iA015 = AnonymousClass001.A01(obj);
                C24750yX.A0G(spotlightItem2, 0);
                Function1 function14 = ((C38544IPl) ht6.A00).A04;
                KMD kmd = new KMD();
                kmd.A02 = spotlightItem2;
                kmd.A00 = iA014;
                kmd.A01 = iA015;
                c42828KMz = kmd;
                function1 = function14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c42828KMz);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                EnumC39904Iwn enumC39904Iwn = (EnumC39904Iwn) obj3;
                C40341JAk c40341JAk = (C40341JAk) obj2;
                String str = (String) obj;
                AbstractC93764aE.A13(enumC39904Iwn, c40341JAk, str);
                Function1 function15 = ((C38469IMo) ht6.A00).A03;
                C42828KMz c42828KMz2 = new C42828KMz();
                c42828KMz2.A01 = enumC39904Iwn;
                c42828KMz2.A00 = c40341JAk;
                c42828KMz2.A02 = str;
                c42828KMz = c42828KMz2;
                function1 = function15;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c42828KMz);
                return C0Es.A00;
            case 44:
                return A06(obj, obj2, ht6);
            case 45:
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                C24750yX.A0I(str2, str3);
                Function1 function1A01 = C28545DcZ.A01((AbstractC37438Hqe) ht6.A00);
                C39696ItO c39696ItO = new C39696ItO();
                c39696ItO.A02 = str2;
                c39696ItO.A01 = str3;
                c39696ItO.A00 = (C2OO) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                JV2.A01(function1A01, new C27762D2x(CI0.A00, c39696ItO));
                return C0Es.A00;
            case 46:
                InterfaceC44627Kzl interfaceC44627Kzl = (InterfaceC44627Kzl) obj3;
                C24750yX.A0G(interfaceC44627Kzl, 0);
                WriteWithAICreationViewModel writeWithAICreationViewModel = ((C38477IMw) ht6.A00).A00;
                writeWithAICreationViewModel.A0C(interfaceC44627Kzl, (Boolean) obj, (String) obj2);
                return C0Es.A00;
            default:
                AnonymousClass984.A00((AnonymousClass984) ht6.A00);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x003f, code lost:
    
        if (p000X.C18P.A1Z(r0.A03) == false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, Object obj2, HT6 ht6) {
        int i;
        C8KB c8kb;
        Number number = (Number) obj2;
        Number number2 = (Number) obj;
        if (number2 != null && number2.intValue() == 1 && (number == null || number.intValue() != 1)) {
            ConnectionQualityImplementation connectionQualityImplementation = (ConnectionQualityImplementation) ht6.A00;
            boolean zA0H = C8R2.A0H((CallModel) HTN.A00(connectionQualityImplementation.A05).A00(CallModel.class));
            C1918291z c1918291z = (C1918291z) C273418w.A0D(connectionQualityImplementation.A03);
            if (zA0H) {
                i = 2132034950;
                if (!C18P.A1Z(c1918291z.A04)) {
                }
                C9Z8 c9z8 = C9Z8.A0A;
                String strA0t = C18N.A0t(connectionQualityImplementation.A00, i);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2x;
                int iB7P = AbstractC165627oS.A0o(connectionQualityImplementation.A02).B7P();
                long jA0C = AbstractC22358AkJ.A0C(((C1918291z) C273418w.A0D(connectionQualityImplementation.A03)).A01);
                C17700kr c17700kr = C17700kr.A00;
                C194939Hi c194939Hi = new C194939Hi(null, null, enumC34131dQ, EnumC45771zl.SIZE_32, null, null, c9z8, strA0t, null, c17700kr, iB7P, 0, jA0C, false);
                c8kb = ((AbstractC199529br) connectionQualityImplementation).A00;
                if (c8kb != null) {
                    c8kb.A03(c194939Hi);
                }
                ((C191158zE) C273418w.A0D(connectionQualityImplementation.A04)).A04(connectionQualityImplementation.A05.A04, 28);
                AbstractC78323kT.A02("low_quality_indicator_toast_impression", c17700kr, null);
            }
            i = 2132034949;
            C9Z8 c9z82 = C9Z8.A0A;
            String strA0t2 = C18N.A0t(connectionQualityImplementation.A00, i);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2x;
            int iB7P2 = AbstractC165627oS.A0o(connectionQualityImplementation.A02).B7P();
            long jA0C2 = AbstractC22358AkJ.A0C(((C1918291z) C273418w.A0D(connectionQualityImplementation.A03)).A01);
            C17700kr c17700kr2 = C17700kr.A00;
            C194939Hi c194939Hi2 = new C194939Hi(null, null, enumC34131dQ2, EnumC45771zl.SIZE_32, null, null, c9z82, strA0t2, null, c17700kr2, iB7P2, 0, jA0C2, false);
            c8kb = ((AbstractC199529br) connectionQualityImplementation).A00;
            if (c8kb != null) {
            }
            ((C191158zE) C273418w.A0D(connectionQualityImplementation.A04)).A04(connectionQualityImplementation.A05.A04, 28);
            AbstractC78323kT.A02("low_quality_indicator_toast_impression", c17700kr2, null);
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, Object obj2, HT6 ht6) {
        int iA01 = AnonymousClass001.A01(obj2);
        int iA012 = AnonymousClass001.A01(obj);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, iA01);
        calendar.set(12, iA012);
        TaskViewModel taskViewModel = ((INE) ht6.A00).A02;
        C22384Akk c22384Akk = taskViewModel.A02;
        C22384Akk.A02(C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A0E, CO1.A0B, c22384Akk);
        long timeInMillis = calendar.getTimeInMillis();
        C40945JZa c40945JZaA00 = TaskViewModel.A00(taskViewModel);
        C0WC c0wc = taskViewModel.A06;
        do {
        } while (!c0wc.AH4(c0wc.getValue(), HT5.A01(C40945JZa.A00(c40945JZaA00.A01, c40945JZaA00.A02, c40945JZaA00.A03, c40945JZaA00.A04, c40945JZaA00.A05, timeInMillis), null, null, null, null, AbstractC36436HSr.A0l(c0wc), null, null, 507)));
        return C0Es.A00;
    }

    public static Object A07(Object obj, HT6 ht6) {
        C24750yX.A0G(obj, 0);
        C39627IsH c39627IsH = (C39627IsH) ht6.A00;
        Collection<V> collectionValues = ((C41904JrQ) ((C37448Hqp) c39627IsH.A02.getValue()).A01.A04.getValue()).A02.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((C41974Jss) it.next()).A05, arrayListA0t);
        }
        Iterator it2 = arrayListA0t.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (C24750yX.areEqual(((C40315J9k) next).A00, obj)) {
                if (next != null) {
                    AbstractC41134Jcj.A00(c39627IsH);
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(Context context, C118825ig c118825ig, Integer num) {
        StringBuilder sbA0k;
        String strA0E;
        int iIntValue;
        C37638HuD c37638HuD;
        String str;
        String str2;
        String str3;
        String strA0k;
        C24750yX.A0G(context, 0);
        if (c118825ig == null || num == null) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to ");
            HTZ htz = (HTZ) this.A00;
            C24750yX.A0G(htz, 0);
            sbA0k.append(htz.A0E());
            strA0E = ". Current screen is not a Bloks ScreenQuery.";
        } else {
            HYA hya = new HYA(c118825ig.A02.ALG());
            HTZ htz2 = (HTZ) this.A00;
            C24750yX.A0G(htz2, 0);
            HTZ htzB0l = htz2.B0l(45);
            String strA0E2 = htz2.A0E();
            if (strA0E2 != null) {
                int iHashCode = strA0E2.hashCode();
                if (iHashCode != 111185) {
                    if (iHashCode != 94756344) {
                        if (iHashCode == 530790978 && strA0E2.equals("pop_to_screen")) {
                            String strA0H = htz2.A0H();
                            if (strA0H == null) {
                                throw C18N.A0j();
                            }
                            boolean z = htz2.getBoolean(36, false);
                            int iIntValue2 = num.intValue();
                            if (iIntValue2 == 16542) {
                                C1Ed c1Ed = AbstractC69233Ew.A00;
                                if (htzB0l != null && htzB0l.A05 == 16962) {
                                    AbstractC36981HgV.A00(AbstractC22357AkI.A11(htzB0l, "default", 35));
                                }
                                NP3.A04(context, new MEZ(null), strA0H, z);
                                return;
                            }
                            if (iIntValue2 == 16700) {
                                InterfaceC875145m interfaceC875145m = (InterfaceC875145m) hya.A00.get(R.id._name_removed__res_0x7f0b0255);
                                if (interfaceC875145m == null) {
                                    return;
                                }
                                if (AbstractC40365JBi.A00(hya)) {
                                    interfaceC875145m.Che(strA0H, z);
                                    return;
                                } else {
                                    C36687Hba.A01();
                                    str3 = "MsgBloksFullScreenContainerNavigator";
                                    strA0k = "Calling Close is not allowed in a non-fragment backed Bloks host. Ignoring.";
                                }
                            } else {
                                if (iIntValue2 != 16790) {
                                    throw AbstractC22362AkN.A0v(iIntValue2);
                                }
                                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragmentA00 = fragmentActivity != null ? AbstractC40363JBg.A00(fragmentActivity) : null;
                                str3 = "MsgBloksBottomSheetContainerConfigNavigator";
                                if (baseMigBottomSheetDialogFragmentA00 == null) {
                                    C36687Hba.A01();
                                    strA0k = "Failed to find a bottom sheet fragment instance to close";
                                } else {
                                    C0X0 childFragmentManager = baseMigBottomSheetDialogFragmentA00.getChildFragmentManager();
                                    C24750yX.A0C(childFragmentManager);
                                    if (childFragmentManager.A0T() != 0) {
                                        for (int iA0T = childFragmentManager.A0T() - 1; -1 < iA0T; iA0T--) {
                                            if (C24750yX.areEqual(((C0A7) childFragmentManager.A0d(iA0T)).A0A, strA0H)) {
                                                baseMigBottomSheetDialogFragmentA00.getChildFragmentManager().A1O(strA0H, z ? 1 : 0);
                                                return;
                                            }
                                        }
                                    }
                                    C36687Hba.A01();
                                    strA0k = AbstractC10760Rg.A0k("Failed to find screen ", strA0H, " to pop to");
                                }
                            }
                            AbstractC36971HgL.A02(str3, strA0k);
                            return;
                        }
                    } else if (strA0E2.equals("close")) {
                        iIntValue = num.intValue();
                        C37637HuC c37637HuC = new C37637HuC();
                        c37637HuC.A00 = htzB0l;
                        c37638HuD = c37637HuC;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (iIntValue != 16542) {
                            C1Ed c1Ed2 = AbstractC69233Ew.A00;
                            boolean z2 = c37638HuD instanceof C37638HuD;
                            HTZ htz3 = z2 ? c37638HuD.A00 : ((C37637HuC) c37638HuD).A00;
                            EnumC36980HgU enumC36980HgUA00 = (htz3 == null || htz3.A05 != 16962) ? null : AbstractC36981HgV.A00(AbstractC22357AkI.A11(htz3, "default", 35));
                            if (!(c37638HuD instanceof C37637HuC)) {
                                if (!z2) {
                                    throw C18N.A16();
                                }
                                NP3.A03(context, new MEZ(enumC36980HgUA00));
                                return;
                            } else {
                                C44944LDo c44944LDoA01 = NO5.A01(context);
                                if (c44944LDoA01 == null) {
                                    throw AnonymousClass001.A0P(AbstractC44809L6o.A00(84));
                                }
                                c44944LDoA01.AOr(new MEY(null), null);
                                return;
                            }
                        }
                        if (iIntValue == 16700) {
                            InterfaceC875145m interfaceC875145m2 = (InterfaceC875145m) hya.A00.get(R.id._name_removed__res_0x7f0b0255);
                            if (interfaceC875145m2 == null) {
                                return;
                            }
                            if (AbstractC40365JBi.A00(hya)) {
                                if (c37638HuD instanceof C37637HuC) {
                                    MSGBloksActivity mSGBloksActivity = (MSGBloksActivity) AnonymousClass039.A00(context, MSGBloksActivity.class);
                                    if (mSGBloksActivity != null) {
                                        List listA0B = mSGBloksActivity.BH4().A0U.A0B();
                                        C24750yX.A0C(listA0B);
                                        Fragment fragment = (Fragment) AbstractC12100Xa.A0X(listA0B);
                                        if (fragment instanceof LFR) {
                                            LFR lfr = (LFR) fragment;
                                            if (C41871Jqr.A00(lfr, lfr.A00)) {
                                                return;
                                            }
                                        }
                                        mSGBloksActivity.finish();
                                        return;
                                    }
                                } else if (!(c37638HuD instanceof C37638HuD)) {
                                    throw C18N.A16();
                                }
                                interfaceC875145m2.Che(null, false);
                                return;
                            }
                            C36687Hba.A01();
                            str = "MsgBloksFullScreenContainerNavigator";
                            str2 = "Calling Close is not allowed in a non-fragment backed Bloks host. Ignoring.";
                        } else {
                            if (iIntValue != 16790) {
                                throw AbstractC22362AkN.A0v(iIntValue);
                            }
                            FragmentActivity fragmentActivity2 = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                            BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragmentA002 = fragmentActivity2 != null ? AbstractC40363JBg.A00(fragmentActivity2) : null;
                            str = "MsgBloksBottomSheetContainerConfigNavigator";
                            if (baseMigBottomSheetDialogFragmentA002 != null) {
                                if (!(c37638HuD instanceof C37637HuC)) {
                                    if (!(c37638HuD instanceof C37638HuD)) {
                                        throw C18N.A16();
                                    }
                                    if (baseMigBottomSheetDialogFragmentA002.getChildFragmentManager().A0T() != 1) {
                                        baseMigBottomSheetDialogFragmentA002.getChildFragmentManager().A0v();
                                        return;
                                    }
                                }
                                List listA0B2 = baseMigBottomSheetDialogFragmentA002.getChildFragmentManager().A0U.A0B();
                                C24750yX.A0C(listA0B2);
                                Fragment fragment2 = (Fragment) AbstractC12100Xa.A0X(listA0B2);
                                if (fragment2 instanceof C44969LEu) {
                                    C44969LEu c44969LEu = (C44969LEu) fragment2;
                                    Fragment fragment3 = c44969LEu.mParentFragment;
                                    if ((fragment3 instanceof MSGBloksScreenQueryBottomSheetHostFragment) && fragment3 != null && C44969LEu.A02(c44969LEu, new L72(fragment3, 18))) {
                                        return;
                                    }
                                }
                                baseMigBottomSheetDialogFragmentA002.A10();
                                return;
                            }
                            C36687Hba.A01();
                            str2 = "Failed to find a bottom sheet fragment instance to close";
                        }
                        AbstractC36971HgL.A02(str, str2);
                        return;
                    }
                } else if (strA0E2.equals("pop")) {
                    iIntValue = num.intValue();
                    C37638HuD c37638HuD2 = new C37638HuD();
                    c37638HuD2.A00 = htzB0l;
                    c37638HuD = c37638HuD2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (iIntValue != 16542) {
                    }
                }
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unrecognized close type: ");
            strA0E = htz2.A0E();
        }
        AbstractC36971HgL.A02("BKBloksActionScreenCloseImpl", AnonymousClass001.A0e(strA0E, sbA0k));
        C36687Hba.A01();
    }

    private final void A09(InterfaceC10960Sg interfaceC10960Sg, int i) {
        String str;
        if ((i & 17) == 16 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
            return;
        }
        Object obj = this.A00;
        boolean zAEi = interfaceC10960Sg.AEi(obj);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEi || objA0G == C10950Sf.A00) {
            objA0G = new C22494AmY(obj, null, 17);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        TUE.A02(interfaceC10960Sg, true, (Function2) objA0G);
        String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030347);
        boolean zAEi2 = interfaceC10960Sg.AEi(obj);
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (zAEi2 || objA0G2 == C10950Sf.A00) {
            objA0G2 = new C22832AsQ(obj, 32);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        C59556TsL c59556TsL = new C59556TsL(16);
        StringBuilder sb = c59556TsL.A00;
        sb.append(strA00);
        if ("info_icon".length() <= 0) {
            throw AnonymousClass001.A0L("alternateText can't be an empty string.");
        }
        String strA002 = AbstractC56223RyW.A00(96);
        C58738Tbp c58738Tbp = new C58738Tbp();
        c58738Tbp.A00 = "info_icon";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C58456TGx c58456TGx = new C58456TGx(c58738Tbp, strA002, sb.length(), Integer.MIN_VALUE);
        List list = c59556TsL.A02;
        list.add(c58456TGx);
        c59556TsL.A01.add(c58456TGx);
        list.size();
        sb.append("info_icon");
        c59556TsL.A03();
        C59557TsM c59557TsMA02 = c59556TsL.A02();
        long jA01 = AbstractC58470THr.A01(24);
        long jA012 = AbstractC58470THr.A01(24);
        Sl8 sl8 = new Sl8();
        sl8.A02 = jA01;
        sl8.A01 = jA012;
        sl8.A00 = 7;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        if ((jA01 & 1095216660480L) == 0) {
            str = "width cannot be TextUnit.Unspecified";
        } else {
            if ((jA012 & 1095216660480L) != 0) {
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new HT6(objA0G2, 13), 140956073, true);
                Seo seo = new Seo();
                seo.A00 = sl8;
                seo.A01 = c59874Tz5A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TGb tGb = new TGb(c59557TsMA02, C18O.A0x("info_icon", seo));
                C56551SHi c56551SHi = new C56551SHi();
                c56551SHi.A00 = tGb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA003 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030346);
                boolean zAEi3 = interfaceC10960Sg.AEi(obj);
                Object objA0G3 = C11000Sk.A0G(c11000Sk);
                if (zAEi3 || objA0G3 == C10950Sf.A00) {
                    objA0G3 = AbstractC36435HSq.A1M(obj, 1);
                    C11000Sk.A0n(c11000Sk, objA0G3);
                }
                AbstractC58552TNo.A00(interfaceC10960Sg, null, new BTL(strA003, (Function0) ((C0K0) objA0G3)), c56551SHi, 0, 2);
                return;
            }
            str = "height cannot be TextUnit.Unspecified";
        }
        throw AnonymousClass001.A0L(str);
    }

    private final void A0A(FKJ fkj, String str, String str2) throws Resources.NotFoundException {
        Resources resourcesA09;
        int i;
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A00;
        NGS ngs = recentTabsActivity.A06;
        int iBHb = AbstractC47072Mbq.A00().BHb();
        String strA1B = RecentTabsActivity.A1B(recentTabsActivity, null);
        C24750yX.A0G(strA1B, 2);
        NGS.A00(new C46099LqA(null, null, fkj, null, null, str, strA1B, null, str2, iBHb), ngs, "ACTION_TABS_METADATA_ACTION_CHIP_CLICKED", "CALL_EXTENSION_BROWSER_TABS_METADATA_ACTION_CHIP_CLICK", zA0Q);
        LithoView lithoView = (LithoView) recentTabsActivity.findViewById(R.id._name_removed__res_0x7f0b0e55);
        lithoView.setVisibility(0);
        C41681s6 c41681s6 = lithoView.A0A;
        FbUserSession fbUserSession = recentTabsActivity.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C24750yX.A0F(c41681s6);
        Function3 function3 = recentTabsActivity.A0B;
        C18O.A1P(c41681s6, 3, function3);
        JUJ juj = new JUJ();
        juj.A01 = fbUserSession;
        juj.A06 = str;
        juj.A04 = c41681s6;
        juj.A00 = recentTabsActivity;
        juj.A05 = str2;
        juj.A02 = fkj;
        juj.A07 = function3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (fkj != null) {
            int iOrdinal = fkj.ordinal();
            if (iOrdinal == zA0Q) {
                resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                i = R.string._name_removed__res_0x7f1400ef;
            } else if (iOrdinal == 2) {
                resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                i = R.string._name_removed__res_0x7f1400ee;
            }
            String string = resourcesA09.getString(i);
            if (string != null) {
                C41681s6 c41681s62 = juj.A04;
                String strA0b = AbstractC10760Rg.A0b(juj.A05, AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s62), R.string._name_removed__res_0x7f1400ed), ' ');
                C26u c26uA01 = C26D.A01(c41681s62, null, 0);
                I14 i14 = new I14(c41681s62);
                i14.A06 = string;
                i14.A04 = EnumC40022Iym.A0I;
                i14.A0o(zA0Q);
                i14.A0s(AnonymousClass277.VERTICAL, 25.0f);
                CallerContext callerContext = JUJ.A08;
                AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
                I14 i142 = new I14(c41681s62);
                if (strA0b == null) {
                    ((AbstractC42040JuP) i142).A00 = zA0Q;
                }
                i142.A06 = strA0b;
                i142.A04 = EnumC40022Iym.A06;
                i142.A0s(AnonymousClass277.BOTTOM, 12.0f);
                AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
                c26uA01.A2U();
                C26T c26t = c26uA01.A00;
                if (c26t != null) {
                    Integer num = C0RG.A01;
                    String strA0k = AbstractC93744aC.A0k(AbstractC165607oQ.A09(juj.A04), R.string._name_removed__res_0x7f1400ec);
                    C41892JrD c41892JrD = new C41892JrD(recentTabsActivity, null, new K7B(null, EnumC39762IuV.A03, EnumC39829Iva.A06, C0RG.A00, strA0k, new C43769Kkr(juj, 12)), null, null, c26t, c41681s6, num, null, "", null, new C43769Kkr(juj, 11), null, 0, false, false);
                    juj.A03 = c41892JrD;
                    c41892JrD.A03();
                }
            }
        }
        int iBHb2 = AbstractC47072Mbq.A00().BHb();
        String strA1B2 = RecentTabsActivity.A1B(recentTabsActivity, null);
        C24750yX.A0G(strA1B2, 2);
        NGS.A00(new C46099LqA(null, null, fkj, null, null, str, strA1B2, null, str2, iBHb2), ngs, "ACTION_TABS_METADATA_BOTTOM_SHEET_SHOWN", "CALL_EXTENSION_BROWSER_TABS_METADATA_BOTTOM_SHEET_SHOWN", zA0Q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0353  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        InterfaceC44563Kyj interfaceC44563Kyj;
        Function0 c36442HSy;
        int iIntValue;
        Function1 function1;
        Object obj4;
        C176118Ka c176118Ka;
        BTN btn;
        UserKey userKey;
        String str;
        ArrayList arrayList;
        C8HQ c8hq;
        String str2;
        String message;
        boolean zA0V;
        NGS ngs;
        C46099LqA c46099LqA;
        String str3;
        String str4;
        int i = this.f2101$t;
        switch (i) {
            case 0:
                A08((Context) obj, (C118825ig) obj2, (Integer) obj3);
                return C0Es.A00;
            case 1:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                zA0V = C24750yX.A0V(str5, str6);
                RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A00;
                ngs = recentTabsActivity.A06;
                int iBHb = AbstractC47072Mbq.A00().BHb();
                String strA1B = RecentTabsActivity.A1B(recentTabsActivity, null);
                C24750yX.A0G(strA1B, 2);
                c46099LqA = new C46099LqA(null, null, (FKJ) obj3, null, null, str5, strA1B, null, str6, iBHb);
                str3 = "ACTION_TABS_METADATA_BOTTOM_SHEET_CLOSED";
                str4 = "CALL_EXTENSION_BROWSER_TABS_METADATA_BOTTOM_SHEET_CLOSED";
                NGS.A00(c46099LqA, ngs, str3, str4, zA0V);
                return C0Es.A00;
            case 2:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                zA0V = C24750yX.A0V(str7, str8);
                RecentTabsActivity recentTabsActivity2 = (RecentTabsActivity) this.A00;
                ngs = recentTabsActivity2.A06;
                int iBHb2 = AbstractC47072Mbq.A00().BHb();
                String strA1B2 = RecentTabsActivity.A1B(recentTabsActivity2, null);
                C24750yX.A0G(strA1B2, 2);
                c46099LqA = new C46099LqA(null, null, (FKJ) obj3, null, null, str7, strA1B2, null, str8, iBHb2);
                str3 = "ACTION_TABS_METADATA_ACTION_CHIP_SHOWN";
                str4 = "CALL_EXTENSION_BROWSER_TABS_METADATA_ACTION_CHIP_SHOWN";
                NGS.A00(c46099LqA, ngs, str3, str4, zA0V);
                return C0Es.A00;
            case 3:
                A0A((FKJ) obj3, (String) obj, (String) obj2);
                return C0Es.A00;
            case 4:
                return A00(obj3, obj2, obj, this);
            case 5:
                C2K6 c2k6 = (C2K6) obj2;
                C2HQ c2hq = (C2HQ) obj3;
                C24750yX.A0G(c2k6, 1);
                C24750yX.A0G(c2hq, 2);
                c2k6.A03(((C49342Fk) this.A00).A00, c2hq.A02);
                c2k6.A02(c2hq.A01, c2hq.A00);
                c36442HSy = new C36442HSy(c2k6, 20);
                return new C2K7(c36442HSy);
            case 6:
                TextView textView = (TextView) obj;
                int iA06 = AbstractC22360AkL.A06(obj3, textView);
                JRT jrt = new JRT();
                jrt.A02 = textView;
                jrt.A01 = (KeyEvent) obj2;
                jrt.A00 = iA06;
                Object objA00 = ((C89744Gn) this.A00).A00(jrt);
                C24750yX.A0K(objA00, C18M.A00(1));
                return objA00;
            case 7:
                NestedScrollView nestedScrollView = (NestedScrollView) obj;
                ((InterfaceC44205Ksn) this.A00).CRr(nestedScrollView, AnonymousClass001.A01(obj2), AbstractC22360AkL.A06(obj3, nestedScrollView));
                return C0Es.A00;
            case 8:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
                if ((AnonymousClass001.A01(obj3) & 17) == 16 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    ((Function2) this.A00).invoke(interfaceC10960Sg, AbstractC93734aB.A10());
                }
                return C0Es.A00;
            case 9:
                ((Number) obj).longValue();
                Throwable th = (Throwable) obj3;
                C81093pf c81093pf = (C81093pf) C273418w.A0D(((B6C) this.A00).qplLogger$delegate);
                if (th == null || (message = th.getMessage()) == null) {
                    message = null;
                }
                c81093pf.A03 = false;
                c81093pf.A0G(AbstractC22351AkC.A00(557), message);
                C81093pf.A02(c81093pf, C0RG.A01, 283779575);
                return C0Es.A00;
            case 10:
                return A02(obj3, obj2, obj, this);
            case 11:
                return A01(obj3, obj2, obj, this);
            case 12:
                A09((InterfaceC10960Sg) obj2, AnonymousClass001.A01(obj3));
                return C0Es.A00;
            case 13:
                return A03(obj3, obj2, obj, this);
            case 14:
                Number number = (Number) obj2;
                Number number2 = (Number) obj3;
                int iIntValue2 = number != null ? number.intValue() : 0;
                int iIntValue3 = number2 != null ? number2.intValue() : 0;
                if (iIntValue2 != iIntValue3 && iIntValue3 != 2) {
                    C206049pz c206049pz = (C206049pz) C273418w.A0D(((C176178Kg) this.A00).A0K);
                    C09Z c09z = c206049pz.A00;
                    if (c09z != null) {
                        c09z.A10();
                    }
                    c206049pz.A00 = null;
                }
                return C0Es.A00;
            case 15:
                C176308Kz.A03((C176308Kz) this.A00);
                return C0Es.A00;
            case 16:
            case 17:
            default:
                return A04(obj3, obj2, obj, this, i);
            case 18:
                C197389Rl.A05((C197389Rl) this.A00, null);
                return C0Es.A00;
            case 19:
                ((C8HQ) this.A00).A05(null);
                return C0Es.A00;
            case 20:
                List list = (List) obj2;
                List list2 = (List) obj3;
                if (!C24750yX.areEqual(list != null ? Integer.valueOf(list.size()) : null, list2 != null ? Integer.valueOf(list2.size()) : null) && (str2 = (c8hq = (C8HQ) this.A00).A0D) != null) {
                    c8hq.A0D = str2;
                    c8hq.A0D = null;
                    ((C8BY) C273418w.A0D(c8hq.A0N)).A0p(str2, true);
                    if (c8hq.A02 != 2) {
                        c8hq.Cyf(2);
                    }
                }
                return C0Es.A00;
            case 21:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
                if (callModel != null && callModel.inviteRequestedVideo) {
                    C176138Kc c176138Kc = (C176138Kc) this.A00;
                    C208249ue c208249ueA00 = C176138Kc.A00(c176138Kc);
                    c208249ueA00.A0G = C18O.A1Y(obj3, true);
                    c176138Kc.A0a(new C189768wk(c208249ueA00));
                }
                return C0Es.A00;
            case 22:
                C176128Kb.A0D((C176128Kb) this.A00);
                return C0Es.A00;
            case 23:
                C80023nd c80023nd2 = (C80023nd) obj;
                C24750yX.A0G(c80023nd2, 0);
                AbstractC186988qx abstractC186988qx = c80023nd2.A00;
                if (abstractC186988qx != null) {
                    C176118Ka c176118Ka2 = (C176118Ka) this.A00;
                    C176118Ka.A02(c176118Ka2, C176118Ka.A00(c176118Ka2, abstractC186988qx));
                    C176118Ka.A03(c176118Ka2, abstractC186988qx);
                }
                return C0Es.A00;
            case 24:
                C80023nd c80023nd3 = (C80023nd) obj;
                Set set = (Set) obj2;
                Set set2 = (Set) obj3;
                C24750yX.A0G(c80023nd3, 0);
                if (c80023nd3.A00 != null && (btn = (c176118Ka = (C176118Ka) this.A00).A02) != null && (userKey = (UserKey) btn.A00) != null && (str = userKey.f3830id) != null) {
                    CallParticipant callParticipant = null;
                    if (!C24750yX.areEqual(set != null ? Boolean.valueOf(set.contains(str)) : null, set2 != null ? Boolean.valueOf(set2.contains(str)) : null)) {
                        CallModel callModel2 = (CallModel) c80023nd3.A00(CallModel.class);
                        if (callModel2 != null && (arrayList = callModel2.remoteParticipants) != null) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    if (C24750yX.areEqual(((CallParticipant) next).userId, str)) {
                                        callParticipant = next;
                                    }
                                }
                            }
                            callParticipant = callParticipant;
                        }
                        C176118Ka.A02(c176118Ka, callParticipant);
                    }
                }
                return C0Es.A00;
            case 25:
                return A05(obj3, obj2, this);
            case 26:
                MusicData musicData = (MusicData) obj;
                long jA07 = AnonymousClass001.A07(obj2);
                LyricsEntry lyricsEntry = (LyricsEntry) obj3;
                C24750yX.A0G(musicData, 0);
                MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = (MusicNotesSnippetEditorFragment) this.A00;
                Long lValueOf = Long.valueOf(jA07);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                musicNotesSnippetEditorFragment.A04 = lValueOf;
                musicNotesSnippetEditorFragment.A09 = true;
                musicNotesSnippetEditorFragment.A07.invoke(musicData, lValueOf, lyricsEntry);
                C0X0 c0x0 = musicNotesSnippetEditorFragment.mHost.A03;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable(AbstractC22351AkC.A00(189), new OpaqueParcelable(musicData));
                bundleA0G.putLong(AbstractC22351AkC.A00(190), jA07);
                bundleA0G.putParcelable(AbstractC22351AkC.A00(721), AbstractC08260Ek.A00(lyricsEntry));
                c0x0.A1P(AbstractC22351AkC.A00(652), bundleA0G);
                return C0Es.A00;
            case 27:
                Number number3 = (Number) obj3;
                if (obj2 != null && number3 != null) {
                    int iIntValue4 = number3.intValue();
                    if (iIntValue4 == 4) {
                        function1 = ((C80113nm) this.A00).A00;
                        obj4 = C185228nR.A00;
                    } else if (iIntValue4 == 0) {
                        function1 = ((C80113nm) this.A00).A00;
                        obj4 = C185238nS.A00;
                    }
                    function1.invoke(obj4);
                }
                return C0Es.A00;
            case 28:
                C27610CyY c27610CyY = ((C27052Co3) this.A00).A00;
                C27610CyY.A00(c27610CyY.A00, c27610CyY);
                return C0Es.A00;
            case 29:
                Number number4 = (Number) obj3;
                if (number4 != null && ((iIntValue = number4.intValue()) == 3 || iIntValue == 4)) {
                    LmsNuxBottomSheetFragment lmsNuxBottomSheetFragment = (LmsNuxBottomSheetFragment) this.A00;
                    lmsNuxBottomSheetFragment.A0z();
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    Function0 function0 = lmsNuxBottomSheetFragment.A00;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return C0Es.A00;
            case 30:
                if (AbstractC22359AkK.A1Y(obj3)) {
                }
                return C0Es.A00;
            case 31:
                C8CP c8cp = (C8CP) obj3;
                LocalMediaShareMirrorView localMediaShareMirrorView = (LocalMediaShareMirrorView) this.A00;
                C37527HsM c37527HsM = localMediaShareMirrorView.A04;
                if (c8cp != null) {
                    c37527HsM.A0J(c8cp.A03);
                    int i2 = c8cp.A00;
                    if (i2 <= c37527HsM.A04.size()) {
                        ViewPager2 viewPager2 = localMediaShareMirrorView.A00;
                        if (viewPager2 == null) {
                            C24750yX.A0O("imageViewPager");
                            throw C0RU.createAndThrow();
                        }
                        if (i2 != viewPager2.A00) {
                            localMediaShareMirrorView.A01 = true;
                            viewPager2.A05(i2, true);
                            localMediaShareMirrorView.A01 = false;
                        }
                    }
                } else {
                    c37527HsM.A0J(C17700kr.A00);
                }
                return C0Es.A00;
            case 32:
                Integer num = (Integer) obj;
                IVideoSize iVideoSize = (IVideoSize) obj2;
                IRawVideoSource.SurfaceOutput surfaceOutput = ((RawVideoFrameDistributor) this.A00).A00;
                if (surfaceOutput != null) {
                    surfaceOutput.setOutputParams(num, iVideoSize);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC36581HZq abstractC36581HZq = (AbstractC36581HZq) obj2;
                C36667HbG c36667HbG = (C36667HbG) obj3;
                C18P.A1I(abstractC36581HZq, c36667HbG);
                AbstractC36593Ha4 abstractC36593Ha4 = ((C36645Hau) this.A00).A02;
                if (abstractC36593Ha4 != null) {
                    abstractC36593Ha4.A00(c36667HbG);
                }
                abstractC36581HZq.D40(c36667HbG.A01);
                abstractC36581HZq.post(RunnableC43188KaW.A00);
                c36442HSy = C43496KgP.A00;
                return new C2K7(c36442HSy);
            case 34:
                String str9 = (String) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, str9);
                C39627IsH c39627IsH = (C39627IsH) this.A00;
                C40355JAy c40355JAyA08 = ((C37448Hqp) c39627IsH.A02.getValue()).A01.A08(str9);
                if (c40355JAyA08 != null && (interfaceC44563Kyj = AbstractC41134Jcj.A00(c39627IsH).A00) != null) {
                    interfaceC44563Kyj.BPh(c40355JAyA08, zA1a);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A07(obj, this);
            case 36:
                AbstractC93764aE.A13(obj, obj2, obj3);
                AbstractC41134Jcj.A00((Fragment) this.A00);
                return C0Es.A00;
        }
    }
}
