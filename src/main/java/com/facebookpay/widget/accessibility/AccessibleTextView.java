package com.facebookpay.widget.accessibility;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C37419HqK;
import p000X.ECK;
import p000X.InterfaceC44581Kz1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AccessibleTextView extends TextView implements InterfaceC44581Kz1 {
    public final C37419HqK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C37419HqK c37419HqK = new C37419HqK(this);
        c37419HqK.A01 = this;
        c37419HqK.A02 = AnonymousClass001.A0t();
        c37419HqK.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37419HqK;
        C37419HqK.A04 = -1;
        c37419HqK.A03 = false;
        C0AH.A0B(this, c37419HqK);
    }

    @Override // android.widget.TextView, p000X.InterfaceC44581Kz1
    public float getTextSize() {
        Layout layout = getLayout();
        if (layout == null) {
            return 0.0f;
        }
        float textSize = layout.getPaint().getTextSize();
        if (textSize > 0.0f) {
            return textSize;
        }
        throw C18N.A0k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccessibleTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AccessibleTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccessibleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
