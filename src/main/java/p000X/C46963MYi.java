package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.MYi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46963MYi {
    public int A00;
    public ThreadKey A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46963MYi) {
                C46963MYi c46963MYi = (C46963MYi) obj;
                if (!C24750yX.areEqual(this.A01, c46963MYi.A01) || this.A00 != c46963MYi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A03(this.A01) * 31) + this.A00;
    }
}
