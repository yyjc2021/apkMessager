package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OH2 implements Callable {
    public final /* synthetic */ String A00;

    public OH2(String str) {
        this.A00 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        try {
            return N6Z.A00(AbstractC44812L6r.A16(new M7X(this.A00).A02()));
        } catch (Exception e) {
            return N6Z.A01(e);
        }
    }
}
