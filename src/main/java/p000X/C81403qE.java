package p000X;

import com.facebook.messaging.montage.model.IGCrossPostEligibleContent;

/* renamed from: X.3qE */
/* loaded from: classes3.dex */
public final class C81403qE {
    public G2L A00;
    public C34671GdP A01;
    public final C1Ae A02;

    public C81403qE(C1Ae c1Ae) {
        this.A02 = c1Ae;
    }

    public final IGCrossPostEligibleContent A00() {
        C34671GdP c34671GdP = this.A01;
        if (c34671GdP == null) {
            c34671GdP = (C34671GdP) AbstractC272018e.A09(this.A02.A00.A00, 101267);
            this.A01 = c34671GdP;
        }
        if (c34671GdP == null || !C34671GdP.A00() || this.A01 == null) {
            return null;
        }
        return C34671GdP.A05;
    }
}
