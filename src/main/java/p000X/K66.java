package p000X;

import java.util.Collections;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K66 implements InterfaceC55860RrE {
    public static final C53928Qj7 A01;
    public final C273418w A00 = C273318u.A00(16430);

    static {
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 3);
        C53928Qj7 c53928Qj7 = new C53928Qj7();
        c53928Qj7.A05 = "";
        c53928Qj7.A03 = "";
        c53928Qj7.A02 = num;
        c53928Qj7.A01 = -1L;
        c53928Qj7.A07 = null;
        c53928Qj7.A06 = null;
        c53928Qj7.A04 = null;
        c53928Qj7.A09 = null;
        c53928Qj7.A08 = null;
        c53928Qj7.A00 = 200;
        c53928Qj7.A0A = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53928Qj7;
    }

    @Override // p000X.InterfaceC55860RrE
    public void AE0(InterfaceC50405ORe interfaceC50405ORe) throws C52312PkR {
        C24750yX.A0G(interfaceC50405ORe, 0);
        if (!(interfaceC50405ORe instanceof K65)) {
            throw new C52312PkR(null, null, "Invalid task handle", Collections.emptyMap(), 0, 0L, false, false);
        }
        ((K65) interfaceC50405ORe).A00.cancel(false);
    }

    @Override // p000X.InterfaceC55860RrE
    public InterfaceC50405ORe DBu(C51316OqH c51316OqH, C44926LCt c44926LCt, InterfaceC55930Rsg interfaceC55930Rsg) {
        Future futureSubmit = ECH.A18(this.A00).submit(new CallableC36721Hc9(interfaceC55930Rsg, 4));
        AbstractC22357AkI.A1P(futureSubmit);
        K65 k65 = new K65();
        k65.A00 = futureSubmit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k65;
    }

    @Override // p000X.InterfaceC55860RrE
    public C53928Qj7 DLF(InterfaceC50405ORe interfaceC50405ORe) throws ExecutionException, InterruptedException, TimeoutException, C52312PkR {
        C24750yX.A0G(interfaceC50405ORe, 0);
        if (!(interfaceC50405ORe instanceof K65)) {
            throw new C52312PkR(null, null, "Invalid task handle", Collections.emptyMap(), 0, 0L, false, false);
        }
        try {
            Object obj = ((K65) interfaceC50405ORe).A00.get(250L, TimeUnit.MILLISECONDS);
            C24750yX.A0C(obj);
            return (C53928Qj7) obj;
        } catch (InterruptedException unused) {
            throw new C52312PkR(null, null, "Interrupted while waiting for job completion", Collections.emptyMap(), 0, 0L, false, false);
        } catch (CancellationException unused2) {
            throw new C52312PkR(null, null, "Task was cancelled", Collections.emptyMap(), 0, 0L, false, false);
        } catch (ExecutionException unused3) {
            throw new C52312PkR(null, null, "Execution exception while waiting for job completion", Collections.emptyMap(), 0, 0L, false, false);
        } catch (TimeoutException unused4) {
            throw new C52312PkR(null, null, "Timed out waiting for job completion", Collections.emptyMap(), 0, 0L, false, false);
        }
    }
}
