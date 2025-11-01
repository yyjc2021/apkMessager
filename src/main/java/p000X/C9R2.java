package p000X;

/* renamed from: X.9R2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9R2 extends AbstractC198719aB {
    public EAW A00;

    public boolean equals(Object obj) {
        if (!(obj instanceof C9R2)) {
            return false;
        }
        EAW eaw = this.A00;
        String strB7y = eaw.B7y();
        EAW eaw2 = ((C9R2) obj).A00;
        return C24750yX.areEqual(strB7y, eaw2.B7y()) && C24750yX.areEqual(eaw.BLV(), eaw2.BLV());
    }

    public int hashCode() {
        EAW eaw = this.A00;
        return AbstractC93734aB.A05(eaw.B7y(), C18P.A06(eaw.BLV()) * 31);
    }
}
