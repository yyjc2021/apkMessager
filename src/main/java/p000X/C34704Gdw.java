package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.Gdw */
/* loaded from: classes7.dex */
public final class C34704Gdw implements C4EX, CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(C34704Gdw.class);
    public static final String __redex_internal_original_name = "MessengerTrendingStickersFetcher";
    public C4G2 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C475727j A04;

    public void A00(JFN jfn) {
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A03);
        try {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSessionA0F, A05, (BlueServiceOperationFactory) this.A01.get(), AbstractC93724aA.A00(83), 531747807), true);
            C30616EWi c30616EWi = new C30616EWi(jfn, this, 18);
            C4G2 c4g2 = this.A00;
            if (c4g2 != null) {
                c4g2.CD3(c1ezA00, jfn);
            }
            C1E6.A0C(this.A02, c30616EWi, c1ezA00);
            this.A04 = new C475727j(c30616EWi, c1ezA00);
        } catch (Exception e) {
            C4G2 c4g22 = this.A00;
            if (c4g22 != null) {
                c4g22.CCM(jfn, e);
            }
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
