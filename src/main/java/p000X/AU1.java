package p000X;

import android.content.Context;

/* loaded from: classes5.dex */
public final class AU1 implements Runnable {
    public static final String __redex_internal_original_name = "PinThreadController$showErrorDialog$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ GRP A02;

    public AU1(Context context, C273418w c273418w, GRP grp) {
        this.A00 = context;
        this.A02 = grp;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C125865w9) C273418w.A0D(this.A01)).A01(this.A00, this.A02);
    }
}
