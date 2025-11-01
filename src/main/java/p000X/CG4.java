package p000X;

import androidx.fragment.app.Fragment;
import java.util.List;

/* loaded from: classes6.dex */
public final class CG4 extends EH8 {
    public List A00;

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.size();
    }

    @Override // p000X.EH8
    public Fragment A0J(int i) {
        int iOrdinal = ((EnumC25938CKk) this.A00.get(i)).ordinal();
        if (iOrdinal == 0) {
            return new B3Q();
        }
        if (iOrdinal == 1) {
            return new B3R();
        }
        if (iOrdinal == 2) {
            return new B3S();
        }
        throw C18N.A16();
    }
}
