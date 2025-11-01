package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.AnO */
/* loaded from: classes6.dex */
public class C22544AnO implements InterfaceC164437mA {
    @Override // p000X.InterfaceC164437mA
    public void Bp9(Drawable drawable, int i) {
        if (this instanceof B6T) {
            if (drawable instanceof C6F9) {
                ((C6F9) drawable).stop();
            }
        } else if (this instanceof B6U) {
            B6U b6u = (B6U) this;
            b6u.A00.A00.invoke(b6u.A01, Integer.valueOf(i));
        } else if (this instanceof B6S) {
            B6S b6s = (B6S) this;
            if (i < b6s.A01) {
                b6s.A00.invoke();
            }
            b6s.A01 = i;
        }
    }

    @Override // p000X.InterfaceC164437mA
    public void BpA() {
        if (this instanceof B6V) {
            B6V b6v = (B6V) this;
            C43081up c43081upA10 = AbstractC93754aD.A10();
            AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22471AmB(b6v.A00, b6v.A01, b6v.A02, null, 41), c43081upA10, 2);
        }
    }

    @Override // p000X.InterfaceC164437mA
    public void BpB() {
        if (this instanceof B6S) {
            ((B6S) this).A01 = 0;
        }
    }

    @Override // p000X.InterfaceC164437mA
    public void BpC() {
    }
}
