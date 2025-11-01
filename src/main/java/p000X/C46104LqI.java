package p000X;

import java.util.List;

/* renamed from: X.LqI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46104LqI extends C0JW {
    public final List A00;
    public final boolean A01;

    public C46104LqI(List list, boolean z) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46104LqI) {
                C46104LqI c46104LqI = (C46104LqI) obj;
                if (!C24750yX.areEqual(this.A00, c46104LqI.A00) || this.A01 != c46104LqI.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("detections: ");
        sbA0k.append(this.A00);
        sbA0k.append(" isPaymentAutofillWithValidCreditCardDetected: ");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
