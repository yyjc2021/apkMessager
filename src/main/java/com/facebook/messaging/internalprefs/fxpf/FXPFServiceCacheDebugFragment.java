package com.facebook.messaging.internalprefs.fxpf;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.CIN;
import p000X.EnumC25972CLs;
import p000X.K0A;
import p000X.KQ5;
import p000X.KRS;

/* loaded from: classes8.dex */
public final class FXPFServiceCacheDebugFragment extends FbFragmentActivity {
    public CIN A00;
    public FbUserSession A01;
    public final List A05;
    public final FXPFServiceCacheDebugFragment A04 = this;
    public final CallerContext A03 = CallerContext.A0B("FXPFServiceCacheDebugFragment");
    public final LinearLayout.LayoutParams A06 = new LinearLayout.LayoutParams(-1, -2);
    public final LinearLayout.LayoutParams A02 = new LinearLayout.LayoutParams(-2, -2);

    public FXPFServiceCacheDebugFragment() {
        EnumC25972CLs[] enumC25972CLsArrValues = EnumC25972CLs.values();
        ArrayList arrayListA0u = AnonymousClass001.A0u(enumC25972CLsArrValues.length);
        for (EnumC25972CLs enumC25972CLs : enumC25972CLsArrValues) {
            arrayListA0u.add(enumC25972CLs.name());
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : arrayListA0u) {
            if (!C24750yX.areEqual(obj, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                arrayListA0t.add(obj);
            }
        }
        this.A05 = arrayListA0t;
    }

    public static final FbLinearLayout A1A(FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment, String str, String str2, int i, boolean z) {
        FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment2 = fXPFServiceCacheDebugFragment.A04;
        C24750yX.A0K(fXPFServiceCacheDebugFragment2, "null cannot be cast to non-null type android.content.Context");
        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFServiceCacheDebugFragment2);
        fbLinearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        layoutParamsA0X.setMargins((i * 8) + 32, 8, 4, 8);
        fbLinearLayout.setLayoutParams(layoutParamsA0X);
        Typeface typeface = z ? Typeface.MONOSPACE : Typeface.DEFAULT;
        LinearLayout.LayoutParams layoutParams = fXPFServiceCacheDebugFragment.A02;
        FbTextView fbTextViewA0R = AbstractC36440HSv.A0R(fXPFServiceCacheDebugFragment2, layoutParams, str);
        fbTextViewA0R.setTypeface(typeface, 0);
        fbTextViewA0R.setTextSize(14.0f);
        fbLinearLayout.addView(fbTextViewA0R);
        Typeface typeface2 = Typeface.MONOSPACE;
        FbTextView fbTextViewA0R2 = AbstractC36440HSv.A0R(fXPFServiceCacheDebugFragment2, layoutParams, str2);
        fbTextViewA0R2.setTypeface(typeface2, 0);
        fbTextViewA0R2.setTextSize(14.0f);
        fbLinearLayout.addView(fbTextViewA0R2);
        return fbLinearLayout;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0257);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A01 = fbUserSessionA0B;
        if (fbUserSessionA0B == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A00 = (CIN) C1C7.A05(fbUserSessionA0B, 82334);
        this.A06.setMargins(32, 8, 4, 8);
        this.A02.setMargins(16, 0, 4, 0);
        runOnUiThread(new KRS(this));
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b144c);
        textViewA0m.setText("Refresh");
        K0A.A02(textViewA0m, this, new KQ5(this), 30);
    }
}
