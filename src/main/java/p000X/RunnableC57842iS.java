package p000X;

/* renamed from: X.2iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC57842iS implements Runnable {
    public static final String __redex_internal_original_name = "AbstractDataSource$1";
    public final /* synthetic */ AbstractC29761Kr A00;
    public final /* synthetic */ AnonymousClass495 A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public RunnableC57842iS(AbstractC29761Kr abstractC29761Kr, AnonymousClass495 anonymousClass495, boolean z, boolean z2) {
        this.A00 = abstractC29761Kr;
        this.A03 = z;
        this.A01 = anonymousClass495;
        this.A02 = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A03) {
            this.A01.C4U(this.A00);
            return;
        }
        boolean z = this.A02;
        AnonymousClass495 anonymousClass495 = this.A01;
        AbstractC29761Kr abstractC29761Kr = this.A00;
        if (z) {
            anonymousClass495.BtJ(abstractC29761Kr);
        } else {
            anonymousClass495.CHJ(abstractC29761Kr);
        }
    }
}
