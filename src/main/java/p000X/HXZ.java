package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class HXZ implements InterfaceC44582Kz2 {
    public final C273418w A00 = C273518x.A00(131267);
    public final MigColorScheme A01;
    public final Context A02;
    public final C40357JBa A03;
    public final C3VS A04;
    public final C36530HXh A05;

    public HXZ(MigColorScheme migColorScheme) {
        this.A01 = migColorScheme;
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A02 = contextA0H;
        this.A04 = new C3VS();
        this.A05 = new C36530HXh(contextA0H, C18N.A0V(((C44894LAn) C273418w.A0D(this.A00)).A00));
        this.A03 = new C40357JBa();
    }

    @Override // p000X.InterfaceC44582Kz2
    public boolean AD8(Context context) {
        return C0BV.A01(this.A01.BHB());
    }

    @Override // p000X.InterfaceC44582Kz2
    public C36530HXh AZ8() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44582Kz2
    public InterfaceC44370KvY Abt() {
        return this.A04;
    }

    @Override // p000X.InterfaceC44582Kz2
    public C40357JBa AsY() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44582Kz2
    public C22863Asv BCE() {
        Context context = this.A02;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(((C44894LAn) C273418w.A0D(this.A00)).A00);
        C24750yX.A0C(quickPerformanceLoggerA0V);
        return new C22863Asv(context, quickPerformanceLoggerA0V);
    }
}
