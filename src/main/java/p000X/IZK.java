package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes8.dex */
public final class IZK extends AbstractC41979JtA {
    public Context A00;
    public View A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public J8Q A06;
    public C40760JRf A07;
    public JY3 A08;
    public C40761JRg A09;
    public JNL A0A;
    public List A0B;

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(IZK izk, C6HZ c6hz, JZM jzm) {
        if (izk.A01 == null) {
            ViewGroup viewGroup = ((AbstractC41979JtA) izk).A04;
            if (izk.A06.A01.A1N()) {
                boolean zA06 = AbstractC36435HSq.A0v(izk.A05).A06();
                int i = C01932._name_removed__res_0x7f1e03af;
                if (!zA06) {
                    i = R.layout._name_removed__res_0x7f0e0006;
                }
                View viewA0C = ECF.A0C((LayoutInflater) izk.A04.get(), viewGroup, i);
                izk.A01 = viewA0C;
                izk.A0B = ImmutableList.m413of((Object) new C38777IYr(viewA0C, izk), (Object) new C38776IYq(izk.A01, izk), (Object) new IYs(izk.A01, izk));
                Resources resources = viewGroup.getResources();
                if (AbstractC36435HSq.A0I(resources) == 1) {
                    View viewA02 = AbstractC07540Bh.A02(izk.A01, R.id._name_removed__res_0x7f0b03b4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewA02.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = resources.getDimensionPixelSize(2132344837);
                    layoutParams.gravity = 8388661;
                    viewA02.setLayoutParams(layoutParams);
                }
                viewGroup.addView(izk.A01);
            }
        }
        A01(izk, c6hz, jzm);
        View view = izk.A01;
        if (view != null) {
            view.bringToFront();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(IZK izk, C6HZ c6hz, JZM jzm) {
        boolean z;
        Preconditions.checkNotNull(izk.A0B);
        boolean zA1W = C18O.A1W(c6hz, C6HZ.A02);
        boolean zA0P = izk.A0P();
        boolean zA1W2 = C18O.A1W(jzm.A00, EnumC39799Iv6.A05);
        boolean zA0I = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J});
        if (zA1W && zA0P && !zA1W2) {
            z = true;
            if (zA0I) {
            }
        } else {
            z = false;
        }
        boolean z2 = izk.A08() == EnumC39741IuA.A02;
        for (AbstractViewOnClickListenerC38781IZb abstractViewOnClickListenerC38781IZb : izk.A0B) {
            boolean z3 = abstractViewOnClickListenerC38781IZb instanceof IYs;
            if (z3) {
                if (!((IYs) abstractViewOnClickListenerC38781IZb).A00.A07.A01) {
                    abstractViewOnClickListenerC38781IZb.A00.setVisibility(8);
                } else if (!z || (((AbstractC41979JtA) izk).A05.A02.A0B.A0F && (z3 || (abstractViewOnClickListenerC38781IZb instanceof C38777IYr)))) {
                    abstractViewOnClickListenerC38781IZb.A01.A02();
                } else {
                    C38783IZd c38783IZd = abstractViewOnClickListenerC38781IZb.A01;
                    if (z2) {
                        c38783IZd.A01();
                    } else {
                        c38783IZd.A03();
                    }
                }
            } else if (!(abstractViewOnClickListenerC38781IZb instanceof C38776IYq)) {
                IZK izk2 = ((C38777IYr) abstractViewOnClickListenerC38781IZb).A00;
                if (!izk2.A07.A00 || izk2.A09.A00) {
                    abstractViewOnClickListenerC38781IZb.A00.setVisibility(8);
                } else {
                    if (z) {
                    }
                    abstractViewOnClickListenerC38781IZb.A01.A02();
                }
            } else if (QV5.A00(((C38776IYq) abstractViewOnClickListenerC38781IZb).A00.A00.getPackageManager()).size() <= 1) {
                abstractViewOnClickListenerC38781IZb.A00.setVisibility(8);
            } else {
                if (z) {
                }
                abstractViewOnClickListenerC38781IZb.A01.A02();
            }
        }
    }
}
