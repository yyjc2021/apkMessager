package com.facebook.messaging.p070ui.searchbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FbImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C22443Alj;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C42131JyC;
import p000X.C45761zk;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.JWI;
import p000X.K07;

/* loaded from: classes8.dex */
public final class ExpressionSearchBarView extends CustomFrameLayout {
    public MigColorScheme A00;
    public JWI A01;
    public final EditText A02;
    public final C273418w A03;
    public final FbImageButton A04;
    public final FbImageButton A05;
    public final AnimatedHintsTextLayout A06;
    public final C0K4 A07;
    public final View A08;
    public final FbImageView A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionSearchBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = AbstractC165607oQ.A0M();
        this.A07 = AnonymousClass016.A01(new C22443Alj(this, 41));
        A0T(C01932._name_removed__res_0x7f1e01e4);
        this.A06 = (AnimatedHintsTextLayout) findViewById(R.id._name_removed__res_0x7f0b13c8);
        this.A02 = (EditText) findViewById(R.id._name_removed__res_0x7f0b13ca);
        this.A05 = (FbImageButton) findViewById(R.id._name_removed__res_0x7f0b046e);
        this.A09 = (FbImageView) findViewById(R.id._name_removed__res_0x7f0b13d6);
        FbImageButton fbImageButton = (FbImageButton) findViewById(R.id._name_removed__res_0x7f0b01e0);
        this.A04 = fbImageButton;
        this.A08 = findViewById(R.id._name_removed__res_0x7f0b13c9);
        AbstractC165607oQ.A1E(context, fbImageButton, 2132019039);
        this.A00 = LightColorScheme.A00();
        AbstractC93754aD.A13(context);
        A00(this, this.A00);
        K07.A01(this.A05, this, 5);
        C42131JyC.A00(this.A02, this, 10);
    }

    public static final void A00(ExpressionSearchBarView expressionSearchBarView, MigColorScheme migColorScheme) {
        FbImageView fbImageView = expressionSearchBarView.A09;
        C0M4 c0m4 = expressionSearchBarView.A03.A00;
        AbstractC36436HSr.A1H(fbImageView, EnumC34131dQ.A4s, (C45761zk) c0m4.get(), migColorScheme.BIN());
        AbstractC36436HSr.A1H(expressionSearchBarView.A05, EnumC34131dQ.A2L, (C45761zk) c0m4.get(), migColorScheme.B7P());
        EditText editText = expressionSearchBarView.A02;
        AbstractC22355AkG.A16(editText, migColorScheme);
        editText.setHintTextColor(migColorScheme.B5o());
        expressionSearchBarView.A08.setBackgroundTintList(ColorStateList.valueOf(migColorScheme.Aoq()));
        FbImageButton fbImageButton = expressionSearchBarView.A04;
        AbstractC36436HSr.A1H(fbImageButton, EnumC34131dQ.A0h, (C45761zk) c0m4.get(), migColorScheme.B7P());
        fbImageButton.setBackgroundColor(migColorScheme.BHB());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionSearchBarView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ExpressionSearchBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionSearchBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
