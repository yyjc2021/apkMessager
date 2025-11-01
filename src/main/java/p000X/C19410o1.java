package p000X;

import android.app.Activity;
import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.0o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19410o1 implements InterfaceC19400o0, InterfaceC19380ny {
    public C22730tr A00;

    @Override // p000X.InterfaceC19400o0
    public synchronized void Bw9(int i, boolean z) {
        C22730tr c22730tr = this.A00;
        if (c22730tr != null) {
            C22800u2 c22800u2 = c22730tr.A00;
            synchronized (c22800u2.A0M) {
                InterfaceC19380ny interfaceC19380ny = c22800u2.A08;
                if (interfaceC19380ny == null) {
                    C18960nH.A0F("lacrima", "AppStartModeBridge not initialized");
                } else {
                    Integer numAf2 = interfaceC19380ny.Af2();
                    c22800u2.A02 = numAf2;
                    if (numAf2 != C0RG.A01) {
                        if (numAf2 == C0RG.A0j || numAf2 == C0RG.A0N) {
                            interfaceC19380ny.CxN(null);
                        }
                        char cA00 = AbstractC19370nx.A00(c22800u2.A02);
                        C20430po c20430po = c22800u2.A00;
                        if (c20430po == null) {
                            C18960nH.A0F("lacrima", "AppStateLogFile not initialized.");
                        } else {
                            c20430po.A06(cA00);
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC19380ny
    public synchronized void CxN(C22730tr c22730tr) {
        if (c22730tr == null) {
            if (this.A00 != null) {
                BackgroundStartupDetector.listeners.remove(this);
            }
            c22730tr = null;
        } else if (this.A00 == null) {
            BackgroundStartupDetector.addListener(this);
        }
        this.A00 = c22730tr;
    }

    @Override // p000X.InterfaceC19380ny
    public Integer Af2() {
        int i = BackgroundStartupDetector._coldStartMode;
        if (i != 0) {
            if (i == 1) {
                return C0RG.A0N;
            }
            if (i == 2) {
                return C0RG.A0C;
            }
            if (i == 3) {
                return C0RG.A0j;
            }
            if (i == 4) {
                return C0RG.A0Y;
            }
        }
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC19380ny
    public boolean D81(Activity activity) {
        return !BackgroundStartupDetector.Companion.A07();
    }

    @Override // p000X.InterfaceC19400o0
    public void CA9(Boolean bool) {
    }
}
