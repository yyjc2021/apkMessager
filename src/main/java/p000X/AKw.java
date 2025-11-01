package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.util.BitSet;

/* loaded from: classes5.dex */
public final class AKw implements InterfaceC22206Ahh {
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public String A02;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        int iA04 = AbstractC93754aD.A04(c41681s6, c1gb, 1);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        AbstractC165607oQ.A1O(c41681s6);
        C136226a4 c136226a4 = (C136226a4) AbstractC93744aC.A0e(abstractC90674Kz, 68573);
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        C186948qs c186948qsA05 = C196959Po.A05(c41681s6);
        String str = this.A02;
        C196959Po c196959Po = c186948qsA05.A01;
        c196959Po.A02 = str;
        BitSet bitSet = c186948qsA05.A02;
        bitSet.set(iA04);
        c196959Po.A01 = c136226a4;
        bitSet.set(0);
        c196959Po.A00 = 0;
        C186948qs.A06(c186948qsA05, bitSet, 1);
        return AbstractC165607oQ.A0X(c26uA0V, c186948qsA05.A01);
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        return c1gb;
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        C24750yX.A0G(context, 0);
        return ((C136226a4) AbstractC93744aC.A0e(this.A01, 68573)).A01(this.A02, true);
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
        C24750yX.A0G(view, 1);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        C24750yX.A0C(view.getContext());
        C136226a4 c136226a4 = (C136226a4) AbstractC93744aC.A0e(abstractC90674Kz, 68573);
        WeakReference weakReference = c136226a4.A01;
        if (weakReference != null && weakReference.get() != view) {
            c136226a4.A00();
        }
        c136226a4.A01 = AbstractC93734aB.A1C(view);
    }
}
