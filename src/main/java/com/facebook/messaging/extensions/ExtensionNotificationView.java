package com.facebook.messaging.extensions;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C865641e;
import p000X.FDu;

/* loaded from: classes7.dex */
public final class ExtensionNotificationView extends CustomLinearLayout {
    public int A00;
    public FbTextView A01;
    public FbTextView A02;
    public C113475Ty A03;
    public UserTileView A04;
    public C113465Tw A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionNotificationView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        A00();
    }

    private final void A00() throws Resources.NotFoundException {
        this.A05 = (C113465Tw) AbstractC272018e.A05(49282);
        A0E(C01932._name_removed__res_0x7f1e01e6);
        this.A02 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07f5);
        this.A01 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07f3);
        this.A04 = (UserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07f6);
        C865641e c865641eA01 = C865641e.A01();
        C113465Tw c113465Tw = this.A05;
        if (c113465Tw == null) {
            throw AnonymousClass001.A0O();
        }
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(c865641eA01);
        c113475Ty.A06(0.0d);
        c113475Ty.A05 = true;
        c113475Ty.A02();
        c113475Ty.A0A(new FDu(this));
        this.A03 = c113475Ty;
        this.A00 = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        setTranslationY(-r0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionNotificationView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionNotificationView(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }
}
