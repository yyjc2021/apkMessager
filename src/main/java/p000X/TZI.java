package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TZI implements E9B {
    public C58436TFi A00;

    public TZI() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.E9B
    public /* synthetic */ void Bcn(Function3 function3) {
        C58436TFi c58436TFi = this.A00;
        C59820TyC c59820TyC = new C59820TyC(31);
        C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new C59842TyY(function3, 0), -857469575, true);
        TZK tzk = new TZK();
        tzk.A00 = null;
        tzk.A01 = c59820TyC;
        tzk.A02 = c59874Tz5A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58436TFi.A01(1, tzk);
    }

    @Override // p000X.E9B
    public void Bcp(Function1 function1, Function1 function12, C08Q c08q, int i) {
        C58436TFi c58436TFi = this.A00;
        TZK tzk = new TZK();
        tzk.A00 = function1;
        tzk.A01 = function12;
        tzk.A02 = c08q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58436TFi.A01(i, tzk);
    }
}
