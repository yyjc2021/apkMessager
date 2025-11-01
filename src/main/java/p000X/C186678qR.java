package p000X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qR */
/* loaded from: classes5.dex */
public final class C186678qR extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f451$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186678qR(int i, Object obj, Object obj2) {
        super(1);
        this.f451$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C186418px c186418px;
        C206669r6 c206669r6;
        boolean zA1V;
        switch (this.f451$t) {
            case 0:
                C133776Qc c133776Qc = (C133776Qc) obj;
                C24750yX.A0G(c133776Qc, 0);
                C7t9 c7t9 = (C7t9) this.A00;
                MotionEvent motionEventA00 = c133776Qc.A00();
                InterfaceC21908AcS interfaceC21908AcS = ((C169427vv) this.A01).A03;
                View viewA01 = c133776Qc.A01();
                C24750yX.A0G(interfaceC21908AcS, 1);
                if (c7t9.A06) {
                    c7t9.A01 = interfaceC21908AcS;
                    c7t9.A00 = viewA01;
                    if (motionEventA00.getAction() == 0) {
                        c7t9.A02 = false;
                    }
                    c7t9.A03.onTouchEvent(motionEventA00);
                    if (motionEventA00.getAction() == 3) {
                        c7t9.A01 = null;
                        c7t9.A00 = null;
                    }
                    zA1V = c7t9.A05;
                } else {
                    zA1V = false;
                }
                return Boolean.valueOf(zA1V);
            case 1:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C169427vv c169427vv = (C169427vv) this.A01;
                InterfaceC22181AhA interfaceC22181AhA = c169427vv.A00;
                if (interfaceC22181AhA != null) {
                    interfaceC22181AhA.Bud(AbstractC480329m.A00((C479229a) this.A00), c4b5A0F.A00(), c169427vv.A03);
                    break;
                }
                break;
            case 2:
                C1731386m c1731386m = (C1731386m) this.A01;
                InterfaceC22052Aeo interfaceC22052Aeo = c1731386m.A00;
                AbstractC480329m.A00((C479229a) this.A00);
                interfaceC22052Aeo.Bv4(c1731386m.A01, c1731386m.A02);
                break;
            case 3:
                C170777yA c170777yA = (C170777yA) this.A01;
                c170777yA.A02.CO3(((C479229a) this.A00).A06, c170777yA.A06, c170777yA.A07);
                break;
            case 4:
                AbstractC165617oR.A0F(obj).A00().getLocationOnScreen(new int[2]);
                C170667xy c170667xy = (C170667xy) this.A01;
                InterfaceC22059Aev interfaceC22059Aev = c170667xy.A03;
                if (interfaceC22059Aev != null) {
                    interfaceC22059Aev.Bna(((C479229a) this.A00).A06, c170667xy.A04);
                    break;
                }
                break;
            case 5:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                if (!((Boolean) c1075453g.A00).booleanValue() && (c186418px = ((C170497xh) this.A01).A00) != null && (c206669r6 = (C206669r6) c186418px.A01) != null) {
                    C140706i8.A00(c206669r6.A00, 2L, null, 4L);
                    c1075453g.A00();
                    break;
                }
                break;
            default:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                C7t9 c7t92 = ((AnonymousClass854) this.A01).A02;
                zA1V = false;
                if (c7t92 != null) {
                    zA1V = AbstractC165627oS.A1V(c7t92.A00(c112665Pu.A00(), c112665Pu.A01(), (InterfaceC21908AcS) this.A00) ? 1 : 0);
                }
                return Boolean.valueOf(zA1V);
        }
        return C0Es.A00;
    }
}
