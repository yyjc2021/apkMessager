package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.tabbedpager.TabbedPageIndicator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.CustomViewPager;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ijo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39224Ijo extends CustomLinearLayout implements CallerContextable {
    public static final String __redex_internal_original_name = "EmojiKeyboardView";
    public int A00;
    public int A01;
    public View A02;
    public View A03;
    public ViewGroup A04;
    public ImageButton A05;
    public ImageButton A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public AutoMeasureLinearLayoutManager A0A;
    public RecyclerView A0B;
    public FbUserSession A0C;
    public C4EB A0D;
    public C28251Dj A0E;
    public C34911ev A0F;
    public C36518HWv A0G;
    public C02P A0H;
    public C45761zk A0I;
    public HTL A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C42604KDy A0N;
    public C42604KDy A0O;
    public ViewOnTouchListenerC42245K0c A0P;
    public JWV A0Q;
    public C26147CUc A0R;
    public C37519HsE A0S;
    public TabbedPageIndicator A0T;
    public C37628Hu1 A0U;
    public MigColorScheme A0V;
    public InterfaceC77103i2 A0W;
    public CustomViewPager A0X;
    public String A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;

    public static void A00(C39224Ijo c39224Ijo) {
        C02M.A05("loadAndSetEmojisForBackside", 861609488);
        try {
            c39224Ijo.A0a = true;
            Context context = c39224Ijo.getContext();
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
            if (c39224Ijo.A0b) {
                c39224Ijo.A0X.A0U(new K35(fbUserSessionA0N, c39224Ijo));
            } else {
                TabbedPageIndicator tabbedPageIndicator = c39224Ijo.A0T;
                CustomViewPager customViewPager = c39224Ijo.A0X;
                ViewPager viewPager = tabbedPageIndicator.A08;
                if (viewPager != customViewPager) {
                    if (viewPager != null) {
                        viewPager.A0C = null;
                    }
                    if (customViewPager.A0J() == null) {
                        throw AnonymousClass001.A0P("ViewPager does not have adapter instance.");
                    }
                    tabbedPageIndicator.A08 = customViewPager;
                    customViewPager.A0C = tabbedPageIndicator;
                    tabbedPageIndicator.invalidate();
                }
                TabbedPageIndicator tabbedPageIndicator2 = c39224Ijo.A0T;
                RecyclerView recyclerView = c39224Ijo.A0B;
                tabbedPageIndicator2.A06 = recyclerView;
                tabbedPageIndicator2.A07 = new K35(fbUserSessionA0N, c39224Ijo);
                recyclerView.A1L(new C36749Hce(c39224Ijo, 4));
            }
            boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(c39224Ijo.A0Y);
            TextView textView = c39224Ijo.A08;
            if (zStringIsNullOrEmpty) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                c39224Ijo.A08.setText(c39224Ijo.A0Y);
            }
            HTL htl = c39224Ijo.A0J;
            FbUserSession fbUserSession = c39224Ijo.A0C;
            C36518HWv c36518HWv = c39224Ijo.A0G;
            AbstractC272018e.A0F(htl);
            try {
                C42604KDy c42604KDy = new C42604KDy();
                c42604KDy.A02 = (C40371pX) C272118f.A01(131187);
                c42604KDy.A09 = AnonymousClass001.A0x();
                c42604KDy.A0A = true;
                c42604KDy.A01 = fbUserSession;
                c42604KDy.A00 = context;
                c42604KDy.A04 = AbstractC36435HSq.A0s(496);
                c42604KDy.A03 = c36518HWv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c39224Ijo.A0N = c42604KDy;
                c42604KDy.A00(c39224Ijo.A0V);
                C42604KDy c42604KDy2 = c39224Ijo.A0N;
                c42604KDy2.A05 = new C27568Cxm(c39224Ijo);
                FbUserSession fbUserSession2 = c39224Ijo.A0C;
                c39224Ijo.A0O = c42604KDy2;
                C37628Hu1 c37628Hu1 = c39224Ijo.A0U;
                c37628Hu1.A00 = c42604KDy2;
                c37628Hu1.A06();
                C37519HsE c37519HsE = new C37519HsE();
                c39224Ijo.A0S = c37519HsE;
                c37519HsE.A00 = c42604KDy2;
                c37519HsE.A07();
                Map map = c37519HsE.A04;
                map.clear();
                C4GG it = c37519HsE.A02.iterator();
                int i = 0;
                while (it.hasNext()) {
                    C18N.A1N(it.next(), map, i);
                    i++;
                }
                C37519HsE c37519HsE2 = c39224Ijo.A0S;
                c37519HsE2.A01 = new JQJ(fbUserSession2, c39224Ijo);
                c39224Ijo.A0B.A19(c37519HsE2);
                C37628Hu1 c37628Hu12 = c39224Ijo.A0U;
                if (c37628Hu12 != null) {
                    c39224Ijo.A08.setVisibility(c37628Hu12.A01.size() > 0 ? 8 : 0);
                }
                int iA00 = ((C201289gp) c39224Ijo.A0M.get()).A00();
                c39224Ijo.A01 = iA00;
                List listAKD = c39224Ijo.A0W.AKD(iA00);
                if (!listAKD.isEmpty()) {
                    listAKD.get(0);
                }
                c39224Ijo.A0U.A0J(listAKD);
                C37519HsE c37519HsE3 = c39224Ijo.A0S;
                c37519HsE3.A02 = ImmutableList.copyOf((Collection) listAKD);
                c37519HsE3.A07();
                Map map2 = c37519HsE3.A04;
                map2.clear();
                C4GG it2 = c37519HsE3.A02.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    C18N.A1N(it2.next(), map2, i2);
                    i2++;
                }
                C37628Hu1 c37628Hu13 = c39224Ijo.A0U;
                if (c37628Hu13 != null) {
                    c39224Ijo.A08.setVisibility(c37628Hu13.A01.size() > 0 ? 8 : 0);
                }
                C02M.A00(-1623964948);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(2092321646);
            throw th2;
        }
    }

    public static void A01(C39224Ijo c39224Ijo) {
        C26147CUc c26147CUc = c39224Ijo.A0R;
        if (c26147CUc != null) {
            ((C40371pX) C273418w.A0D(c26147CUc.A01)).A00("Back space key", C0RG.A15);
            EBB ebb = c26147CUc.A04;
            ((OneLineComposerView) ((C136726b0) ebb).A00.A0B).A0Z.A0P.A02.dispatchKeyEvent(new KeyEvent(0, 67));
        }
    }

    public static void A02(C39224Ijo c39224Ijo) {
        if (c39224Ijo.A0b) {
            return;
        }
        TabbedPageIndicator tabbedPageIndicator = c39224Ijo.A0T;
        tabbedPageIndicator.A03 = c39224Ijo.A0B.getLeft();
        tabbedPageIndicator.invalidate();
        TabbedPageIndicator tabbedPageIndicator2 = c39224Ijo.A0T;
        tabbedPageIndicator2.A04 = c39224Ijo.getWidth() - c39224Ijo.A0B.getRight();
        tabbedPageIndicator2.invalidate();
    }

    public static void A03(C39224Ijo c39224Ijo, int i) {
        View childAt;
        float fA1t;
        int iMax;
        if (c39224Ijo.A0B.getChildCount() != 0) {
            int i2 = i - 1;
            if (c39224Ijo.A0A.A1r() >= i2) {
                childAt = c39224Ijo.A0B.getChildAt(0);
                fA1t = (c39224Ijo.A0A.A1r() * childAt.getWidth()) - childAt.getLeft();
                iMax = Math.max(i2, 0);
            } else {
                int i3 = i + 1;
                if (c39224Ijo.A0A.A1t() > i3 || c39224Ijo.A0A.A1t() >= c39224Ijo.A0U.A01.size()) {
                    return;
                }
                int iMin = Math.min(i3, ECF.A06(c39224Ijo.A0U.A01));
                childAt = c39224Ijo.A0B.getChildAt(r1.getChildCount() - 1);
                fA1t = ((c39224Ijo.A0A.A1t() * childAt.getWidth()) + c39224Ijo.A0B.getWidth()) - childAt.getLeft();
                iMax = iMin + 1;
            }
            c39224Ijo.A0B.A13((int) ((iMax * childAt.getWidth()) - fA1t), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A04(C39224Ijo c39224Ijo, int i) {
        C39198Iiw c39198Iiw;
        ImmutableList immutableList = c39224Ijo.A0U.A01;
        if (i < 0 || i >= immutableList.size()) {
            i = 0;
        }
        int i2 = c39224Ijo.A00;
        if (i != i2) {
            if (i2 >= 0 && i2 < immutableList.size()) {
                immutableList.get(c39224Ijo.A00);
            }
            c39224Ijo.A00 = i;
            C42604KDy c42604KDy = c39224Ijo.A0O;
            EmojiSet emojiSet = (EmojiSet) immutableList.get(i);
            c42604KDy.A02.A00("Tab switched", C0RG.A15);
            c42604KDy.A08 = String.valueOf(emojiSet.A01);
            boolean zA00 = emojiSet.A00();
            c42604KDy.A0A = zA00;
            if (zA00 && (c39198Iiw = c42604KDy.A06) != null && c39198Iiw.A06 != null) {
                ImmutableList immutableList2 = c39198Iiw.A09.A00;
                Preconditions.checkNotNull(immutableList2);
                C39198Iiw.A00(c39198Iiw, immutableList2);
            }
            c39224Ijo.A0X.A0S(i, false);
            int iA1r = c39224Ijo.A0A.A1r();
            for (int i3 = 0; i3 < c39224Ijo.A0B.getChildCount(); i3++) {
                c39224Ijo.A0B.getChildAt(i3).setSelected(AnonymousClass001.A1P(iA1r + i3, c39224Ijo.A00));
            }
            A03(c39224Ijo, i);
        }
    }

    public static void A05(C39224Ijo c39224Ijo, Emoji emoji) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("emoji", emoji);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c39224Ijo.A0K.get();
        C1ER.A00(C1EO.A00(bundleA0G, c39224Ijo.A0C, CallerContext.A06(C39224Ijo.class), blueServiceOperationFactory, C18M.A00(16), -1267302715), true);
    }

    private void A0F(String str) {
        int i;
        C37628Hu1 c37628Hu1 = this.A0U;
        if (c37628Hu1.A00 != null) {
            i = 0;
            while (i < c37628Hu1.A01.size()) {
                if (Objects.equal(str, c37628Hu1.A00.AsA(c37628Hu1.A01.get(i)))) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        this.A0S.A03 = str;
        if (i >= 0) {
            A04(this, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1199245847);
        super.onAttachedToWindow();
        this.A0D.Cm1();
        C0DX.A0C(-71836131, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(994675533);
        C42604KDy c42604KDy = this.A0N;
        if (c42604KDy != null && !AbstractC29281Ij.A0A(c42604KDy.A08)) {
            C48c c48cA0V = C18P.A0V(this.A0L);
            c48cA0V.CkF(JK3.A05, this.A0N.A08);
            c48cA0V.commit();
        }
        this.A0D.DGl();
        super.onDetachedFromWindow();
        C0DX.A0C(1139330429, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C37518HsD c37518HsD;
        I02 i02;
        C42604KDy c42604KDy = this.A0N;
        if (c42604KDy != null) {
            Set set = c42604KDy.A09;
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    I02 i022 = ((C37518HsD) it.next()).A09;
                    if (i022 != null && i022.A0Y) {
                        return true;
                    }
                }
            }
            C39198Iiw c39198Iiw = c42604KDy.A06;
            if (c39198Iiw != null && (c37518HsD = c39198Iiw.A06) != null && (i02 = c37518HsD.A09) != null && i02.A0Y) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C39198Iiw c39198Iiw;
        C39198Iiw c39198Iiw2;
        C42604KDy c42604KDy;
        super.onLayout(z, i, i2, i3, i4);
        if (this.A0G != null && (c42604KDy = this.A0N) != null && c42604KDy.A08 == null) {
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A0L);
            C28051Cd c28051Cd = JK3.A05;
            if (fbSharedPreferencesA0Q.BRj(c28051Cd)) {
                A0F(C18N.A0Q(this.A0L).BGI(c28051Cd, null));
            }
        }
        C42604KDy c42604KDy2 = this.A0N;
        if (c42604KDy2 != null && z && c42604KDy2.A0A && (c39198Iiw2 = c42604KDy2.A06) != null && c39198Iiw2.A06 != null) {
            ImmutableList immutableList = c39198Iiw2.A09.A00;
            Preconditions.checkNotNull(immutableList);
            C39198Iiw.A00(c39198Iiw2, immutableList);
        }
        if (this.A0c && (c39198Iiw = this.A0N.A06) != null && c39198Iiw.A0B) {
            ImmutableList immutableList2 = c39198Iiw.A09.A00;
            if (immutableList2 != null && immutableList2.isEmpty()) {
                int iA00 = ((C201289gp) this.A0M.get()).A00();
                this.A01 = iA00;
                List listAKD = this.A0W.AKD(iA00);
                if (!listAKD.isEmpty()) {
                    listAKD.get(0);
                }
                A0F(String.valueOf(((EmojiSet) listAKD.get(1)).A01));
            }
            this.A0c = false;
        }
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > 0 && size2 > 0) {
            boolean zA1S = AnonymousClass001.A1S(this.A0G);
            Resources resources = getResources();
            C37821Hy3 c37821Hy3 = new C37821Hy3();
            C24750yX.A0G(resources, 1);
            this.A0G = AbstractC36517HWu.A00(resources, c37821Hy3, size, size2 - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190092));
            if (!zA1S && !this.A0a) {
                A00(this);
                this.A0c = true;
            }
        }
        super.onMeasure(i, i2);
        A02(this);
    }
}
