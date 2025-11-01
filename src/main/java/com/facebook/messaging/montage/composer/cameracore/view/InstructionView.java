package com.facebook.messaging.montage.composer.cameracore.view;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;
import java.util.EnumSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.ECK;
import p000X.EnumC39739Iu8;
import p000X.RunnableC42947KRz;

/* loaded from: classes8.dex */
public class InstructionView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(InstructionView.class);
    public FbDraweeView A00;
    public FbTextView A01;
    public final Runnable A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstructionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = new RunnableC42947KRz(this);
    }

    public final void A0F(EnumSet enumSet) {
        C24750yX.A0G(enumSet, 0);
        removeCallbacks(this.A02);
        boolean zContains = enumSet.contains(EnumC39739Iu8.A03);
        FbTextView fbTextView = this.A01;
        if (zContains) {
            if (fbTextView != null) {
                fbTextView.setVisibility(0);
            }
        } else if (fbTextView != null) {
            fbTextView.setVisibility(8);
        }
        boolean zContains2 = enumSet.contains(EnumC39739Iu8.A02);
        FbDraweeView fbDraweeView = this.A00;
        if (zContains2) {
            if (fbDraweeView != null) {
                fbDraweeView.setVisibility(0);
            }
        } else if (fbDraweeView != null) {
            fbDraweeView.setVisibility(8);
        }
        animate().alpha(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-820299196);
        removeCallbacks(this.A02);
        super.onDetachedFromWindow();
        C0DX.A0C(826670034, iA06);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-343571581);
        super.onFinishInflate();
        this.A00 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b03c5);
        this.A01 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b03c6);
        C0DX.A0C(-1380278858, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstructionView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ InstructionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstructionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
