package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.JqY */
/* loaded from: classes8.dex */
public final class C41853JqY {
    public InterfaceC12540aG A00;
    public String A01;
    public String A02;
    public boolean A03;

    public static final void A00(BT1 bt1, C41853JqY c41853JqY, ThreadKey threadKey, Long l, String str) {
        A02(c41853JqY, l, "VIDEO");
        C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, "received_visual_open");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("error_message", null);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
            c62112rgA0A.A7f("connection_quality", str);
            c62112rgA0A.A5q(null, "source_click_category");
            AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
            c62112rgA0A.A7f("media_type", "VIDEO");
            c62112rgA0A.A6X("position", null);
            c62112rgA0A.A6X(TraceFieldType.Duration, l);
            AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
            c62112rgA0A.A7f(AbstractC44809L6o.A00(2), bt1 != null ? bt1.A01 : null);
            c62112rgA0A.A7f("creation_interface", bt1 != null ? bt1.A00 : null);
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(C41853JqY c41853JqY, Integer num) {
        C24750yX.A0G(num, 0);
        C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, C18M.A00(2051));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("error_message", null);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
            c62112rgA0A.A7f("connection_quality", null);
            c62112rgA0A.A5q(num.intValue() != 0 ? C83W.SWIPE : C83W.CLICK, "source_click_category");
            AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
            c62112rgA0A.A7f("media_type", c41853JqY.A02);
            c62112rgA0A.A6X("position", null);
            c62112rgA0A.A6X(TraceFieldType.Duration, null);
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(C41853JqY c41853JqY, Long l, String str) {
        c41853JqY.A02 = str;
        if (!c41853JqY.A03) {
            c41853JqY.A03 = true;
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, C18M.A00(2053));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("error_message", null);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
            c62112rgA0A.A7f("connection_quality", null);
            c62112rgA0A.A5q(null, "source_click_category");
            AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
            c62112rgA0A.A7f("media_type", c41853JqY.A02);
            c62112rgA0A.A6X("position", null);
            c62112rgA0A.A6X(TraceFieldType.Duration, l);
            c62112rgA0A.Beo();
        }
    }
}
