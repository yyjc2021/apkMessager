package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HXW extends C1H4 {
    public final InterfaceC44079Kqk A00;
    public final String A01;
    public final SparseArray A02;
    public final FbUserSession A03;
    public final Map A04;

    public HXW(SparseArray sparseArray, FbUserSession fbUserSession, InterfaceC44079Kqk interfaceC44079Kqk, String str, Map map) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A01 = str;
        this.A02 = sparseArray;
        this.A00 = interfaceC44079Kqk;
        this.A04 = map;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2J4.A00(c479229a, new L72(c479229a, 16), AbstractC22352AkD.A1b(c479229a));
        AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) C2J4.A00(c479229a, new L73(30, c479229a, this.A03), new Object[0]);
        C2JI.A00(c479229a, new L73(29, this, abstractC36523HXa), new Object[]{this.A00});
        HYD hyd = (HYD) C2JB.A00(c479229a, new L72(this, 17)).A00();
        if (hyd == null) {
            return C2H5.A00(c479229a.A06);
        }
        C24750yX.A0G(abstractC36523HXa, 1);
        return new HYK(this.A02, C29X.A02, hyd, abstractC36523HXa, null, this.A04);
    }
}
