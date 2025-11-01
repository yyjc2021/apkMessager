package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RND implements Runnable {
    public static final String __redex_internal_original_name = "ConcurrentFrontBackController$12";
    public final /* synthetic */ C53974QkB A00;

    public RND(C53974QkB c53974QkB) {
        this.A00 = c53974QkB;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = AbstractC54007Qlg.A00;
        AbstractC54007Qlg.A00(1, 0, AbstractC10760Rg.A0k("ConcurrentFrontBackController", ": ", "Preview started for both cameras"));
        List list = this.A00.A03.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((InterfaceC55693Rmu) list.get(i2)).CMG();
        }
    }
}
