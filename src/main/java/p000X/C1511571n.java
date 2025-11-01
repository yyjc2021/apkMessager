package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.71n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1511571n implements TextWatcher {
    public ScheduledFuture A00;
    public long A01;
    public final long A02;
    public final C0M4 A03;
    public final C877146l A04;
    public final C146906tL A05;
    public final Runnable A06;
    public final String A07;
    public final ScheduledExecutorService A08;
    public final boolean A09;

    public C1511571n(C0M4 c0m4, C877146l c877146l, C146906tL c146906tL, String str, ScheduledExecutorService scheduledExecutorService, long j, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(scheduledExecutorService, 5);
        this.A07 = str;
        this.A04 = c877146l;
        this.A03 = c0m4;
        this.A01 = 0L;
        this.A08 = scheduledExecutorService;
        this.A09 = z;
        this.A02 = j;
        this.A05 = c146906tL;
        this.A06 = new RunnableC1511671o(c877146l, str, true);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (C24750yX.areEqual(this.A05.A00, true)) {
            return;
        }
        ScheduledFuture scheduledFuture = this.A00;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A00 = null;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.A08;
        C877146l c877146l = this.A04;
        String str = this.A07;
        RunnableC1511671o runnableC1511671o = new RunnableC1511671o(c877146l, str, false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.A00 = scheduledExecutorService.schedule(runnableC1511671o, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, timeUnit);
        if (!this.A09) {
            c877146l.A0J(str, true);
            return;
        }
        long jNow = ((C0Js) this.A03.get()).now();
        if (jNow - this.A01 > this.A02) {
            this.A01 = jNow;
            scheduledExecutorService.schedule(this.A06, 0L, timeUnit);
        }
    }
}
