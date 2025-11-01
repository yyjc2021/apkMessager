package p000X;

import android.util.SparseArray;
import java.util.Set;

/* renamed from: X.Hfy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36948Hfy implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$12";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C152567Br A01;
    public final /* synthetic */ C96114ek A02;

    public RunnableC36948Hfy(C152567Br c152567Br, C96114ek c96114ek, int i) {
        this.A02 = c96114ek;
        this.A00 = i;
        this.A01 = c152567Br;
    }

    @Override // java.lang.Runnable
    public void run() {
        SparseArray sparseArray = this.A02.A03;
        int i = this.A00;
        Set setA0x = (Set) sparseArray.get(i);
        if (setA0x == null) {
            setA0x = AnonymousClass001.A0x();
        }
        setA0x.add(this.A01);
        sparseArray.put(i, setA0x);
    }
}
