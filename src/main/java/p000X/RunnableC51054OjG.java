package p000X;

/* renamed from: X.OjG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51054OjG implements Runnable {
    public static final String __redex_internal_original_name = "AnimationBackendDelegateWithInactivityCheck$1";
    public final /* synthetic */ C50907Ogn A00;

    public RunnableC51054OjG(C50907Ogn c50907Ogn) {
        this.A00 = c50907Ogn;
    }

    @Override // java.lang.Runnable
    public void run() {
        C50907Ogn c50907Ogn = this.A00;
        synchronized (c50907Ogn) {
            c50907Ogn.A05 = false;
            if (c50907Ogn.A01.now() - c50907Ogn.A00 > 2000) {
                C50909Ogp c50909Ogp = c50907Ogn.A02;
                if (c50909Ogp != null) {
                    if (c50909Ogp.A0N) {
                        InterfaceC55931Rsh interfaceC55931Rsh = c50909Ogp.A0B;
                        if (interfaceC55931Rsh != null) {
                            interfaceC55931Rsh.onStop();
                        }
                    } else {
                        c50909Ogp.clear();
                    }
                    C7n7 c7n7 = c50909Ogp.A0F;
                    if (c7n7 != null) {
                        C1075053c.A01().Cmq(c7n7);
                    }
                    c50909Ogp.A0F = null;
                }
            } else {
                C50907Ogn.A00(c50907Ogn);
            }
        }
    }
}
