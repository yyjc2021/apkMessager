package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EKW extends C4K7 {
    public final List A00;
    public final C30370EKc A01;
    public final Map A02;
    public final Map A03;

    public EKW(C30370EKc c30370EKc) {
        C24750yX.A0G(c30370EKc, 1);
        this.A01 = c30370EKc;
        this.A00 = AnonymousClass001.A0t();
        this.A02 = AnonymousClass001.A0w();
        this.A03 = AnonymousClass001.A0w();
        A0D(true);
    }

    public final void A0J(List list, Map map, Map map2) {
        C24750yX.A0J(map, map2);
        List list2 = this.A00;
        list2.clear();
        list2.addAll(list);
        Map map3 = this.A02;
        map3.clear();
        map3.putAll(map);
        Map map4 = this.A03;
        map4.clear();
        map4.putAll(map2);
        A07();
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        C24750yX.A0G(c44c, 0);
        if (getItemViewType(i) != 0) {
            C30372EKe c30372EKe = (C30372EKe) c44c;
            List list = this.A00;
            UserKey userKey = (UserKey) list.get(i);
            String strA0c = AnonymousClass001.A0c(list.get(i), this.A02);
            C24750yX.A0G(userKey, 0);
            c30372EKe.A01.A03(C53512a1.A02(userKey));
            c30372EKe.A00.A01(strA0c, false);
            return;
        }
        C30378EKk c30378EKk = (C30378EKk) c44c;
        int size = this.A00.size() - 3;
        C22682Api c22682Api = c30378EKk.A00;
        c22682Api.A00 = size;
        c22682Api.invalidateSelf();
        View view = c30378EKk.A0I;
        if (view == null) {
            C24750yX.A0K(view, "null cannot be cast to non-null type android.widget.ImageView");
            throw C0RU.createAndThrow();
        }
        ((ImageView) view).setImageDrawable(c22682Api);
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C24750yX.A0G(viewGroup, 0);
        LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
        if (i != 0) {
            View viewInflate = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e04af, viewGroup, false);
            List list = C44C.A0J;
            if (viewInflate == null) {
                C24750yX.A0F(viewInflate);
            }
            return new C30372EKe(viewInflate);
        }
        View viewInflate2 = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e04b0, viewGroup, false);
        C30370EKc c30370EKc = this.A01;
        Resources resources = c30370EKc.A01;
        C24750yX.A0G(resources, 1);
        resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        C22682Api c22682Api = new C22682Api(new C22683Apj(resources, Typeface.DEFAULT_BOLD, c30370EKc.A00.getColor(C01872._name_removed__res_0x7f180336), viewGroup.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b), -12303292, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19014b)));
        List list2 = C44C.A0J;
        if (viewInflate2 == null) {
            C24750yX.A0F(viewInflate2);
        }
        return new C30378EKk(viewInflate2, c22682Api);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return (int) Math.min(this.A00.size(), 4.0d);
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        if (getItemViewType(i) == 0) {
            return -1L;
        }
        return ((UserKey) this.A00.get(i)).f3830id.hashCode();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return (this.A00.size() <= 4 || i != 3) ? 1 : 0;
    }
}
