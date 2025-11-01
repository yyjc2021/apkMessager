package p000X;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import com.facebook.primitive.textinput.TextInputViewForMeasure;

/* renamed from: X.AtP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22892AtP implements C4FA {
    public final C22893AtQ A00;
    public final CharSequence A01;

    public C22892AtP(C22893AtQ c22893AtQ, CharSequence charSequence) {
        this.A00 = c22893AtQ;
        this.A01 = charSequence;
    }

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        TextView textInputViewForMeasure;
        int iIntValue;
        C24750yX.A0G(c2hh, 0);
        int iA03 = AbstractC49512Gc.A03(j);
        int iA02 = AbstractC49512Gc.A02(j);
        CharSequence charSequence = this.A01;
        Context context = c2hh.A00.A04;
        try {
            textInputViewForMeasure = new TextInputViewForMeasure(context, (AttributeSet) null);
            textInputViewForMeasure.setBackgroundResource(R.color.transparent);
        } catch (NullPointerException e) {
            String message = e.getMessage();
            if (message == null || !AbstractC18130li.A0V(message, "ConstantState.newDrawable", false)) {
                throw e;
            }
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01f1, (ViewGroup) null, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.primitive.textinput.TextInputViewForMeasure");
            textInputViewForMeasure = (TextView) viewInflate;
        }
        C22893AtQ c22893AtQ = this.A00;
        Integer num = c22893AtQ.A0K;
        if (num != null && (iIntValue = num.intValue()) > -1) {
            textInputViewForMeasure.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(iIntValue)});
        }
        if (charSequence == null) {
            charSequence = c22893AtQ.A09;
        }
        textInputViewForMeasure.setText(charSequence);
        try {
            textInputViewForMeasure.setHint(c22893AtQ.A08);
        } catch (AndroidRuntimeException e2) {
            String strA0Y = AnonymousClass001.A0Y(e2);
            C24750yX.A0C(strA0Y);
            if (!AbstractC18130li.A0V(strA0Y, "CalledFromWrongThreadException", false)) {
                throw e2;
            }
        }
        Integer num2 = c22893AtQ.A0F;
        if (num2 != null) {
            textInputViewForMeasure.setGravity(num2.intValue());
        }
        Rect rect = c22893AtQ.A00;
        if (rect != null) {
            textInputViewForMeasure.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        C22891AtO c22891AtO = c22893AtQ.A03;
        if (c22891AtO != null) {
            textInputViewForMeasure.setTextSize(c22891AtO.A01, c22891AtO.A00);
        }
        Float f = c22893AtQ.A0B;
        Float f2 = c22893AtQ.A0A;
        float lineSpacingExtra = textInputViewForMeasure.getLineSpacingExtra();
        float lineSpacingMultiplier = textInputViewForMeasure.getLineSpacingMultiplier();
        if (f != null) {
            float fFloatValue = f.floatValue();
            float fontMetrics = textInputViewForMeasure.getPaint().getFontMetrics(null);
            lineSpacingExtra = fFloatValue == fontMetrics ? 0.0f : fFloatValue - fontMetrics;
        }
        if (f2 != null) {
            lineSpacingMultiplier = f2.floatValue();
        }
        textInputViewForMeasure.setLineSpacing(lineSpacingExtra, lineSpacingMultiplier);
        Float f3 = c22893AtQ.A0C;
        if (f3 != null) {
            AbstractC22896AtU.A01(textInputViewForMeasure, f3.floatValue());
        }
        EnumC36892Hf1 enumC36892Hf1 = c22893AtQ.A07;
        Integer numValueOf = enumC36892Hf1 != null ? Integer.valueOf(enumC36892Hf1.A00()) : null;
        EnumC22923Atv enumC22923Atv = c22893AtQ.A05;
        boolean z = c22893AtQ.A0T;
        int iA00 = AbstractC22894AtS.A00(enumC22923Atv, numValueOf, z);
        textInputViewForMeasure.setInputType(iA00);
        Integer num3 = c22893AtQ.A0I;
        if (num3 != null) {
            textInputViewForMeasure.setMaxLines(num3.intValue());
        }
        if (z && !C22895AtT.A02(iA00)) {
            textInputViewForMeasure.setSingleLine(true);
        }
        Typeface typeface = c22893AtQ.A01;
        if (typeface != null) {
            textInputViewForMeasure.setTypeface(typeface);
        }
        textInputViewForMeasure.measure(iA03, iA02);
        return new C2HS(null, C2HJ.A00(View.MeasureSpec.getMode(iA03) == Integer.MIN_VALUE ? View.MeasureSpec.getSize(iA03) : textInputViewForMeasure.getMeasuredWidth(), textInputViewForMeasure.getMeasuredHeight()));
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
