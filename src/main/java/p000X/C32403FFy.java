package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.FFy */
/* loaded from: classes7.dex */
public final class C32403FFy extends AbstractC37282HmN implements Filterable, CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(C32403FFy.class);
    public static final String __redex_internal_original_name = "FRXFriendsAutoCompleteAdapter";
    public Context A00;
    public InterfaceC76673fl A01;
    public EOR A02;
    public List A03;

    @Override // p000X.AbstractC37282HmN
    public View A01(int i, ViewGroup viewGroup) {
        return ECF.A0C(LayoutInflater.from(this.A00), viewGroup, C01932._name_removed__res_0x7f1e0248);
    }

    @Override // p000X.AbstractC37282HmN
    public void A02(View view, Object obj, int i) {
        if (obj != null) {
            User user = (User) obj;
            View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b0906);
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(user.A06(), null);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(InterfaceC84623wX.A09);
            AbstractC1286864n.A05(viewRequireViewById, new C53F(c53gA0E), interfaceC162197iLA02, A04);
            ((TextView) view.requireViewById(R.id._name_removed__res_0x7f0b0903)).setText(AbstractC22353AkE.A0z(user));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A03.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.A02;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.A03.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
