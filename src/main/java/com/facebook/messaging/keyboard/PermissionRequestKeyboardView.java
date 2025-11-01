package com.facebook.messaging.keyboard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.messaging.permissions.PermissionRequestIconView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class PermissionRequestKeyboardView extends CustomFrameLayout {
    public PermissionRequestIconView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        A0T(C01932._name_removed__res_0x7f1e013e);
        this.A00 = (PermissionRequestIconView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b110a);
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A1t);
        int resourceId = typedArrayA0H.getResourceId(0, -1);
        PermissionRequestIconView permissionRequestIconView = this.A00;
        if (permissionRequestIconView != null) {
            permissionRequestIconView.A0U(resourceId);
            String strA01 = AbstractC79683n4.A01(AbstractC93734aB.A0B(this), typedArrayA0H, 2);
            if (strA01 == null) {
                strA01 = "";
            }
            PermissionRequestIconView permissionRequestIconView2 = this.A00;
            if (permissionRequestIconView2 != null) {
                BetterTextView betterTextView = permissionRequestIconView2.A02;
                if (betterTextView != null) {
                    betterTextView.setText(strA01);
                }
                typedArrayA0H.recycle();
                return;
            }
        }
        C24750yX.A0O("permissionRequestIconView");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestKeyboardView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }
}
