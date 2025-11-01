package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* renamed from: X.S8e, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56454S8e extends C4K7 {
    public final TS8 A00;
    public final U6O A01;

    public AbstractC56454S8e(AbstractC57285SkJ abstractC57285SkJ) {
        C58769TcN c58769TcN = new C58769TcN(this);
        this.A01 = c58769TcN;
        C64762wY c64762wY = new C64762wY(this);
        synchronized (AbstractC58289T8a.A01) {
            if (AbstractC58289T8a.A00 == null) {
                AbstractC58289T8a.A00 = Executors.newFixedThreadPool(2);
            }
        }
        Executor executor = AbstractC58289T8a.A00;
        Sf0 sf0 = new Sf0();
        sf0.A01 = executor;
        sf0.A00 = abstractC57285SkJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TS8 ts8 = new TS8(sf0, c64762wY);
        this.A00 = ts8;
        ts8.A06.add(c58769TcN);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.A02.size();
    }
}
