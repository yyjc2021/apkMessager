package com.facebook.payments.p2m.buyershipping.p090ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ECK;
import p000X.K0A;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class BuyerShippingSelectorView extends PaymentFormEditTextView {
    public String A00;
    public boolean A01;
    public String[] A02;
    public MigColorScheme A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyerShippingSelectorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        String str = this.A00;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = str;
        A0h();
        this.A01 = false;
        setEnabled(false);
        A02();
    }

    public static final MigColorScheme A00(BuyerShippingSelectorView buyerShippingSelectorView) {
        MigColorScheme migColorSchemeA0W = buyerShippingSelectorView.A03;
        if (migColorSchemeA0W == null) {
            migColorSchemeA0W = AbstractC36439HSu.A0W(buyerShippingSelectorView);
        }
        buyerShippingSelectorView.A03 = migColorSchemeA0W;
        C24750yX.A0K(migColorSchemeA0W, "null cannot be cast to non-null type com.facebook.mig.scheme.interfaces.MigColorScheme");
        return migColorSchemeA0W;
    }

    private final void A02() {
        int iBHB = A00(this).BHB();
        int iBOc = A00(this).BOc();
        int i = C01903.buyershipping_darkmode_tetra_textview_disabled_background;
        if (iBHB == iBOc) {
            i = C01903.buyershipping_tetra_textview_disabled_background;
        }
        setBackgroundResource(i);
    }

    public static final void A03(FbUserSession fbUserSession, BuyerShippingSelectorView buyerShippingSelectorView) {
        String[] strArr = buyerShippingSelectorView.A02;
        if (strArr == null) {
            throw AnonymousClass001.A0P("Dialog cannot be enabled if mOptions is null");
        }
        int length = strArr.length;
        if (AnonymousClass001.A1O(length)) {
            throw AnonymousClass001.A0P("Selector view does not have the requisite information to be enabled");
        }
        String str = buyerShippingSelectorView.A00;
        if (str == null || str.length() == 0) {
            throw AnonymousClass001.A0P("Selector view does not have the requisite information to be enabled");
        }
        if (length != 1) {
            buyerShippingSelectorView.setOnClickListener(new K0A(buyerShippingSelectorView, fbUserSession, 58));
            return;
        }
        String str2 = strArr[0];
        if (str2 != null) {
            buyerShippingSelectorView.A01 = false;
            buyerShippingSelectorView.setEnabled(false);
            buyerShippingSelectorView.A0d(false);
            buyerShippingSelectorView.A02();
            buyerShippingSelectorView.A0l(str2);
        }
    }

    public static final void A04(BuyerShippingSelectorView buyerShippingSelectorView) {
        Drawable drawableA03 = AbstractC36438HSt.A0b().A03(AbstractC93734aB.A0B(buyerShippingSelectorView), SY2.AKe);
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableA03, A00(buyerShippingSelectorView).BCP());
        buyerShippingSelectorView.A0V(drawableA03);
        buyerShippingSelectorView.A0d(true);
    }

    public final void A0n() {
        this.A01 = false;
        setEnabled(false);
        A0d(false);
        A02();
        A0l("");
    }

    public final void A0o() {
        int iBHB = A00(this).BHB();
        int iBOc = A00(this).BOc();
        int i = C01903.buyershipping_darkmode_tetra_textview_background;
        if (iBHB == iBOc) {
            i = C01903.buyershipping_tetra_textview_background;
        }
        setBackgroundResource(i);
    }

    public final void A0p(FbUserSession fbUserSession, String[] strArr) {
        this.A02 = (String[]) AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length)).toArray(new String[C24750yX.A0U(fbUserSession, strArr)]);
        if (this.A01) {
            A03(fbUserSession, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyerShippingSelectorView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ BuyerShippingSelectorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyerShippingSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
