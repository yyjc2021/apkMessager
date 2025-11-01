package com.facebook.facecast.display.debugoverlay;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC36436HSr;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC50404ORd;

/* loaded from: classes9.dex */
public final class FacecastDebugCategoryView extends CustomLinearLayout {
    public InterfaceC50404ORd A00;
    public final Handler A01;
    public final LayoutInflater A02;
    public final FbTextView A03;
    public final Map A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacecastDebugCategoryView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacecastDebugCategoryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C18N.A10();
        this.A02 = LayoutInflater.from(context);
        this.A01 = AnonymousClass001.A09();
        A0E(C01932._name_removed__res_0x7f1e01eb);
        setOrientation(1);
        this.A03 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b0805);
    }

    public /* synthetic */ FacecastDebugCategoryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacecastDebugCategoryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
