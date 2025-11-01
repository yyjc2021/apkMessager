package p000X;

import java.util.Arrays;

/* renamed from: X.CDq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C25804CDq extends DU2 implements EC4 {
    public final int A00;
    public final long A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25804CDq(C26130CTb c26130CTb, C26161CUr c26161CUr) {
        super(c26161CUr);
        int i = c26130CTb.A00;
        String str = c26130CTb.A02;
        long j = c26130CTb.A01;
        this.A01 = j;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // p000X.DU2
    public boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof EC4) && super.equals(obj)) {
                C25804CDq c25804CDq = (C25804CDq) ((EC4) obj);
                if (this.A01 != c25804CDq.A01 || this.A00 != c25804CDq.A00 || !this.A02.equals(c25804CDq.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.DU2
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), Long.valueOf(this.A01), Integer.valueOf(this.A00), this.A02});
    }
}
