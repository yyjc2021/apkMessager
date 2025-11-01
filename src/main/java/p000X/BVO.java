package p000X;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class BVO extends C0JW implements E6W {

    /* renamed from: $t */
    public final int f1123$t = 0;
    public final Object A00;

    public BVO(C682739i c682739i) {
        this.A00 = c682739i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f1123$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof BVO)) {
            return false;
        }
        BVO bvo = (BVO) obj;
        return bvo.f1123$t == i && C24750yX.areEqual(this.A00, bvo.A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public BVO(IOException iOException) {
        C24750yX.A0G(iOException, 1);
        this.A00 = iOException;
    }
}
