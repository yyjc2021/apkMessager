package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.SlF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57316SlF {
    public int A00;
    public long A01;
    public C57101Sds A02;
    public Integer A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57316SlF) {
                C57316SlF c57316SlF = (C57316SlF) obj;
                if (this.A00 != c57316SlF.A00 || this.A01 != c57316SlF.A01 || this.A03 != c57316SlF.A03 || !C24750yX.areEqual(this.A02, c57316SlF.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AbstractC22364AkP.A00(this.A01, this.A00 * 31);
        int iIntValue = this.A03.intValue();
        return ((iA00 + (1 != iIntValue ? "VIEW_APPEAR" : "VIEW_DISAPPEAR").hashCode() + iIntValue) * 31) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ContentCaptureEvent(id=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC22351AkC.A00(9));
        sbA0k.append(this.A01);
        sbA0k.append(", type=");
        Integer num = this.A03;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "VIEW_APPEAR" : "VIEW_DISAPPEAR" : StrictModeDI.empty);
        sbA0k.append(", structureCompat=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
