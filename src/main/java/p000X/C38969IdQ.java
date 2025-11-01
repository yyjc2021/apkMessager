package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.text.BadgeTextView;
import com.facebook.fig.deprecated.button.FigButton;
import com.facebook.fig.mediagrid.FigMediaGrid;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.IdQ */
/* loaded from: classes8.dex */
public final class C38969IdQ extends PaymentsComponentViewGroup implements CallerContextable {
    public static final String __redex_internal_original_name = "MediaGridTextLayout";
    public C37855Hyu A00;
    public BadgeTextView A01;
    public FigButton A02;
    public FigButton A03;
    public FigMediaGrid A04;
    public BetterTextView A05;
    public BetterTextView A06;
    public BetterTextView A07;

    public C38969IdQ(Context context) {
        super(context);
        this.A00 = (C37855Hyu) AbstractC36437HSs.A0z(this, 114913);
        setContentView(C01932._name_removed__res_0x7f1e03d2);
        this.A04 = (FigMediaGrid) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a3e);
        this.A01 = (BadgeTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1707);
        this.A07 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15d0);
        this.A06 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15b8);
        this.A05 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15b7);
        this.A02 = (FigButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0058);
        this.A03 = (FigButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0059);
        BadgeTextView badgeTextView = this.A01;
        C43911wQ.A02(badgeTextView.getTypeface(), badgeTextView, C0RG.A00, C0RG.A0C);
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x0258, code lost:
    
        throw new java.lang.IndexOutOfBoundsException(p000X.C0CO.A00(p000X.AbstractC44809L6o.A00(r0), r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(MediaGridTextLayoutParams mediaGridTextLayoutParams) throws Resources.NotFoundException {
        String str;
        Object[] objArrA1a;
        int i;
        int i2;
        ImmutableList immutableList = mediaGridTextLayoutParams.A00;
        int size = immutableList.size();
        if (size == 0) {
            this.A04.setVisibility(8);
        } else {
            FigMediaGrid figMediaGrid = this.A04;
            figMediaGrid.setVisibility(0);
            JW2 jw2 = new JW2();
            jw2.A00 = 2;
            if (size == 1) {
                jw2.A00(0, 0, 2, 2);
            } else if (size == 2) {
                jw2.A00(0, 0, 2, 1);
                jw2.A00(0, 1, 2, 1);
            } else if (size == 3) {
                jw2.A00(0, 0, 2, 1);
                jw2.A00(0, 1, 1, 1);
                jw2.A00(1, 1, 1, 1);
            } else {
                jw2.A00(0, 0, 1, 1);
                jw2.A00(1, 0, 1, 1);
                jw2.A00(0, 1, 1, 1);
                jw2.A00(1, 1, 1, 1);
                if (size > 4) {
                    int i3 = (size - 4) + 1;
                    C40819JTu c40819JTu = figMediaGrid.A07;
                    if (c40819JTu == null) {
                        str = "overflowText";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c40819JTu.A00 = i3;
                    String string = c40819JTu.A01.getString(2132029935, AnonymousClass001.A1Z(i3));
                    C24750yX.A0C(string);
                    c40819JTu.A06.A0G(string);
                    c40819JTu.A04 = true;
                    figMediaGrid.invalidate();
                }
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (int i4 = 0; i4 < Math.min(size, 4); i4++) {
                C37855Hyu c37855Hyu = this.A00;
                c37855Hyu.A05();
                ((AbstractC41776JnM) c37855Hyu).A01 = CallerContext.A06(C38969IdQ.class);
                ((AbstractC41776JnM) c37855Hyu).A02 = C2CD.A01(C18N.A0w(immutableList, i4));
                builderA0x.add((Object) c37855Hyu.A04());
            }
            ImmutableList immutableListBuild = builderA0x.build();
            ArrayList arrayList = jw2.A01;
            int size2 = arrayList.size();
            int[] iArr = new int[size2];
            for (int i5 = 0; i5 < size2; i5++) {
                Object obj = arrayList.get(i5);
                C24750yX.A0C(obj);
                iArr[i5] = AnonymousClass001.A01(obj);
            }
            int i6 = jw2.A00;
            C40210J4y c40210J4y = new C40210J4y();
            c40210J4y.A00 = i6;
            c40210J4y.A03 = iArr;
            int i7 = size2 >> 2;
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = i8 << 2;
                int i10 = iArr[i9] + iArr[i9 + 2];
                int i11 = iArr[i9 + 1] + iArr[i9 + 3];
                if (c40210J4y.A01 < i10) {
                    c40210J4y.A01 = i10;
                }
                if (c40210J4y.A02 < i11) {
                    c40210J4y.A02 = i11;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C24750yX.A0G(immutableListBuild, 0);
            int size3 = immutableListBuild.size();
            int length = c40210J4y.A03.length >> 2;
            if (size3 != length || length <= 0) {
                throw C18N.A0k();
            }
            if (figMediaGrid.A08 != immutableListBuild) {
                figMediaGrid.A08 = immutableListBuild;
                JW0 jw0 = figMediaGrid.A04;
                str = "draweeHolder";
                if (jw0 != null) {
                    if (jw0.A01) {
                        int i12 = 0;
                        while (true) {
                            ArrayList arrayList2 = jw0.A00;
                            if (i12 >= arrayList2.size()) {
                                break;
                            }
                            ((HWN) arrayList2.get(i12)).A03();
                            i12++;
                        }
                    }
                    ArrayList arrayList3 = jw0.A00;
                    arrayList3.clear();
                    int size4 = immutableListBuild.size();
                    while (true) {
                        Drawable drawableNewDrawable = null;
                        if (arrayList3.size() < size4) {
                            Drawable drawable = figMediaGrid.A02;
                            if (drawable != null) {
                                Drawable.ConstantState constantState = drawable.getConstantState();
                                C24750yX.A0F(constantState);
                                drawableNewDrawable = constantState.newDrawable();
                            }
                            HWR hwr = figMediaGrid.A03;
                            if (hwr == null) {
                                str = "draweeHierarchyBuilder";
                                break;
                            }
                            hwr.A05 = drawableNewDrawable;
                            HWS hwsA01 = hwr.A01();
                            hwsA01.A05.setCallback(figMediaGrid);
                            HWN hwn = new HWN(hwsA01);
                            int size5 = arrayList3.size();
                            int size6 = arrayList3.size() + 1;
                            if (size5 < 0) {
                                objArrA1a = AnonymousClass001.A1a("index", size5);
                                i = 31;
                                break;
                            } else if (size5 < size6) {
                                arrayList3.add(size5, hwn);
                                if (jw0.A01) {
                                    hwn.A02();
                                }
                            } else {
                                if (size6 < 0) {
                                    throw AbstractC10760Rg.A03(AbstractC44809L6o.A00(59), size6);
                                }
                                objArrA1a = new Object[]{"index", Integer.valueOf(size5), Integer.valueOf(size6)};
                                i = 76;
                            }
                        } else {
                            int size7 = arrayList3.size();
                            for (int i13 = size4; i13 < size7; i13++) {
                                HWN hwn2 = (HWN) arrayList3.get(i13);
                                if (jw0.A01) {
                                    hwn2.A03();
                                }
                                arrayList3.remove(i13);
                            }
                            for (int i14 = 0; i14 < size4; i14++) {
                                ((HWN) arrayList3.get(i14)).A05((InterfaceC44505Kxn) immutableListBuild.get(i14));
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            figMediaGrid.A05 = c40210J4y;
            figMediaGrid.invalidate();
            figMediaGrid.requestLayout();
            figMediaGrid.A09 = true;
        }
        int i15 = (!AbstractC29281Ij.A0A(mediaGridTextLayoutParams.A04) ? 1 : 0) + (!AbstractC29281Ij.A0A(mediaGridTextLayoutParams.A03) ? 1 : 0) + (!AbstractC29281Ij.A0A(mediaGridTextLayoutParams.A02) ? 1 : 0) + (!AbstractC29281Ij.A0A(mediaGridTextLayoutParams.A01) ? 1 : 0);
        if (i15 <= 2) {
            i2 = C01882._name_removed__res_0x7f190033;
        } else {
            i2 = C01882._name_removed__res_0x7f190017;
            if (i15 == 3) {
                i2 = C01882._name_removed__res_0x7f1900c6;
            }
        }
        BadgeTextView badgeTextView = this.A01;
        int i16 = 0;
        badgeTextView.setTextSize(0, getResources().getDimensionPixelSize(i2));
        badgeTextView.setText(mediaGridTextLayoutParams.A04);
        String str2 = mediaGridTextLayoutParams.A05;
        if (str2 != null) {
            badgeTextView.A03(str2);
        }
        BetterTextView betterTextView = this.A07;
        String str3 = mediaGridTextLayoutParams.A03;
        if (AbstractC29281Ij.A0A(str3)) {
            i16 = 8;
        } else {
            betterTextView.setText(str3);
        }
        betterTextView.setVisibility(i16);
        BetterTextView betterTextView2 = this.A06;
        betterTextView2.setVisibility(AbstractC36441HSw.A01(betterTextView2, mediaGridTextLayoutParams.A02));
        BetterTextView betterTextView3 = this.A05;
        betterTextView3.setVisibility(AbstractC36441HSw.A01(betterTextView3, mediaGridTextLayoutParams.A01));
    }
}
