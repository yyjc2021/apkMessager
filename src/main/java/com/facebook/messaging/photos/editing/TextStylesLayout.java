package com.facebook.messaging.photos.editing;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import com.facebook.inspiration.slider.widget.InspirationScaleBar;
import com.facebook.litho.LithoView;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.montage.composer.doodle.TextColorLayout;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C271818c;
import p000X.C38783IZd;
import p000X.C40619JLn;
import p000X.C40664JNg;
import p000X.C40784JSd;
import p000X.C41734Jmf;
import p000X.C42041JuR;
import p000X.EnumC39833Ive;
import p000X.HU6;
import p000X.InterfaceC44509Kxr;
import p000X.J60;
import p000X.JEE;
import p000X.K9C;
import p000X.KH6;

/* loaded from: classes8.dex */
public class TextStylesLayout extends CustomLinearLayout {
    public static final List A0F;
    public static final List A0G;
    public static final List A0H;
    public int A00;
    public InspirationScaleBar A01;
    public LithoView A02;
    public C40619JLn A03;
    public C40784JSd A04;
    public TextColorLayout A05;
    public HU6 A06;
    public Integer A07;
    public boolean A08;
    public int A09;
    public int A0A;
    public FontAsset A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final InterfaceC44509Kxr A0E;

    static {
        Integer numA0r = AbstractC22354AkF.A0r();
        A0H = ImmutableList.m422of(AbstractC36435HSq.A0e(numA0r, -16777216), AbstractC36435HSq.A0e(-16777216, numA0r), AbstractC36435HSq.A0e(-16743169, numA0r), AbstractC36435HSq.A0e(-15076914, numA0r), AbstractC36435HSq.A0e(-256, -12105984), AbstractC36435HSq.A0e(-969435, numA0r), AbstractC36435HSq.A0e(-37802, numA0r), AbstractC36435HSq.A0e(-48762, numA0r), AbstractC36435HSq.A0e(-8963329, numA0r), AbstractC36435HSq.A0e(-15590232, numA0r), AbstractC36435HSq.A0e(-12856833, -16763321), AbstractC36435HSq.A0e(-4456704, -16777216), AbstractC36435HSq.A0e(-10824391, -16759225), AbstractC36435HSq.A0e(-25823, numA0r), AbstractC36435HSq.A0e(-26990, -11010025), AbstractC36435HSq.A0e(-5108150, numA0r), AbstractC36435HSq.A0e(-9395969, -16771001), AbstractC36435HSq.A0e(-4143, -12112640), AbstractC36435HSq.A0e(-15719, numA0r), AbstractC36435HSq.A0e(-7394296, numA0r), AbstractC36435HSq.A0e(-12247552, numA0r), AbstractC36435HSq.A0e(-1644826, numA0r), AbstractC36435HSq.A0e(-3355444, numA0r), AbstractC36435HSq.A0e(-5000269, numA0r), AbstractC36435HSq.A0e(-6710887, numA0r), AbstractC36435HSq.A0e(-10066330, numA0r), AbstractC36435HSq.A0e(-13421773, numA0r), AbstractC36435HSq.A0e(-15132391, -11776948));
        A0G = ImmutableList.m422of(AbstractC36435HSq.A0e(numA0r, -16777216), AbstractC36435HSq.A0e(-16777216, numA0r), AbstractC36435HSq.A0e(-16743169, numA0r), AbstractC36435HSq.A0e(-15076914, numA0r), AbstractC36435HSq.A0e(-256, -12105984), AbstractC36435HSq.A0e(-969435, numA0r), AbstractC36435HSq.A0e(-37802, numA0r), AbstractC36435HSq.A0e(-48762, numA0r), AbstractC36435HSq.A0e(-8963329, numA0r), AbstractC36435HSq.A0e(-15590232, numA0r), AbstractC36435HSq.A0e(-12856833, -16763321), AbstractC36435HSq.A0e(-4456704, -16777216), AbstractC36435HSq.A0e(-10824391, -16759225), AbstractC36435HSq.A0e(-25823, numA0r), AbstractC36435HSq.A0e(-26990, -11010025), AbstractC36435HSq.A0e(-5108150, numA0r), AbstractC36435HSq.A0e(-9395969, -16771001), AbstractC36435HSq.A0e(-4143, -12112640), AbstractC36435HSq.A0e(-15719, numA0r), AbstractC36435HSq.A0e(-7394296, numA0r), AbstractC36435HSq.A0e(-12247552, numA0r), AbstractC36435HSq.A0e(-1644826, numA0r), AbstractC36435HSq.A0e(-3355444, numA0r), AbstractC36435HSq.A0e(-5000269, numA0r), AbstractC36435HSq.A0e(-6710887, numA0r), AbstractC36435HSq.A0e(-10066330, numA0r), AbstractC36435HSq.A0e(-13421773, numA0r), AbstractC36435HSq.A0e(-15132391, -16777216));
        A0F = ImmutableList.m422of(AbstractC36435HSq.A0e(-16743169, numA0r), AbstractC36435HSq.A0e(numA0r, -16777216), C18O.A09(-16743169, -16767673), AbstractC36435HSq.A0e(-15076914, numA0r), AbstractC36435HSq.A0e(-256, -12105984), AbstractC36435HSq.A0e(-969435, numA0r), AbstractC36435HSq.A0e(-37802, numA0r), AbstractC36435HSq.A0e(-48762, numA0r), AbstractC36435HSq.A0e(-8963329, numA0r), AbstractC36435HSq.A0e(-15590232, numA0r), AbstractC36435HSq.A0e(-12856833, -16763321), AbstractC36435HSq.A0e(-4456704, -16777216), AbstractC36435HSq.A0e(-10824391, -16759225), AbstractC36435HSq.A0e(-25823, numA0r), AbstractC36435HSq.A0e(-26990, -11010025), AbstractC36435HSq.A0e(-5108150, numA0r), AbstractC36435HSq.A0e(-9395969, -16771001), AbstractC36435HSq.A0e(-4143, -12112640), AbstractC36435HSq.A0e(-15719, numA0r), AbstractC36435HSq.A0e(-7394296, numA0r), AbstractC36435HSq.A0e(-12247552, numA0r), AbstractC36435HSq.A0e(-1644826, numA0r), AbstractC36435HSq.A0e(-3355444, numA0r), AbstractC36435HSq.A0e(-5000269, numA0r), AbstractC36435HSq.A0e(-6710887, numA0r), AbstractC36435HSq.A0e(-10066330, numA0r), AbstractC36435HSq.A0e(-13421773, numA0r), AbstractC36435HSq.A0e(-15132391, -11776948));
    }

    public TextStylesLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = 0;
        this.A08 = false;
        this.A0D = C271818c.A00(82707);
        this.A0C = AbstractC93744aC.A0F();
        this.A0E = new K9C(this);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e03aa);
        this.A09 = 0;
        this.A07 = C0RG.A00;
        this.A05 = (TextColorLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b168a);
        this.A02 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b08d0);
        InspirationScaleBar inspirationScaleBar = (InspirationScaleBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b08d1);
        this.A01 = inspirationScaleBar;
        this.A05.A05 = new C40664JNg(this);
        inspirationScaleBar.A00 = this.A0E;
        this.A06 = new HU6(this, false);
        this.A06.A04(new KH6(AbstractC36439HSu.A0I(this), this));
    }

    private void A01() {
        C40619JLn c40619JLn = this.A03;
        if (c40619JLn != null) {
            int i = this.A0A;
            int i2 = this.A09;
            Integer num = this.A07;
            FontAsset fontAsset = this.A0B;
            TextLayer textLayerA04 = C42041JuR.A04(c40619JLn.A00);
            if (textLayerA04 != null) {
                if (textLayerA04.A0B != num) {
                    textLayerA04.A0B = num;
                    if (num != null) {
                        C41734Jmf.A00(textLayerA04, EnumC39833Ive.A04);
                    }
                }
                if (textLayerA04.A04 != i) {
                    textLayerA04.A04 = i;
                    C41734Jmf.A00(textLayerA04, EnumC39833Ive.A06);
                }
                if (textLayerA04.A03 != i2) {
                    textLayerA04.A03 = i2;
                    C41734Jmf.A00(textLayerA04, EnumC39833Ive.A03);
                }
                if (textLayerA04.A07 != fontAsset) {
                    textLayerA04.A07 = fontAsset;
                    C41734Jmf.A00(textLayerA04, EnumC39833Ive.A07);
                }
            }
        }
    }

    public static void A02(TextStylesLayout textStylesLayout) {
        int iA00;
        int iA01;
        List list;
        int iA012;
        C40784JSd c40784JSd = textStylesLayout.A04;
        boolean zA1S = AnonymousClass001.A1S(c40784JSd);
        int iIntValue = textStylesLayout.A07.intValue();
        if (iIntValue == 0) {
            if (zA1S) {
                Preconditions.checkNotNull(c40784JSd);
                iA00 = c40784JSd.A01;
            } else {
                iA00 = JEE.A00(C0RG.A00(28)[textStylesLayout.A05.A00]);
            }
            textStylesLayout.A0A = iA00;
            textStylesLayout.A09 = 0;
        } else if (iIntValue == 1) {
            if (zA1S) {
                Preconditions.checkNotNull(c40784JSd);
                iA01 = c40784JSd.A02;
            } else {
                iA01 = AnonymousClass001.A01(((Pair) A0H.get(textStylesLayout.A05.A00)).second);
            }
            textStylesLayout.A0A = iA01;
            if (zA1S) {
                C40784JSd c40784JSd2 = textStylesLayout.A04;
                Preconditions.checkNotNull(c40784JSd2);
                iA012 = c40784JSd2.A00;
                textStylesLayout.A09 = iA012;
            } else {
                list = A0H;
                iA012 = AnonymousClass001.A01(((Pair) list.get(textStylesLayout.A05.A00)).first);
                textStylesLayout.A09 = iA012;
            }
        } else if (iIntValue == 2) {
            List list2 = A0G;
            textStylesLayout.A0A = AnonymousClass001.A01(((Pair) list2.get(textStylesLayout.A05.A00)).second);
            iA012 = (AnonymousClass001.A01(((Pair) list2.get(textStylesLayout.A05.A00)).first) & 16777215) | (-1526726656);
            textStylesLayout.A09 = iA012;
        } else if (iIntValue == 3) {
            list = A0F;
            textStylesLayout.A0A = AnonymousClass001.A01(((Pair) list.get(textStylesLayout.A05.A00)).second);
            iA012 = AnonymousClass001.A01(((Pair) list.get(textStylesLayout.A05.A00)).first);
            textStylesLayout.A09 = iA012;
        }
        textStylesLayout.A01();
    }

    public void A0F() {
        TextColorLayout textColorLayout = this.A05;
        C38783IZd c38783IZd = textColorLayout.A03;
        if (c38783IZd != null) {
            c38783IZd.A00();
        }
        C38783IZd c38783IZd2 = textColorLayout.A04;
        if (c38783IZd2 != null) {
            c38783IZd2.A00();
        }
        this.A02.setVisibility(0);
    }

    public void A0G() {
        this.A05.setVisibility(0);
        AbstractC36439HSu.A1A(this);
        TextColorLayout textColorLayout = this.A05;
        C38783IZd c38783IZd = textColorLayout.A03;
        if (c38783IZd != null) {
            c38783IZd.A01();
        }
        C38783IZd c38783IZd2 = textColorLayout.A04;
        if (c38783IZd2 != null) {
            c38783IZd2.A01();
        }
        this.A02.setVisibility(8);
    }

    public void A0H(J60 j60) {
        this.A0B = j60.A04;
        A01();
        C40619JLn c40619JLn = this.A03;
        if (c40619JLn != null) {
            float f = j60.A00;
            float f2 = j60.A02;
            float f3 = C42041JuR.A04(c40619JLn.A00) != null ? C42041JuR.A04(this.A03.A00).A01 : 30.0f;
            TextLayer textLayerA04 = C42041JuR.A04(c40619JLn.A00);
            if (textLayerA04 != null) {
                textLayerA04.A0B(f, f2, f3);
            }
        }
    }

    public TextStylesLayout(Context context) {
        super(context);
        this.A00 = 0;
        this.A08 = false;
        this.A0D = C271818c.A00(82707);
        this.A0C = AbstractC93744aC.A0F();
        this.A0E = new K9C(this);
        A00();
    }

    public TextStylesLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = 0;
        this.A08 = false;
        this.A0D = C271818c.A00(82707);
        this.A0C = AbstractC93744aC.A0F();
        this.A0E = new K9C(this);
        A00();
    }
}
