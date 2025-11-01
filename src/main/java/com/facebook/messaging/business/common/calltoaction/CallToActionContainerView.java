package com.facebook.messaging.business.common.calltoaction;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.fbui.widget.layout.SegmentedLinearLayout;
import com.facebook.messaging.business.common.calltoaction.model.CTAPaymentInfo;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C3jX;
import p000X.ECK;
import p000X.EnumC32459FLb;
import p000X.K09;

/* loaded from: classes8.dex */
public final class CallToActionContainerView extends XMALinearLayout {
    public int A00;
    public int A01;
    public EnumC32459FLb A02;
    public String A03;
    public String A04;
    public boolean A05;
    public List A06;
    public final LayoutInflater A07;
    public final View.OnClickListener A08;
    public final SegmentedLinearLayout A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallToActionContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        setOrientation(1);
        setGravity(5);
        if (attributeSet != null) {
            TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0D, i, 0);
            this.A00 = typedArrayA0I.getColor(0, 0);
            this.A01 = typedArrayA0I.getColor(1, 0);
            typedArrayA0I.recycle();
        }
        SegmentedLinearLayout segmentedLinearLayout = new SegmentedLinearLayout(context, attributeSet);
        this.A09 = segmentedLinearLayout;
        segmentedLinearLayout.A0I(AbstractC22352AkD.A06(getContext().getColor(C01872._name_removed__res_0x7f1800d2)));
        segmentedLinearLayout.A0G(1);
        segmentedLinearLayout.setGravity(5);
        addView(segmentedLinearLayout);
        this.A07 = LayoutInflater.from(context);
        this.A08 = K09.A00(this, 38);
    }

    public final void A0H(EnumC32459FLb enumC32459FLb, String str, List list) {
        View viewInflate;
        CTAPaymentInfo cTAPaymentInfo;
        C24750yX.A0G(str, 1);
        this.A06 = list;
        this.A04 = str;
        this.A02 = enumC32459FLb;
        this.A05 = false;
        if (list.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        SegmentedLinearLayout segmentedLinearLayout = this.A09;
        segmentedLinearLayout.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallToAction callToAction = (CallToAction) it.next();
            if (C3jX.A0L != callToAction.A07 || (cTAPaymentInfo = callToAction.A04) == null) {
                viewInflate = this.A07.inflate(C01932._name_removed__res_0x7f1e0653, (ViewGroup) this, false);
            } else {
                this.A05 = true;
                viewInflate = this.A07.inflate(C01932._name_removed__res_0x7f1e0654, (ViewGroup) this, false);
                TextView textViewA0l = AbstractC36435HSq.A0l(viewInflate, R.id._name_removed__res_0x7f0b1199);
                textViewA0l.setText(cTAPaymentInfo.A01);
                int i = this.A01;
                if (i != 0) {
                    textViewA0l.setTextColor(i);
                }
            }
            boolean zA1P = C18P.A1P(98344);
            TextView textViewA0l2 = AbstractC36435HSq.A0l(viewInflate, R.id._name_removed__res_0x7f0b1198);
            textViewA0l2.setTag(callToAction);
            textViewA0l2.setVisibility(0);
            textViewA0l2.setText(callToAction.A00());
            textViewA0l2.setOnClickListener(this.A08);
            textViewA0l2.setEnabled((callToAction.A0J || zA1P) ? false : true);
            int i2 = this.A00;
            if (i2 != 0) {
                textViewA0l2.setTextColor(i2);
            }
            textViewA0l2.setContentDescription(callToAction.A00());
            AbstractC36435HSq.A1S(textViewA0l2);
            segmentedLinearLayout.addView(viewInflate);
        }
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean z = true;
        if (!this.A05) {
            int size = View.MeasureSpec.getSize(i);
            SegmentedLinearLayout segmentedLinearLayout = this.A09;
            int childCount = segmentedLinearLayout.getChildCount();
            int measuredWidth = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View viewA0L = AbstractC36436HSr.A0L(i4, segmentedLinearLayout);
                if (viewA0L.getVisibility() == 0) {
                    measureChild(viewA0L, i, i2);
                    measuredWidth += viewA0L.getMeasuredWidth();
                }
            }
            if (measuredWidth <= size) {
                z = false;
            }
        }
        SegmentedLinearLayout segmentedLinearLayout2 = this.A09;
        if (z) {
            segmentedLinearLayout2.A0H(2);
            i3 = 1;
        } else {
            i3 = 0;
            segmentedLinearLayout2.A0H(0);
        }
        segmentedLinearLayout2.setOrientation(i3);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallToActionContainerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CallToActionContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallToActionContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
