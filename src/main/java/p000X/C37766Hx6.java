package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hx6 */
/* loaded from: classes8.dex */
public final class C37766Hx6 extends C62082rd {
    public static final String __redex_internal_original_name = "NativeTemplatesTabbedFragment";
    public ViewPager A00;
    public FbUserSession A01;
    public TabbedViewPagerIndicator A02;
    public C37440Hqh A03;
    public List A05;
    public InterfaceC12370Yv A07;
    public String A04 = "";
    public boolean A06 = false;
    public final C0M4 A09 = new C27801Bb(this, 114764);
    public final C0M4 A08 = C271818c.A00(16618);

    public static void A01(C37766Hx6 c37766Hx6, List list) {
        c37766Hx6.A00.A0V(c37766Hx6.A07);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C38020I4n c38020I4nA1A = ECF.A0S(it).A1A();
                if (c38020I4nA1A != null && c38020I4nA1A.A0t(-135387835) != null) {
                    List list2 = c37766Hx6.A05;
                    int iA0I = c37766Hx6.A00.A0I();
                    C36705Hbs c36705Hbs = (C36705Hbs) c37766Hx6.A09.get();
                    Context context = c36705Hbs.A00;
                    K37 k37 = new K37(c37766Hx6, c36705Hbs.A01(AbstractC22358AkJ.A0N(context), null).A00(context), list2, iA0I);
                    c37766Hx6.A07 = k37;
                    c37766Hx6.A00.A0U(k37);
                    return;
                }
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = ECJ.A09(this);
        if (this.A05 == null) {
            this.A05 = ImmutableList.m410of();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1897848863);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0526);
        this.A02 = (TabbedViewPagerIndicator) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa5);
        this.A00 = (ViewPager) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa8);
        C0X0 c0x0 = this.mFragmentManager;
        List list = this.A05;
        String str = this.A04;
        C37440Hqh c37440Hqh = new C37440Hqh(c0x0);
        c37440Hqh.A02 = list;
        c37440Hqh.A00 = AbstractC36435HSq.A0f();
        c37440Hqh.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c37440Hqh;
        this.A00.A0T(c37440Hqh);
        this.A02.A07(this.A00);
        A01(this, this.A05);
        C0DX.A08(-618742233, iA02);
        return viewA0C;
    }
}
