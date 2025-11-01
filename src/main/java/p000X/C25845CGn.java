package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.CGn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25845CGn extends CQ7 {
    public int A00;
    public Sticker A01;
    public COR A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C25845CGn) {
                C25845CGn c25845CGn = (C25845CGn) obj;
                if (!C24750yX.areEqual(this.A01, c25845CGn.A01) || this.A02 != c25845CGn.A02 || this.A00 != c25845CGn.A00 || !C24750yX.areEqual(this.A03, c25845CGn.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, (AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + this.A00) * 31);
    }
}
