package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bst, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25241Bst extends LithoView {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;

    public C25241Bst(Context context) {
        super(context, (AttributeSet) null);
        this.A00 = context;
        this.A03 = C273318u.A01(context, 66204);
        this.A07 = C273318u.A00(68147);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ReactionsDrawerView");
        this.A01 = fbUserSessionA01;
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA01, 68165);
        this.A08 = C273318u.A00(82461);
        this.A05 = C273318u.A00(152);
        this.A06 = AbstractC165607oQ.A0M();
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA01, 68482);
        this.A04 = c273418wA02;
        this.A09 = C273318u.A00(65947);
        if (((C7z8) C273418w.A0D(c273418wA02)).A00 == null) {
            BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273418w.A0D(this.A09);
            C1ER.A00(C1EO.A00(new Bundle(0), this.A01, AbstractC26652ChM.A00, blueServiceOperationFactory, C18M.A00(89), -1663803792), true);
        }
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(this), this, false);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-695661752);
        super.onAttachedToWindow();
        String strA01 = C8J1.A01(this);
        HTL htl = (HTL) C273418w.A0D(this.A05);
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        C1726884q c1726884qA1Y = htl.A1Y(context, fbUserSession, null, null, "MESSENGER_INTERFACE", null, null, AbstractC22360AkL.A02(context), false, true);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A06);
        C8OF c8of = (C8OF) C273418w.A0D(this.A07);
        C7z8 c7z8 = (C7z8) C273418w.A0D(this.A04);
        C27169Cq0 c27169Cq0 = new C27169Cq0(this, strA01);
        C18Q.A0J(1, fbUserSession, migColorSchemeA0o, c45761zkA0D, c8of);
        C24750yX.A0G(c7z8, 6);
        C24692Bjt c24692Bjt = new C24692Bjt();
        c24692Bjt.A00 = fbUserSession;
        c24692Bjt.A04 = migColorSchemeA0o;
        c24692Bjt.A01 = c45761zkA0D;
        c24692Bjt.A03 = c8of;
        c24692Bjt.A05 = c1726884qA1Y;
        c24692Bjt.A06 = c7z8;
        c24692Bjt.A02 = c27169Cq0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A11(c24692Bjt);
        C0DX.A0C(-976256465, iA06);
    }
}
