package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import java.util.List;

/* renamed from: X.Htw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37623Htw extends C0X5 {
    public int A00;
    public Context A01;
    public C42567KCn A02;
    public C40853JVf A03;
    public List A04;

    private final int A00() {
        int i = this.A00;
        if (i >= 0) {
            return i;
        }
        Resources resources = this.A01.getResources();
        int iMin = Math.min(resources.getDisplayMetrics().widthPixels / AbstractC36436HSr.A08(resources), 7);
        this.A00 = iMin;
        return iMin;
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return this.A01.getString(2132020152);
    }

    @Override // p000X.C0X5
    public int A0D() {
        List list = this.A04;
        int i = 0;
        if (list == null) {
            return 0;
        }
        int size = list.size() / Math.max(1, A00());
        if (A00() > 0 && AbstractC22359AkK.A05(this.A04) % A00() > 0) {
            i = 1;
        }
        return size + i;
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        List list;
        C24750yX.A0G(viewGroup, 0);
        int iA00 = i * A00();
        List list2 = this.A04;
        List listSubList = null;
        if (list2 != null) {
            int iMin = Math.min(A00() + iA00, list2.size());
            if (Integer.valueOf(iMin) != null && (list = this.A04) != null) {
                listSubList = list.subList(iA00, iMin);
            }
        }
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0124, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        viewGroup.addView(viewGroup2);
        C24750yX.A0G(viewGroup2, 1);
        if (this.A04 != null) {
            if (listSubList == null) {
                throw AnonymousClass001.A0O();
            }
            JE8.A00(viewGroup2, listSubList.size(), true);
            int size = listSubList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object tag = viewGroup2.getChildAt(i2).getTag();
                if (tag == null) {
                    throw AnonymousClass001.A0O();
                }
                ((C41696Jly) tag).A01((C41860Jqg) listSubList.get(i2));
            }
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

    public final void A0J() {
        C41860Jqg c41860Jqg;
        List list = this.A04;
        if (list == null || (c41860Jqg = (C41860Jqg) C18N.A0p(list)) == null) {
            return;
        }
        c41860Jqg.A07 = true;
        C41860Jqg.A00(c41860Jqg);
        C40853JVf c40853JVf = this.A03;
        if (c40853JVf != null) {
            boolean z = c41860Jqg.A06;
            c40853JVf.A00(z ? 0 : c41860Jqg.A00, c41860Jqg.A01, z);
        }
    }
}
