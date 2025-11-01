package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.GfW */
/* loaded from: classes7.dex */
public final class C34799GfW implements InterfaceC36424HSe {
    public InterfaceC36424HSe A00;
    public GGZ A01;
    public HNX A02;
    public C30239EEm A03;
    public Future A04;
    public ScheduledExecutorService A05;

    private void A00(Runnable runnable, long j) {
        Future future = this.A04;
        if (future != null) {
            future.cancel(false);
            this.A04 = null;
        }
        this.A00.BUY();
        this.A04 = this.A05.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A03.A00(hnx);
    }

    @Override // p000X.HQQ
    public void ATy(CharSequence charSequence) {
        int iCodePointCount;
        C24750yX.A0G(charSequence, 0);
        if (!AbstractC29281Ij.A0D(charSequence) && (iCodePointCount = Character.codePointCount(charSequence, 0, charSequence.length())) < 3) {
            A00(new RunnableC36008HBc(this, charSequence), iCodePointCount == 2 ? 300L : 500L);
            return;
        }
        Future future = this.A04;
        if (future != null) {
            future.cancel(false);
            this.A04 = null;
        }
        this.A00.ATy(charSequence);
    }

    @Override // p000X.HQQ
    public void AU0(InterfaceC36365HPq interfaceC36365HPq, CharSequence charSequence) {
        int iCodePointCount;
        C24750yX.A0G(charSequence, 0);
        if (AbstractC29281Ij.A0D(charSequence) || (iCodePointCount = Character.codePointCount(charSequence, 0, charSequence.length())) >= 3) {
            Future future = this.A04;
            if (future != null) {
                future.cancel(false);
                this.A04 = null;
            }
            this.A00.AU0(interfaceC36365HPq, charSequence);
            return;
        }
        long j = iCodePointCount == 2 ? 300L : 500L;
        if (this.A04 == null) {
            Integer numBFO = this.A00.BFO();
            Integer num = C0RG.A00;
            if (numBFO != num) {
                interfaceC36365HPq.CWG(num);
            }
        }
        A00(new HDW(this, interfaceC36365HPq, charSequence), j);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A00.Aie();
    }

    @Override // p000X.HQQ
    public Integer BFO() {
        return this.A04 != null ? C0RG.A00 : this.A00.BFO();
    }

    @Override // p000X.InterfaceC36424HSe
    public void BTM(HMO hmo) {
        this.A00.BTM(hmo);
    }

    @Override // p000X.InterfaceC36424HSe
    public void BUY() {
        this.A00.BUY();
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A03.A01(hnx);
    }

    @Override // p000X.InterfaceC36424HSe
    public void Cw2(ImmutableList immutableList) {
        this.A00.Cw2(immutableList);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        return this.A00.D02(g65, obj);
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4E(HMN hmn) {
        this.A00.D4E(hmn);
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4X(String str) {
        this.A00.D4X(str);
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return AbstractC10760Rg.A0k("ContactPickerDelayingListFilter wrapping {", this.A00.getFriendlyName(), "}");
    }
}
