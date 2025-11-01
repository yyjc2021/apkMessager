package p000X;

import androidx.compose.p002ui.unit.Constraints;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S7A extends AbstractC58693Tb5 {
    public final /* synthetic */ C58602TZa A00;
    public final /* synthetic */ Function2 A01;

    @NeverInline
    public S7A(C58602TZa c58602TZa, Function2 function2) {
        this.A00 = c58602TZa;
        this.A01 = function2;
        super.A00 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        InterfaceC60141UAh interfaceC60141UAh;
        int i;
        int i2;
        C58602TZa c58602TZa = this.A00;
        C58718TbV c58718TbV = c58602TZa.A0B;
        c58718TbV.A02 = ucg.Avp();
        c58718TbV.A00 = ucg.AjX();
        c58718TbV.A01 = ucg.ApI();
        if (ucg.BZ2() || c58602TZa.A0E.A0D == null) {
            c58602TZa.A01 = 0;
            interfaceC60141UAh = (InterfaceC60141UAh) this.A01.invoke(c58718TbV, new Constraints(j));
            i = c58602TZa.A01;
            i2 = 1;
        } else {
            i2 = 0;
            c58602TZa.A00 = 0;
            interfaceC60141UAh = (InterfaceC60141UAh) this.A01.invoke(c58602TZa.A0A, new Constraints(j));
            i = c58602TZa.A00;
        }
        return new C58706TbI(c58602TZa, interfaceC60141UAh, interfaceC60141UAh, i, i2);
    }
}
