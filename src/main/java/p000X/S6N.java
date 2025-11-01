package p000X;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public final class S6N extends AbstractC58722TbZ implements UCV {
    public ViewGroup A00;

    @Override // p000X.UCV
    public Object ACH(InterfaceC60153UAx interfaceC60153UAx, InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        long jBef = interfaceC60153UAx.Bef(0L);
        TNO tno = (TNO) function0.invoke();
        if (tno != null) {
            this.A00.requestRectangleOnScreen(AbstractC56225RyY.A0U(tno.A02(jBef)), false);
        }
        return C0Es.A00;
    }
}
