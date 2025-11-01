package com.facebook.messaging.rtc.incall.impl.expression.sidebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC209969yr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.C0RU;
import p000X.C191188zH;
import p000X.C197389Rl;
import p000X.C24750yX;
import p000X.C53F;
import p000X.C53G;
import p000X.C53V;
import p000X.HTF;

/* loaded from: classes5.dex */
public final class SidebarButton extends CustomLinearLayout implements CallerContextable {
    public int A00;
    public Drawable A01;
    public Drawable A02;
    public Drawable A03;
    public Uri A04;
    public LithoView A05;
    public C197389Rl A06;
    public CustomLinearLayout A07;
    public FbImageView A08;
    public Integer A09;
    public final CallerContext A0A;
    public final C53F A0B;
    public final FbTextView A0C;
    public final FbImageView A0D;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidebarButton(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public final void A0F(boolean z) {
        FbTextView fbTextView = this.A0C;
        if (z) {
            AbstractC209969yr.A01(fbTextView);
        } else {
            AbstractC209969yr.A00(fbTextView);
        }
    }

    public final void A0G(boolean z) {
        if (isEnabled() != z) {
            setEnabled(z);
            setAlpha(z ? 1.0f : 0.3f);
        }
    }

    public final void A0H(boolean z) {
        this.A0D.setImageDrawable(z ? this.A01 : this.A03);
    }

    public final void A0I(boolean z) {
        String str;
        setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        if (z) {
            C197389Rl c197389Rl = this.A06;
            if (c197389Rl == null) {
                str = "delegate";
            } else {
                Integer num = this.A09;
                if (num != null) {
                    String strA01 = C197389Rl.A01(num);
                    Set set = c197389Rl.A0h;
                    if (set.contains(strA01)) {
                        return;
                    }
                    C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(c197389Rl.A0T);
                    if (!C191188zH.A04(c191188zH)) {
                        AbstractC165637oT.A0n().A04(c191188zH.A01, "effects_entry_point_impression", strA01);
                    }
                    set.add(strA01);
                    return;
                }
                str = "buttonType";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SidebarButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53V.A05;
        this.A0B = new C53F(c53gA0E);
        this.A0A = CallerContext.A06(SidebarButton.class);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A29, i, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        A0E(C01932._name_removed__res_0x7f1e0723);
        this.A0D = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1499);
        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b149b);
        this.A0C = fbTextView;
        this.A07 = (CustomLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1497);
        this.A00 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        fbTextView.setText(AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidebarButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SidebarButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
