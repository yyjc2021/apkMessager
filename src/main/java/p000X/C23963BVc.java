package p000X;

import android.view.View;

/* renamed from: X.BVc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23963BVc extends C0JW implements InterfaceC30039E6c {
    public View A00;
    public C22614AoY A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23963BVc) {
                C23963BVc c23963BVc = (C23963BVc) obj;
                if (!C24750yX.areEqual(this.A00, c23963BVc.A00) || !C24750yX.areEqual(this.A01, c23963BVc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
