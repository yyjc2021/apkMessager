package p000X;

import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.DLp */
/* loaded from: classes6.dex */
public final class C28095DLp implements InterfaceC36341HOq {
    public final /* synthetic */ ThreadCustomization A00;
    public final /* synthetic */ C60U A01;
    public final /* synthetic */ C6UL A02;

    public C28095DLp(ThreadCustomization threadCustomization, C60U c60u, C6UL c6ul) {
        this.A01 = c60u;
        this.A02 = c6ul;
        this.A00 = threadCustomization;
    }

    @Override // p000X.InterfaceC36341HOq
    public void C4G() {
        C18960nH.A0F("HotEmojiLikeHandlerImpl", "failed to save emoji");
        this.A02.A01.Csp(2132027089);
    }

    @Override // p000X.InterfaceC36341HOq
    public void onSuccess() {
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A01.A06.A01(ThreadThemeInfo.class);
        EAJ eaj = this.A02.A01;
        ThreadCustomization threadCustomization = this.A00;
        if (threadThemeInfo == null) {
            C56762gV c56762gV = InterfaceC56752gU.A00;
            threadThemeInfo = C56762gV.A00;
        }
        eaj.Cy7(threadCustomization, threadThemeInfo);
    }
}
