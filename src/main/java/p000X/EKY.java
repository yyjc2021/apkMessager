package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* loaded from: classes7.dex */
public final class EKY {
    public static final GJQ A01 = new GJQ();
    public final C1Ae A00;

    public EKY(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EKZ A00(IFC ifc, IFC ifc2, PersistableRect persistableRect, Boolean bool, double d, int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        C53479QJe c53479QJe;
        if (ifc2 == null) {
            throw AnonymousClass001.A0O();
        }
        float f5 = ifc2.A01;
        float f6 = ifc2.A00;
        float f7 = f5 / f6;
        float f8 = ifc.A01;
        float f9 = ifc.A00;
        float f10 = f8 / f9;
        double d2 = f7;
        double d3 = f10;
        if (AbstractC22359AkK.A1Y(bool)) {
            if (f10 < f7) {
                f2 = (f8 * f6) / f9;
                f = 2.0f;
                f3 = (f6 - f6) / 2.0f;
            } else {
                float f11 = (f9 * f5) / f8;
                f = 2.0f;
                f2 = f5;
                f3 = (f6 - f11) / 2.0f;
                f6 = f11;
            }
            f4 = (f5 - f2) / f;
        } else {
            if ((i != 2 ? (d3 > d2 ? 1 : (d3 == d2 ? 0 : -1)) : (Math.abs((d3 - d2) / d2) > 0.15d ? 1 : (Math.abs((d3 - d2) / d2) == 0.15d ? 0 : -1))) < 0) {
                if (f10 >= f7) {
                    float f12 = f10 / f7;
                    c53479QJe = new C53479QJe();
                    c53479QJe.A00 = persistableRect.A00;
                    float f13 = persistableRect.A01;
                    c53479QJe.A01 = f13;
                    float f14 = persistableRect.A02;
                    c53479QJe.A02 = f14;
                    c53479QJe.A03 = persistableRect.A03;
                    float f15 = f12 / 2.0f;
                    c53479QJe.A01 = ((f13 * f12) - f15) + 0.5f;
                    c53479QJe.A02 = ((f14 * f12) - f15) + 0.5f;
                } else {
                    float f16 = f7 / f10;
                    c53479QJe = new C53479QJe();
                    float f17 = persistableRect.A00;
                    c53479QJe.A00 = f17;
                    c53479QJe.A01 = persistableRect.A01;
                    c53479QJe.A02 = persistableRect.A02;
                    float f18 = persistableRect.A03;
                    c53479QJe.A03 = f18;
                    float f19 = f16 / 2.0f;
                    c53479QJe.A03 = ((f18 * f16) - f19) + 0.5f;
                    c53479QJe.A00 = ((f17 * f16) - f19) + 0.5f;
                }
                persistableRect = new PersistableRect(c53479QJe);
                f4 = 0.0f;
                f2 = f5;
                f3 = 0.0f;
            }
        }
        float f20 = i2;
        return new EKZ(new RectF(((persistableRect.A01 * f2) + f4) - f20, ((persistableRect.A03 * f6) + f3) - f20, f4 + (f2 * persistableRect.A02) + f20, f3 + (f6 * persistableRect.A00) + f20), d);
    }

    public final EKZ A01(Context context, FbUserSession fbUserSession, C58462jc c58462jc, IFC ifc, IFC ifc2, Boolean bool, int i) {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(c58462jc, 3);
        C1C7.A03(this.A00.A00.A00, fbUserSession, 101160);
        double dA02 = ECF.A02(c58462jc);
        double dA03 = ECF.A03(c58462jc);
        float fA04 = (float) (dA02 + ECF.A04(c58462jc));
        return A00(ifc, ifc2, new PersistableRect((float) (dA03 + ECF.A00(c58462jc)), (float) dA02, fA04, (float) dA03), bool, ECF.A01(c58462jc), AbstractC22358AkJ.A04(context), i);
    }

    public final EKZ A02(View view, FbUserSession fbUserSession, C58462jc c58462jc, IFC ifc, int i) {
        C24750yX.A0I(fbUserSession, view);
        C24750yX.A0G(c58462jc, 3);
        Context contextA0B = AbstractC93734aB.A0B(view);
        return A01(contextA0B, fbUserSession, c58462jc, ifc, ((C30371EKd) AbstractC93754aD.A0m(this.A00, fbUserSession, 101160)).A00(contextA0B), false, i);
    }

    public final EKZ A03(FbUserSession fbUserSession, C58462jc c58462jc, IFC ifc, IFC ifc2, int i) {
        IFC ifcA00 = ifc2;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl);
        C30371EKd c30371EKd = (C30371EKd) C1C7.A03(interfaceC76673fl, fbUserSession, 101160);
        double dA02 = ECF.A02(c58462jc);
        double dA03 = ECF.A03(c58462jc);
        float fA04 = (float) (dA02 + ECF.A04(c58462jc));
        PersistableRect persistableRect = new PersistableRect((float) (dA03 + ECF.A00(c58462jc)), (float) dA02, fA04, (float) dA03);
        if (ifc2 == null) {
            ifcA00 = c30371EKd.A00(contextA07);
        }
        C24750yX.A0G(contextA07, 0);
        return A00(ifc, ifcA00, persistableRect, false, ECF.A01(c58462jc), AbstractC22358AkJ.A04(contextA07), i);
    }
}
