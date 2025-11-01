package p000X;

import android.content.Context;
import android.text.Editable;
import android.view.ActionMode;
import android.view.View;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.widget.text.BetterEditTextView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.41k */
/* loaded from: classes3.dex */
public final class C866241k {
    public final C273418w A00;
    public final C273418w A01;
    public final BetterEditTextView A02;
    public final Context A03;
    public final C273418w A04;
    public final ViewOnTouchListenerC866441m A05;

    public C866241k(ActionMode.Callback callback, View.OnClickListener onClickListener, View.OnFocusChangeListener onFocusChangeListener, View.OnLongClickListener onLongClickListener, View.OnTouchListener onTouchListener, BetterEditTextView betterEditTextView) {
        C24750yX.A0G(betterEditTextView, 1);
        this.A02 = betterEditTextView;
        this.A01 = C273318u.A00(66818);
        Context context = betterEditTextView.getContext();
        C24750yX.A0C(context);
        this.A03 = context;
        this.A00 = C27791Ba.A00(context, 131209);
        this.A04 = C273318u.A00(66817);
        this.A01.A00.get();
        ViewOnTouchListenerC866441m viewOnTouchListenerC866441m = new ViewOnTouchListenerC866441m(context, onTouchListener);
        this.A05 = viewOnTouchListenerC866441m;
        betterEditTextView.addTextChangedListener(A00(this));
        betterEditTextView.setOnTouchListener(viewOnTouchListenerC866441m);
        betterEditTextView.setOnClickListener(onClickListener);
        if (onLongClickListener != null) {
            betterEditTextView.setOnLongClickListener(onLongClickListener);
        }
        if (callback != null) {
            betterEditTextView.setCustomSelectionActionModeCallback(callback);
        }
        betterEditTextView.setOnFocusChangeListener(onFocusChangeListener);
    }

    public static final C866541n A00(C866241k c866241k) {
        return (C866541n) c866241k.A04.A00.get();
    }

    @NeverInline
    public final SecretString A01() {
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        return new SecretString(text.toString());
    }

    public final void A02() {
        BetterEditTextView betterEditTextView = this.A02;
        Editable text = betterEditTextView.getText();
        C24750yX.A0C(text);
        if (text.length() > 0) {
            A00(this).A01 = false;
            betterEditTextView.setText("");
            A00(this).A01 = true;
        }
    }

    @NeverInline
    public final void A03(int i) {
        if (i >= 0) {
            BetterEditTextView betterEditTextView = this.A02;
            if (i <= betterEditTextView.length()) {
                betterEditTextView.setSelection(i);
            }
        }
    }

    public final void A04(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        A00(this).A01 = false;
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        text.append(charSequence);
        A00(this).A01 = true;
    }

    @NeverInline
    public final void A05(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        A00(this).A01 = false;
        this.A02.setText(charSequence);
        A00(this).A01 = true;
    }

    public final void A06(CharSequence charSequence, int i, int i2) {
        C24750yX.A0G(charSequence, 2);
        A00(this).A01 = false;
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        text.replace(i, i2, charSequence);
        A00(this).A01 = true;
    }

    public final void A07(Object obj) {
        A00(this).A01 = false;
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        text.removeSpan(obj);
        A00(this).A01 = true;
    }

    public final boolean A08() {
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        return AbstractC29281Ij.A09(text.toString());
    }

    public final boolean A09() {
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        return text.toString().length() == 0;
    }

    public final Object[] A0A(int i, int i2, Class cls) {
        Editable text = this.A02.getText();
        C24750yX.A0C(text);
        Object[] spans = text.getSpans(i, i2, cls);
        C24750yX.A0C(spans);
        return spans;
    }
}
