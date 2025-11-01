package p000X;

import com.google.common.base.Function;

/* renamed from: X.KIw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42724KIw implements Function {

    /* renamed from: $t */
    public final int f2434$t;

    public C42724KIw(int i) {
        this.f2434$t = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        HT4 ht4;
        Class<C58462jc> cls;
        int i;
        int i2;
        switch (this.f2434$t) {
            case 0:
            case 2:
            case 7:
            case 10:
            case 12:
                return ((C58462jc) obj).A0y();
            case 1:
                return AbstractC36435HSq.A1J(obj);
            case 3:
            case 5:
                ht4 = (HT4) obj;
                cls = C58462jc.class;
                i = -243669009;
                i2 = 94110131;
                break;
            case 4:
                return AbstractC36435HSq.A1J(obj);
            case 6:
            case 9:
                return ((HT4) obj).A0t(1565793390);
            case 8:
            case 13:
                ht4 = (HT4) obj;
                cls = C58462jc.class;
                i = 1913970260;
                i2 = -906014849;
                break;
            case 11:
                return ((HT4) obj).A0L(-1475389407, C58462jc.class, 1109187002);
            default:
                return null;
        }
        return ht4.A0L(i2, cls, i);
    }
}
