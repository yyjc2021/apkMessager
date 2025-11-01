package com.facebook.messaging.chatheads.view.chathead;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC36436HSr;
import p000X.C0DX;

/* loaded from: classes8.dex */
public class ChatHeadBubbleTextView extends FbTextView {
    public boolean A00;

    public ChatHeadBubbleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = getResources();
        setShadowLayer(resources.getDimension(C01882._name_removed__res_0x7f190087), resources.getDimension(C01882._name_removed__res_0x7f190019), resources.getDimension(C01882._name_removed__res_0x7f190086), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(1884249167);
        super.onMeasure(i, i2);
        if (this.A00 && View.MeasureSpec.getMode(i) != 1073741824 && getLayout() != null && getLayout().getLineCount() > 1) {
            Layout layout = getLayout();
            float fMax = 0.0f;
            if (layout != null) {
                int lineCount = layout.getLineCount();
                for (int i3 = 0; i3 < lineCount; i3++) {
                    fMax = Math.max(fMax, layout.getLineWidth(i3));
                }
            }
            int iRound = Math.round(fMax + getPaddingLeft() + getPaddingRight());
            if (iRound < getMeasuredWidth()) {
                super.onMeasure(AbstractC36436HSr.A06(iRound), i2);
            }
        }
        C0DX.A0C(-1800381437, iA06);
    }

    @Override // android.widget.TextView
    public void setMaxEms(int i) {
        super.setMaxEms(i);
        this.A00 = true;
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        this.A00 = true;
    }

    public ChatHeadBubbleTextView(Context context) {
        this(context, null, 0);
    }

    public ChatHeadBubbleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
