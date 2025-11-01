package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import java.util.List;
import java.util.Set;

/* renamed from: X.NLw */
/* loaded from: classes9.dex */
public abstract class AbstractC48709NLw {
    public static final int[] A0C = new int[2];
    public String A00;
    public final C48664NFn A01;
    public final Integer A02;
    public final Object A03;
    public final List A04 = AnonymousClass001.A0t();
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final ViewGroup A09;
    public final AbstractC48709NLw A0A;
    public final Set A0B;

    public AbstractC48709NLw(ViewGroup viewGroup, AbstractC48709NLw abstractC48709NLw, C48664NFn c48664NFn, Integer num, Object obj) {
        this.A01 = c48664NFn;
        this.A0A = abstractC48709NLw;
        this.A09 = viewGroup;
        this.A03 = obj;
        this.A02 = num;
        Integer num2 = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num2, new C50366OOc(this, 21));
        this.A05 = AnonymousClass016.A00(num2, new C50366OOc(this, 19));
        this.A06 = AnonymousClass016.A00(num2, new C50366OOc(this, 20));
        this.A08 = AnonymousClass016.A00(num2, new C50366OOc(this, 22));
        this.A0B = AbstractC23750vr.A07("DecorView", "LinearLayout", "FrameLayout", "GenericDraweeView", C18M.A00(302), "Row", "Column", "Image", "Text", "LithoView", "LithoRecyclerView", "WrapComponent", "DebugComponent", "FbLinearLayout", "FbMeasureBlockingFrameLayout", "FbSwipeRefreshLayout", "TouchInterceptorFrameLayout", AbstractC36434HSp.A00(183));
    }

    public static final AbstractC48709NLw A02(EnumC46594MHc enumC46594MHc, AbstractC48709NLw abstractC48709NLw) {
        if (enumC46594MHc == abstractC48709NLw.A07.getValue()) {
            return abstractC48709NLw;
        }
        AbstractC48709NLw abstractC48709NLwA03 = abstractC48709NLw.A03();
        if (abstractC48709NLwA03 != null) {
            return A02(enumC46594MHc, abstractC48709NLwA03);
        }
        return null;
    }

    public AbstractC48709NLw A03() {
        if (this instanceof LaQ) {
            return ((LaQ) this).A01;
        }
        if (!(this instanceof C45235LaN)) {
            return this.A0A;
        }
        C45235LaN c45235LaN = (C45235LaN) this;
        return c45235LaN instanceof C45232LaK ? ((C45232LaK) c45235LaN).A01 : c45235LaN.A01;
    }

    public boolean A04() {
        Object tag;
        if (!(this instanceof LaR) || (tag = ((View) this.A03).getTag(R.id._name_removed__res_0x7f0b0849)) == null) {
            return false;
        }
        return AnonymousClass001.A1U(tag);
    }

    public boolean A05() {
        if (this instanceof C45234LaM) {
            return AnonymousClass001.A1O(((View) this.A03).getVisibility());
        }
        if (this instanceof C45233LaL) {
            return true;
        }
        if (this instanceof LaR) {
            View view = (View) this.A03;
            return view.isShown() && view.isAttachedToWindow();
        }
        if (((C45235LaN) this) instanceof C45232LaK) {
            return !(r1.A03 instanceof C36473HUo);
        }
        return true;
    }
}
