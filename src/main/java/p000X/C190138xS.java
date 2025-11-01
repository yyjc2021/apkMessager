package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8xS */
/* loaded from: classes5.dex */
public final class C190138xS extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f577$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C190138xS(Object obj, int i) {
        Class cls;
        String strA00;
        int i2;
        int i3;
        String strA002;
        this.f577$t = i;
        switch (i) {
            case 0:
                cls = C195469Jt.class;
                strA00 = "onLongClick(Lcom/facebook/litho/LongClickEvent;)Z";
                i2 = 0;
                i3 = 1;
                strA002 = "onLongClick";
                break;
            case 1:
                cls = C9WQ.class;
                strA00 = "notifyObservers(Ljava/lang/Object;)V";
                i2 = 0;
                i3 = 1;
                strA002 = "notifyObservers";
                break;
            case 2:
                cls = C9WN.class;
                strA00 = "notifyObservers(Ljava/lang/Object;)V";
                i2 = 0;
                i3 = 1;
                strA002 = "notifyObservers";
                break;
            case 3:
                cls = C189628wW.class;
                strA00 = "provideGridLayoutInputItem(I)Lcom/facebook/rtc/views/omnigrid/GridLayoutInputItem;";
                i2 = 0;
                i3 = 1;
                strA002 = "provideGridLayoutInputItem";
                break;
            default:
                cls = C1932699w.class;
                strA00 = AbstractC56223RyW.A00(4);
                i2 = 0;
                i3 = 1;
                strA002 = AbstractC36434HSp.A00(8);
                break;
        }
        super(i3, obj, cls, strA002, strA00, i2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f577$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                Function0 function0 = ((C195469Jt) this.receiver).A01;
                if (function0 != null) {
                    function0.invoke();
                }
                return AnonymousClass001.A0K();
            case 1:
            case 2:
            default:
                C24750yX.A0G(obj, 0);
                ((AnonymousClass794) this.receiver).A09(obj);
                break;
            case 3:
                return ((C189628wW) this.receiver).A0A.get(AnonymousClass001.A01(obj));
            case 4:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C1932699w c1932699w = (C1932699w) this.receiver;
                C56352S2h c56352S2h = c1932699w.A00;
                if (!zA1U) {
                    c56352S2h.A0A.sendEmptyMessage(1);
                    c1932699w.removeCallbacks(c1932699w.A02);
                    c1932699w.A03 = false;
                    break;
                } else {
                    c56352S2h.A0A.removeMessages(1);
                    if (!c56352S2h.A03) {
                        c56352S2h.A03 = true;
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
