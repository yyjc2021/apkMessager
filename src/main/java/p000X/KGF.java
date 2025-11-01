package p000X;

import android.text.Layout;
import com.facebook.rendercore.text.RCTextView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KGF implements InterfaceC883549s {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ IRQ A02;
    public final /* synthetic */ C0K4 A03;
    public final /* synthetic */ Function1 A04;

    public KGF(C2JG c2jg, C2JG c2jg2, IRQ irq, C0K4 c0k4, Function1 function1) {
        this.A00 = c2jg;
        this.A01 = c2jg2;
        this.A03 = c0k4;
        this.A02 = irq;
        this.A04 = function1;
    }

    @Override // p000X.InterfaceC883549s
    public C2K7 ABU(C49442Fu c49442Fu, Object obj, Object obj2) {
        RCTextView rCTextView;
        Layout layout;
        C24750yX.A0G(c49442Fu, 1);
        C24750yX.A0G(obj, 1);
        if ((obj instanceof RCTextView) && (rCTextView = (RCTextView) obj) != null && (layout = rCTextView.A0B) != null) {
            C2JG c2jg = this.A00;
            C2JG c2jg2 = this.A01;
            C0K4 c0k4 = this.A03;
            IRQ irq = this.A02;
            Function1 function1 = this.A04;
            if (!AbstractC165627oS.A1Y(c2jg) && !AbstractC165627oS.A1Y(c2jg2)) {
                CharSequence text = layout.getText();
                C24750yX.A0C(text);
                if (AbstractC18130li.A0S(text, (CharSequence) c0k4.getValue())) {
                    irq.A08.invoke();
                    c2jg.A01();
                    if (irq.A0F) {
                        irq.A06.invoke();
                    }
                }
            }
            AbstractC22353AkE.A1V(function1, layout.getLineCount());
        }
        return new C2K7(C43670KjE.A00);
    }

    @Override // p000X.InterfaceC883549s
    public boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return !C2HV.A02(obj, obj2);
    }
}
