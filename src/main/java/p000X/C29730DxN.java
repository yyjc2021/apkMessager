package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxN */
/* loaded from: classes6.dex */
public final class C29730DxN extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1540$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29730DxN(Object obj, Object obj2, String str, int i, boolean z) {
        super(1);
        this.f1540$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = obj2;
        this.A03 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        switch (this.f1540$t) {
            case 0:
                C4BP c4bp = (C4BP) obj;
                C24750yX.A0G(c4bp, 0);
                c4bp.DIB((InterfaceC76693fn) this.A01, (C2JH) this.A00, this.A02, this.A03);
                return C0Es.A00;
            case 1:
                if (obj == null) {
                    return null;
                }
                Context context = (Context) this.A00;
                String str = this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                boolean z = this.A03;
                C24750yX.A0G(context, 0);
                C44944LDo c44944LDoA01 = NO5.A01(context);
                if (c44944LDoA01 == null) {
                    throw AnonymousClass001.A0P(AbstractC44809L6o.A00(84));
                }
                c44944LDoA01.AOr(new MEY(null), null);
                AbstractC26578Cg3.A00(context, threadKey, str, z);
                return null;
            default:
                C2QO c2qo = (C2QO) obj;
                C24750yX.A0G(c2qo, 0);
                C41681s6 c41681s6 = ((C2H4) this.A00).A00;
                Object obj2 = c2qo.A01;
                C24750yX.A0B(obj2);
                InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) obj2;
                int i = c2qo.A00;
                String str2 = this.A02;
                COS cos = (str2 == null || str2.length() == 0) ? COS.A0G : COS.A0E;
                boolean z2 = this.A03;
                C25237Bso c25237Bso = (C25237Bso) this.A01;
                FbUserSession fbUserSession = c25237Bso.A05;
                boolean z3 = c25237Bso.A0r;
                InterfaceC22548AnS interfaceC22548AnS = c25237Bso.A0D;
                EAP eap = c25237Bso.A0H;
                C4H5 c4h5 = c25237Bso.A0F;
                View view = c25237Bso.A03;
                Fragment fragment = c25237Bso.A04;
                EnumC25882CIc enumC25882CIc = c25237Bso.A06;
                InterfaceC30135E9v interfaceC30135E9v = c25237Bso.A0G;
                Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                int i2 = C01882._name_removed__res_0x7f19004c;
                if (z3) {
                    i2 = 2132344937;
                }
                int dimensionPixelSize = resourcesA09.getDimensionPixelSize(i2);
                int dimensionPixelSize2 = z3 ? resourcesA09.getDimensionPixelSize(2132344937) : -1;
                C18O.A1N(interfaceC30059E6w, 1, fbUserSession);
                AbstractC22362AkN.A1U(interfaceC22548AnS, eap, c4h5);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                C53V c53vA00 = z3 ? C53U.A00(10.0f) : null;
                C29Y c29y = C29X.A02;
                C22419AlJ c22419AlJ = new C22419AlJ(43, cos, c4h5, enumC25882CIc, interfaceC30135E9v, interfaceC30059E6w);
                Integer num = C0RG.A1G;
                C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(null, num, c22419AlJ, 2), C0RG.A0Y, new C22829AsN(i, 13, c4h5, cos, interfaceC30059E6w));
                C29747Dxg c29747Dxg = new C29747Dxg(2, c41681s6, interfaceC30135E9v, view, interfaceC22548AnS, enumC25882CIc, c4h5, eap, interfaceC30059E6w, fragment, cos);
                Integer num2 = C0RG.A03;
                if (!z2) {
                    c29747Dxg = null;
                }
                return AbstractC22354AkF.A0d(new C38554IPv(fbUserSession, c53vA00, AbstractC165637oT.A0O(C61692qy.A01(c29xA0Y, num2, c29747Dxg, 2), num, i == 0 ? 5 : 0, 0), interfaceC30059E6w, dimensionPixelSize, dimensionPixelSize2, false), c2q5A0X);
        }
    }
}
