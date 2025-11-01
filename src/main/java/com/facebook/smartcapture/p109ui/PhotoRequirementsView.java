package com.facebook.smartcapture.p109ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AnonymousClass001;
import p000X.C0MK;
import p000X.C0RD;
import p000X.C24750yX;
import p000X.C37216HkY;
import p000X.C37302Hmr;
import p000X.C38408IKf;
import p000X.C39023Iev;
import p000X.C41788JnZ;
import p000X.C43776Kky;
import p000X.ECI;
import p000X.EnumC36988Hgc;
import p000X.SY2;
import p000X.ViewOnTouchListenerC42255K0m;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class PhotoRequirementsView extends FrameLayout {
    public View A00;
    public C37302Hmr A01;
    public boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoRequirementsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }

    public void A00(C41788JnZ c41788JnZ, int i, int i2, boolean z, boolean z2) {
        Context context = getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) this, false);
        this.A00 = viewInflate;
        C24750yX.A0F(viewInflate);
        ViewGroup viewGroup = (ViewGroup) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b1136);
        C0RD c0rd = new C0RD(context, new C37216HkY(this, 13));
        View view = this.A00;
        if (view != null) {
            ViewOnTouchListenerC42255K0m.A00(view, c0rd, 10);
        }
        Integer numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f14010f);
        int i3 = R.string._name_removed__res_0x7f14010a;
        if (z) {
            i3 = R.string._name_removed__res_0x7f14010b;
        }
        Integer numValueOf2 = Integer.valueOf(i3);
        C24750yX.A0C(context);
        C0MK c0mk = new C0MK(numValueOf, numValueOf2, c41788JnZ.A04().A03(context, SY2.A9C));
        C0MK c0mk2 = new C0MK(Integer.valueOf(R.string._name_removed__res_0x7f140110), Integer.valueOf(R.string._name_removed__res_0x7f14010c), c41788JnZ.A04().A03(context, SY2.A4M));
        int i4 = R.string._name_removed__res_0x7f140111;
        if (z) {
            i4 = R.string._name_removed__res_0x7f140112;
        }
        Integer numValueOf3 = Integer.valueOf(i4);
        int i5 = R.string._name_removed__res_0x7f14010d;
        if (z) {
            i5 = R.string._name_removed__res_0x7f14010e;
        }
        for (C0MK c0mk3 : AbstractC16250gj.A1H(c0mk, c0mk2, new C0MK(numValueOf3, Integer.valueOf(i5), c41788JnZ.A04().A03(context, SY2.AIM)))) {
            int iA01 = AnonymousClass001.A01(c0mk3.first);
            int iA012 = AnonymousClass001.A01(c0mk3.second);
            Drawable drawable = (Drawable) c0mk3.third;
            View viewInflate2 = layoutInflaterFrom.inflate(i2, viewGroup, false);
            C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
            boolean z3 = this instanceof C39023Iev;
            C24750yX.A0G(viewGroup2, 3);
            ImageView imageView = (ImageView) AbstractC165617oR.A0B(viewGroup2, R.id._name_removed__res_0x7f0b0c08);
            if (z3) {
                LithoView lithoView = (LithoView) AbstractC165617oR.A0B(viewGroup2, R.id._name_removed__res_0x7f0b17b3);
                LithoView lithoView2 = (LithoView) AbstractC165617oR.A0B(viewGroup2, R.id._name_removed__res_0x7f0b17b2);
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setVisibility(8);
                }
                long jA03 = AbstractC165617oR.A03();
                C43776Kky c43776Kky = new C43776Kky(lithoView, iA01, 0, jA03, jA03);
                EnumC36988Hgc enumC36988Hgc = EnumC36988Hgc.A05;
                C38408IKf c38408IKf = new C38408IKf();
                c38408IKf.A00 = enumC36988Hgc;
                c38408IKf.A01 = c43776Kky;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c38408IKf);
                C43776Kky c43776Kky2 = new C43776Kky(lithoView, iA012, 1, jA03, jA03);
                C38408IKf c38408IKf2 = new C38408IKf();
                c38408IKf2.A00 = enumC36988Hgc;
                c38408IKf2.A01 = c43776Kky2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView2.A10(c38408IKf2);
            } else {
                TextView textViewA0C = ECI.A0C(viewGroup2, R.id._name_removed__res_0x7f0b17b3);
                TextView textViewA0C2 = ECI.A0C(viewGroup2, R.id._name_removed__res_0x7f0b17b2);
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setVisibility(8);
                }
                textViewA0C.setText(iA01);
                textViewA0C2.setText(iA012);
            }
            viewGroup.addView(viewGroup2);
        }
    }
}
