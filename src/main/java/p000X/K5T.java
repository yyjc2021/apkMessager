package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class K5T implements InterfaceC90424Jx {
    public Function1 A00;
    public Function1 A01;
    public Function1 A02;
    public final C273418w A03 = C273518x.A00(67668);

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(0);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        Function1 function1;
        String str;
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 0) {
            K5R k5r = (K5R) c4gi;
            C24750yX.A0G(k5r, 0);
            int iIntValue = k5r.A00.intValue();
            if (iIntValue == 0) {
                function1 = this.A01;
                if (function1 == null) {
                    str = "onStart";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                function1.invoke(k5r.A01);
            }
            if (iIntValue == 1) {
                function1 = this.A02;
                if (function1 == null) {
                    str = "onSuccess";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                function1.invoke(k5r.A01);
            }
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            function1 = this.A00;
            if (function1 == null) {
                str = "onFail";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            function1.invoke(k5r.A01);
        }
    }
}
