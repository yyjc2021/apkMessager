package com.facebook.messaging.threadview.messagelist.item.video.duration;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC49822Hj;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29T;
import p000X.C45761zk;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;

/* loaded from: classes4.dex */
public final class ThreadViewVideoDurationInfoButton extends CustomFrameLayout {
    public final C273418w A00;
    public final C273418w A01;
    public final FbTextView A02;
    public final ImageView A03;
    public final MigColorScheme A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoDurationInfoButton(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoDurationInfoButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = C273518x.A00(16710);
        this.A00 = C273518x.A00(68841);
        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
        this.A04 = lightColorSchemeA00;
        A0T(C01932._name_removed__res_0x7f1e05c5);
        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1022);
        this.A02 = fbTextView;
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1023);
        this.A03 = imageView;
        fbTextView.setTextColor(lightColorSchemeA00.BOc());
        C29T c29t = C29T.A0C;
        fbTextView.setTextSize(AbstractC49822Hj.A03(c29t).textSizeSp);
        fbTextView.setTypeface(AbstractC49822Hj.A04(c29t).A00(context));
        imageView.setImageDrawable(((C45761zk) this.A01.A00.get()).A0B(EnumC34131dQ.A5m, EnumC45771zl.SIZE_32, -1));
        this.A00.A00.get();
        setVisibility(8);
    }

    public /* synthetic */ ThreadViewVideoDurationInfoButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoDurationInfoButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
