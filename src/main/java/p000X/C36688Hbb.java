package p000X;

/* renamed from: X.Hbb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36688Hbb implements InterfaceC163337kH {
    @Override // p000X.InterfaceC163337kH
    public Object BlL(L02 l02, C118825ig c118825ig) {
        Object objA1F;
        if (HYL.A0A(c118825ig)) {
            C36695Hbi c36695Hbi = new C36695Hbi(0, c118825ig, l02, this);
            C36538HXr c36538HXr = HYU.A01;
            Object objA01 = c36538HXr.A01();
            c36538HXr.A02(1);
            try {
                objA1F = c36695Hbi.invoke();
            } finally {
                c36538HXr.A02(objA01);
            }
        } else {
            HTZ htz = (HTZ) l02;
            objA1F = (HY0.A0D == null ? HY0.A00() : HY0.A0D).A03.A1F(c118825ig, htz);
            if (objA1F == null) {
                return (HY0.A0D == null ? HY0.A00() : HY0.A0D).A07.A0A(c118825ig, htz);
            }
        }
        return objA1F;
    }
}
