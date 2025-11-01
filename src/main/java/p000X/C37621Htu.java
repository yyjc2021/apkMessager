package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import java.util.List;

/* renamed from: X.Htu */
/* loaded from: classes8.dex */
public final class C37621Htu extends C0X5 {
    public Context A00;
    public JNI A01;
    public C42568KCo A02;
    public List A03;

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return this.A00.getString(2132033942);
    }

    @Override // p000X.C0X5
    public int A0D() {
        List list = this.A03;
        return (list.size() / 7) + (C18O.A1T(list.size() % 7) ? 1 : 0);
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        int i2 = i * 7;
        List list = this.A03;
        List listSubList = list.subList(i2, Math.min(i2 + 7, list.size()));
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0124, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        viewGroup.addView(viewGroup2);
        AbstractC22357AkI.A1T(viewGroup2, listSubList, 0);
        JE8.A00(viewGroup2, listSubList.size(), false);
        int size = listSubList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object tag = viewGroup2.getChildAt(i3).getTag();
            if (tag == null) {
                throw AnonymousClass001.A0O();
            }
            ((C41696Jly) tag).A01((C41860Jqg) listSubList.get(i3));
        }
        return viewGroup2;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, view, obj);
        if (view == obj) {
            return zA0Q;
        }
        return false;
    }

    public final void A0J(int i) {
        List list = this.A03;
        C41860Jqg c41860Jqg = (C41860Jqg) ((i < 0 || i >= list.size()) ? (C41860Jqg) C18N.A0p(list) : list.get(i));
        c41860Jqg.A07 = true;
        C41860Jqg.A00(c41860Jqg);
    }
}
