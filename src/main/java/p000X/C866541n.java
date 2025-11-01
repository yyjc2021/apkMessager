package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.41n */
/* loaded from: classes3.dex */
public final class C866541n implements TextWatcher {
    public InterfaceC161457h9 A00;
    public final C273418w A02 = C273518x.A00(66918);
    public final List A03 = new ArrayList();
    public boolean A01 = true;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        if (this.A01) {
            C1BN.A0A();
            ((MessagingPerformanceLogger) C273418w.A0D(this.A02)).A0m("afterTextChanged_start");
        }
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((C4ZP) it.next()).A85(editable, this.A01);
        }
        if (this.A01) {
            C102184ps.A00(MessagingPerformanceLogger.A03((MessagingPerformanceLogger) C273418w.A0D(this.A02))).markerEnd(5505060, -599342816, (short) 2);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C180208df c180208df;
        ThreadKey threadKey;
        C2M9 c2m9;
        C24750yX.A0G(charSequence, 0);
        C1BN.A0A();
        if (this.A01) {
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(this.A02);
            InterfaceC161457h9 interfaceC161457h9 = this.A00;
            String string = (interfaceC161457h9 == null || (c180208df = ((C136696ax) interfaceC161457h9).A00.A0I) == null || (threadKey = c180208df.A01) == null || (c2m9 = threadKey.A06) == null) ? null : c2m9.toString();
            C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
            C102184ps.A00(c102184psA03).markerStart(5505060, -599342816);
            QuickPerformanceLogger quickPerformanceLoggerA00 = C102184ps.A00(c102184psA03);
            if (string == null || string.length() == 0) {
                string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            quickPerformanceLoggerA00.markerAnnotate(5505060, -599342816, "thread_type", string);
        }
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((C4ZP) it.next()).ABG(charSequence, i, i2, i3);
        }
        if (this.A01) {
            ((MessagingPerformanceLogger) C273418w.A0D(this.A02)).A0m("beforeTextChanged_end");
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        C1BN.A0A();
        if (this.A01) {
            C0M4 c0m4 = this.A02.A00;
            ((MessagingPerformanceLogger) c0m4.get()).A0m("TEXT_RENDERED");
            C102184ps.A00(MessagingPerformanceLogger.A03((MessagingPerformanceLogger) c0m4.get())).markerAnnotate(5505060, -599342816, "count", i3 - i2);
        }
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((C4ZP) it.next()).CZI(charSequence, i, i2, i3);
        }
        if (this.A01) {
            ((MessagingPerformanceLogger) C273418w.A0D(this.A02)).A0m("onTextChanged_end");
        }
    }
}
