package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes6.dex */
public final class Cxj {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(Integer num, short s) {
        if (s != 2 && num != null) {
            C273418w.A0C(this.A00).markerAnnotate(231287744, TraceFieldType.ErrorCode, num.intValue());
        }
        C273418w.A0C(this.A00).markerEnd(231287744, s);
    }

    public final void A01(String str) {
        C0M4 c0m4 = this.A00.A00;
        C18N.A0W(c0m4).markerStart(231291490);
        C18N.A0W(c0m4).markerAnnotate(231291490, "target_user_id", str);
    }
}
