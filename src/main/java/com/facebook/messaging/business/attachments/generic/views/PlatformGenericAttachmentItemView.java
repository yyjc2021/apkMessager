package com.facebook.messaging.business.attachments.generic.views;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C43961wV;
import p000X.EnumC32459FLb;
import p000X.K09;

/* loaded from: classes8.dex */
public final class PlatformGenericAttachmentItemView extends XMALinearLayout implements CallerContextable {
    public static final CallerContext A0F = CallerContext.A06(PlatformGenericAttachmentItemView.class);
    public LogoImage A00;
    public PlatformGenericAttachmentItem A01;
    public String A02;
    public List A03;
    public final View A04;
    public final FbDraweeView A05;
    public final FbDraweeView A06;
    public final C273418w A07;
    public final C43961wV A08;
    public final BetterTextView A09;
    public final BetterTextView A0A;
    public final BetterTextView A0B;
    public final BetterTextView A0C;
    public final BetterTextView A0D;
    public final LinearLayout A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformGenericAttachmentItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC165607oQ.A0O();
        A0E(C01932._name_removed__res_0x7f1e05ac);
        setOrientation(1);
        this.A05 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b11a4);
        this.A04 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b119f);
        this.A06 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b11a3);
        this.A0E = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b119d);
        this.A0D = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b11a6);
        this.A09 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b11a0);
        this.A0A = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b11a1);
        this.A0B = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b11a2);
        this.A0C = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b119e);
        this.A08 = AbstractC36439HSu.A0d(this, R.id._name_removed__res_0x7f0b119c);
        setOnClickListener(K09.A00(this, 33));
    }

    public static final void A00(BetterTextView betterTextView, String str) {
        if (str == null || str.length() == 0) {
            betterTextView.setVisibility(8);
        } else {
            betterTextView.setVisibility(0);
            betterTextView.setText(str);
        }
    }

    public final void A0H(LogoImage logoImage, PlatformGenericAttachmentItem platformGenericAttachmentItem, List list) {
        int i;
        Uri uri;
        Uri uri2;
        this.A01 = platformGenericAttachmentItem;
        if (list == null || list.isEmpty()) {
            list = platformGenericAttachmentItem != null ? platformGenericAttachmentItem.A06 : null;
        }
        this.A03 = list;
        this.A00 = logoImage;
        AbstractC36439HSu.A19(this);
        PlatformGenericAttachmentItem platformGenericAttachmentItem2 = this.A01;
        if (platformGenericAttachmentItem2 == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uri3 = platformGenericAttachmentItem2.A03;
        FbDraweeView fbDraweeView = this.A05;
        if (uri3 != null) {
            fbDraweeView.setVisibility(0);
            fbDraweeView.setBackgroundResource(C01872._name_removed__res_0x7f180000);
            fbDraweeView.A08(platformGenericAttachmentItem2.A03, A0F);
            this.A04.setVisibility(0);
            float f = platformGenericAttachmentItem2.A00;
            if (f == 0.0f) {
                f = 1.91f;
            }
            fbDraweeView.A03(f);
        } else {
            fbDraweeView.setVisibility(8);
            this.A04.setVisibility(8);
        }
        FbDraweeView fbDraweeView2 = this.A06;
        LogoImage logoImage2 = this.A00;
        CallerContext callerContext = A0F;
        C24750yX.A0D(callerContext);
        if (logoImage2 == null || (uri2 = logoImage2.A02) == null) {
            i = 8;
        } else {
            fbDraweeView2.A08(uri2, callerContext);
            i = 0;
        }
        fbDraweeView2.setVisibility(i);
        A00(this.A0D, platformGenericAttachmentItem2.A0G);
        A00(this.A09, platformGenericAttachmentItem2.A0B);
        A00(this.A0A, platformGenericAttachmentItem2.A0C);
        A00(this.A0B, platformGenericAttachmentItem2.A0D);
        BetterTextView betterTextView = this.A0C;
        String host = platformGenericAttachmentItem2.A0E;
        if (host == null || host.length() == 0) {
            CallToAction callToAction = platformGenericAttachmentItem2.A05;
            host = null;
            if (callToAction != null && (uri = callToAction.A00) != null && callToAction.A01 == null) {
                host = uri.getHost();
            }
        }
        A00(betterTextView, host);
        if (this.A03 == null || !(!r0.isEmpty())) {
            this.A08.A03();
            return;
        }
        C43961wV c43961wV = this.A08;
        CallToActionContainerView callToActionContainerView = (CallToActionContainerView) c43961wV.A01();
        List list2 = this.A03;
        C24750yX.A0K(list2, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.messaging.business.common.calltoaction.model.CallToAction>");
        String str = platformGenericAttachmentItem2.A0A;
        EnumC32459FLb enumC32459FLb = EnumC32459FLb.A0N;
        String str2 = platformGenericAttachmentItem2.A08;
        if (str2 == null) {
            str2 = this.A02;
        }
        AbstractC93754aD.A1N(list2, str, 1);
        callToActionContainerView.A03 = str2;
        callToActionContainerView.A0H(enumC32459FLb, str, list2);
        c43961wV.A04();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        try {
            super.onDraw(canvas);
        } catch (Exception e) {
            C273418w.A06(this.A07).DBI("PlatformGenericAttachmentItemView", e.toString());
        }
    }

    public PlatformGenericAttachmentItemView(Context context) {
        this(context, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformGenericAttachmentItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        if (context != null) {
            return;
        }
        throw AnonymousClass001.A0O();
    }
}
