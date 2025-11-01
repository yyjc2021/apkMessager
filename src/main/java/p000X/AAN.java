package p000X;

import com.facebook.common.util.TriState;
import com.facebook.user.model.UserPhoneNumber;

/* loaded from: classes5.dex */
public final class AAN implements InterfaceC21935Acu {
    @Override // p000X.InterfaceC21935Acu
    public /* bridge */ /* synthetic */ Object AIK(C198079Xb c198079Xb, C198089Xc c198089Xc, C9Xh c9Xh) {
        String strA0Y = AbstractC165647oU.A0Y(c9Xh);
        String strA0Z = AbstractC165647oU.A0Z(c9Xh, 6);
        String strA0Z2 = AbstractC165647oU.A0Z(c9Xh, 6);
        int iA05 = c198079Xb.A05();
        boolean z = false;
        if (iA05 != 0 && AbstractC165647oU.A00(c198079Xb, iA05) != 0) {
            z = true;
        }
        return new UserPhoneNumber(TriState.valueOf(z), strA0Y, strA0Z, strA0Z2, 7);
    }
}
