package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.iorg.common.upsell.model.ZeroPromoParams;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.QxV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractViewOnClickListenerC54166QxV implements View.OnClickListener {
    public C51755P0n A00;
    public QP1 A01;
    public QGS A02;
    public QGT A03;

    private String A00() {
        return this instanceof C51751P0j ? ((C51751P0j) this).A00.A01 : this instanceof P0i ? ((QZQ) ((P0i) this).A00).A00.A05 : ((QZQ) ((C51750P0h) this).A00).A01.A01.A00.A01;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer num;
        int iA05 = C0DX.A05(986669531);
        String strA00 = A00();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("promo_id", strA00);
        mapA0w.put("location", strA00);
        this.A01.A01(QWb.A05, mapA0w);
        QGT qgt = this.A03;
        String strA002 = A00();
        if (this instanceof C51751P0j) {
            num = C0RG.A01;
        } else {
            num = (this instanceof P0i ? ((P0i) this).A00 : ((C51750P0h) this).A00).A00.A01;
        }
        ZeroPromoParams zeroPromoParams = new ZeroPromoParams();
        zeroPromoParams.A01 = null;
        zeroPromoParams.A02 = strA002;
        zeroPromoParams.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC44809L6o.A00(580), zeroPromoParams);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        ((C1CI) this.A02.A00.get()).A02(new RED(this, 0), C2AA.A01(new C54617RDz(qgt, 3), C1ER.A00(C1EO.A01(bundleA0G, C1BN.A06(interfaceC90234Iy), null, qgt.A00, C18M.A00(618), 0, 258386676), true)));
        C0DX.A0B(1066684414, iA05);
    }
}
