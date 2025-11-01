package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S93 extends AbstractC201239gk {
    public InterfaceC21869Abo A00;
    public Integer A01;
    public Object A02;
    public String A03;

    @Override // p000X.AbstractC201239gk
    public AbstractC201239gk A00(String str, Function1 function1) {
        Object obj = this.A02;
        if (AbstractC165627oS.A1Z(obj, function1)) {
            return this;
        }
        String str2 = this.A03;
        InterfaceC21869Abo interfaceC21869Abo = this.A00;
        Integer num = this.A01;
        C24750yX.A0G(obj, 1);
        AbstractC22361AkM.A0y(2, str2, interfaceC21869Abo, num);
        S94 s94 = new S94();
        s94.A03 = obj;
        s94.A05 = str2;
        s94.A04 = str;
        s94.A00 = interfaceC21869Abo;
        s94.A02 = num;
        String strA0Z = AnonymousClass001.A0Z(obj, " value: ", AnonymousClass001.A0n(str));
        C24750yX.A0G(strA0Z, 1);
        C56837SYa c56837SYa = new C56837SYa(strA0Z);
        StackTraceElement[] stackTrace = c56837SYa.getStackTrace();
        C24750yX.A0C(stackTrace);
        c56837SYa.setStackTrace((StackTraceElement[]) AbstractC061004r.A0E(stackTrace, 2).toArray(new StackTraceElement[0]));
        s94.A01 = c56837SYa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s94;
    }

    @Override // p000X.AbstractC201239gk
    public Object A01() {
        return this.A02;
    }
}
