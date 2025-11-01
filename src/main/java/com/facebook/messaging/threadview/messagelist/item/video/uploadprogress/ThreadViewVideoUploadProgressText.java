package com.facebook.messaging.threadview.messagelist.item.video.uploadprogress;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C138526eC;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes4.dex */
public final class ThreadViewVideoUploadProgressText extends CustomFrameLayout {
    public double A00;
    public int A01;
    public Integer A02;
    public final TextView A03;
    public final C273418w A04;
    public final MigColorScheme A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoUploadProgressText(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(ThreadViewVideoUploadProgressText threadViewVideoUploadProgressText) {
        TextView textView;
        int i;
        if (threadViewVideoUploadProgressText.A01 <= 0 || threadViewVideoUploadProgressText.A00 <= 0.0d || threadViewVideoUploadProgressText.A02 != C0RG.A00) {
            textView = threadViewVideoUploadProgressText.A03;
            if (textView == null) {
                return;
            } else {
                i = 8;
            }
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            C0M4 c0m4 = threadViewVideoUploadProgressText.A04.A00;
            stringBuffer.append(((C138526eC) c0m4.get()).A01((int) (threadViewVideoUploadProgressText.A00 * threadViewVideoUploadProgressText.A01 * 0.9d)));
            stringBuffer.append("/");
            stringBuffer.append(((C138526eC) c0m4.get()).A01(threadViewVideoUploadProgressText.A01));
            textView = threadViewVideoUploadProgressText.A03;
            if (textView == null) {
                return;
            }
            textView.setText(stringBuffer);
            i = 0;
        }
        textView.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoUploadProgressText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C273518x.A00(49496);
        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
        this.A05 = lightColorSchemeA00;
        A0T(C01932._name_removed__res_0x7f1e05c8);
        TextView textView = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1028);
        this.A03 = textView;
        textView.setTextColor(lightColorSchemeA00.BOc());
        this.A02 = C0RG.A0C;
        this.A03.setText("");
        setVisibility(8);
        this.A01 = 0;
    }

    public /* synthetic */ ThreadViewVideoUploadProgressText(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewVideoUploadProgressText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
