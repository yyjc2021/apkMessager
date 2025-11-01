package p000X;

import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.rsys.cryptocontextfactory.gen.CryptoContextFactory;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

/* loaded from: classes5.dex */
public final class AW2 implements Supplier {

    /* renamed from: $t */
    public final int f835$t;
    public final Object A00;
    public final String A01;

    public AW2(OrcaRsysSdk orcaRsysSdk, String str, int i) {
        this.f835$t = i;
        this.A00 = orcaRsysSdk;
        this.A01 = str;
    }

    @Override // java.util.function.Supplier
    public /* bridge */ /* synthetic */ Object get() throws ExecutionException, InterruptedException {
        C78353kW c78353kW;
        String str;
        if (this.f835$t == 0) {
            Mailbox mailbox = (Mailbox) ((OrcaRsysSdk) this.A00).A0P.getValue();
            if (mailbox == null) {
                return null;
            }
            String str2 = this.A01;
            C78343kV.A03.A07("OrcaRsysSdk", AbstractC10760Rg.A0k("Creating user context for ", str2, " with mailbox. Ignored if account session completed first."), C18N.A1Z());
            return CryptoContextFactory.CProxy.createContextHolder(Long.parseLong(str2), mailbox);
        }
        try {
            SettableFuture settableFuture = ((C54422bh) AbstractC29061Hl.A06(((OrcaRsysSdk) this.A00).A02, 68252)).A00;
            C24750yX.A0B(settableFuture);
            settableFuture.get();
        } catch (InterruptedException unused) {
            c78353kW = C78343kV.A03;
            str = "MEMState wait was interrupted.";
            c78353kW.A08("OrcaRsysSdk", str, new Object[0]);
            C78353kW c78353kW2 = C78343kV.A03;
            String str3 = this.A01;
            c78353kW2.A07("OrcaRsysSdk", AbstractC10760Rg.A0k("Creating user context for ", str3, " with account session. Ignored if mailbox completed first."), new Object[0]);
            return CryptoContextFactory.CProxy.createContextHolderWithAccountSession(Long.parseLong(str3), (AccountSession) ((OrcaRsysSdk) this.A00).A0N.getValue());
        } catch (CancellationException unused2) {
            c78353kW = C78343kV.A03;
            str = "MEMState wait was canceled.";
            c78353kW.A08("OrcaRsysSdk", str, new Object[0]);
            C78353kW c78353kW22 = C78343kV.A03;
            String str32 = this.A01;
            c78353kW22.A07("OrcaRsysSdk", AbstractC10760Rg.A0k("Creating user context for ", str32, " with account session. Ignored if mailbox completed first."), new Object[0]);
            return CryptoContextFactory.CProxy.createContextHolderWithAccountSession(Long.parseLong(str32), (AccountSession) ((OrcaRsysSdk) this.A00).A0N.getValue());
        }
        C78353kW c78353kW222 = C78343kV.A03;
        String str322 = this.A01;
        c78353kW222.A07("OrcaRsysSdk", AbstractC10760Rg.A0k("Creating user context for ", str322, " with account session. Ignored if mailbox completed first."), new Object[0]);
        return CryptoContextFactory.CProxy.createContextHolderWithAccountSession(Long.parseLong(str322), (AccountSession) ((OrcaRsysSdk) this.A00).A0N.getValue());
    }
}
