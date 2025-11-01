package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: X.8K1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8K1 extends C0X5 {
    public List A00 = C17700kr.A00;
    public final Context A01;

    public C8K1(Context context) {
        this.A01 = context;
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.size();
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        View view;
        C24750yX.A0G(obj, 0);
        Object tag = null;
        if ((obj instanceof View) && (view = (View) obj) != null) {
            tag = view.getTag();
        }
        int i = 0;
        for (Object obj2 : this.A00) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            int type = ((InterfaceC22286Aj6) obj2).getType();
            if ((tag instanceof Integer) && type == AnonymousClass001.A01(tag)) {
                return i;
            }
            i = i2;
        }
        return -2;
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        InterfaceC22286Aj6 interfaceC22286Aj6 = (InterfaceC22286Aj6) this.A00.get(i);
        View viewB1r = interfaceC22286Aj6.B1r(this.A01);
        viewB1r.setTag(Integer.valueOf(interfaceC22286Aj6.getType()));
        viewGroup.addView(viewB1r);
        return viewB1r;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        viewGroup.removeView(obj instanceof View ? (View) obj : null);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        C24750yX.A0I(view, obj);
        return view.equals(obj);
    }
}
