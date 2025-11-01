package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.EKj */
/* loaded from: classes7.dex */
public final class C30377EKj extends C1H4 {
    public final C30317EHx A00;
    public final C27501CwE A01;
    public final FbUserSession A02;
    public final EJK A03;
    public final IFC A04;
    public final C29X A05;
    public final InterfaceC36408HRi A06;

    public C30377EKj(FbUserSession fbUserSession, EJK ejk, IFC ifc, C29X c29x, C30317EHx c30317EHx, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi) {
        this.A02 = fbUserSession;
        this.A06 = interfaceC36408HRi;
        this.A03 = ejk;
        this.A00 = c30317EHx;
        this.A01 = c27501CwE;
        this.A04 = ifc;
        this.A05 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C33821FwI c33821FwI;
        FbUserSession fbUserSession;
        String str;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(AbstractC480329m.A00(c479229a), 101161);
        C271918d c271918dA00 = C271918d.A00(101157);
        EJK ejk = this.A03;
        String strA0t = ejk.A0t(794783964);
        if (strA0t == null) {
            c33821FwI = (C33821FwI) c271918dA00.get();
            fbUserSession = this.A02;
            str = "empty_bloks_payload";
        } else {
            C58462jc c58462jcAcP = ejk.AcP();
            if (c58462jcAcP != null) {
                EKY eky = (EKY) c271918dA0J.get();
                FbUserSession fbUserSession2 = this.A02;
                InterfaceC36408HRi interfaceC36408HRi = this.A06;
                EIM eimAyG = interfaceC36408HRi.AyG();
                if (eimAyG == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int i = eimAyG.A02;
                EIM eimAyG2 = interfaceC36408HRi.AyG();
                if (eimAyG2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                EKZ ekzA03 = eky.A03(fbUserSession2, c58462jcAcP, new IFC(i, eimAyG2.A01, 0), this.A04, 0);
                C29Y c29y = C29X.A02;
                C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
                RectF rectF = ekzA03.A01;
                C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, ((int) rectF.top) | 9221401712017801216L), C0RG.A0u, 1, ((int) rectF.left) | 9221401712017801216L), C0RG.A01, (float) ekzA03.A00, 2), C0RG.A00, 0, ((int) rectF.width()) | 9221401712017801216L), C0RG.A0C, 0, ((int) rectF.height()) | 9221401712017801216L).A00(this.A05);
                C41681s6 c41681s6 = c479229a.A06;
                return AbstractC165607oQ.A0Y(new HXW(null, fbUserSession2, new C34594Gc5(this, 1), strA0t, null), c41681s6, C1GB.A00(c41681s6), c29xA00);
            }
            c33821FwI = (C33821FwI) c271918dA00.get();
            fbUserSession = this.A02;
            str = "empty_bounds";
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), C18M.A00(1281));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A6X("client_event_time", Long.valueOf(C273418w.A00(c33821FwI.A00)));
            String strA0v = ejk.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayBloksStickerStyle", 1886405885);
            if (strA0v != null) {
                c62112rgA0A.A7f(AbstractC50862Ofx.A00(43), strA0v);
            }
            c62112rgA0A.Beo();
        }
        return null;
    }
}
