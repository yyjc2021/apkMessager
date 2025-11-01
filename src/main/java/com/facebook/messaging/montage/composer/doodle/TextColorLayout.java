package com.facebook.messaging.montage.composer.doodle;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37621Htu;
import p000X.C38783IZd;
import p000X.C40664JNg;
import p000X.C41860Jqg;
import p000X.C42568KCo;
import p000X.JEE;
import p000X.JEJ;
import p000X.JNI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TextColorLayout extends CustomFrameLayout {
    public int A00;
    public ViewPager A01;
    public C37621Htu A02;
    public C38783IZd A03;
    public C38783IZd A04;
    public C40664JNg A05;
    public JEJ A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextColorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        int i;
        this.A06 = (JEJ) C273418w.A0D(C273318u.A00(114797));
        A0T(C01932._name_removed__res_0x7f1e0125);
        Context context = getContext();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(context);
        for (Integer num : C0RG.A00(28)) {
            Integer numValueOf = Integer.valueOf(JEE.A00(num));
            switch (num.intValue()) {
                case 1:
                    i = 2132020150;
                    break;
                case 2:
                    i = 2132020148;
                    break;
                case 3:
                    i = 2132020179;
                    break;
                case 4:
                    i = 2132020182;
                    break;
                case 5:
                    i = 2132020175;
                    break;
                case 6:
                    i = 2132020176;
                    break;
                case 7:
                    i = 2132020153;
                    break;
                case 8:
                    i = 2132020180;
                    break;
                case 9:
                    i = 2132020154;
                    break;
                case 10:
                    i = 2132020178;
                    break;
                case 11:
                    i = 2132033182;
                    break;
                case 12:
                    i = 2132020166;
                    break;
                case 13:
                    i = 2132020170;
                    break;
                case 14:
                    i = 2132020172;
                    break;
                case 15:
                    i = 2132020174;
                    break;
                case 16:
                    i = 2132020151;
                    break;
                case 17:
                    i = 2132020149;
                    break;
                case 18:
                    i = 2132020171;
                    break;
                case 19:
                    i = 2132020168;
                    break;
                case 20:
                    i = 2132020155;
                    break;
                case 21:
                    i = 2132020167;
                    break;
                case 22:
                    i = 2132020177;
                    break;
                case 23:
                    i = 2132020165;
                    break;
                case 24:
                    i = 2132020158;
                    break;
                case 25:
                    i = 2132020157;
                    break;
                case 26:
                    i = 2132020156;
                    break;
                case 27:
                    i = 2132020147;
                    break;
                default:
                    i = 2132020181;
                    break;
            }
            AbstractC36437HSs.A1X(numValueOf, context.getString(i), arrayListA0y);
        }
        C37621Htu c37621Htu = new C37621Htu();
        c37621Htu.A00 = context;
        c37621Htu.A02 = new C42568KCo(c37621Htu);
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = arrayListA0y.size();
        for (int i2 = 0; i2 < size; i2++) {
            C41860Jqg c41860Jqg = new C41860Jqg();
            c41860Jqg.A00 = -1;
            c41860Jqg.A01 = 1;
            c41860Jqg.A04 = AnonymousClass001.A0x();
            c41860Jqg.A02 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41860Jqg.A01(c41860Jqg, c37621Htu.A02);
            c41860Jqg.A00 = AnonymousClass001.A01(((Pair) arrayListA0y.get(i2)).first);
            C41860Jqg.A00(c41860Jqg);
            c41860Jqg.A03 = (String) ((Pair) arrayListA0y.get(i2)).second;
            builder.add((Object) c41860Jqg);
        }
        c37621Htu.A03 = builder.build();
        c37621Htu.A0J(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c37621Htu;
        c37621Htu.A01 = new JNI(this);
        c37621Htu.A0J(0);
        ViewPager viewPager = (ViewPager) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b04ab);
        this.A01 = viewPager;
        if (this.A06 != null) {
            if (viewPager == null) {
                throw AnonymousClass001.A0O();
            }
            C38783IZd c38783IZd = new C38783IZd(viewPager);
            this.A03 = c38783IZd;
            c38783IZd.A00 = false;
            ViewPager viewPager2 = this.A01;
            if (viewPager2 != null) {
                viewPager2.A0T(this.A02);
            }
            TabLayout tabLayout = (TabLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b163c);
            TabLayout.A03(this.A01, tabLayout, false);
            if (this.A06 != null) {
                C38783IZd c38783IZd2 = new C38783IZd(tabLayout);
                this.A04 = c38783IZd2;
                c38783IZd2.A00 = false;
                AbstractC93754aD.A13(context);
                C38783IZd c38783IZd3 = this.A03;
                if (c38783IZd3 != null) {
                    c38783IZd3.A01();
                }
                C38783IZd c38783IZd4 = this.A04;
                if (c38783IZd4 != null) {
                    c38783IZd4.A01();
                    return;
                }
                return;
            }
        }
        C24750yX.A0O("animatorProvider");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextColorLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextColorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
