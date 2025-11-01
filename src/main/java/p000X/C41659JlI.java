package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.JlI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41659JlI {
    public C6TN A00;

    public static final void A00(View view, InterfaceC187048r6 interfaceC187048r6, Message message, C41659JlI c41659JlI, BetterTextView betterTextView, Integer num, String str, String str2, String str3) {
        Context contextA0B = AbstractC93734aB.A0B(betterTextView);
        int iBOW = interfaceC187048r6 != null ? interfaceC187048r6.BOW() : contextA0B.getColor(C01872._name_removed__res_0x7f1800df);
        betterTextView.setTextColor(iBOW);
        SpannableString spannableStringA00 = str2 != null ? JFO.A00(betterTextView.getResources(), interfaceC187048r6, new JQK(message, c41659JlI), num, str, str2, true) : AbstractC36435HSq.A0d(str);
        C24750yX.A0F(spannableStringA00);
        Typeface typeface = C37085HiI.A05;
        Resources resources = betterTextView.getResources();
        C37085HiI c37085HiI = new C37085HiI();
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        c37085HiI.A02 = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        c37085HiI.A03 = paintA0V2;
        c37085HiI.A01 = 1.0f;
        c37085HiI.A04 = TKS.A00("USD");
        float f = resources.getDisplayMetrics().density;
        c37085HiI.A00 = f;
        paintA0V.setColor(-6842473);
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        paintA0V2.setTypeface(C37085HiI.A05);
        paintA0V2.setColor(-1);
        paintA0V2.setStyle(style);
        paintA0V2.setTextAlign(Paint.Align.CENTER);
        paintA0V2.setTextSize(f * 1.0f * 15.0f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (str3 == null) {
            str3 = "USD";
        }
        String strA00 = TKS.A00(str3);
        if (!c37085HiI.A04.equals(strA00)) {
            c37085HiI.A04 = strA00;
            c37085HiI.invalidateSelf();
        }
        c37085HiI.A01 = 0.67f;
        c37085HiI.A03.setTextSize(c37085HiI.A00 * 0.67f * 15.0f);
        c37085HiI.invalidateSelf();
        c37085HiI.A02.setColor(iBOW);
        c37085HiI.invalidateSelf();
        c37085HiI.setBounds(0, 0, c37085HiI.getIntrinsicWidth(), c37085HiI.getIntrinsicHeight());
        ImageSpan imageSpan = new ImageSpan(c37085HiI);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) spannableStringA00);
        spannableStringBuilder.setSpan(imageSpan, 0, 1, 18);
        betterTextView.setText(spannableStringBuilder);
        AbstractC36439HSu.A1E(betterTextView);
        betterTextView.setVisibility(0);
        int iA03 = AbstractC165627oS.A03(contextA0B);
        int iA0A = AbstractC36436HSr.A0A(contextA0B.getResources());
        ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(view);
        marginLayoutParamsA0V.setMargins(iA03, iA0A, iA03, 0);
        view.setLayoutParams(marginLayoutParamsA0V);
    }

    public final void A01(View view, InterfaceC187048r6 interfaceC187048r6, Message message, BetterTextView betterTextView, String str) {
        A00(view, interfaceC187048r6, message, this, betterTextView, null, str, betterTextView.getResources().getString(2132030151), null);
    }
}
