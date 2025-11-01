package p000X;

import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NMI {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public final C273418w A01 = C273318u.A00(131137);

    public static final QuickPerformanceLogger A00(NMI nmi) {
        return C273418w.A0C(nmi.A00);
    }

    public static void A01(NMI nmi, Throwable th, int i, int i2) {
        A00(nmi).markerAnnotate(i, i2, "exception_message", th.getMessage());
    }

    public final void A02(long j, String str) {
        C273418w.A0C(this.A00).markerPoint(30545646, (int) (j % 1000000), str);
    }

    public final void A03(BugReport bugReport, Boolean bool, Throwable th, int i, boolean z) {
        EventBuilder eventBuilderMarkEventBuilder = C273418w.A0C(this.A00).markEventBuilder(30539800, z ? "persist_success" : "persist_fail");
        FN1 fn1 = bugReport.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        EventBuilder eventBuilderAnnotate = eventBuilderMarkEventBuilder.annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).annotate("bug_report_id", bugReport.A06).annotate("failure", AbstractC93754aD.A0s(th));
        if (z) {
            Boolean bool2 = true;
            eventBuilderAnnotate.annotate("is_file_exist", bool2.equals(bool)).annotate(AbstractC165597oP.A00(537), i);
        }
        eventBuilderAnnotate.report();
        int i2 = (int) (bugReport.A06 % 1000000);
        if (th != null) {
            A01(this, th, 30539783, i2);
        }
        C273418w.A0C(this.A00).markerEnd(30539783, i2, z ? (short) 2 : (short) 3);
    }

    public final void A04(FN1 fn1, String str, String str2, String str3, int i, int i2, boolean z) {
        AbstractC44814L6t.A1I(C273418w.A0C(this.A00).markEventBuilder(30539800, z ? AbstractC50862Ofx.A00(48) : AbstractC22351AkC.A00(196)).annotate("bug_report_id", str).annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).annotate("failure", str2).annotate("file_size", i).annotate("is_retry", AnonymousClass001.A1N(i2)).annotate("retry_index", i2), "server_bug_id", str3);
    }

    public final void A05(FN1 fn1, String str, Throwable th, long j, short s) {
        AbstractC44814L6t.A1I(C273418w.A0C(this.A00).markEventBuilder(30539800, AbstractC10760Rg.A0Z("generate_", C24750yX.A04(AbstractC065906w.A00(s)))).annotate("bug_report_id", j).annotate("client_server_join_key", str), Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
        int i = (int) (j % 1000000);
        if (th != null) {
            C273418w.A0C(this.A00).markerAnnotate(30545646, i, "exception_name", AnonymousClass001.A0Y(th));
            A01(this, th, 30545646, i);
        }
        C273418w.A0C(this.A00).markerEnd(30545646, i, s);
    }

    public final void A06(FN1 fn1, String str, Throwable th, boolean z, boolean z2) {
        EventBuilder eventBuilderAnnotate = C273418w.A0C(this.A00).markEventBuilder(30539800, z ? "finalize_success" : "finalize_fail").annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).annotate("bug_report_id", str).annotate("failure", AbstractC93754aD.A0s(th));
        String strValueOf = String.valueOf(z2);
        AbstractC44814L6t.A1I(eventBuilderAnnotate, "async_finalization", strValueOf);
        int iA00 = AbstractC47097McF.A00(str);
        if (th != null) {
            C273418w.A0C(this.A00).markerAnnotate(30539782, iA00, "exception_name", AnonymousClass001.A0Y(th));
            A01(this, th, 30539782, iA00);
        }
        C273418w.A0C(this.A00).markerAnnotate(30539782, iA00, "async_finalization", strValueOf);
        C273418w.A0C(this.A00).markerEnd(30539782, iA00, z ? (short) 2 : (short) 3);
    }

    public final void A07(String str, long j, String str2, String str3, boolean z) {
        AbstractC44814L6t.A1I(C273418w.A0C(this.A00).markEventBuilder(30539800, z ? "upload_attachment_success" : "upload_attachment_fail").annotate("file_name", str2).annotate("file_size", j).annotate("bug_report_id", str), "fail_reason", str3);
    }

    public final void A08(String str, String str2) {
        C24750yX.A0G(str, 0);
        C273418w.A0C(this.A00).markerPoint(30539777, AbstractC47097McF.A00(str), str2);
    }

    public final void A09(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C273418w.A0C(this.A00).markerAnnotate(30539777, AbstractC47097McF.A00(str), str2, str3);
    }

    public final void A0A(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        int iA00 = AbstractC47097McF.A00(str);
        C273418w.A0C(this.A00).markerAnnotate(30539777, iA00, "failure", str2);
        C273418w.A0C(this.A00).markerAnnotate(30539777, iA00, "fail_reason", str3);
        C273418w.A0C(this.A00).markerEnd(30539777, iA00, (short) 3);
    }

    public final void A0B(String str, String str2, Throwable th) {
        int iHashCode = AbstractC10760Rg.A0Z(str, str2).hashCode();
        C273418w.A0C(this.A00).markerAnnotate(30539778, iHashCode, "exception_name", AnonymousClass001.A0Y(th));
        A01(this, th, 30539778, iHashCode);
        C273418w.A0C(this.A00).markerAnnotate(30539778, iHashCode, AbstractC93724aA.A00(1134), AbstractC22810u3.A00(th));
        C273418w.A0C(this.A00).markerEnd(30539778, iHashCode, (short) 3);
    }

    public final void A0C(String str, String str2, Throwable th, long j) {
        short s;
        int iNextInt = ((Random) C273418w.A0D(this.A01)).nextInt();
        C273418w.A0C(this.A00).markerStart(30539780, iNextInt, j, TimeUnit.MILLISECONDS);
        C273418w.A0C(this.A00).markerAnnotate(30539780, iNextInt, "type", str2);
        C273418w.A0C(this.A00).markerAnnotate(30539780, iNextInt, "provider", str);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
        if (th == null) {
            s = 2;
        } else {
            quickPerformanceLoggerA0C.markerAnnotate(30539780, iNextInt, "exception_name", AnonymousClass001.A0Y(th));
            A01(this, th, 30539780, iNextInt);
            quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
            s = 3;
        }
        quickPerformanceLoggerA0C.markerEnd(30539780, iNextInt, s);
    }
}
