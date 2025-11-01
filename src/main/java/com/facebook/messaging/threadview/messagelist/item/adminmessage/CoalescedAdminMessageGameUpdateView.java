package com.facebook.messaging.threadview.messagelist.item.adminmessage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AEF;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC18130li;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1931399g;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C45801zo;
import p000X.C45811zp;
import p000X.C6T7;
import p000X.ECI;
import p000X.ECK;
import p000X.HRU;
import p000X.InterfaceC162357ib;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC21998Adv;
import p000X.KBX;

/* loaded from: classes8.dex */
public final class CoalescedAdminMessageGameUpdateView extends CustomLinearLayout implements CallerContextable {
    public LinearLayout A00;
    public FbUserSession A01;
    public ImageWithTextView A02;
    public C273418w A03;
    public HRU A04;
    public InterfaceC21998Adv A05;
    public AEF A06;
    public final C6T7 A07;
    public final InterfaceC162357ib A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoalescedAdminMessageGameUpdateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        KBX kbx = new KBX(this, 1);
        this.A08 = kbx;
        this.A07 = new C6T7(kbx, null);
        this.A04 = (HRU) C28231Dh.A01(context, 101016);
        this.A03 = C273318u.A01(context, 69265);
        setGravity(1);
        A0E(C01932._name_removed__res_0x7f1e0586);
        this.A02 = (ImageWithTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b048a);
        this.A00 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b048d);
    }

    public static final int A00(CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView) {
        int iA00 = ECI.A00(AbstractC93734aB.A0B(coalescedAdminMessageGameUpdateView), R.attr._name_removed__res_0x7f040a24);
        InterfaceC187048r6 interfaceC187048r6 = coalescedAdminMessageGameUpdateView.A07.A00;
        return interfaceC187048r6 != null ? interfaceC187048r6.BOV() : iA00;
    }

    public static final void A01(CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView) throws Resources.NotFoundException {
        if (coalescedAdminMessageGameUpdateView.A06 == null || coalescedAdminMessageGameUpdateView.A01 == null) {
            return;
        }
        ImageWithTextView imageWithTextView = coalescedAdminMessageGameUpdateView.A02;
        int iA0D = AbstractC36437HSs.A0D(imageWithTextView);
        LinearLayout linearLayout = coalescedAdminMessageGameUpdateView.A00;
        if (linearLayout != null) {
            linearLayout.setVisibility(iA0D);
        }
        AEF aef = coalescedAdminMessageGameUpdateView.A06;
        C24750yX.A0F(aef);
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(aef.A00.A09);
        Resources resources = coalescedAdminMessageGameUpdateView.getResources();
        AEF aef2 = coalescedAdminMessageGameUpdateView.A06;
        C24750yX.A0F(aef2);
        String strA0t = AbstractC165617oR.A0t(resources, Integer.valueOf(aef2.A02.A00.size()), spannableStringA0d.toString(), 2132020140);
        C24750yX.A0C(strA0t);
        int iA08 = AbstractC18130li.A08(strA0t, spannableStringA0d.toString(), 0, false);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0t);
        spannableStringBuilderA0A.setSpan(new C1931399g(coalescedAdminMessageGameUpdateView, 6), iA08, spannableStringA0d.length() + iA08, 34);
        spannableStringBuilderA0A.append((CharSequence) " ");
        AEF aef3 = coalescedAdminMessageGameUpdateView.A06;
        if (aef3 == null) {
            throw AnonymousClass001.A0O();
        }
        String string = resources.getString(aef3.A03 ? 2132020141 : 2132020142);
        C24750yX.A0F(string);
        SpannableString spannableStringA0d2 = AbstractC36435HSq.A0d(string);
        spannableStringA0d2.setSpan(new C1931399g(coalescedAdminMessageGameUpdateView, 5), 0, spannableStringA0d2.length(), 34);
        spannableStringBuilderA0A.append((CharSequence) spannableStringA0d2);
        if (imageWithTextView != null) {
            imageWithTextView.setText(spannableStringBuilderA0A, TextView.BufferType.SPANNABLE);
            Drawable drawable = imageWithTextView.A05;
            if (drawable != null) {
                C45811zp c45811zp = C45801zo.A03;
                drawable.setColorFilter(C45811zp.A00(coalescedAdminMessageGameUpdateView.getContext().getColor(C01872._name_removed__res_0x7f180038)));
            }
            double d = 1.0f / imageWithTextView.A03;
            double dAbs = Math.abs(0.699999988079071d - 1.0d);
            float f = dAbs < d ? 1.0f : 0.7f;
            if (Float.compare(imageWithTextView.A00, f) != 0) {
                imageWithTextView.A00 = f;
                imageWithTextView.invalidate();
            }
            float f2 = dAbs < ((double) (1.0f / ((float) imageWithTextView.A02))) ? 1.0f : 0.7f;
            if (Float.compare(imageWithTextView.A01, f2) != 0) {
                imageWithTextView.A01 = f2;
                imageWithTextView.invalidate();
            }
            AbstractC36439HSu.A1E(imageWithTextView);
            imageWithTextView.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-877931617);
        super.onAttachedToWindow();
        this.A07.A00();
        C0DX.A0C(-964754492, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(864661670);
        super.onDetachedFromWindow();
        this.A07.A01();
        C0DX.A0C(841203129, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoalescedAdminMessageGameUpdateView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CoalescedAdminMessageGameUpdateView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoalescedAdminMessageGameUpdateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
