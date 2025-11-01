package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.1CM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1CM {
    public final int A00;
    public final C1E4 A01;
    public final Integer A02;
    public final String A03;
    public final ExecutorService A04;

    public C1CM(C1E4 c1e4, Integer num, String str, ExecutorService executorService, int i) {
        this.A01 = c1e4;
        this.A02 = num;
        this.A04 = executorService;
        this.A03 = str;
        this.A00 = i;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[Task priority: ");
        sbA0k.append(AbstractC52969PwV.A00(this.A02));
        sbA0k.append(" executor: ");
        sbA0k.append(this.A04);
        sbA0k.append(" order: ");
        sbA0k.append(this.A00);
        sbA0k.append(" description: ");
        sbA0k.append(this.A03);
        sbA0k.append(" idleDelay: ");
        sbA0k.append(-1);
        return AnonymousClass001.A0e(" ]", sbA0k);
    }
}
