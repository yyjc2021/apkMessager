package p000X;

import android.widget.Toast;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.6Tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134716Tt implements EAJ {
    public final InterfaceC187048r6 A00;
    public final InterfaceC164467mE A01;
    public final InterfaceC1519378y A02;

    public C134716Tt(InterfaceC187048r6 interfaceC187048r6, InterfaceC164467mE interfaceC164467mE, InterfaceC1519378y interfaceC1519378y) {
        this.A00 = interfaceC187048r6;
        this.A01 = interfaceC164467mE;
        this.A02 = interfaceC1519378y;
    }

    @Override // p000X.EAJ
    public InterfaceC187048r6 BJM() {
        return this.A00;
    }

    @Override // p000X.EAJ
    public void Csp(int i) {
        Toast.makeText(this.A01.getContext(), i, 0).show();
        C60U c60uAiQ = this.A02.AiQ();
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c60uAiQ.A06.A01(ThreadThemeInfo.class);
        ThreadSummary threadSummary = c60uAiQ.A03;
        ThreadCustomization threadCustomization = c60uAiQ.A02;
        if (threadCustomization == null || threadThemeInfo == null || threadSummary == null) {
            return;
        }
        this.A00.CyA(threadSummary.A0i, threadCustomization, threadThemeInfo);
    }

    @Override // p000X.EAJ
    public void Cy7(ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo) {
        this.A00.Cy9(threadCustomization, threadThemeInfo);
    }
}
