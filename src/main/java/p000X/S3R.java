package p000X;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S3R extends View.DragShadowBuilder {
    public long A00;
    public InterfaceC60178UCi A01;
    public Function1 A02;

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        C58667Tae c58667Tae = new C58667Tae();
        InterfaceC60178UCi interfaceC60178UCi = this.A01;
        long j = this.A00;
        EnumC56738STv enumC56738STv = EnumC56738STv.A02;
        Canvas canvas2 = AbstractC58481TIl.A00;
        C58649TaM c58649TaM = new C58649TaM();
        c58649TaM.A00 = canvas;
        Function1 function1 = this.A02;
        C58450TGl c58450TGl = c58667Tae.A02;
        InterfaceC60178UCi interfaceC60178UCi2 = c58450TGl.A02;
        EnumC56738STv enumC56738STv2 = c58450TGl.A03;
        UB7 ub7 = c58450TGl.A01;
        long j2 = c58450TGl.A00;
        c58450TGl.A02 = interfaceC60178UCi;
        c58450TGl.A03 = enumC56738STv;
        c58450TGl.A01 = c58649TaM;
        c58450TGl.A00 = j;
        c58649TaM.CtZ();
        function1.invoke(c58667Tae);
        c58649TaM.CsS();
        c58450TGl.A02 = interfaceC60178UCi2;
        c58450TGl.A03 = enumC56738STv2;
        c58450TGl.A01 = ub7;
        c58450TGl.A00 = j2;
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        InterfaceC60178UCi interfaceC60178UCi = this.A01;
        long j = this.A00;
        point.set(interfaceC60178UCi.Csv(interfaceC60178UCi.DF5(AbstractC36440HSv.A00(j))), interfaceC60178UCi.Csv(interfaceC60178UCi.DF5(AbstractC56224RyX.A03(j))));
        point2.set(point.x / 2, point.y / 2);
    }
}
