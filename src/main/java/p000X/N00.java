package p000X;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N00 {
    public static volatile C47364Mgt A03;
    public MJ1 A00;
    public String A01;
    public Set A02 = AnonymousClass001.A0x();

    public void A00(MJ1 mj1) {
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = new C47364Mgt();
                }
            }
        }
        if (mj1 == MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) {
            mj1 = MJ1.SOLO;
        }
        this.A00 = mj1;
        C2N6.A07(mj1, "contextType");
        if (this.A02.contains("contextType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A02);
        this.A02 = hashSetA0y;
        hashSetA0y.add("contextType");
    }
}
