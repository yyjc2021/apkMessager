package p000X;

import java.lang.reflect.InvocationTargetException;

/* renamed from: X.SIm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56575SIm extends AbstractC80253o0 {
    public boolean A00;

    @Override // p000X.C48K
    public void A05() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.A00) {
            TUH.A01(false);
        } else {
            TUH.A00(false);
        }
    }

    @Override // p000X.C48K
    public final boolean A06() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.A00) {
            TUH.A01(true);
            return true;
        }
        TUH.A00(true);
        return true;
    }
}
