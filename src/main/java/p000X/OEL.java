package p000X;

import android.text.TextUtils;

/* loaded from: classes9.dex */
public final class OEL implements Runnable {
    public static final String __redex_internal_original_name = "PttRequestImpl$4$1";
    public final /* synthetic */ C48117Mu2 A00;
    public final /* synthetic */ Object A01;
    public final /* synthetic */ Throwable A02;

    public OEL(C48117Mu2 c48117Mu2, Object obj, Throwable th) {
        this.A00 = c48117Mu2;
        this.A02 = th;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th = this.A02;
        try {
            if (!TextUtils.isEmpty(null)) {
                this.A00.A02.decodeResponse(null);
            }
            C48117Mu2 c48117Mu2 = this.A00;
            NLX.A02(c48117Mu2.A00, c48117Mu2.A01, this.A01, th, c48117Mu2.A03);
        } catch (IllegalArgumentException e) {
            C48117Mu2 c48117Mu22 = this.A00;
            NLX.A02(c48117Mu22.A00, c48117Mu22.A01, this.A01, e, c48117Mu22.A03);
        } catch (Throwable th2) {
            C48117Mu2 c48117Mu23 = this.A00;
            NLX.A02(c48117Mu23.A00, c48117Mu23.A01, this.A01, th, c48117Mu23.A03);
            throw th2;
        }
    }
}
