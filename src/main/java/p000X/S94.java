package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S94 extends AbstractC201239gk {
    public InterfaceC21869Abo A00;
    public C56837SYa A01;
    public Integer A02;
    public Object A03;
    public String A04;
    public String A05;

    @Override // p000X.AbstractC201239gk
    public AbstractC201239gk A00(String str, Function1 function1) {
        return this;
    }

    @Override // p000X.AbstractC201239gk
    public Object A01() throws C56837SYa {
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            throw this.A01;
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            return null;
        }
        String str = this.A05;
        Object obj = this.A03;
        String str2 = this.A04;
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(str2, 1);
        String strA0Z = AnonymousClass001.A0Z(obj, " value: ", AnonymousClass001.A0n(str2));
        C24750yX.A0G(str, 0);
        C24750yX.A0G(strA0Z, 1);
        return null;
    }
}
