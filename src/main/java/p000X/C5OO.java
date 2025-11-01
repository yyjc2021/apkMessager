package p000X;

import com.facebook.msys.mca.MailboxCallback;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5OO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OO implements MailboxCallback {
    public final int A00;
    public final int A01;
    public final C112135Ne A02;
    public final WeakReference A03;
    public final ExecutorService A04;

    public C5OO(C112235No c112235No, C112135Ne c112135Ne, ExecutorService executorService, int i, int i2) {
        this.A04 = executorService;
        this.A02 = c112135Ne;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = new WeakReference(c112235No);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        final C5OS c5os = (C5OS) obj;
        C24750yX.A0G(c5os, 0);
        this.A04.execute(new Runnable(this) { // from class: X.5OV
            public static final String __redex_internal_original_name = "MailboxThreadDataSource$ThreadViewObserverResultCallback$onCompletion$1";
            public final /* synthetic */ C5OO A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C5OS c5os2;
                C5OS c5os3 = c5os;
                C02M.A05(AbstractC10760Rg.A0R("MailboxThreadSource#onComplete_Runnable#run [result: ", ']', c5os3.hashCode()), -321600514);
                try {
                    C5OO c5oo = this.A00;
                    C112135Ne c112135Ne = c5oo.A02;
                    int i = c5oo.A00;
                    ((C112185Nj) c112135Ne.A04.A00.get()).A01(c5oo.A01, i, "tv_result_callback_onCompletion");
                    C112235No c112235No = (C112235No) c5oo.A03.get();
                    if (c112235No != null) {
                        synchronized (c112235No) {
                            c5os2 = c112235No.A02;
                            c112235No.A02 = c5os3;
                        }
                        if (c5os2 != null) {
                            c5os2.DGk();
                        }
                        C112135Ne c112135Ne2 = c112235No.A08;
                        C112225Nn c112225Nn = c112235No.A09;
                        int i2 = c112225Nn.A00;
                        ((C112185Nj) c112135Ne2.A04.A00.get()).A01(c112225Nn.A01, i2, "set_data_observer_callback");
                        if (c5os2 != null) {
                            ((C4CX) C273418w.A0D(c112235No.A06)).DFT(c5os2, "ThreadViewDataObserver");
                        }
                    } else {
                        C24750yX.A0F(c5os3.DGk());
                    }
                    C02M.A00(533292200);
                } catch (Throwable th) {
                    C02M.A00(-85935960);
                    throw th;
                }
            }
        });
    }
}
