package p000X;

import android.content.res.Resources;
import com.facebook.orca.R;

/* renamed from: X.7wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169657wK implements InterfaceC22060Aew {
    public static final C169657wK A00 = new C169657wK();

    @Override // p000X.InterfaceC22060Aew
    public String AWP(Resources resources, C4G6 c4g6) throws Resources.NotFoundException {
        C24750yX.A0G(c4g6, 1);
        int size = c4g6.size();
        if (size == 0) {
            return "";
        }
        String quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12002e, size, String.valueOf(size));
        C24750yX.A0C(quantityString);
        return quantityString;
    }
}
