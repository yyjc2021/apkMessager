package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TbK */
/* loaded from: classes11.dex */
public final class C58708TbK implements InterfaceC60141UAh {

    /* renamed from: $t */
    public final int f3353$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C58708TbK(int i, int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3353$t = i3;
        this.A02 = obj4;
        this.A05 = obj;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = obj2;
        this.A04 = obj3;
    }

    @Override // p000X.InterfaceC60141UAh
    public Map AYY() {
        return (Map) (this.f3353$t != 0 ? this.A02 : this.A03);
    }

    @Override // p000X.InterfaceC60141UAh
    public Function1 BBU() {
        return (Function1) this.A04;
    }

    @Override // p000X.InterfaceC60141UAh
    public void ChG() {
        Function1 function1;
        AbstractC56446S6v abstractC56446S6v;
        if (this.f3353$t != 0) {
            function1 = (Function1) this.A03;
            abstractC56446S6v = (AbstractC56446S6v) this.A05;
        } else {
            function1 = (Function1) this.A02;
            abstractC56446S6v = ((C58686Tay) this.A05).A00;
        }
        function1.invoke(abstractC56446S6v.A08);
    }

    @Override // p000X.InterfaceC60141UAh
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60141UAh
    public int getWidth() {
        return this.A01;
    }
}
