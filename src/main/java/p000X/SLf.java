package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLf extends HU3 {
    public final /* synthetic */ AbstractC56627SMd A00;

    public SLf(AbstractC56627SMd abstractC56627SMd) {
        this.A00 = abstractC56627SMd;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        this.A00.A0W(true);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        AbstractC56627SMd abstractC56627SMd = this.A00;
        SettableFuture settableFuture = abstractC56627SMd.A02;
        if (settableFuture != null) {
            settableFuture.set(null);
        }
        if (abstractC56627SMd.A07.A0C() && abstractC56627SMd.A08.A0C()) {
            abstractC56627SMd.A0W(false);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        float f = (float) c113475Ty.A09.A00;
        AbstractC56627SMd abstractC56627SMd = this.A00;
        abstractC56627SMd.setScaleX(f);
        abstractC56627SMd.setScaleY(f);
    }
}
