package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hu1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37628Hu1 extends C0X5 {
    public InterfaceC44559Kyf A00;
    public Object A02;
    public final InterfaceC88614Az A05 = (InterfaceC88614Az) C272118f.A01(147528);
    public ImmutableList A01 = ImmutableList.m410of();
    public final Queue A03 = C18N.A11();
    public final C0AF A04 = new C0AF();

    public static void A00(ViewGroup viewGroup, C37628Hu1 c37628Hu1, Object obj) {
        List list;
        int iAuh = c37628Hu1.A00.Auh(obj);
        View view = null;
        if (iAuh != -1) {
            list = (List) AbstractC07690Bw.A00(c37628Hu1.A04, iAuh);
            if (list != null && list.size() > 0) {
                view = (View) list.remove(AbstractC22353AkE.A05(list, 1));
            }
        } else {
            list = null;
        }
        View viewBNy = c37628Hu1.A00.BNy(view, obj);
        if (view != null && viewBNy != view) {
            list.add(view);
        }
        viewGroup.addView(viewBNy);
    }

    public static void A01(FbUserSession fbUserSession, C37628Hu1 c37628Hu1) {
        if (c37628Hu1.A03.isEmpty()) {
            return;
        }
        Integer num = C0RG.A0C;
        c37628Hu1.A05.DDo(num, C0RG.A00, new RunnableC43023KUx(fbUserSession, c37628Hu1), "TabbedPagerAdapter");
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01.size();
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        int iIndexOf = this.A01.indexOf(((J4P) obj).A02);
        if (iIndexOf < 0) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        E e = this.A01.get(i);
        J4P j4p = new J4P();
        j4p.A00 = i;
        j4p.A01 = frameLayoutA08;
        j4p.A02 = e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03.offer(j4p);
        viewGroup.addView(frameLayoutA08);
        A01(AbstractC93754aD.A0N(context), this);
        return j4p;
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        if (obj != null) {
            J4P j4p = (J4P) obj;
            this.A02 = j4p.A02;
            if (this.A03.remove(j4p)) {
                A00(j4p.A01, this, this.A01.get(i));
            }
        }
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        J4P j4p = (J4P) obj;
        ViewGroup viewGroup2 = j4p.A01;
        viewGroup.removeView(viewGroup2);
        this.A03.remove(j4p);
        if (viewGroup2.getChildCount() > 0) {
            InterfaceC44559Kyf interfaceC44559Kyf = this.A00;
            Object obj2 = j4p.A02;
            int iAuh = interfaceC44559Kyf.Auh(obj2);
            if (iAuh != -1) {
                C0AF c0af = this.A04;
                List listA0u = (List) AbstractC07690Bw.A00(c0af, iAuh);
                if (listA0u == null) {
                    listA0u = AnonymousClass001.A0u(3);
                    c0af.A08(iAuh, listA0u);
                }
                View viewA0N = AbstractC36436HSr.A0N(viewGroup2);
                viewGroup2.removeView(viewA0N);
                if (listA0u.size() < 3) {
                    this.A00.CeH(obj2);
                    listA0u.add(viewA0N);
                }
            }
        }
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return view == ((J4P) obj).A01;
    }

    public void A0J(List list) {
        Preconditions.checkNotNull(list);
        this.A01 = ImmutableList.copyOf((Collection) list);
        A06();
    }
}
