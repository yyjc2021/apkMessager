package com.facebook.widget.listview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomRelativeLayout;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC43441vY;
import p000X.AbstractC63452u2;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29S;
import p000X.C41601rw;
import p000X.EnumC41571rt;

@Deprecated(message = "")
/* loaded from: classes2.dex */
public final class EmptyListViewItem extends CustomRelativeLayout {
    public long A00;
    public View A01;
    public TextView A02;
    public C0M4 A03;
    public final C273418w A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyListViewItem(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = C273518x.A00(16756);
        A00();
    }

    private final void A00() {
        this.A03 = C273518x.A00(65750);
        A0D(C01932._name_removed__res_0x7f1e0583);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07a4);
        this.A02 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07a5);
        if (getBackground() == null) {
            setBackground(new ColorDrawable(C41601rw.A02.A03(getContext(), EnumC41571rt.A29)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() {
        TextView textView = this.A02;
        if (textView != null) {
            String string = textView.getText().toString();
            if (string != null) {
                boolean z = string.length() == 0;
                TextView textView2 = this.A02;
                if (textView2 != null) {
                    textView2.setVisibility(z ? 8 : 0);
                    return;
                }
            }
        }
        C24750yX.A0O("messageText");
        throw C0RU.createAndThrow();
    }

    public final void A0E(int i) {
        TextView textView = this.A02;
        if (textView == null) {
            C24750yX.A0O("messageText");
            throw C0RU.createAndThrow();
        }
        textView.setText(i);
        A01();
    }

    @NeverInline
    public final void A0F(CharSequence charSequence) {
        TextView textView = this.A02;
        if (textView == null) {
            C24750yX.A0O("messageText");
            throw C0RU.createAndThrow();
        }
        textView.setText(charSequence);
        A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0G(boolean z) {
        long jNow;
        View view;
        if (z) {
            this.A04.A00.get();
            View view2 = this.A01;
            if (view2 != null) {
                if (view2.getVisibility() != 0) {
                    C0M4 c0m4 = this.A03;
                    if (c0m4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    jNow = ((C0Js) c0m4.get()).now();
                    this.A00 = jNow;
                }
                view = this.A01;
                if (view != null) {
                    view.setVisibility(z ? 0 : 8);
                    return;
                }
            }
        } else {
            jNow = 0;
            if (this.A00 != 0) {
                C29S c29s = (C29S) C273418w.A0D(this.A04);
                C0M4 c0m42 = this.A03;
                if (c0m42 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jA0E = C18P.A0E(c0m42) - this.A00;
                View view3 = this.A01;
                if (view3 != null) {
                    if (view3.getVisibility() == 0) {
                        if (jA0E > 0) {
                            ((AbstractC63452u2) c29s.A01.get()).A06("progress_spinner_time", jA0E);
                        }
                        this.A00 = jNow;
                    }
                    view = this.A01;
                    if (view != null) {
                    }
                }
            } else {
                view = this.A01;
                if (view != null) {
                }
            }
        }
        C24750yX.A0O("progressBarStub");
        throw C0RU.createAndThrow();
    }

    public final void setTextColor(int i) {
        TextView textView = this.A02;
        if (textView == null) {
            C24750yX.A0O("messageText");
            throw C0RU.createAndThrow();
        }
        textView.setTextColor(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmptyListViewItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyListViewItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C273518x.A00(16756);
        A00();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A0h);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        if (typedArrayObtainStyledAttributes.peekValue(0) != null) {
            TextView textView = this.A02;
            if (textView == null) {
                C24750yX.A0O("messageText");
                throw C0RU.createAndThrow();
            }
            textView.setTextColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ EmptyListViewItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
