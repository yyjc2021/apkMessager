package com.facebook.widget.tokenizedtypeahead;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.QwertyKeyListener;
import android.text.method.TextKeyListener;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18590mV;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36484HVb;
import p000X.AbstractC37191Hk9;
import p000X.AbstractC39267Ikw;
import p000X.AbstractC39269Iky;
import p000X.AbstractC39270Ikz;
import p000X.AbstractC43441vY;
import p000X.AbstractC93744aC;
import p000X.ActionModeCallbackC42170Jyp;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C28231Dh;
import p000X.C30607EVz;
import p000X.C33331bj;
import p000X.C34022G0n;
import p000X.C37163Hjh;
import p000X.C37268Hm9;
import p000X.C37361Hok;
import p000X.C37418HqJ;
import p000X.C39268Ikx;
import p000X.C40171J3k;
import p000X.C40172J3l;
import p000X.C41646Jl3;
import p000X.C45801zo;
import p000X.C4Ev;
import p000X.EY9;
import p000X.EnumC41571rt;
import p000X.Fx6;
import p000X.G0o;
import p000X.GUR;
import p000X.HMG;
import p000X.HRH;
import p000X.InterfaceC36365HPq;
import p000X.InterfaceC44142Krm;
import p000X.J8G;
import p000X.JU2;
import p000X.KTP;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public class TokenizedAutoCompleteTextView extends FbAutoCompleteTextView implements InterfaceC36365HPq {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ColorStateList A04;
    public Typeface A05;
    public Drawable A06;
    public Drawable A07;
    public ReplacementSpan A08;
    public C34022G0n A09;
    public G0o A0A;
    public C41646Jl3 A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public Integer A0F;
    public List A0G;
    public float A0H;
    public int A0I;
    public int A0J;
    public InputMethodManager A0K;
    public C0M4 A0L;
    public Integer A0M;
    public final Rect A0N;
    public final Rect A0O;

    public TokenizedAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0O = AbstractC36435HSq.A0Y();
        this.A0N = AbstractC36435HSq.A0Y();
        Integer num = C0RG.A00;
        this.A0E = num;
        this.A0F = C0RG.A01;
        this.A0C = num;
        A03(context, attributeSet);
    }

    private int A01() {
        Editable editableText = getEditableText();
        if (editableText.length() == 0) {
            return 0;
        }
        int length = editableText.length();
        for (AbstractC37191Hk9 abstractC37191Hk9 : (AbstractC37191Hk9[]) A0A(this, AbstractC37191Hk9.class)) {
            if (!abstractC37191Hk9.A03.A01() && editableText.getSpanStart(abstractC37191Hk9) < length) {
                length = editableText.getSpanStart(abstractC37191Hk9);
            }
        }
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SpannableString A02(J8G j8g, boolean z) throws Resources.NotFoundException {
        Context context;
        int iA02;
        Integer num;
        Typeface typeface;
        Drawable drawable;
        Integer num2;
        JU2 ju2;
        String string;
        String strA0Z = AbstractC10760Rg.A0Z(j8g.A00(), " ");
        TextPaint textPaint = new TextPaint(getPaint());
        Drawable drawable2 = this.A07;
        Integer num3 = this.A0F;
        if (num3 != C0RG.A01 || (iA02 = ((AbstractC39270Ikz) j8g).A02()) == -1) {
            Integer num4 = C0RG.A0C;
            if (num3 != num4 || !j8g.A01) {
                if (num3 == num4) {
                    context = getContext();
                    iA02 = C01892.token_field_transparent;
                }
                int color = getContext().getColor(C01872._name_removed__res_0x7f18015a);
                if (j8g.A01()) {
                    Integer num5 = this.A0F;
                    num = C0RG.A00;
                    if (num5 == num) {
                        boolean z2 = j8g.A01;
                        Integer num6 = this.A0F;
                        num = C0RG.A00;
                        color = z2 ? num6 == num ? this.A0J : this.A02 : num6 == num ? this.A0I : this.A03;
                    }
                }
                textPaint.setColor(color);
                textPaint.setTextSize(this.A0H);
                typeface = this.A05;
                if (typeface != null) {
                    textPaint.setTypeface(typeface);
                }
                Drawable[] compoundDrawables = getCompoundDrawables();
                Drawable drawable3 = compoundDrawables[0];
                int compoundDrawablePadding = drawable3 != null ? 0 + (drawable3.getBounds().right - compoundDrawables[0].getBounds().left) + getCompoundDrawablePadding() : 0;
                drawable = compoundDrawables[2];
                if (drawable != null) {
                    compoundDrawablePadding += (drawable.getBounds().right - compoundDrawables[2].getBounds().left) + getCompoundDrawablePadding();
                }
                num2 = this.A0F;
                if (num2 != num) {
                    AbstractC272018e.A09(((C40172J3l) this.A0L.get()).A01, 16802);
                    getMeasuredWidth();
                    Preconditions.checkNotNull(null);
                    throw C0RU.createAndThrow();
                }
                if (num2 != C0RG.A0C || j8g.A01) {
                    ju2 = new JU2();
                    ju2.A03 = (AbstractC39270Ikz) j8g;
                    ju2.A05 = Integer.valueOf(getMeasuredWidth() - compoundDrawablePadding);
                    ju2.A02 = textPaint;
                    ju2.A00 = getResources();
                    ju2.A01 = drawable2;
                } else {
                    ju2 = new JU2();
                    ju2.A03 = (AbstractC39270Ikz) j8g;
                    ju2.A05 = Integer.valueOf(getMeasuredWidth() - compoundDrawablePadding);
                    ju2.A02 = textPaint;
                    ju2.A00 = getResources();
                    ju2.A01 = drawable2;
                    ju2.A06 = 0;
                    ju2.A04 = Boolean.valueOf(z);
                }
                Preconditions.checkNotNull(ju2.A03);
                Preconditions.checkNotNull(ju2.A02);
                Preconditions.checkNotNull(ju2.A00);
                Preconditions.checkNotNull(ju2.A05);
                Integer num7 = ju2.A06;
                int iIntValue = num7 != null ? num7.intValue() : ju2.A00.getDimensionPixelOffset(2132344837);
                int dimensionPixelOffset = ju2.A00.getDimensionPixelOffset(2132344832);
                boolean zA1X = AbstractC22359AkK.A1X(ju2.A04);
                AbstractC39270Ikz abstractC39270Ikz = ju2.A03;
                TextPaint textPaint2 = ju2.A02;
                Resources resources = ju2.A00;
                Drawable drawable4 = ju2.A01;
                int iIntValue2 = ju2.A05.intValue();
                C39268Ikx c39268Ikx = new C39268Ikx();
                ((AbstractC37191Hk9) c39268Ikx).A02 = AbstractC36435HSq.A0Y();
                ((AbstractC37191Hk9) c39268Ikx).A03 = abstractC39270Ikz;
                ((AbstractC37191Hk9) c39268Ikx).A01 = resources;
                ((AbstractC37191Hk9) c39268Ikx).A00 = iIntValue2;
                ((AbstractC37191Hk9) c39268Ikx).A04 = zA1X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39268Ikx.A05 = textPaint2;
                c39268Ikx.A02 = resources;
                c39268Ikx.A03 = drawable4;
                c39268Ikx.A00 = iIntValue;
                c39268Ikx.A01 = dimensionPixelOffset;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (drawable4 == null) {
                    drawable4 = resources.getDrawable(C01892.token_field);
                }
                J8G j8g2 = ((AbstractC37191Hk9) c39268Ikx).A03;
                int i = ((AbstractC37191Hk9) c39268Ikx).A00;
                int i2 = c39268Ikx.A00;
                int i3 = i2 * 2;
                float fMeasureText = (i - i3) - textPaint2.measureText(" ");
                if (fMeasureText < 0.0f) {
                    throw AnonymousClass001.A0P("Space available to draw display name can not be negative");
                }
                if (AbstractC29281Ij.A0A(j8g2.A00())) {
                    string = "";
                } else {
                    string = TextUtils.ellipsize(((AbstractC37191Hk9) c39268Ikx).A04 ? AbstractC93744aC.A0l(resources, j8g2.A00(), 2132034729) : j8g2.A00(), textPaint2, fMeasureText, TextUtils.TruncateAt.END).toString();
                }
                int iMeasureText = (int) (textPaint2.measureText(string) + 0.0f + i3);
                int iMeasureText2 = (int) (iMeasureText + textPaint2.measureText(" "));
                Paint.FontMetricsInt fontMetricsInt = textPaint2.getFontMetricsInt();
                int i4 = (fontMetricsInt.bottom - fontMetricsInt.top) + (c39268Ikx.A01 * 2);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMeasureText2, i4, Bitmap.Config.ARGB_8888);
                Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
                canvasA0S.drawColor(0);
                drawable4.setBounds(0, 0, iMeasureText, i4);
                drawable4.draw(canvasA0S);
                canvasA0S.drawText(string, i2, (i4 - r14) - fontMetricsInt.bottom, textPaint2);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateBitmap);
                Rect rect = ((AbstractC37191Hk9) c39268Ikx).A02;
                int i5 = rect.left;
                int i6 = rect.top;
                rect.set(i5, i6, i5 + iMeasureText2, i6 + i4);
                bitmapDrawable.setBounds(0, 0, iMeasureText2, i4);
                c39268Ikx.A04 = bitmapDrawable;
                SpannableString spannableStringA0d = AbstractC36435HSq.A0d(strA0Z);
                spannableStringA0d.setSpan(c39268Ikx, 0, strA0Z.length(), 33);
                return spannableStringA0d;
            }
            context = getContext();
            iA02 = this.A01;
        } else {
            context = getContext();
        }
        drawable2 = context.getDrawable(iA02);
        int color2 = getContext().getColor(C01872._name_removed__res_0x7f18015a);
        if (j8g.A01()) {
        }
        textPaint.setColor(color2);
        textPaint.setTextSize(this.A0H);
        typeface = this.A05;
        if (typeface != null) {
        }
        Drawable[] compoundDrawables2 = getCompoundDrawables();
        Drawable drawable32 = compoundDrawables2[0];
        if (drawable32 != null) {
        }
        drawable = compoundDrawables2[2];
        if (drawable != null) {
        }
        num2 = this.A0F;
        if (num2 != num) {
        }
    }

    private void A03(Context context, AttributeSet attributeSet) {
        this.A0B = (C41646Jl3) AbstractC272018e.A05(114909);
        this.A0K = (InputMethodManager) C28231Dh.A01(context, 131209);
        this.A0L = AbstractC22352AkD.A0J(context, 114825);
        this.A0G = C18N.A11();
        setSingleLine(true);
        setMaxLines(4);
        setHorizontallyScrolling(false);
        setCustomSelectionActionModeCallback(new ActionModeCallbackC42170Jyp());
        setImeOptions(33554438);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2X);
        this.A0F = C0RG.A00(3)[typedArrayObtainStyledAttributes.getInt(7, 1)];
        int color = typedArrayObtainStyledAttributes.getColor(9, getCurrentTextColor());
        this.A03 = color;
        this.A0I = typedArrayObtainStyledAttributes.getColor(0, color);
        int color2 = typedArrayObtainStyledAttributes.getColor(6, AbstractC22353AkE.A03(context2, EnumC41571rt.A1Y));
        this.A02 = color2;
        this.A0J = typedArrayObtainStyledAttributes.getColor(5, color2);
        this.A0H = typedArrayObtainStyledAttributes.getDimension(10, getTextSize());
        this.A07 = typedArrayObtainStyledAttributes.getDrawable(8);
        this.A00 = AbstractC36437HSs.A0A(context2, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180024, 3);
        this.A06 = typedArrayObtainStyledAttributes.getDrawable(1);
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A00(3)[typedArrayObtainStyledAttributes.getInt(2, 0)];
        Preconditions.checkNotNull(num2);
        if (this.A0D != num2) {
            this.A0D = num2;
            A04(this);
        }
        this.A04 = AbstractC08530Ft.A02(context, typedArrayObtainStyledAttributes.getResourceId(4, C01872._name_removed__res_0x7f180023));
        this.A0M = Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f1801b0));
        typedArrayObtainStyledAttributes.recycle();
        A0G(num);
        setKeyListener(new C37163Hjh(TextKeyListener.Capitalize.NONE, this));
    }

    public static void A04(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        Drawable drawable;
        Drawable[] compoundDrawables = tokenizedAutoCompleteTextView.getCompoundDrawables();
        tokenizedAutoCompleteTextView.A0C = C0RG.A00;
        int iIntValue = tokenizedAutoCompleteTextView.A0D.intValue();
        C37418HqJ c37418HqJ = null;
        if (iIntValue == 1 ? AbstractC29281Ij.A0A(tokenizedAutoCompleteTextView.getText()) : iIntValue != 2) {
            drawable = null;
        } else {
            if (tokenizedAutoCompleteTextView.A06 == null) {
                Drawable drawable2 = tokenizedAutoCompleteTextView.getContext().getDrawable(C01892.msgr_ic_clear);
                tokenizedAutoCompleteTextView.A06 = drawable2;
                Drawable drawableA00 = C45801zo.A00(tokenizedAutoCompleteTextView.getResources(), drawable2, tokenizedAutoCompleteTextView.A00);
                tokenizedAutoCompleteTextView.A06 = drawableA00;
                drawableA00.setBounds(0, 0, drawableA00.getIntrinsicWidth(), tokenizedAutoCompleteTextView.A06.getIntrinsicHeight());
            }
            drawable = tokenizedAutoCompleteTextView.A06;
            tokenizedAutoCompleteTextView.A0C = C0RG.A01;
        }
        if (drawable != compoundDrawables[2]) {
            if (drawable != null) {
                C37361Hok c37361Hok = new C37361Hok(drawable, tokenizedAutoCompleteTextView);
                c37361Hok.setBounds(0, 0, ((AbstractC36484HVb) c37361Hok).A00.getIntrinsicWidth(), ((AbstractC36484HVb) c37361Hok).A00.getIntrinsicHeight());
                Rect rect = C4Ev.A09;
                c37418HqJ = new C37418HqJ(AbstractC36435HSq.A0Z(tokenizedAutoCompleteTextView.getWidth() - ((AbstractC36484HVb) c37361Hok).A00.getIntrinsicWidth(), 0, tokenizedAutoCompleteTextView.getWidth(), ((AbstractC36484HVb) c37361Hok).A00.getIntrinsicHeight()), tokenizedAutoCompleteTextView, tokenizedAutoCompleteTextView, tokenizedAutoCompleteTextView.getResources().getString(1 - tokenizedAutoCompleteTextView.A0C.intValue() != 0 ? 0 : 2132034728));
                drawable = c37361Hok;
            }
            tokenizedAutoCompleteTextView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
            C0AH.A0B(tokenizedAutoCompleteTextView, c37418HqJ);
        }
    }

    public static void A05(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView, boolean z) {
        if (tokenizedAutoCompleteTextView.getMeasuredWidth() > 0) {
            Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
            ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) A0A(tokenizedAutoCompleteTextView, ReplacementSpan.class);
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            for (int length = z ? replacementSpanArr.length - 2 : 0; length < replacementSpanArr.length; length++) {
                ReplacementSpan replacementSpan = replacementSpanArr[length];
                if (replacementSpan instanceof AbstractC37191Hk9) {
                    AbstractC37191Hk9 abstractC37191Hk9 = (AbstractC37191Hk9) replacementSpan;
                    int spanStart = editableText.getSpanStart(abstractC37191Hk9);
                    int spanEnd = editableText.getSpanEnd(abstractC37191Hk9);
                    SpannableString spannableStringA02 = tokenizedAutoCompleteTextView.A02(abstractC37191Hk9.A03, C18O.A1W(tokenizedAutoCompleteTextView.A0F, C0RG.A0C));
                    if (spanStart != -1 && spanEnd != -1) {
                        editableText.removeSpan(abstractC37191Hk9);
                        editableText.replace(spanStart, spanEnd, spannableStringA02);
                    }
                }
            }
            if (selectionStart == -1 || selectionEnd == -1 || selectionEnd > editableText.length()) {
                return;
            }
            Selection.setSelection(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean A06(ReplacementSpan replacementSpan, MotionEvent motionEvent) {
        if (!(replacementSpan instanceof InterfaceC44142Krm)) {
            return false;
        }
        Rect rect = this.A0O;
        rect.set(((AbstractC37191Hk9) ((InterfaceC44142Krm) replacementSpan)).A02);
        return rect.contains(AbstractC36435HSq.A0K(motionEvent) + getScrollX(), AbstractC36435HSq.A0L(motionEvent) + getScrollY());
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0016, code lost:
    
        if (r3 > r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        int iA01;
        int selectionStart = tokenizedAutoCompleteTextView.getSelectionStart();
        Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
        if (selectionStart != 0) {
            if (selectionStart == tokenizedAutoCompleteTextView.getSelectionEnd()) {
                iA01 = tokenizedAutoCompleteTextView.A01();
            } else {
                for (AbstractC37191Hk9 abstractC37191Hk9 : (AbstractC37191Hk9[]) editableText.getSpans(selectionStart, tokenizedAutoCompleteTextView.getSelectionEnd(), AbstractC37191Hk9.class)) {
                    if (!abstractC37191Hk9.A03.A01()) {
                        iA01 = tokenizedAutoCompleteTextView.A01();
                        tokenizedAutoCompleteTextView.setSelection(iA01);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean A08(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView, boolean z) {
        AbstractC37191Hk9 abstractC37191Hk9;
        HRH hrh;
        int selectionStart = tokenizedAutoCompleteTextView.getSelectionStart();
        Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
        AbstractC37191Hk9[] abstractC37191Hk9ArrA09 = A09(tokenizedAutoCompleteTextView);
        int length = abstractC37191Hk9ArrA09.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                abstractC37191Hk9 = null;
                break;
            }
            abstractC37191Hk9 = abstractC37191Hk9ArrA09[i];
            if (selectionStart == editableText.getSpanEnd(abstractC37191Hk9)) {
                break;
            }
            i++;
        }
        boolean z2 = true;
        if (abstractC37191Hk9 != null && tokenizedAutoCompleteTextView.A0A != null) {
            A09(tokenizedAutoCompleteTextView);
            G0o g0o = tokenizedAutoCompleteTextView.A0A;
            User user = ((AbstractC39269Iky) abstractC37191Hk9.A03).A00;
            Fx6 fx6 = g0o.A01;
            C30607EVz c30607EVz = fx6.A00;
            boolean z3 = true;
            if (c30607EVz.A0S.size() > 1 || (hrh = c30607EVz.A0N) == null || hrh.BW1()) {
                C30607EVz.A0G(c30607EVz, null, user, -1, -1);
                z3 = false;
            } else {
                C30607EVz.A06(new GUR(fx6, user, 17), c30607EVz);
            }
            z2 = true ^ z3;
        }
        if (!z || abstractC37191Hk9 == null || !z2) {
            return z2;
        }
        tokenizedAutoCompleteTextView.A0E(abstractC37191Hk9.A03);
        return false;
    }

    public static AbstractC37191Hk9[] A09(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
        return (AbstractC37191Hk9[]) editableText.getSpans(0, editableText.length(), tokenizedAutoCompleteTextView.A0F == C0RG.A00 ? AbstractC39267Ikw.class : C39268Ikx.class);
    }

    public static Object[] A0A(TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView, Class cls) {
        Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
        return editableText.getSpans(0, editableText.length(), cls);
    }

    public void A0D(J8G j8g) {
        if (getMeasuredWidth() == 0) {
            this.A0G.add(j8g);
        } else {
            A0F(A02(j8g, false));
        }
        A05(this, false);
    }

    public void A0E(J8G j8g) {
        Editable editableText = getEditableText();
        for (AbstractC37191Hk9 abstractC37191Hk9 : (AbstractC37191Hk9[]) A0A(this, AbstractC37191Hk9.class)) {
            if (abstractC37191Hk9.A03.equals(j8g)) {
                int spanStart = editableText.getSpanStart(abstractC37191Hk9);
                int spanEnd = editableText.getSpanEnd(abstractC37191Hk9);
                editableText.removeSpan(abstractC37191Hk9);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    editableText.replace(spanStart, spanEnd, "");
                }
            }
        }
    }

    public void A0F(CharSequence charSequence) {
        Editable editableText = getEditableText();
        C40171J3k c40171J3kA00 = C41646Jl3.A00(editableText);
        if (this.A0E == C0RG.A01) {
            clearComposingText();
        }
        if (c40171J3kA00 != null) {
            int i = c40171J3kA00.A01;
            int i2 = c40171J3kA00.A00;
            QwertyKeyListener.markAsReplaced(editableText, i, i2, "");
            editableText.replace(i, i2, charSequence);
        }
        Selection.setSelection(editableText, editableText.length());
    }

    public void A0G(Integer num) {
        this.A01 = num.intValue() != 0 ? AnonymousClass001.A01(((MigColorScheme) AbstractC36437HSs.A0z(this, 66203)).CsK(new C33331bj(Integer.valueOf(R.color.black), Integer.valueOf(R.color.white)))) : C01892.token_field_selected_blue;
    }

    @Override // p000X.InterfaceC36365HPq
    public void C5c(int i) {
        super.onFilterComplete(i);
    }

    @Override // p000X.InterfaceC36365HPq
    public void CWG(Integer num) {
    }

    @Override // android.widget.AutoCompleteTextView
    public boolean enoughToFilter() {
        if (this.A0E != C0RG.A01) {
            return this.A0B.A01(getText()).length() >= getThreshold();
        }
        return false;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return AbstractC18590mV.A00(((computeVerticalScrollRange() - computeVerticalScrollExtent()) - computeVerticalScrollOffset()) / getVerticalFadingEdgeLength(), 0.0f, 1.0f);
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return AbstractC18590mV.A00(computeVerticalScrollOffset() / getVerticalFadingEdgeLength(), 0.0f, 1.0f);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView
    public void onCommitCompletion(CompletionInfo completionInfo) {
        super.onCommitCompletion(completionInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return new C37268Hm9(inputConnectionOnCreateInputConnection, this);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 66) {
            if (i != 67) {
                return super.onKeyDown(i, keyEvent);
            }
            if (!A07(this) || !A08(this, true) || !super.onKeyDown(i, keyEvent)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        keyEvent.getAction();
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 66) {
            return super.onKeyUp(i, keyEvent);
        }
        AbstractC29281Ij.A0A(this.A0B.A01(getText()));
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Integer num;
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("text_view_state_key");
        String string = bundle.getString("text_mode_key");
        if (string.equals("CHIPS")) {
            num = C0RG.A00;
        } else if (string.equals("STYLIZED")) {
            num = C0RG.A01;
        } else {
            if (!string.equals("PLAIN_TEXT")) {
                throw AnonymousClass001.A0L(string);
            }
            num = C0RG.A0C;
        }
        this.A0F = num;
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        String str;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("text_view_state_key", super.onSaveInstanceState());
        switch (this.A0F.intValue()) {
            case 1:
                str = "STYLIZED";
                break;
            case 2:
                str = "PLAIN_TEXT";
                break;
            default:
                str = "CHIPS";
                break;
        }
        bundleA0G.putString("text_mode_key", str);
        return bundleA0G;
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.A08 != null) {
            this.A08 = null;
            A05(this, false);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        int iA06 = C0DX.A06(882627361);
        super.onSizeChanged(i, i2, i3, i4);
        CharSequence charSequenceA01 = this.A0B.A01(getText());
        A05(this, false);
        if (this.A0G.isEmpty()) {
            z = false;
        } else {
            LinkedList linkedList = new LinkedList(this.A0G);
            this.A0G.clear();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                A0D((J8G) it.next());
                if (this.A0F == C0RG.A0C) {
                    A05(this, ((AbstractC37191Hk9[]) A0A(this, AbstractC37191Hk9.class)).length >= 2);
                }
            }
            z = true;
        }
        A0F(charSequenceA01);
        if (z) {
            post(new KTP(this));
        }
        C0DX.A0C(-1254031173, iA06);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.A0D == C0RG.A01) {
            if ((i3 > 0) ^ C18O.A1T(i2)) {
                A04(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d9  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        boolean z;
        boolean z2;
        ReplacementSpan replacementSpan;
        Drawable drawable;
        int intrinsicHeight;
        int iA05 = C0DX.A05(1340482683);
        if (!isEnabled() || this.A0C == C0RG.A00 || (drawable = getCompoundDrawables()[2]) == null || motionEvent.getX() <= AbstractC36438HSt.A0G(this) - drawable.getIntrinsicWidth()) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (isEnabled()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) A0A(this, ReplacementSpan.class);
                    int length = replacementSpanArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        ReplacementSpan replacementSpan2 = replacementSpanArr[i2];
                        if (!A06(replacementSpan2, motionEvent)) {
                            i2++;
                        } else if (replacementSpan2 != null) {
                            this.A08 = replacementSpan2;
                            z = replacementSpan2 instanceof AbstractC37191Hk9;
                        }
                    }
                } else {
                    if (action != 1) {
                        if (action != 2) {
                            z2 = action == 3;
                        } else {
                            ReplacementSpan replacementSpan3 = this.A08;
                            if (replacementSpan3 != null && !A06(replacementSpan3, motionEvent)) {
                                this.A08 = null;
                            }
                        }
                    }
                    Editable editableText = getEditableText();
                    z = false;
                    for (ReplacementSpan replacementSpan4 : (ReplacementSpan[]) A0A(this, ReplacementSpan.class)) {
                        if (replacementSpan4 instanceof AbstractC37191Hk9) {
                            J8G j8g = ((AbstractC37191Hk9) replacementSpan4).A03;
                            if (z2 || (replacementSpan = this.A08) == null || !(replacementSpan instanceof AbstractC37191Hk9) || !j8g.equals(((AbstractC37191Hk9) replacementSpan).A03)) {
                                j8g.A01 = false;
                            } else {
                                motionEvent.getX();
                                motionEvent.getY();
                                int spanEnd = editableText.getSpanEnd(replacementSpan4);
                                if (spanEnd != -1) {
                                    if (!j8g.A01) {
                                        boolean z3 = j8g.A01();
                                        j8g.A01 = z3;
                                        if (z3) {
                                            setSelection(spanEnd);
                                        }
                                    }
                                }
                                z = true;
                            }
                        }
                    }
                    this.A08 = null;
                    if (z) {
                        A05(this, false);
                    }
                }
            }
            i = 1614194953;
        } else {
            float y = motionEvent.getY();
            if (getMinHeight() > 0) {
                intrinsicHeight = getMinHeight();
            } else {
                Drawable drawable2 = getCompoundDrawables()[2];
                intrinsicHeight = drawable2 == null ? 0 : drawable2.getIntrinsicHeight();
            }
            if (y < Math.max(intrinsicHeight, drawable.getIntrinsicHeight())) {
                zOnTouchEvent = true;
                if (motionEvent.getAction() == 1 && this.A0C.intValue() == 1) {
                    A09(this);
                    setText((CharSequence) null);
                }
                i = 431092895;
            }
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.AutoCompleteTextView
    public void performFiltering(CharSequence charSequence, int i) {
        ((EY9) ((HMG) getAdapter())).A02().AU0(this, this.A0B.A01(getText()));
    }

    @Override // android.widget.AutoCompleteTextView
    public void replaceText(CharSequence charSequence) {
        clearComposingText();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        Drawable drawable = this.A06;
        if (drawable != null) {
            drawable.setAlpha(z ? 255 : 128);
        }
        for (AbstractC37191Hk9 abstractC37191Hk9 : A09(this)) {
            abstractC37191Hk9.A03.A00 = !z;
        }
        A05(this, false);
    }

    public TokenizedAutoCompleteTextView(Context context) {
        super(context);
        this.A0O = AbstractC36435HSq.A0Y();
        this.A0N = AbstractC36435HSq.A0Y();
        Integer num = C0RG.A00;
        this.A0E = num;
        this.A0F = C0RG.A01;
        this.A0C = num;
        A03(context, null);
    }

    public TokenizedAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0O = AbstractC36435HSq.A0Y();
        this.A0N = AbstractC36435HSq.A0Y();
        Integer num = C0RG.A00;
        this.A0E = num;
        this.A0F = C0RG.A01;
        this.A0C = num;
        A03(context, attributeSet);
    }
}
