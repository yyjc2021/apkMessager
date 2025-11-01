package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class L9Y implements Callable, C0M5 {
    public String A00;
    public final C0Js A01;
    public final Callable A02;

    public L9Y(C0Js c0Js, Callable callable) {
        this.A02 = callable;
        this.A01 = c0Js;
        c0Js.now();
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        if (this.A01.now() < 0) {
            throw AnonymousClass001.A0P("Job has not been run yet");
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(C134806Uc.class.getSimpleName());
        String str = this.A00;
        if (str != null) {
            sbA0k.append(' ');
            sbA0k.append(str);
        }
        C02M.A05(C24750yX.A03(sbA0k), -1696658627);
        try {
            Object objCall = this.A02.call();
            C02M.A00(-1860826148);
            InterfaceC17310kC interfaceC17310kC = C18960nH.A01;
            return objCall;
        } catch (Throwable th) {
            C02M.A00(-980650908);
            InterfaceC17310kC interfaceC17310kC2 = C18960nH.A01;
            throw th;
        }
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this.A02;
    }
}
