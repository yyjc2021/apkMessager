package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import java.text.BreakIterator;
import p000X.AbstractC07530Bg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public class EllipsizingTextView extends FbTextView {
    public int A00;
    public CharSequence A01;
    public CharSequence A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public int A06;
    public boolean A07;
    public boolean A08;

    public EllipsizingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A02 = "";
        A02(context, attributeSet);
    }

    private StaticLayout A00(CharSequence charSequence) {
        return new StaticLayout(charSequence, getPaint(), AbstractC36438HSt.A0J(this, getMeasuredWidth()), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    private void A02(Context context, AttributeSet attributeSet) {
        super.setEllipsize(null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0d);
        this.A03 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (this.A00 == 0) {
            this.A00 = Integer.MAX_VALUE;
        }
        this.A04 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.A05 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        String strA01 = AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 0);
        this.A01 = strA01 != null ? Html.fromHtml(strA01) : "\u2026";
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.widget.TextView, com.facebook.resources.ui.EllipsizingTextView] */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iLastIndexOf;
        int iPrevious;
        CharSequence charSequenceSubSequence;
        int i3;
        int iA06 = C0DX.A06(1258759430);
        super.onMeasure(i, i2);
        if (this.A08 || this.A06 != getMeasuredWidth()) {
            this.A07 = true;
            ?? SubSequence = this.A02;
            StaticLayout staticLayoutA00 = A00(SubSequence);
            int lineCount = staticLayoutA00.getLineCount();
            int i4 = this.A00;
            if (lineCount > i4) {
                SubSequence = this.A02.subSequence(0, staticLayoutA00.getLineEnd(i4 - 1));
                if (this.A03 || SubSequence.charAt(SubSequence.length() - 1) != '\n') {
                    while (!TextUtils.isEmpty(SubSequence) && AbstractC36437HSs.A1a(SubSequence, SubSequence.length() - 1)) {
                        SubSequence = SubSequence.subSequence(0, SubSequence.length() - 1);
                    }
                    if (this.A05) {
                        SubSequence = AbstractC165607oQ.A0A(SubSequence);
                        while (A00(SubSequence.append(this.A01)).getLineCount() > this.A00) {
                            if (SubSequence.length() > 1) {
                                SubSequence.delete(SubSequence.length() - 2, SubSequence.length());
                            }
                        }
                    } else {
                        if (this.A04) {
                            String str = SubSequence;
                            if (SubSequence == 0) {
                                str = "";
                            }
                            BreakIterator wordInstance = BreakIterator.getWordInstance();
                            wordInstance.setText(str.toString());
                            wordInstance.last();
                            SubSequence = SubSequence;
                            while (A00(AbstractC36437HSs.A0x(SubSequence, this.A01)).getLineCount() > this.A00) {
                                while (true) {
                                    iPrevious = wordInstance.previous();
                                    if (iPrevious == -1) {
                                        charSequenceSubSequence = "";
                                        break;
                                    } else if ((!Character.isLetterOrDigit(str.charAt(iPrevious))) && (iPrevious - 1 == -1 || !(!Character.isLetterOrDigit(str.charAt(i3))))) {
                                        break;
                                    }
                                }
                                charSequenceSubSequence = str.subSequence(0, iPrevious);
                                if (TextUtils.isEmpty(charSequenceSubSequence)) {
                                    break;
                                } else {
                                    SubSequence = charSequenceSubSequence;
                                }
                            }
                        } else {
                            while (A00(AbstractC36437HSs.A0x(SubSequence, this.A01)).getLineCount() > this.A00 && (iLastIndexOf = SubSequence.toString().lastIndexOf(32)) != -1) {
                                SubSequence = SubSequence.subSequence(0, iLastIndexOf);
                                while (!TextUtils.isEmpty(SubSequence) && AbstractC36437HSs.A1a(SubSequence, SubSequence.length() - 1)) {
                                    SubSequence = SubSequence.subSequence(0, SubSequence.length() - 1);
                                }
                            }
                        }
                        SubSequence = AbstractC36437HSs.A0x(SubSequence, this.A01);
                    }
                }
            }
            setText(SubSequence, TextView.BufferType.SPANNABLE);
            this.A07 = false;
            this.A08 = false;
            this.A06 = getMeasuredWidth();
            super.onMeasure(i, i2);
        }
        C0DX.A0C(-1977223181, iA06);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (!this.A07) {
            this.A02 = charSequence;
            this.A08 = true;
        }
        C24750yX.A0G(charSequence, 1);
        AbstractC07530Bg.A00(this).Bae(charSequence, i3);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.A00 = i;
        this.A08 = true;
    }

    public EllipsizingTextView(Context context) {
        super(context);
        this.A02 = "";
        A02(context, null);
    }

    public EllipsizingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A02 = "";
        A02(context, attributeSet);
    }
}
