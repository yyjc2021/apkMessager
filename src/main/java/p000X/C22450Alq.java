package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.activitytab.trendingchannels.CommunityChatInfoBottomSheetFragment;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoEditEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoLoggingEvent;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryImpressionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceHybridComposerPauseVoiceEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Timer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alq */
/* loaded from: classes6.dex */
public final class C22450Alq extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f922$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22450Alq(Object obj, int i) {
        super(0);
        this.f922$t = i;
        this.A00 = obj;
    }

    public static long A00(Object obj, Function1 function1) {
        return ((TMx) function1.invoke(obj)).A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        C184638mJ c184638mJ;
        Object obj;
        C52819Pty c52819Pty;
        C137236bs c137236bs;
        QuickPerformanceLogger quickPerformanceLoggerA01;
        int i2;
        String str;
        Function0 function0;
        ComposerEvent writeWithAiLoggingEvent;
        switch (this.f922$t) {
            case 0:
                function0 = ((C38595IRm) this.A00).A08;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 1:
                ((C2JG) this.A00).A05(C29758Dxr.A00);
                return C0Es.A00;
            case 2:
                ((RecyclerView) this.A00).A1G(null);
                return C0Es.A00;
            case 3:
                ((RecyclerView) this.A00).A19(null);
                return C0Es.A00;
            case 4:
                C37560Hst c37560Hst = (C37560Hst) this.A00;
                C45251ym c45251ym = c37560Hst.A01;
                if (c45251ym == null) {
                    throw AnonymousClass001.A0P(C18M.A00(146));
                }
                c45251ym.A04.A1K(c37560Hst);
                View view = c45251ym.A00;
                if (view != null) {
                    C37560Hst.A01(view, c37560Hst);
                }
                View view2 = c45251ym.A00;
                if (view2 != null) {
                    c45251ym.removeView(view2);
                }
                c45251ym.A00 = null;
                c37560Hst.A00 = null;
                c37560Hst.A01 = null;
                c37560Hst.A03 = null;
                c37560Hst.A04 = null;
                c37560Hst.A02 = null;
                return C0Es.A00;
            case 5:
            case 6:
                return C0Es.A00;
            case 7:
                return AbstractC22353AkE.A0t(this.A00);
            case 8:
                return this.A00;
            case 9:
                C5M7 c5m7 = (C5M7) this.A00;
                c5m7.A02 = false;
                c5m7.A0A.add(C5MP.PLAY_OPTION);
                C5MC c5mc = c5m7.A08;
                c5mc.A0V.clear();
                c5mc.A0U.cancel();
                if (!c5mc.isVisible()) {
                    c5mc.A0H = C0RG.A00;
                }
                c5m7.setImageResource(0);
                return C0Es.A00;
            case 10:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 11:
                Function1 function1 = (Function1) this.A00;
                long jA00 = A00(C29V.A09, function1);
                long jA002 = A00(C29V.A0A, function1);
                C29V c29v = C29V.A0B;
                long jA003 = A00(c29v, function1);
                long jA004 = A00(C29V.A0C, function1);
                long jA005 = A00(c29v, function1);
                long jA006 = A00(C29V.A06, function1);
                long jA007 = A00(C29V.A05, function1);
                long jA008 = A00(C29V.A0G, function1);
                long jA009 = A00(C29V.A04, function1);
                long jA0010 = A00(C29V.A08, function1);
                long jA0011 = A00(C29V.A07, function1);
                long jA0012 = A00(C29V.A02, function1);
                long jA0013 = A00(EnumC44601xd.A06, function1);
                function1.invoke(EnumC44601xd.A05);
                function1.invoke(EnumC44601xd.A08);
                long jA0014 = A00(EnumC44601xd.A09, function1);
                function1.invoke(EnumC44601xd.A0C);
                long jA0015 = A00(EnumC44601xd.A02, function1);
                long jA0016 = A00(EnumC44601xd.A03, function1);
                long jA0017 = A00(EnumC44601xd.A0D, function1);
                function1.invoke(EnumC44601xd.A04);
                long jA0018 = A00(EnumC45781zm.A0J, function1);
                long jA0019 = A00(EnumC45781zm.A0K, function1);
                long jA0020 = A00(EnumC45781zm.A0N, function1);
                long jA0021 = A00(EnumC45781zm.A02, function1);
                long jA0022 = A00(EnumC45781zm.A03, function1);
                long jA0023 = A00(EnumC45781zm.A06, function1);
                long jA0024 = A00(EnumC45781zm.A0O, function1);
                long jA0025 = A00(EnumC45781zm.A0G, function1);
                long jA0026 = A00(EnumC45781zm.A0H, function1);
                long jA0027 = A00(EnumC45781zm.A04, function1);
                long jA0028 = A00(EnumC45781zm.A0I, function1);
                long jA0029 = A00(EnumC45781zm.A0F, function1);
                function1.invoke(C3l4.A04);
                function1.invoke(C3l4.A02);
                function1.invoke(C3l4.A05);
                function1.invoke(C3l4.A03);
                function1.invoke(C3l4.A07);
                function1.invoke(C3l4.A08);
                long jA0030 = A00(EnumC41021qm.A0H, function1);
                long jA0031 = A00(EnumC41021qm.A06, function1);
                function1.invoke(EnumC41021qm.A04);
                function1.invoke(EnumC41021qm.A03);
                long jA0032 = A00(EnumC41021qm.A0F, function1);
                long jA0033 = A00(EnumC41021qm.A0A, function1);
                function1.invoke(EnumC41021qm.A0B);
                function1.invoke(EnumC41021qm.A0E);
                long jA0034 = A00(EnumC41021qm.A0G, function1);
                long jA0035 = A00(EnumC41021qm.A07, function1);
                long jA0036 = A00(EnumC41021qm.A05, function1);
                function1.invoke(EnumC41021qm.A0D);
                long jA0037 = A00(EnumC41021qm.A08, function1);
                long jA0038 = A00(C4SP.A05, function1);
                long jA0039 = A00(C4SP.A04, function1);
                long jA0040 = A00(C4SP.A03, function1);
                long jA0041 = A00(C4SP.A02, function1);
                function1.invoke(EnumC84633wY.A02);
                function1.invoke(C39L.A02);
                function1.invoke(C39L.A03);
                function1.invoke(C39L.A04);
                function1.invoke(C39L.A05);
                function1.invoke(C39L.A07);
                function1.invoke(C39L.A08);
                function1.invoke(C39L.A09);
                function1.invoke(C39L.A0A);
                function1.invoke(C39L.A0B);
                function1.invoke(C39L.A0C);
                function1.invoke(C39L.A0D);
                function1.invoke(C39L.A06);
                function1.invoke(EnumC50162Iu.A07);
                function1.invoke(EnumC50162Iu.A06);
                function1.invoke(EnumC50162Iu.A05);
                function1.invoke(EnumC50162Iu.A04);
                function1.invoke(EnumC50162Iu.A03);
                function1.invoke(EnumC50162Iu.A02);
                function1.invoke(EnumC50162Iu.A0C);
                function1.invoke(EnumC50162Iu.A0B);
                function1.invoke(EnumC50162Iu.A0A);
                function1.invoke(EnumC50162Iu.A09);
                function1.invoke(EnumC50162Iu.A08);
                function1.invoke(EnumC84673wg.A05);
                function1.invoke(EnumC84673wg.A06);
                function1.invoke(EnumC84673wg.A08);
                function1.invoke(EnumC84673wg.A07);
                long jA0042 = A00(EnumC84673wg.A0C, function1);
                function1.invoke(EnumC84673wg.A0D);
                function1.invoke(EnumC84673wg.A04);
                long jA0043 = A00(EnumC84673wg.A03, function1);
                function1.invoke(EnumC84673wg.A02);
                function1.invoke(EnumC84673wg.A09);
                function1.invoke(EnumC84673wg.A0A);
                CWC cwc = new CWC();
                cwc.A0O = jA00;
                cwc.A0P = jA002;
                cwc.A0T = jA003;
                cwc.A0U = jA004;
                cwc.A0Y = jA005;
                cwc.A0E = jA006;
                cwc.A0C = jA007;
                cwc.A0f = jA008;
                cwc.A05 = jA009;
                cwc.A0L = jA0010;
                cwc.A0J = jA0011;
                cwc.A02 = jA0012;
                cwc.A0M = jA0013;
                cwc.A0R = jA0014;
                cwc.A07 = jA0015;
                cwc.A0A = jA0016;
                cwc.A0g = jA0017;
                cwc.A0N = jA0018;
                cwc.A0S = jA0019;
                cwc.A0X = jA0020;
                cwc.A00 = jA0021;
                cwc.A01 = jA0022;
                cwc.A06 = jA0023;
                cwc.A0d = jA0024;
                cwc.A0B = jA0025;
                cwc.A0H = jA0026;
                cwc.A03 = jA0027;
                cwc.A0K = jA0028;
                cwc.A08 = jA0029;
                cwc.A0W = jA0030;
                cwc.A0D = jA0031;
                cwc.A0Q = jA0032;
                cwc.A0I = jA0033;
                cwc.A0V = jA0034;
                cwc.A0F = jA0035;
                cwc.A09 = jA0036;
                cwc.A0G = jA0037;
                cwc.A0c = jA0038;
                cwc.A0b = jA0039;
                cwc.A0a = jA0040;
                cwc.A0Z = jA0041;
                cwc.A0e = jA0042;
                cwc.A04 = jA0043;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwc;
            case 12:
                obj = this.A00;
                if (obj == null) {
                    return EnumC25883CId.A02;
                }
                return obj;
            case 13:
                C120595mH c120595mH = ((C120745md) this.A00).A01;
                if (c120595mH != null) {
                    c120595mH.A00 = null;
                }
                return C0Es.A00;
            case 14:
                return ((InterfaceC55983Rtk) this.A00).Ana();
            case 15:
                C28042DJn c28042DJn = (C28042DJn) this.A00;
                CS7[] cs7Arr = c28042DJn.A04;
                obj = null;
                if (cs7Arr != null) {
                    C09U c09u = new C09U(cs7Arr);
                    while (true) {
                        if (c09u.hasNext()) {
                            if (c09u.next() != null) {
                                int i3 = (int) c28042DJn.A00;
                                if (i3 == 0) {
                                    C52819Pty c52819Pty2 = new C52819Pty();
                                    c52819Pty2.A00 = cs7Arr;
                                    c52819Pty2.A02 = null;
                                    c52819Pty2.A01 = null;
                                    return c52819Pty2;
                                }
                                if (i3 == 25) {
                                    c52819Pty = new C52819Pty();
                                    c52819Pty.A00 = null;
                                    c52819Pty.A02 = cs7Arr;
                                } else {
                                    if (i3 == 50) {
                                        C52819Pty c52819Pty3 = new C52819Pty();
                                        c52819Pty3.A00 = null;
                                        c52819Pty3.A02 = cs7Arr;
                                        c52819Pty3.A01 = null;
                                        return c52819Pty3;
                                    }
                                    if (i3 != 100) {
                                        C18960nH.A0N("MerlinUnitExtraCollection", "Invalid raw percentage value %d at merge collections", AnonymousClass001.A1Z(i3));
                                    } else {
                                        c52819Pty = new C52819Pty();
                                        c52819Pty.A00 = null;
                                        c52819Pty.A02 = null;
                                    }
                                }
                                c52819Pty.A01 = cs7Arr;
                                return c52819Pty;
                            }
                        }
                    }
                }
                return obj;
            case 16:
                C6Xc c6Xc = (C6Xc) this.A00;
                C135566Xe c135566Xe = c6Xc.A03;
                synchronized (c135566Xe) {
                    Iterator it = c135566Xe.A0D.keySet().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        String strA03 = C135566Xe.A03(c135566Xe, strA0h);
                        C24750yX.A0G(strA0h, 0);
                        c135566Xe.A08.get(strA0h);
                        c6Xc.A05(new C28042DJn(CKK.A05, strA0h, strA03, C17700kr.A00, null, 0, c6Xc.A02.now()));
                    }
                }
                return C0Es.A00;
            case 17:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC22361AkM.A1J(c1075453g);
                Timer timer = (Timer) AbstractC22352AkD.A0m(c1075453g);
                if (timer != null) {
                    timer.purge();
                }
                return C0Es.A00;
            case 18:
                C9OW c9ow = (C9OW) this.A00;
                C6Xc c6Xc2 = c9ow.A01;
                String strBLr = c9ow.A00.BLr();
                C24750yX.A0G(strBLr, 0);
                C135566Xe c135566Xe2 = c6Xc2.A03;
                synchronized (c135566Xe2) {
                    c184638mJ = (C184638mJ) c135566Xe2.A09.get(strBLr);
                }
                if (c184638mJ != null) {
                    return c184638mJ.A00;
                }
                return null;
            case 19:
                return C9OW.A06((C9OW) this.A00);
            case 20:
                return ((C144596p5) AbstractC165617oR.A0o(this.A00)).A00();
            case 21:
                quickPerformanceLoggerA01 = NNI.A01((NNI) this.A00);
                i2 = 896612552;
                str = "fetch_active_fb_accounts_end";
                quickPerformanceLoggerA01.markerPoint(i2, str);
                return C0Es.A00;
            case 22:
                quickPerformanceLoggerA01 = NNI.A01((NNI) this.A00);
                i2 = 896612552;
                str = "fetch_inactive_ig_accounts_end";
                quickPerformanceLoggerA01.markerPoint(i2, str);
                return C0Es.A00;
            case 23:
                quickPerformanceLoggerA01 = NNI.A01((NNI) this.A00);
                i2 = 896612552;
                str = "fetch_active_ig_accounts_end";
                quickPerformanceLoggerA01.markerPoint(i2, str);
                return C0Es.A00;
            case 24:
                quickPerformanceLoggerA01 = NNI.A01((NNI) this.A00);
                i2 = 896612552;
                str = "fetch_saved_fb_accounts_end";
                quickPerformanceLoggerA01.markerPoint(i2, str);
                return C0Es.A00;
            case 25:
                quickPerformanceLoggerA01 = NNI.A01((NNI) this.A00);
                i2 = 896612552;
                str = "fetch_saved_ig_accounts_end";
                quickPerformanceLoggerA01.markerPoint(i2, str);
                return C0Es.A00;
            case 26:
                return C273318u.A01(AbstractC22353AkE.A0C(this.A00), 99528);
            case 27:
                return C27791Ba.A00(AbstractC22353AkE.A0C(this.A00), 65621);
            case 28:
            case 29:
                LithoView lithoView = ((B3V) this.A00).A00;
                if (lithoView == null) {
                    C24750yX.A0O("lithoView");
                    throw C0RU.createAndThrow();
                }
                C26u c26uA0Q = AbstractC22353AkE.A0Q(lithoView.A0A, 0);
                c26uA0Q.A2V();
                AbstractC165617oR.A1A(c26uA0Q);
                c26uA0Q.A2P(null);
                c26uA0Q.A15(0);
                lithoView.A10(c26uA0Q.A00);
                return C0Es.A00;
            case 30:
                new CommunityChatInfoBottomSheetFragment().A0x(((EDp) this.A00).A00.mFragmentManager, "CommunityChatInfoBottomSheetFragment");
                return C0Es.A00;
            case 31:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 32:
            case 36:
                i = 66203;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((EW0) this.A00).Bqr();
                return C0Es.A00;
            case 34:
                return new C34990Gii((EW0) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 99830;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((EW1) this.A00).Bqr();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C34992Gik((EW1) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 99831;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c137236bs = (C137236bs) this.A00;
                WriteWithAiUndoLoggingEvent writeWithAiUndoLoggingEvent = new WriteWithAiUndoLoggingEvent();
                writeWithAiUndoLoggingEvent.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, writeWithAiUndoLoggingEvent);
                writeWithAiLoggingEvent = WriteWithAiUndoEditEvent.A00;
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c137236bs = (C137236bs) this.A00;
                WriteWithAiUndoLoggingEvent writeWithAiUndoLoggingEvent2 = new WriteWithAiUndoLoggingEvent();
                writeWithAiUndoLoggingEvent2.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                writeWithAiLoggingEvent = writeWithAiUndoLoggingEvent2;
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c137236bs = (C137236bs) this.A00;
                writeWithAiLoggingEvent = new AiVoiceHybridComposerPauseVoiceEvent();
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 46:
                c137236bs = (C137236bs) this.A00;
                writeWithAiLoggingEvent = new AiVoiceComposerEntryImpressionEvent();
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case 44:
            case 47:
                c137236bs = (C137236bs) this.A00;
                writeWithAiLoggingEvent = new AiVoiceComposerEntryClickEvent();
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                c137236bs = (C137236bs) this.A00;
                writeWithAiLoggingEvent = AbstractC26581Cg6.A00(CKZ.A06, null);
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
            case 49:
                c137236bs = (C137236bs) this.A00;
                writeWithAiLoggingEvent = new WriteWithAiLoggingEvent(C70z.A02);
                AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
                return C0Es.A00;
        }
    }
}
