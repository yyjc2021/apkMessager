package p000X;

import java.util.ArrayList;

/* renamed from: X.Dao, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28443Dao implements InterfaceC30113E8z {
    @Override // p000X.InterfaceC30113E8z
    public final String BCt(String str) {
        ArrayList arrayListA1E = AbstractC16250gj.A1E(AbstractC10760Rg.A0O(str, '(', ')'));
        arrayListA1E.add("media_type=1");
        arrayListA1E.add(D2C.A00);
        return C18O.A0j(" AND ", arrayListA1E, null);
    }
}
