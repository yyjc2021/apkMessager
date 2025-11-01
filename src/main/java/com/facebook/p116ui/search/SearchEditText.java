package com.facebook.p116ui.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.util.StringBuilderPrinter;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.widget.text.BetterEditTextView;
import java.util.Vector;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC49542Gf;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C47748MnX;
import p000X.C4GG;
import p000X.KTE;
import p000X.KTF;
import p000X.LTR;

/* loaded from: classes8.dex */
public class SearchEditText extends BetterEditTextView implements TextView.OnEditorActionListener {
    public InputMethodManager A00;
    public C47748MnX A01;
    public CharSequence A02;
    public CharSequence A03;
    public boolean A04;
    public boolean A05;
    public KeyListener A06;
    public C0M4 A07;
    public boolean A08;
    public final Vector A09;

    public SearchEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A09 = new Vector();
        this.A04 = true;
        A00();
    }

    private void A00() {
        this.A07 = C271818c.A00(66291);
        this.A06 = getKeyListener();
        setOnEditorActionListener(this);
        addTextChangedListener((TextWatcher) this.A07.get());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(SearchEditText searchEditText, boolean z) {
        boolean z2;
        if (searchEditText.requestFocus()) {
            z2 = searchEditText.A02();
        }
        AbstractC49542Gf.A06(searchEditText, 1000L);
        if (z2) {
            if (searchEditText.A05) {
                searchEditText.setText(searchEditText.A03);
            }
        } else {
            if (z) {
                return;
            }
            searchEditText.postDelayed(new KTF(searchEditText), 100L);
        }
    }

    private boolean A02() {
        InputMethodManager inputMethodManager;
        synchronized (this) {
            inputMethodManager = this.A00;
            if (inputMethodManager == null) {
                inputMethodManager = (InputMethodManager) AbstractC36438HSt.A0q(this);
                this.A00 = inputMethodManager;
            }
        }
        boolean zShowSoftInput = inputMethodManager.showSoftInput(this, 0);
        this.A08 = !zShowSoftInput;
        return zShowSoftInput;
    }

    @Override // com.facebook.widget.text.BetterEditTextView
    public void A04() {
        this.A05 = false;
        super.A04();
        this.A02 = null;
        this.A03 = null;
    }

    public void A07() {
        InputMethodManager inputMethodManager;
        synchronized (this) {
            inputMethodManager = this.A00;
            if (inputMethodManager == null) {
                inputMethodManager = (InputMethodManager) AbstractC36438HSt.A0q(this);
                this.A00 = inputMethodManager;
            }
        }
        inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        this.A08 = false;
        clearFocus();
    }

    @Override // android.view.View
    public void clearFocus() {
        if (this.A04) {
            setFocusableInTouchMode(false);
            super.clearFocus();
            setFocusableInTouchMode(true);
        } else {
            super.clearFocus();
        }
        CharSequence charSequence = this.A02;
        if (charSequence != null) {
            CharSequence charSequence2 = this.A03;
            setText(charSequence);
            this.A03 = charSequence2;
            this.A02 = charSequence;
            this.A05 = true;
        }
    }

    @Override // com.facebook.widget.text.BetterEditTextView, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        editorInfo.imeOptions &= -1073741825;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 && i != 3) {
            return false;
        }
        C47748MnX c47748MnX = this.A01;
        if (c47748MnX != null) {
            LTR ltr = c47748MnX.A00;
            String strA0p = AbstractC22356AkH.A0p(ltr.A07);
            if (!AbstractC29281Ij.A09(strA0p)) {
                LTR.A03(ltr, strA0p);
            }
        }
        A07();
        return true;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || (i != 23 && i != 66 && i != 160)) {
            return super.onKeyDown(i, keyEvent);
        }
        C47748MnX c47748MnX = this.A01;
        if (c47748MnX != null) {
            LTR ltr = c47748MnX.A00;
            String strA0p = AbstractC22356AkH.A0p(ltr.A07);
            if (!AbstractC29281Ij.A09(strA0p)) {
                LTR.A03(ltr, strA0p);
            }
        }
        A07();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            postDelayed(new KTE(this), 100L);
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // com.facebook.resources.p103ui.FbEditText, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A08) {
            this.A08 = false;
            A02();
        }
    }

    @Override // android.widget.TextView
    public boolean onPrivateIMECommand(String str, Bundle bundle) {
        return super.onPrivateIMECommand(str, bundle);
    }

    @Override // com.facebook.widget.text.BetterEditTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharSequence charSequence;
        int iA05 = C0DX.A05(-1083089118);
        if (motionEvent.getAction() == 0 && this.A05 && (charSequence = this.A03) != null) {
            setText(charSequence);
        }
        C4GG c4ggA0p = AbstractC36437HSs.A0p(this.A09);
        boolean z = false;
        while (true) {
            if (!c4ggA0p.hasNext()) {
                if (super.onTouchEvent(motionEvent)) {
                    break;
                }
            } else if (((View.OnTouchListener) c4ggA0p.next()).onTouch(this, motionEvent)) {
                break;
            }
        }
        z = true;
        C0DX.A0B(-1795704185, iA05);
        return z;
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        int iA06 = C0DX.A06(-2063498828);
        super.onWindowFocusChanged(z);
        if (z && this.A08) {
            AbstractC93764aE.A0i();
            if (C18N.A1X(C1CO.A03(), 72339666016668086L)) {
                A02();
            }
        }
        C0DX.A0C(-1258966626, iA06);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getX(), getY(), 0));
        boolean zOnTouchEvent = onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getX(), getY(), 0));
        AbstractC36438HSt.A1E(this);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != null) {
            drawable.mutate();
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        if (onTouchListener != null) {
            this.A09.add(onTouchListener);
        }
    }

    @Override // com.facebook.widget.text.BetterEditTextView, android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (IndexOutOfBoundsException e) {
            C0NH c0nhA0D = C18O.A0D();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            TextUtils.dumpSpans(charSequence, new StringBuilderPrinter(sbA0k), null);
            c0nhA0D.softReport("SearchEditText", StringFormatUtil.formatStrLocaleSafe("Exception caught in get SearchEditText. text: \"%s\". debug text: \"%s\"", charSequence, sbA0k.toString()), e);
            super.setText(charSequence.toString(), bufferType);
        }
        this.A05 = false;
        this.A02 = null;
        this.A03 = charSequence;
    }

    public SearchEditText(Context context) {
        super(context);
        this.A09 = new Vector();
        this.A04 = true;
        A00();
    }

    public SearchEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A09 = new Vector();
        this.A04 = true;
        A00();
    }
}
