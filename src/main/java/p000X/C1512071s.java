package p000X;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.composer.externalshare.event.ClearExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.SetExternalSharePreviewEvent;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.71s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1512071s implements TextWatcher {
    public Editable A00;
    public final int A01;
    public final C52B A02;
    public final C0M4 A03;
    public final FbUserSession A04;
    public final C137236bs A05;
    public final C146906tL A06;
    public final C146906tL A07;
    public final C146906tL A08;
    public final C146906tL A09;
    public final C146906tL A0A;
    public final C146906tL A0B;
    public final ScheduledExecutorService A0C;

    public C1512071s(FbUserSession fbUserSession, C52B c52b, C0M4 c0m4, C137236bs c137236bs, C146906tL c146906tL, C146906tL c146906tL2, C146906tL c146906tL3, C146906tL c146906tL4, C146906tL c146906tL5, C146906tL c146906tL6, ScheduledExecutorService scheduledExecutorService, int i) {
        C24750yX.A0G(scheduledExecutorService, 6);
        this.A04 = fbUserSession;
        this.A05 = c137236bs;
        this.A02 = c52b;
        this.A03 = c0m4;
        this.A01 = i;
        this.A0C = scheduledExecutorService;
        this.A06 = c146906tL;
        this.A09 = c146906tL2;
        this.A0A = c146906tL3;
        this.A08 = c146906tL4;
        this.A0B = c146906tL5;
        this.A07 = c146906tL6;
    }

    public static final SetExternalSharePreviewEvent A00(C7JN c7jn) {
        SetExternalSharePreviewEvent setExternalSharePreviewEvent = new SetExternalSharePreviewEvent();
        setExternalSharePreviewEvent.A00 = c7jn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return setExternalSharePreviewEvent;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null && editable.length() >= 5) {
            if (!C24750yX.areEqual(this.A0A.A00, true)) {
                String string = editable.toString();
                C0M4 c0m4 = this.A03;
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
                final int i = this.A01;
                C24750yX.A0G(string, 0);
                String strA00 = C52L.A00(quickPerformanceLogger, string, i);
                if (strA00 != null && strA00.length() != 0) {
                    String string2 = editable.toString();
                    C17700kr c17700kr = C17700kr.A00;
                    Integer num = C0RG.A00;
                    C24750yX.A0G(string2, 1);
                    C24750yX.A0G(c17700kr, 17);
                    C24750yX.A0G(num, 28);
                    if (C24750yX.areEqual(this.A07.A00, true)) {
                        C137236bs c137236bs = this.A05;
                        String string3 = c137236bs.A00.getResources().getString(2132035605);
                        String string4 = editable.toString();
                        Integer num2 = C0RG.A01;
                        C24750yX.A0G(num2, 27);
                        AbstractC167517se.A02(c137236bs, A00(new C7JN(null, null, null, null, null, null, null, null, null, num2, string2, string3, null, null, null, string4, null, null, null, null, null, null, null, null, c17700kr, null, null, false)));
                    }
                }
                this.A00 = editable;
                this.A09.A00 = true;
                this.A0B.A00 = false;
                C146906tL c146906tL = this.A07;
                if (!C24750yX.areEqual(c146906tL.A00, true)) {
                    c146906tL.A00 = Boolean.valueOf(C24750yX.areEqual(this.A06.A00, true) ? AbstractC93754aD.A1Z(C1CO.A08(), 36322641501637873L) : false);
                    ScheduledExecutorService scheduledExecutorService = this.A0C;
                    final String string5 = editable.toString();
                    final QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) c0m4.get();
                    Boolean bool = (Boolean) this.A08.A00;
                    final boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                    scheduledExecutorService.execute(new Runnable() { // from class: X.810
                        public static final String __redex_internal_original_name = "ExternalSharePreviewTextWatcher$createDoLinkPreviewRunnable$1";

                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            this.A02.A01(quickPerformanceLogger2, string5, i, zBooleanValue);
                        }
                    });
                    return;
                }
                String string6 = editable.toString();
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                C24750yX.A0G(string6, 0);
                String strA002 = C52L.A00(quickPerformanceLoggerA0V, string6, i);
                if (strA002 != null && strA002.length() != 0) {
                    return;
                }
            }
        }
        AbstractC167517se.A02(this.A05, ClearExternalSharePreviewEvent.A03);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C52B c52b = this.A02;
        long j = c52b.A00;
        if (j != 0) {
            c52b.A01 = SystemClock.uptimeMillis() - j >= 700;
        }
        c52b.A00 = SystemClock.uptimeMillis();
    }
}
