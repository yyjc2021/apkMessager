package p000X;

import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;

/* renamed from: X.AEe */
/* loaded from: classes5.dex */
public final class C21249AEe implements HOG {

    /* renamed from: $t */
    public final int f786$t;
    public final Object A00;
    public final Object A01;

    public C21249AEe(Object obj, Object obj2, int i) {
        this.f786$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.HOG
    public void CZ9(int i) {
        if (this.f786$t != 0) {
            ExpressionListControl.A01(AbstractC165607oQ.A0C(((ExpressionListControl) this.A01).A07), (C8I3) AbstractC93744aC.A0g(((C21227ADi) this.A00).A00(), i));
        } else {
            ((C2JG) this.A00).A05(new C22397Akx(i, 6));
            ((C31975Ewf) this.A01).A05.CZ9(i);
        }
    }
}
