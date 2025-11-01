package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TUy {
    public C22A A00;
    public C58416TEh A01;
    public TDC A02;
    public C57179Si1 A03;
    public QuickPerformanceLogger A04;
    public Executor A05;
    public Executor A06;
    public Function0 hardTimeoutInSecondsForLogin;
    public Function0 hardTimeoutInSecondsForRegister;
    public Function0 isLoginHighPriorityEnabled;
    public Function0 isLoginLongLivedRetryEnabled;
    public Function0 isRegisterHighPriorityEnabled;
    public Function0 isRegisterLongLivedRetryEnabled;

    public static THN A00(TUy tUy, int i) {
        QuickPerformanceLogger quickPerformanceLogger = tUy.A04;
        C24750yX.A0G(quickPerformanceLogger, i);
        int andIncrement = THN.A03.getAndIncrement();
        THN thn = new THN();
        thn.A02 = quickPerformanceLogger;
        thn.A01 = andIncrement;
        thn.A00 = 1021649468;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        quickPerformanceLogger.markerStartWithCancelPolicy(1021649468, false, andIncrement, -1L, TimeUnit.NANOSECONDS);
        return thn;
    }

    public static final TFr A01(TFr tFr) {
        Number number;
        EnumC56750SUk enumC56750SUk = tFr.A00;
        EnumC56750SUk enumC56750SUk2 = (enumC56750SUk == null || (number = enumC56750SUk.value) == null || number.intValue() < 11) ? enumC56750SUk : EnumC56750SUk.A0A;
        Boolean bool = tFr.A01;
        Number number2 = tFr.A02;
        Number number3 = tFr.A03;
        if (C18O.A1Y(bool, false) && (enumC56750SUk == null || enumC56750SUk == EnumC56750SUk.A0G)) {
            enumC56750SUk2 = EnumC56750SUk.A0A;
        }
        return new TFr(enumC56750SUk2, bool, number2, number3);
    }

    public static final SkN A02(SkN skN) {
        Number number;
        EnumC56750SUk enumC56750SUk = skN.A00;
        EnumC56750SUk enumC56750SUk2 = (enumC56750SUk == null || (number = enumC56750SUk.value) == null || number.intValue() < 11) ? enumC56750SUk : EnumC56750SUk.A0A;
        Boolean bool = skN.A01;
        if (C18O.A1Y(bool, false) && (enumC56750SUk == null || enumC56750SUk == EnumC56750SUk.A0G)) {
            enumC56750SUk2 = EnumC56750SUk.A0A;
        }
        SkN skN2 = new SkN();
        skN2.A00 = enumC56750SUk2;
        skN2.A01 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return skN2;
    }

    public static final C22I A03(TUy tUy, CL3 cl3, String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, str, cl3);
        C58416TEh c58416TEh = tUy.A01;
        int iA00 = C58416TEh.A00(c58416TEh, cl3, 178991798);
        THN thnA00 = A00(tUy, zA0Q ? 1 : 0);
        String strA0X = AnonymousClass001.A0X(tUy.A05);
        C24750yX.A0C(strA0X);
        thnA00.A02.markerAnnotate(thnA00.A00, thnA00.A01, "executor_priority_type", strA0X);
        C22I c22iA00 = C22I.A00();
        c58416TEh.A00.markerAnnotate(178991798, iA00, "transportType", "GRAPHQL");
        thnA00.A02.markerAnnotate(thnA00.A00, thnA00.A01, TraceFieldType.TransportType, "GRAPHQL");
        C22A c22a = tUy.A00;
        boolean z = c22a.A07;
        boolean z2 = c22a.A08;
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            C22388Ako c22388Ako = new C22388Ako(c22iA002, zA0Q ? 1 : 0);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388Ako);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C22463Am3(c22c, mailboxFutureImplA06, 19));
        } else {
            C22B.A04(c22iA002);
        }
        c22iA002.A04(new C58827TdL(thnA00, tUy, c22iA00, str, str2, iA00, z, z2));
        return c22iA00;
    }

    public static final C22I A04(TUy tUy, CL3 cl3, String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, str, cl3);
        C58416TEh c58416TEh = tUy.A01;
        int iA00 = C58416TEh.A00(c58416TEh, cl3, 178986062);
        QuickPerformanceLogger quickPerformanceLogger = tUy.A04;
        C24750yX.A0G(quickPerformanceLogger, zA0Q ? 1 : 0);
        int andIncrement = THA.A03.getAndIncrement();
        THA tha = new THA();
        tha.A02 = quickPerformanceLogger;
        tha.A01 = andIncrement;
        tha.A00 = 1021652080;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        quickPerformanceLogger.markerStartWithCancelPolicy(1021652080, false, andIncrement, -1L, TimeUnit.NANOSECONDS);
        String strA0X = AnonymousClass001.A0X(tUy.A06);
        C24750yX.A0C(strA0X);
        tha.A02.markerAnnotate(tha.A00, tha.A01, "executor_priority_type", strA0X);
        C22I c22iA00 = C22I.A00();
        C22A c22a = tUy.A00;
        boolean z = c22a.A07;
        boolean z2 = c22a.A08;
        c58416TEh.A00.markerAnnotate(178986062, iA00, "transportType", "GRAPHQL");
        tha.A02.markerAnnotate(tha.A00, tha.A01, TraceFieldType.TransportType, "GRAPHQL");
        C57179Si1 c57179Si1 = tUy.A03;
        c57179Si1.A04 = AbstractC165627oS.A1a(tUy.isRegisterHighPriorityEnabled);
        c57179Si1.A05 = AbstractC165627oS.A1a(tUy.isRegisterLongLivedRetryEnabled);
        c57179Si1.A00 = AnonymousClass001.A01(tUy.hardTimeoutInSecondsForRegister.invoke());
        C22I c22iA002 = C22I.A00();
        C57178Si0 c57178Si0 = c57179Si1.A02.A00;
        c57178Si0.A04 = c57179Si1.A04;
        c57178Si0.A05 = c57179Si1.A05;
        c57178Si0.A00 = c57179Si1.A00;
        C57102Sdt c57102SdtA00 = AbstractC57441SnL.A00(str);
        if (c57102SdtA00 == null) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
            int i = tha.A00;
            int i2 = tha.A01;
            lightweightQuickPerformanceLogger.markerPoint(i, i2, "pin_normalization_failed");
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "pin_normalization_error", "PIN normalization failed");
            AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "PIN normalization failed", i, i2);
            EnumC56750SUk enumC56750SUk = EnumC56750SUk.A0J;
            SkN skN = new SkN();
            skN.A00 = enumC56750SUk;
            skN.A01 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22iA002.A05(skN);
        } else {
            tha.A02.markerPoint(tha.A00, tha.A01, "pin_normalization_success");
            C22A c22a2 = c57179Si1.A01;
            C22B.A01(c22a2.A00, EnumC25951CKx.A02, CLS.A08, c22a2.A02, null, c22a2.A03.getAndIncrement()).A04(new C58826TdK(tha, c57102SdtA00, c57179Si1, c22iA002, str2, z, z2));
        }
        c22iA002.A04(new C58824TdI(iA00, zA0Q ? 1 : 0, tha, tUy, c22iA00));
        return c22iA00;
    }

    public static final C22I A05(TUy tUy, String str, String str2) {
        C24750yX.A0G(str, 0);
        C22I c22iA00 = C22I.A00();
        EnumC56750SUk enumC56750SUk = EnumC56750SUk.A0A;
        SkV skV = new SkV();
        skV.A01 = null;
        skV.A00 = enumC56750SUk;
        skV.A03 = false;
        skV.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        THN thnA00 = A00(tUy, 1);
        String strA0X = AnonymousClass001.A0X(tUy.A05);
        C24750yX.A0C(strA0X);
        thnA00.A02.markerAnnotate(thnA00.A00, thnA00.A01, "executor_priority_type", strA0X);
        thnA00.A02.markerAnnotate(thnA00.A00, thnA00.A01, TraceFieldType.TransportType, "GRAPHQL");
        TDC tdc = tUy.A02;
        tdc.A03 = AbstractC165627oS.A1a(tUy.isLoginHighPriorityEnabled);
        tdc.A04 = AbstractC165627oS.A1a(tUy.isLoginLongLivedRetryEnabled);
        tdc.A00 = AnonymousClass001.A01(tUy.hardTimeoutInSecondsForLogin.invoke());
        boolean z = tUy.A00.A08;
        C22I c22iA002 = C22I.A00();
        C58564TSs c58564TSs = tdc.A02;
        IVestaServerRestoreProvider iVestaServerRestoreProvider = c58564TSs.A00;
        if (iVestaServerRestoreProvider instanceof C59135Tiw) {
            C59135Tiw c59135Tiw = (C59135Tiw) iVestaServerRestoreProvider;
            c59135Tiw.A04 = tdc.A03;
            c59135Tiw.A05 = tdc.A04;
            c59135Tiw.A00 = tdc.A00;
        }
        c58564TSs.A04(thnA00, new C58779TcX(tdc, c22iA002), str, str2, null, false, z);
        c22iA002.A04(new C58822TdG(0, thnA00, skV, c22iA00));
        return c22iA00;
    }

    public static final void A06(TUy tUy, EnumC56750SUk enumC56750SUk, C22I c22i, int i) {
        tUy.A01.A01(ECH.A0r(enumC56750SUk.value), null, null, i);
        c22i.A05(A01(new TFr(enumC56750SUk, C18N.A0g(), null, null)));
    }
}
