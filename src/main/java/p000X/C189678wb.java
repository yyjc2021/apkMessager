package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.rsys.call.gen.CallModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.8wb */
/* loaded from: classes5.dex */
public final class C189678wb extends AD0 implements InterfaceC22106Afo {
    public final C273418w A02 = C273318u.A00(66848);
    public final C273418w A01 = C273318u.A00(66854);
    public final C273418w A03 = C273318u.A00(132786);
    public final C273418w A00 = C273318u.A00(66497);

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "shared_experiences";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View] */
    @Override // p000X.InterfaceC22286Aj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View B1r(final Context context) {
        boolean z;
        LithoView lithoView;
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA08, 67894);
        AbstractC165617oR.A19(this.A03, fbUserSessionA08, 0);
        InterfaceC22286Aj6 interfaceC22286Aj6 = (C18N.A1X(C1CO.A08(), 36317474656236101L) || !((C8IE) C273418w.A0D(c273418wA02)).A00()) ? null : (InterfaceC22286Aj6) C273418w.A0D(this.A00);
        final C9A5 c9a5 = new C9A5(context);
        c9a5.setOrientation(1);
        C177098Ra c177098Ra = (C177098Ra) AbstractC272018e.A07(context, 69055);
        C80113nm c80113nmA02 = AbstractC79973nY.A02(C8J1.A01(c9a5));
        CallModel callModelA0i = AbstractC165637oT.A0i(c80113nmA02);
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
        C1DO c1do = C1DO.A09;
        boolean zA01 = AbstractC189458wB.A01(c1do);
        C24750yX.A0D(c1do);
        boolean zA00 = AbstractC189458wB.A00(fbUserSessionA06, c1do);
        if (c177098Ra.A01(callModelA0i, EnumC177128Rd.LOCAL_MEDIA_SHARE) && zA01) {
            z = true;
            if (zA00) {
            }
        } else {
            z = false;
        }
        if (interfaceC22286Aj6 != null) {
            ?? B1r = interfaceC22286Aj6.B1r(context);
            boolean z2 = B1r instanceof InterfaceC22306AjT;
            lithoView = B1r;
            if (z2) {
                String strA01 = C8J1.A01(c9a5);
                C24750yX.A0G(fbUserSessionA06, 2);
                C22820AsE c22820AsE = new C22820AsE();
                c22820AsE.A02 = strA01;
                c22820AsE.A00 = fbUserSessionA06;
                c22820AsE.A04 = true;
                c22820AsE.A03 = z;
                c22820AsE.A01 = c80113nmA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C196599Od c196599Od = (C196599Od) ((InterfaceC22306AjT) B1r);
                c196599Od.A02 = true;
                c196599Od.A00 = c22820AsE;
                lithoView = B1r;
            }
        } else {
            LithoView lithoView2 = new LithoView(context) { // from class: X.9Oc
                @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
                public void onDetachedFromWindow() {
                    int iA06 = C0DX.A06(722398776);
                    A0y();
                    super.onDetachedFromWindow();
                    C0DX.A0C(-737351051, iA06);
                }
            };
            String strA012 = C8J1.A01(lithoView2);
            C24750yX.A0G(fbUserSessionA06, 2);
            C22820AsE c22820AsE2 = new C22820AsE();
            c22820AsE2.A02 = strA012;
            c22820AsE2.A00 = fbUserSessionA06;
            c22820AsE2.A04 = false;
            c22820AsE2.A03 = z;
            c22820AsE2.A01 = c80113nmA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A10(c22820AsE2);
            lithoView = lithoView2;
        }
        c9a5.addView(lithoView);
        return c9a5;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01.A00.get();
        return C189668wa.A00();
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        return false;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 36;
    }
}
