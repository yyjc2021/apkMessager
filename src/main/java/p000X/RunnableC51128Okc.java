package p000X;

import java.util.Iterator;

/* renamed from: X.Okc */
/* loaded from: classes10.dex */
public final class RunnableC51128Okc implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$15";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C50921Oh3 A03;

    public RunnableC51128Okc(C50921Oh3 c50921Oh3, float f, int i, int i2) {
        this.A03 = c50921Oh3;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A03);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).Cdo(this.A02, this.A01, this.A00);
        }
    }
}
