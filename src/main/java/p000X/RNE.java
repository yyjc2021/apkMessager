package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RNE implements Runnable {
    public static final String __redex_internal_original_name = "ConcurrentFrontBackController$13";
    public final /* synthetic */ C53974QkB A00;

    public RNE(C53974QkB c53974QkB) {
        this.A00 = c53974QkB;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = AbstractC54007Qlg.A00;
        AbstractC54007Qlg.A00(1, 0, AbstractC10760Rg.A0k("ConcurrentFrontBackController", ": ", "Preview stopped for at least one of the cameras"));
        List list = this.A00.A04.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((QMc) list.get(i2)).A00();
        }
    }
}
