package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* loaded from: classes5.dex */
public final class AKz implements InterfaceC22206Ahh {
    public static final AKz A00 = new AKz();

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        int iA04 = AbstractC93754aD.A04(c41681s6, c1gb, 1);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(c1gb);
        C186948qs c186948qsA05 = C196959Po.A05(c41681s6);
        C196959Po c196959Po = c186948qsA05.A01;
        c196959Po.A02 = "Celebration";
        BitSet bitSet = c186948qsA05.A02;
        bitSet.set(iA04);
        c196959Po.A01 = AL3.A00;
        bitSet.set(0);
        c196959Po.A00 = 0;
        C186948qs.A06(c186948qsA05, bitSet, 1);
        return AbstractC165607oQ.A0X(c26uA00, c186948qsA05.A01);
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        return new C24895BnA(c1gb);
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        return false;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
    }
}
