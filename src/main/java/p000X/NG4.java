package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NG4 {
    public String A01;
    public Map A04;
    public final C0M4 A05 = C271818c.A00(115087);
    public final C0M4 A07 = AbstractC36436HSr.A0Y();
    public C118825ig A00 = null;
    public final C0M4 A06 = C271918d.A00(131683);
    public String A02 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    public String A03 = C18O.A0e();

    public static void A00(GraphQlCallInput graphQlCallInput, C0M4 c0m4, C0M4 c0m42, String str) {
        graphQlCallInput.A06(((C84883x4) c0m4.get()).A00(), "nt_context");
        graphQlCallInput.A0A("trigger_session_id", ((NG4) c0m42.get()).A03);
        graphQlCallInput.A0A("trigger_event_type", str);
    }

    public void A01(EnumC46650MKc enumC46650MKc) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A07), "ufix_ixt_trigger");
        if (c62112rgA0A.isSampled()) {
            C45104LOv c45104LOv = new C45104LOv();
            c45104LOv.A07("session_id", this.A03);
            c45104LOv.A01(enumC46650MKc, "event_step");
            c45104LOv.A01(EnumC32511FNn.IXT, AbstractC93724aA.A00(149));
            c45104LOv.A07("entity_id", this.A01);
            C45105LOw c45105LOw = new C45105LOw();
            c45105LOw.A09("input", this.A04);
            c45105LOw.A07("type", this.A02);
            c62112rgA0A.A7h(c45104LOv, "core");
            c62112rgA0A.A7h(c45105LOw, "ixt_trigger");
            c62112rgA0A.Beo();
        }
    }

    public void A02(Throwable th) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A07), "ixt_trigger_reliability_error");
        if (c62112rgA0A.isSampled()) {
            String message = th.getMessage() != null ? th.getMessage() : th.toString();
            c62112rgA0A.A7f("ixt_session_id", this.A03);
            c62112rgA0A.A7f("ixt_trigger_event_type", this.A02);
            c62112rgA0A.A7f("error_message", message);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                C18N.A1L(stackTraceElement, arrayListA0t);
            }
            c62112rgA0A.A7u("error_stack_trace", arrayListA0t);
            c62112rgA0A.Beo();
        }
    }
}
