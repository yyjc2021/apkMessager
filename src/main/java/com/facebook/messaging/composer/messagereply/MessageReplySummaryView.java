package com.facebook.messaging.composer.messagereply;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AHZ;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC49822Hj;
import p000X.AbstractC50172Iv;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0CS;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C183868ky;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273518x;
import p000X.C29T;
import p000X.C43961wV;
import p000X.C9YR;

/* loaded from: classes5.dex */
public final class MessageReplySummaryView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A09 = CallerContext.A08(MessageReplySummaryView.class, "sticker_thread_view");
    public int A00;
    public int A01;
    public ImageView A02;
    public TextView A03;
    public C0M4 A04;
    public C43961wV A05;
    public C43961wV A06;
    public C43961wV A07;
    public MigColorScheme A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageReplySummaryView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A08 = LightColorScheme.A00();
        AbstractC93754aD.A13(context);
        A00();
    }

    private final void A00() {
        this.A04 = C273518x.A00(66287);
        Context context = getContext();
        this.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
        this.A01 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
        A0E(C01932._name_removed__res_0x7f1e013d);
        setOrientation(0);
        setGravity(16);
        TextView textView = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0e0c);
        this.A03 = textView;
        String str = "titleText";
        if (textView != null) {
            C29T c29t = C29T.A05;
            textView.setTextSize(AbstractC165607oQ.A03(c29t));
            TextView textView2 = this.A03;
            if (textView2 != null) {
                textView2.setTypeface(AbstractC49822Hj.A04(c29t).A00(context));
                C43961wV c43961wVA0e = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0e08);
                this.A07 = c43961wVA0e;
                c43961wVA0e.A02 = new AHZ(this, 0);
                ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0e04);
                this.A02 = imageView;
                if (imageView != null) {
                    imageView.setImageResource(C01892.messenger_button_icons_cross_24);
                    A01();
                    this.A06 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0e0a);
                    this.A05 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0e09);
                    return;
                }
                str = "cancelButton";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A01() {
        MigColorScheme migColorScheme = this.A08;
        if (migColorScheme != null) {
            ImageView imageView = this.A02;
            if (imageView != null) {
                imageView.setColorFilter(migColorScheme.B7P());
                int iA00 = C0CS.A00(AbstractC93734aB.A0B(this), C9YR.A04.sizeDp);
                ImageView imageView2 = this.A02;
                if (imageView2 != null) {
                    float f = iA00 / 2;
                    MigColorScheme migColorScheme2 = this.A08;
                    C24750yX.A0F(migColorScheme2);
                    int iB7V = migColorScheme2.B7V();
                    MigColorScheme migColorScheme3 = this.A08;
                    C24750yX.A0F(migColorScheme3);
                    imageView2.setBackground(AbstractC50172Iv.A03(f, iB7V, migColorScheme3.BCk()));
                    return;
                }
            }
            C24750yX.A0O("cancelButton");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A02(FbUserSession fbUserSession, MessageReplySummaryView messageReplySummaryView, String str) {
        C43961wV c43961wV = messageReplySummaryView.A07;
        if (c43961wV != null) {
            TextView textView = (TextView) AbstractC93744aC.A09(c43961wV);
            if (str == null) {
                textView.setVisibility(8);
                return;
            }
            C183868ky c183868ky = (C183868ky) C1C7.A05(fbUserSession, 115408);
            C43961wV c43961wV2 = messageReplySummaryView.A07;
            if (c43961wV2 != null) {
                textView.setText(c183868ky.A05(str, (int) (((TextView) c43961wV2.A01()).getTextSize() + 0.5f)));
                C43961wV c43961wV3 = messageReplySummaryView.A07;
                if (c43961wV3 != null) {
                    c43961wV3.A04();
                    return;
                }
            }
        }
        C24750yX.A0O("contentTextViewHolder");
        throw C0RU.createAndThrow();
    }

    public static final void A03(MessageReplySummaryView messageReplySummaryView) {
        if (messageReplySummaryView.A08 != null) {
            C43961wV c43961wV = messageReplySummaryView.A07;
            if (c43961wV == null) {
                C24750yX.A0O("contentTextViewHolder");
                throw C0RU.createAndThrow();
            }
            if (c43961wV.A05()) {
                TextView textView = (TextView) c43961wV.A01();
                MigColorScheme migColorScheme = messageReplySummaryView.A08;
                C24750yX.A0F(migColorScheme);
                textView.setTextColor(migColorScheme.BCT());
            }
        }
    }

    public final void A0F(ThreadViewColorScheme threadViewColorScheme) {
        C24750yX.A0G(threadViewColorScheme, 0);
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        if (C24750yX.areEqual(migColorScheme, this.A08)) {
            return;
        }
        this.A08 = migColorScheme;
        TextView textView = this.A03;
        if (textView == null) {
            C24750yX.A0O("titleText");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0F(migColorScheme);
        textView.setTextColor(migColorScheme.B7S());
        A03(this);
        A01();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageReplySummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A08 = LightColorScheme.A00();
        AbstractC93754aD.A13(context);
        A00();
    }
}
