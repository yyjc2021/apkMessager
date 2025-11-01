package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HCM implements Runnable {
    public static final String __redex_internal_original_name = "MontageThreadSessionUtil$activateThread$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ GA7 A01;

    public HCM(ThreadKey threadKey, GA7 ga7) {
        this.A01 = ga7;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C37781kC) C273418w.A0D(this.A01.A00)).A0N(GyL.A00, null, this.A00.A01);
    }
}
