package p000X;

import java.util.Arrays;

/* renamed from: X.SkT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57289SkT {
    public SYV A00;
    public C57286SkK A01;
    public Boolean A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C57289SkT) {
                C57289SkT c57289SkT = (C57289SkT) obj;
                if (!AbstractC94814cG.A01(this.A00, c57289SkT.A00) || !AbstractC94814cG.A01(this.A02, c57289SkT.A02) || !AbstractC94814cG.A01(this.A01, c57289SkT.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, null, this.A02, null, this.A01});
    }
}
