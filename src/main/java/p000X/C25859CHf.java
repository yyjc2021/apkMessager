package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.litho.LithoView;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.CHf */
/* loaded from: classes6.dex */
public final class C25859CHf extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "VoiceCardFragment";
    public C22606AoP A00;
    public InterfaceC880948m A01;
    public InterfaceC880948m A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final C27478Cvn A06;
    public final C27479Cvo A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public C25859CHf() {
        Integer num = C0RG.A0C;
        this.A08 = AnonymousClass016.A00(num, new C43745KkT(this, 35));
        this.A09 = AnonymousClass016.A00(num, new C43745KkT(this, 38));
        this.A06 = new C27478Cvn();
        this.A04 = true;
        C29101DnA c29101DnA = new C29101DnA(this, 1);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C43745KkT(new C43745KkT(this, 41), 42));
        this.A0A = AbstractC22352AkD.A0C(new C43745KkT(c0k4A00, 43), c29101DnA, new C43763Kkl(42, null, c0k4A00), AbstractC93734aB.A1G(C23154Ay6.class));
        this.A07 = new C27479Cvo();
    }

    public static C22606AoP A01(C0K4 c0k4) {
        return (C22606AoP) ((C23154Ay6) c0k4.getValue()).A0X.getValue();
    }

    private void A02() {
        Object value;
        C23154Ay6 c23154Ay6A0l = AbstractC22355AkG.A0l(this);
        long j = C28545DcZ.A00(this).A00;
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 75);
        C0WC c0wc = c23154Ay6A0l.A0V;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, C23154Ay6.A00(this, c23154Ay6A0l, c22433AlXA0v, j, false), null, null, null, null, null, null, 0, -17, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
    }

    public static final void A03(C25859CHf c25859CHf) {
        C43745KkT c43745KkT = new C43745KkT(c25859CHf, 39);
        C28544DcY c28544DcY = new C28544DcY();
        c28544DcY.A00 = c43745KkT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextRequireContext = c25859CHf.requireContext();
        AnonymousClass473 anonymousClass473 = ((C28545DcZ) c25859CHf.A07()).A01.A00;
        C49952O5p c49952O5p = new C49952O5p(1.0f, false);
        LFq lFq = LFq.A04;
        C0K4 c0k4 = c25859CHf.A08;
        EnumC39955Ixc enumC39955Ixc = ((C41781JnR) c0k4.getValue()).A07;
        int i = ((C41781JnR) c0k4.getValue()).A01;
        Integer num = ((C41781JnR) c0k4.getValue()).A08;
        LEA lea = LEA.A04;
        CdsBottomSheetTopSpan.C0493Dp c0493Dp = new CdsBottomSheetTopSpan.C0493Dp();
        c0493Dp.A00 = 16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = ((C41781JnR) c0k4.getValue()).A05;
        Integer numValueOf = Integer.valueOf(i);
        AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A00(null, null, null, cdsBottomSheetDimmingBehaviour, c0493Dp, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, c49952O5p, null, enumC39955Ixc, null, null, Float.valueOf(16.0f), null, numValueOf, num, true, true, false), c28544DcY, anonymousClass473, C29664DwJ.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C25859CHf c25859CHf, boolean z) {
        if (c25859CHf.isAdded()) {
            c25859CHf.A03 = false;
            C0K4 c0k4 = c25859CHf.A0A;
            C0WC c0wc = ((C23154Ay6) c0k4.getValue()).A0V;
            if (((C22606AoP) c0wc.getValue()).A0X == z) {
                if (A01(c0k4).A0B != C28545DcZ.A00(c25859CHf).A02) {
                }
                Function1 function1A01 = C28545DcZ.A01(c25859CHf);
                String str = !z ? "allow" : "deny";
                CI8 ci8 = new CI8();
                ci8.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25875CHv.A00(ci8, function1A01);
            }
            c0wc.D60(C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) c0wc.getValue(), null, null, null, null, null, null, null, null, null, null, 0, -4194305, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, z, false, false, false, false));
            C23154Ay6 c23154Ay6 = (C23154Ay6) c0k4.getValue();
            if (z) {
                c23154Ay6.A08(C28545DcZ.A00(c25859CHf).A02);
                c25859CHf.A0G(false);
            } else {
                c23154Ay6.A08(CK0.A05);
                C23154Ay6 c23154Ay62 = (C23154Ay6) c0k4.getValue();
                c25859CHf.A07();
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c25859CHf, 74);
                c25859CHf.A07();
                c23154Ay62.A07(c25859CHf, c22433AlXA0v);
            }
            Function1 function1A012 = C28545DcZ.A01(c25859CHf);
            if (!z) {
            }
            CI8 ci82 = new CI8();
            ci82.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25875CHv.A00(ci82, function1A012);
        }
    }

    @Override // p000X.AbstractC37438Hqe
    public String A0A() {
        return "VoiceCardLauncher";
    }

    public void A0D() {
        C27479Cvo c27479Cvo = this.A07;
        QuickPerformanceLogger quickPerformanceLogger = c27479Cvo.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(894512288, "on_stop");
        }
        c27479Cvo.A00((short) 4);
        AbstractC22355AkG.A0l(this).A05();
    }

    public void A0E() {
        C0K4 c0k4 = this.A0A;
        if (!A01(c0k4).A0X) {
            AbstractC42681u7.A02(null, null, new C43329KdW(this, null, 34), AbstractC22355AkG.A0E(this), 3);
        } else {
            if (D1J.A01(A01(c0k4).A08)) {
                return;
            }
            A0G(true);
            A0F(CK0.A05);
        }
    }

    public void A0F(CK0 ck0) {
        AbstractC22355AkG.A0l(this).A08(ck0);
    }

    public void A0G(boolean z) {
        String strA00;
        this.A04 = true;
        QuickPerformanceLogger quickPerformanceLogger = this.A07.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(894512288, "connect");
        }
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        C23154Ay6 c23154Ay6A0l = AbstractC22355AkG.A0l(this);
        long j = C28545DcZ.A00(this).A00;
        String strA0i = C18P.A0i();
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 76);
        boolean z2 = C28545DcZ.A00(this).A0N;
        String str = C28545DcZ.A00(this).A0D;
        String str2 = C28545DcZ.A00(this).A0E;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = C28545DcZ.A00(this).A0F;
        String str4 = C28545DcZ.A00(this).A0C;
        String str5 = C28545DcZ.A00(this).A0A;
        String str6 = C28545DcZ.A00(this).A07;
        String str7 = C28545DcZ.A00(this).A08;
        Boolean bool = C28545DcZ.A00(this).A04;
        if (bool == null) {
            strA00 = null;
        } else if (bool.equals(true)) {
            strA00 = "meta_ai_voice_autostart";
        } else {
            if (!bool.equals(C18N.A0g())) {
                throw C18N.A16();
            }
            strA00 = AbstractC93724aA.A00(93);
        }
        C23154Ay6.A02(this, C28545DcZ.A00(this).A01, new BRT(C28545DcZ.A00(this).A01, C28545DcZ.A00(this).A04, str2, null, null, str3, str4, strA00, str5, str6, str7, null, null, null, 1, false), c23154Ay6A0l, null, null, Long.valueOf(jNow), strA0i, str, C28545DcZ.A00(this).A05, c22433AlXA0v, j, z2, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0H(boolean z) {
        boolean z2;
        boolean zA0I = A0I(z);
        C0K4 c0k4 = this.A0A;
        ((C23154Ay6) c0k4.getValue()).A0d = zA0I;
        if (!zA0I || this.A03) {
            return false;
        }
        A02();
        if (!(A01(c0k4).A08 instanceof C25864CHk)) {
            z2 = A01(c0k4).A08 instanceof C25865CHl ? false : true;
        }
        this.A04 = z2;
        A0D();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0I(boolean z) {
        boolean z2;
        FragmentActivity activity;
        A09();
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(this).A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            z2 = !metaAiRsysSdkRealTimeSession.A0L;
        }
        return (z || z2) && ((activity = getActivity()) == null || !activity.isChangingConfigurations());
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(561599556);
        if (bundle != null) {
            Bundle bundle2 = this.mArguments;
            if (bundle2 == null) {
                setArguments(bundle);
            } else {
                bundle2.putAll(bundle);
            }
        }
        super.onCreate(bundle);
        C0DX.A08(-1966157479, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1617301248);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A08;
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(requireContext(), ((C41781JnR) c0k4.getValue()).A07, ((C28545DcZ) A07()).A00, A09(), new C43745KkT(this, 40)), ((C41781JnR) c0k4.getValue()).A07);
        C0DX.A08(1105864041, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        boolean z;
        int iA02 = C0DX.A02(680094711);
        if (this.A05) {
            if (AbstractC22355AkG.A0l(this).A0d) {
                A0D();
                z = false;
            } else {
                z = true;
            }
            FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = TUi.A00(((C28545DcZ) A07()).A01.A00);
            if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                fOAMessagingAiVoiceLoggerA00.markerPointVoiceSheetDidDisappear();
            }
            Function1 function1A01 = C28545DcZ.A01(this);
            CI6 ci6 = new CI6();
            ci6.A00 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25875CHv.A00(ci6, function1A01);
        }
        InterfaceC880948m interfaceC880948m = this.A02;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        InterfaceC880948m interfaceC880948m2 = this.A01;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        super.onDestroy();
        C0DX.A08(1419919730, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i;
        int iA02 = C0DX.A02(-1920770231);
        super.onPause();
        if (C28545DcZ.A00(this).A0H) {
            i = -1189308382;
        } else {
            A0H(C28545DcZ.A00(this).A0I);
            if (((C22606AoP) AbstractC22355AkG.A0l(this).A0X.getValue()).A0B == CK0.A05) {
                A0F(CK0.A03);
            }
            i = 398769887;
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C0K4 c0k4 = this.A0A;
        C23154Ay6 c23154Ay6 = (C23154Ay6) c0k4.getValue();
        A09();
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(67782);
        c23154Ay6.A0g = C40501pk.A04(fbUserSessionA02) ? false : true;
        ((C23154Ay6) c0k4.getValue()).A08(C28545DcZ.A00(this).A02);
        C23154Ay6 c23154Ay62 = (C23154Ay6) c0k4.getValue();
        A09();
        FbUserSession fbUserSessionA022 = C1BN.A02();
        C272118f.A01(67782);
        c23154Ay62.A0h = C18N.A1X(C1CO.A0B(fbUserSessionA022, 0), 36323964353139747L) || C18N.A1X(C1CO.A03(), 72341950939471866L);
        if (this.A04) {
            A0G(false);
        } else {
            A02();
        }
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = TUi.A00(((C28545DcZ) A07()).A01.A00);
        if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
            fOAMessagingAiVoiceLoggerA00.markerPointVoiceSheetDidAppear();
        }
        C25875CHv.A00(CI9.A00, C28545DcZ.A01(this));
        this.A02 = AbstractC42681u7.A02(null, null, new C43329KdW(this, null, 38), AbstractC22355AkG.A0E(this), 3);
        this.A01 = AbstractC42681u7.A02(null, null, new C43329KdW(this, null, 40), AbstractC22355AkG.A0E(this), 3);
        A09();
        FbUserSession fbUserSessionA023 = C1BN.A02();
        C272118f.A01(67782);
        if (C18N.A1X(C1CO.A0B(fbUserSessionA023, 0), 36323964353008673L) || C18N.A1X(C1CO.A03(), 72341950940585989L)) {
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
            AbstractC42681u7.A02(null, null, new C36497HVq(CJF.A02, viewModelA0J, (InterfaceC09350Kg) null, 38), ViewModelKt.getViewModelScope(viewModelA0J), 3);
        }
    }
}
