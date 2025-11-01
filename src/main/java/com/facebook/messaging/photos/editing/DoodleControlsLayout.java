package com.facebook.messaging.photos.editing;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.widget.CustomFrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0SN;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C2IP;
import p000X.C37622Htv;
import p000X.C37623Htw;
import p000X.C38783IZd;
import p000X.C39192IiH;
import p000X.C40809JTk;
import p000X.C40853JVf;
import p000X.C41860Jqg;
import p000X.C42567KCn;
import p000X.C42570KCq;
import p000X.C42571KCr;
import p000X.C56642gE;
import p000X.InterfaceC77103i2;
import p000X.JE9;
import p000X.JED;
import p000X.JEJ;
import p000X.JNW;
import p000X.JQG;
import p000X.ViewOnClickListenerC42215JzY;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class DoodleControlsLayout extends CustomFrameLayout {
    public static final List A0G;
    public static final List A0H;
    public static final Map A0I;
    public static final Map A0J;
    public int A00;
    public ViewPager A01;
    public ViewPager A02;
    public C37623Htw A03;
    public C38783IZd A04;
    public C38783IZd A05;
    public C38783IZd A06;
    public C38783IZd A07;
    public JQG A08;
    public InterfaceC77103i2 A09;
    public TabLayout A0A;
    public Integer A0B;
    public JE9 A0C;
    public C37622Htv A0D;
    public JED A0E;
    public JEJ A0F;

    static {
        Pair pairA09 = C18O.A09(AbstractC22354AkF.A0r(), 2132020181);
        Pair pairA092 = C18O.A09(-16777216, 2132020150);
        Pair pairA093 = C18O.A09(-16743169, 2132020148);
        Pair pairA094 = C18O.A09(-15076914, 2132020179);
        Pair pairA095 = C18O.A09(-256, 2132020182);
        Pair pairA096 = C18O.A09(-969435, 2132020175);
        Pair pairA097 = C18O.A09(-37802, 2132020176);
        Pair pairA098 = C18O.A09(-48762, 2132020153);
        Pair pairA099 = C18O.A09(-8963329, 2132020180);
        Pair pairA0910 = C18O.A09(-15590232, 2132020154);
        Pair pairA0911 = C18O.A09(-12856833, 2132020178);
        Pair pairA0912 = C18O.A09(-4456704, 2132033182);
        Pair pairA0913 = C18O.A09(-10824391, 2132020166);
        Integer numA10 = AbstractC93734aB.A10();
        Pair pairA0914 = C18O.A09(-25823, 2132020170);
        Integer numA0m = AbstractC36436HSr.A0m();
        Pair pairA0915 = C18O.A09(-26990, 2132020172);
        Integer numA0s = AbstractC22354AkF.A0s();
        A0G = ImmutableList.m422of(pairA09, pairA092, pairA093, pairA094, pairA095, pairA096, pairA097, pairA098, pairA099, pairA0910, pairA0911, pairA0912, pairA0913, pairA0914, pairA0915, C18O.A09(-5108150, 2132020174), C18O.A09(-9395969, 2132020151), C18O.A09(-4143, 2132020149), C18O.A09(-15719, 2132020171), C18O.A09(-7394296, 2132020168), C18O.A09(-12247552, 2132020155), C18O.A09(-1644826, 2132020167), C18O.A09(-3355444, 2132020177), C18O.A09(-5000269, 2132020165), C18O.A09(-6710887, 2132020158), C18O.A09(-10066330, 2132020157), C18O.A09(-13421773, 2132020156), C18O.A09(-15132391, 2132020147));
        A0H = ImmutableList.m422of(128515, 10084, 128175, 9889, 128166, 128293, 128064, 128076, 127752, 128169, 10024, 128139, 127800, 128591, 127880, 127853, 128123, 128148, 128526, 128588, 128525, 128564, 128561, 128545, 128514, 128540, 128530, 128546);
        A0I = ImmutableMap.m427of((Object) numA10, (Object) Float.valueOf(6.0f), (Object) numA0m, (Object) Float.valueOf(12.0f), (Object) numA0s, (Object) Float.valueOf(18.0f), (Object) AbstractC165607oQ.A11(), (Object) Float.valueOf(28.0f));
        A0J = ImmutableMap.m426of((Object) numA10, (Object) Float.valueOf(24.0f), (Object) numA0m, (Object) Float.valueOf(36.0f), (Object) numA0s, (Object) Float.valueOf(60.0f));
    }

    public DoodleControlsLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() {
        ImmutableList.Builder builder;
        C40809JTk c40809JTk;
        this.A0F = (JEJ) AbstractC272018e.A05(114797);
        this.A0C = (JE9) AbstractC272018e.A05(114814);
        this.A0E = (JED) AbstractC272018e.A05(114815);
        Context context = getContext();
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
        AbstractC272018e.A05(114816);
        int iA04 = AbstractC93754aD.A04(fbUserSessionA0N, context, 1);
        C37622Htv c37622Htv = new C37622Htv();
        c37622Htv.A02 = fbUserSessionA0N;
        c37622Htv.A01 = context;
        c37622Htv.A03 = C273318u.A01(context, 114813);
        c37622Htv.A04 = new C42570KCq(c37622Htv);
        c37622Htv.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c37622Htv;
        this.A09 = (InterfaceC77103i2) C272118f.A01(66287);
        A0T(C01932._name_removed__res_0x7f1e03ae);
        C37623Htw c37623Htw = new C37623Htw();
        c37623Htw.A01 = context;
        c37623Htw.A02 = new C42567KCn(c37623Htw);
        c37623Htw.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c37623Htw;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Pair pair : A0G) {
            AbstractC36437HSs.A1X(pair.first, context.getString(AnonymousClass001.A01(pair.second)), arrayListA0t);
        }
        if (iA04 >= arrayListA0t.size() || 20 >= arrayListA0t.size()) {
            builder = ImmutableList.builder();
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                Pair pair2 = (Pair) it.next();
                C41860Jqg c41860Jqg = new C41860Jqg();
                C41860Jqg.A01(c41860Jqg, c37623Htw.A02);
                c41860Jqg.A00 = AnonymousClass001.A01(pair2.first);
                C41860Jqg.A00(c41860Jqg);
                c41860Jqg.A03 = (String) pair2.second;
                builder.add((Object) c41860Jqg);
            }
        } else {
            LinkedList linkedListA11 = C18N.A11();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                Pair pair3 = (Pair) it2.next();
                C41860Jqg c41860Jqg2 = new C41860Jqg();
                C41860Jqg.A01(c41860Jqg2, c37623Htw.A02);
                c41860Jqg2.A00 = AnonymousClass001.A01(pair3.first);
                C41860Jqg.A00(c41860Jqg2);
                c41860Jqg2.A03 = (String) pair3.second;
                c41860Jqg2.A01 = 1;
                C41860Jqg.A00(c41860Jqg2);
                linkedListA11.add(c41860Jqg2);
            }
            C41860Jqg c41860Jqg3 = new C41860Jqg();
            C41860Jqg.A01(c41860Jqg3, c37623Htw.A02);
            c41860Jqg3.A06 = true;
            C41860Jqg.A00(c41860Jqg3);
            c41860Jqg3.A01 = 1;
            C41860Jqg.A00(c41860Jqg3);
            c41860Jqg3.A03 = c37623Htw.A01.getString(2132020173);
            linkedListA11.remove(20);
            linkedListA11.add(iA04, c41860Jqg3);
            builder = ImmutableList.builder();
            builder.addAll(linkedListA11);
        }
        c37623Htw.A04 = builder.build();
        c37623Htw.A0J();
        this.A03.A03 = new C40853JVf(this);
        ViewPager viewPager = (ViewPager) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b04ab);
        this.A01 = viewPager;
        viewPager.A0T(this.A03);
        C38783IZd c38783IZd = new C38783IZd(this.A01);
        this.A04 = c38783IZd;
        c38783IZd.A00 = false;
        TabLayout tabLayout = (TabLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b163c);
        this.A0A = tabLayout;
        C38783IZd c38783IZd2 = new C38783IZd(tabLayout);
        this.A06 = c38783IZd2;
        c38783IZd2.A00 = false;
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b17ca);
        viewA02.setOnClickListener(new ViewOnClickListenerC42215JzY(this));
        this.A07 = new C38783IZd(viewA02);
        AbstractC36435HSq.A1S(viewA02);
        C37622Htv c37622Htv2 = this.A0D;
        LinkedList<Emoji> linkedListA112 = C18N.A11();
        Iterator it3 = A0H.iterator();
        while (it3.hasNext()) {
            linkedListA112.add(C2IP.A03((C2IP) this.A09, C56642gE.A02(C18P.A08(it3), 0)));
        }
        C24750yX.A0G(fbUserSessionA0N, 0);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        for (Emoji emoji : linkedListA112) {
            C40809JTk c40809JTk2 = new C40809JTk();
            c40809JTk2.A01 = fbUserSessionA0N;
            c40809JTk2.A00 = 0;
            c40809JTk2.A03 = new C0SN(0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C42570KCq c42570KCq = c37622Htv2.A04;
            C24750yX.A0G(c42570KCq, 0);
            c40809JTk2.A03.add(c42570KCq);
            c40809JTk2.A02 = emoji;
            C40809JTk.A00(c40809JTk2);
            builder2.add((Object) c40809JTk2);
        }
        ImmutableList immutableListBuild = builder2.build();
        c37622Htv2.A06 = immutableListBuild;
        if (immutableListBuild != null && (c40809JTk = (C40809JTk) immutableListBuild.get(0)) != null) {
            c40809JTk.A05 = true;
            C40809JTk.A00(c40809JTk);
        }
        this.A0D.A05 = new JNW(this);
        ViewPager viewPager2 = (ViewPager) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0792);
        this.A02 = viewPager2;
        viewPager2.A0T(this.A0D);
        C38783IZd c38783IZd3 = new C38783IZd(this.A02);
        this.A05 = c38783IZd3;
        c38783IZd3.A00 = false;
        TabLayout.A03(this.A01, this.A0A, false);
        this.A0B = C0RG.A00;
        this.A00 = AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f19000c);
    }

    public void A0U() {
        C38783IZd c38783IZd;
        this.A06.A00();
        int iIntValue = this.A0B.intValue();
        if (iIntValue == 0) {
            c38783IZd = this.A04;
        } else if (iIntValue != 1) {
            if (iIntValue != 3) {
                return;
            }
            c38783IZd = this.A04;
        } else {
            c38783IZd = this.A05;
            if (c38783IZd == null) {
                return;
            }
        }
        c38783IZd.A00();
    }

    public void A0V() {
        C38783IZd c38783IZd;
        this.A06.A01();
        int iIntValue = this.A0B.intValue();
        if (iIntValue == 0) {
            c38783IZd = this.A04;
        } else if (iIntValue != 1) {
            if (iIntValue != 3) {
                return;
            }
            c38783IZd = this.A04;
        } else {
            c38783IZd = this.A05;
            if (c38783IZd == null) {
                return;
            }
        }
        c38783IZd.A01();
    }

    public void A0W(Integer num) {
        TabLayout tabLayout;
        ViewPager viewPager;
        C40809JTk c40809JTk;
        C38783IZd c38783IZd;
        if (this.A0B != num) {
            this.A0B = num;
            if (num != C0RG.A00 && num != C0RG.A0N) {
                this.A04.A00();
                this.A06.A00();
            }
            if (this.A0B != C0RG.A01 && (c38783IZd = this.A05) != null) {
                c38783IZd.A00();
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                this.A03.A0J();
                this.A04.A01();
                this.A06.A01();
                tabLayout = this.A0A;
                viewPager = this.A01;
            } else if (iIntValue != 1) {
                if (iIntValue == 2) {
                    TabLayout.A03(null, this.A0A, false);
                    JQG jqg = this.A08;
                    Preconditions.checkNotNull(jqg);
                    float fA02 = AbstractC36435HSq.A02(getContext(), 12.0f);
                    C42571KCr c42571KCr = new C42571KCr();
                    Paint paintA0V = AbstractC36435HSq.A0V(1);
                    c42571KCr.A01 = paintA0V;
                    c42571KCr.A02 = AbstractC36435HSq.A0W();
                    c42571KCr.A00 = fA02;
                    paintA0V.setAlpha(255);
                    paintA0V.setColor(0);
                    AbstractC36439HSu.A14(paintA0V, fA02);
                    AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.CLEAR);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39192IiH.A00(jqg.A00, c42571KCr, jqg.A01);
                    return;
                }
                this.A03.A0J();
                this.A04.A01();
                this.A06.A01();
                tabLayout = this.A0A;
                viewPager = this.A01;
            } else {
                C37622Htv c37622Htv = this.A0D;
                if (c37622Htv == null || this.A05 == null || this.A02 == null) {
                    return;
                }
                List list = c37622Htv.A06;
                if (list != null && (c40809JTk = (C40809JTk) C18N.A0p(list)) != null) {
                    c40809JTk.A05 = true;
                    C40809JTk.A00(c40809JTk);
                }
                this.A05.A01();
                this.A06.A01();
                tabLayout = this.A0A;
                viewPager = this.A02;
            }
            TabLayout.A03(viewPager, tabLayout, false);
        }
    }

    public int getColor() {
        C41860Jqg c41860Jqg = this.A03.A02.A00;
        if (c41860Jqg == null) {
            return -1;
        }
        if (c41860Jqg.A06) {
            return 0;
        }
        return c41860Jqg.A00;
    }

    public float getStrokeWidth() {
        Map map;
        Context context;
        int i;
        int iIntValue = this.A0B.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                map = A0J;
                C40809JTk c40809JTk = this.A0D.A04.A00;
                if (AbstractC93744aC.A0h(map, c40809JTk == null ? 0 : c40809JTk.A00) != null) {
                    context = getContext();
                    C40809JTk c40809JTk2 = this.A0D.A04.A00;
                    i = c40809JTk2 == null ? 0 : c40809JTk2.A00;
                    return AbstractC36435HSq.A02(context, C18N.A00(AbstractC93744aC.A0h(map, i)));
                }
            } else if (iIntValue == 3) {
            }
            return 0.0f;
        }
        map = A0I;
        C41860Jqg c41860Jqg = this.A03.A02.A00;
        if (AbstractC93744aC.A0h(map, c41860Jqg == null ? 1 : c41860Jqg.A01) != null) {
            context = getContext();
            C41860Jqg c41860Jqg2 = this.A03.A02.A00;
            i = c41860Jqg2 == null ? 1 : c41860Jqg2.A01;
            return AbstractC36435HSq.A02(context, C18N.A00(AbstractC93744aC.A0h(map, i)));
        }
        return 0.0f;
    }

    public DoodleControlsLayout(Context context) {
        super(context);
        A00();
    }

    public DoodleControlsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
