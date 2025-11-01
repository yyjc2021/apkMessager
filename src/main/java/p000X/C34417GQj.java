package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.GQj */
/* loaded from: classes7.dex */
public final class C34417GQj {
    public static final C118595iC A01 = (C118595iC) C272118f.A01(68360);
    public FbUserSession A00;

    public static long A00(C62112rg c62112rg, ThreadKey threadKey, Long l) {
        c62112rg.A6X("responsible_id", l);
        c62112rg.A6X("thread_id", Long.valueOf(threadKey.A01));
        return threadKey.A12() ? 15L : 0L;
    }

    public static Long A01(ThreadKey threadKey) {
        if (ThreadKey.A0e(threadKey)) {
            return Long.valueOf(threadKey.A02);
        }
        return null;
    }

    public final void A02(FOB fob, C2KN c2kn, ThreadKey threadKey) {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FOA.IMPRESSION, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(c2kn, "trigger");
            AbstractC34393GLu.A02(fob, c62112rgA0A, fbUserSession);
            c62112rgA0A.A6X("thread_type_int", Long.valueOf(A00(c62112rgA0A, threadKey, A01(threadKey))));
            c62112rgA0A.Beo();
        }
    }

    public final void A03(FOB fob, ThreadKey threadKey) {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FOA.DISMISS, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C2KN.A0W, "trigger");
            AbstractC34393GLu.A02(fob, c62112rgA0A, fbUserSession);
            c62112rgA0A.A6X("thread_type_int", Long.valueOf(A00(c62112rgA0A, threadKey, A01(threadKey))));
            c62112rgA0A.Beo();
        }
    }

    public final void A04(FOB fob, ThreadKey threadKey) {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FOA.SEND_FOR_AI_REVIEW_CLICK, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C2KN.A0W, "trigger");
            AbstractC34393GLu.A02(fob, c62112rgA0A, fbUserSession);
            c62112rgA0A.A6X("thread_type_int", Long.valueOf(A00(c62112rgA0A, threadKey, A01(threadKey))));
            c62112rgA0A.Beo();
        }
    }

    public final void A05(FOB fob, ThreadKey threadKey) {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FOA.VIEW_SETTINGS_CLICK, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C2KN.A0W, "trigger");
            AbstractC34393GLu.A02(fob, c62112rgA0A, fbUserSession);
            c62112rgA0A.A6X("thread_type_int", Long.valueOf(A00(c62112rgA0A, threadKey, A01(threadKey))));
            c62112rgA0A.Beo();
        }
    }
}
