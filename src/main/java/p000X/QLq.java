package p000X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QLq {
    public final synchronized QXV A00(Context context) {
        QXV qxv;
        C24750yX.A0G(context, 0);
        qxv = QXV.A0G;
        if (qxv == null) {
            qxv = new QXV();
            qxv.A04 = new C96224f2(C0RG.A01, AbstractC93724aA.A00(949));
            qxv.A0A = AbstractC50863Ofy.A19(C18N.A10());
            qxv.A08 = AbstractC50863Ofy.A19(AnonymousClass001.A0t());
            qxv.A0B = AbstractC50863Ofy.A19(0);
            Double dValueOf = Double.valueOf(0.0d);
            qxv.A0C = AbstractC50863Ofy.A19(dValueOf);
            qxv.A0F = AbstractC50863Ofy.A19(dValueOf);
            qxv.A02 = new QWY();
            qxv.A03 = new QWZ();
            qxv.A0D = AbstractC50863Ofy.A19(dValueOf);
            qxv.A0E = AbstractC50863Ofy.A19(dValueOf);
            C52328Pkj c52328Pkj = new C52328Pkj();
            c52328Pkj.A00 = new AtomicLong(Double.doubleToRawLongBits(0.0d));
            qxv.A01 = c52328Pkj;
            qxv.A07 = AbstractC50863Ofy.A19(null);
            qxv.A09 = AbstractC50863Ofy.A19(AnonymousClass001.A0t());
            qxv.A06 = AbstractC16250gj.A1H(EnumC96304fB.A07, EnumC96304fB.A09, EnumC96304fB.A06, EnumC96304fB.A0A, EnumC96304fB.A08, EnumC96304fB.A0D, EnumC96304fB.A0U);
            qxv.A00 = C16320gt.A01(C18N.A0D()).A4y ? (C4C8) AbstractC272018e.A05(16425) : new C24Q(AnonymousClass001.A0A(AbstractC50864Ofz.A0V("spf_signal_listener_handler_thread")));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QXV.A0G = qxv;
        }
        return qxv;
    }
}
