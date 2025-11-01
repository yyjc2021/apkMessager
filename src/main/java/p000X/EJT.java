package p000X;

import android.view.View;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class EJT implements InterfaceC22198AhW {
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ Function2 A02;

    public EJT(Function1 function1, Function1 function12, Function2 function2) {
        this.A01 = function1;
        this.A02 = function2;
        this.A00 = function12;
    }

    @Override // p000X.InterfaceC22198AhW
    public void BSu(List list) {
        C24750yX.A0G(list, 0);
        this.A00.invoke(list);
    }

    @Override // p000X.InterfaceC22198AhW
    public void Buk(EJS ejs) {
        this.A01.invoke(ejs);
    }

    @Override // p000X.InterfaceC22198AhW
    public void CBL() {
    }

    @Override // p000X.InterfaceC22198AhW
    public void CDP(View view, EJS ejs) {
        this.A02.invoke(ejs, view);
    }
}
