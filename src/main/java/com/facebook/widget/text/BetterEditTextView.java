package com.facebook.widget.text;

import android.content.ClipData;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.widget.text.BetterEditTextView;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC18000lS;
import p000X.AbstractC36437HSs;
import p000X.AbstractC43441vY;
import p000X.AbstractC49292Ff;
import p000X.AbstractC84683wh;
import p000X.AbstractC84693wi;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C137386cC;
import p000X.C36746Hca;
import p000X.C42144JyP;
import p000X.C43911wQ;
import p000X.C84703wj;
import p000X.C867041s;
import p000X.InterfaceC44350KvD;
import p000X.InterfaceC44351KvE;
import p000X.JKN;

/* loaded from: classes8.dex */
public class BetterEditTextView extends FbEditText {
    public Drawable A00;
    public JKN A01;
    public C867041s A02;
    public C137386cC A03;
    public C42144JyP A04;
    public InterfaceC44351KvE A05;
    public List A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public String[] A0A;
    public C84703wj A0B;
    public Boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public BetterEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0E = false;
        this.A09 = false;
        this.A0D = false;
        this.A0C = null;
        A02(context, attributeSet);
    }

    private void A00() {
        this.A08 = false;
        boolean zA00 = AbstractC49292Ff.A00(getContext());
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (zA00) {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], (Drawable) null, compoundDrawables[3]);
        }
    }

    private void A01() {
        this.A08 = true;
        boolean zA00 = AbstractC49292Ff.A00(getContext());
        Drawable drawable = this.A00;
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (zA00) {
            setCompoundDrawablesWithIntrinsicBounds(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
        }
    }

    private void A02(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A09);
            int i = typedArrayObtainStyledAttributes.getInt(4, -1);
            int i2 = typedArrayObtainStyledAttributes.getInt(5, -1);
            C43911wQ.A02(getTypeface(), this, i == -1 ? C0RG.A01 : AbstractC84683wh.A00[i], i2 == -1 ? C0RG.A0Y : AbstractC84693wi.A00[i2]);
            this.A0E = typedArrayObtainStyledAttributes.getBoolean(6, false);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
            this.A00 = drawable;
            if (drawable != null) {
                if (this.A04 == null) {
                    C42144JyP c42144JyP = new C42144JyP(this);
                    this.A04 = c42144JyP;
                    addTextChangedListener(c42144JyP);
                    this.A09 = false;
                }
                int color = typedArrayObtainStyledAttributes.getColor(3, 0);
                if (color != 0) {
                    this.A00.setTint(color);
                }
            }
            this.A0D = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.A07 = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        C84703wj c84703wj = this.A0B;
        if (c84703wj == null) {
            c84703wj = new C84703wj(this);
            this.A0B = c84703wj;
        }
        C0AH.A0B(this, c84703wj);
    }

    public static void A03(BetterEditTextView betterEditTextView, CharSequence charSequence) {
        if (betterEditTextView.A00 != null) {
            Boolean bool = betterEditTextView.A0C;
            if (bool != null) {
                betterEditTextView.A05(bool);
            } else if (charSequence.length() <= 0 || (!betterEditTextView.isFocused() && betterEditTextView.A0E)) {
                betterEditTextView.A00();
            } else {
                betterEditTextView.A01();
            }
        }
    }

    public void A04() {
        super.setText("", TextView.BufferType.EDITABLE);
    }

    public void A05(Boolean bool) {
        this.A0C = bool;
        if (bool == null) {
            A03(this, getText());
        } else if (bool.booleanValue()) {
            A01();
        } else {
            A00();
        }
    }

    public boolean A06(float f) {
        if (!this.A08) {
            return false;
        }
        if (AbstractC49292Ff.A00(getContext())) {
            if (f >= getCompoundPaddingLeft()) {
                return false;
            }
        } else if (f <= getWidth() - getCompoundPaddingRight()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        C84703wj c84703wj = this.A0B;
        if (c84703wj == null || !c84703wj.A0o(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean zA1P = AnonymousClass001.A1P(getImeOptions() & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null) {
            String[] strArr = this.A0A;
            if (strArr != null && strArr.length != 0) {
                editorInfo.contentMimeTypes = strArr;
                inputConnectionOnCreateInputConnection = InputConnectionCompat.createWrapper(inputConnectionOnCreateInputConnection, editorInfo, new InputConnectionCompat.OnCommitContentListener() { // from class: X.96m
                    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
                    public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
                        BetterEditTextView betterEditTextView = this.A00;
                        if (betterEditTextView.A03 == null) {
                            return false;
                        }
                        for (String str : betterEditTextView.A0A) {
                            if (inputContentInfoCompat.getDescription().hasMimeType(str)) {
                                C137386cC c137386cC = betterEditTextView.A03;
                                C137356c9 c137356c9 = c137386cC.A02;
                                FbUserSession fbUserSession = c137386cC.A00;
                                InterfaceC165107nL interfaceC165107nL = c137386cC.A03;
                                SettableFuture settableFutureA0f = C18N.A0f();
                                interfaceC165107nL.AHf(new C9Ui(inputContentInfoCompat, fbUserSession, c137356c9, interfaceC165107nL, settableFutureA0f, i), AbstractC105624xc.A00);
                                C1E6.A0D(new C191138zB(c137386cC.A01, 0), settableFutureA0f);
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
            inputConnectionOnCreateInputConnection = new C36746Hca(inputConnectionOnCreateInputConnection, this);
        }
        if (this.A0D && !zA1P && (editorInfo.inputType & 131087) == 131073) {
            editorInfo.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(1948212433);
        Editable text = getText();
        if (this.A00 != null) {
            A03(this, text);
        }
        super.onFocusChanged(z, i, rect);
        C0DX.A0C(1935637503, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        this.A0F = true;
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        this.A0F = false;
        return parcelableOnSaveInstanceState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        List list;
        super.onSelectionChanged(i, i2);
        if (!this.A0F && (list = this.A06) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC44350KvD) it.next()).CT9();
            }
        }
        int iA0J = AbstractC36437HSs.A0J(this);
        if (i != i2 || i2 >= iA0J) {
            return;
        }
        Editable text = getText();
        int i3 = 0;
        if (i2 > 0) {
            int iCodePointAt = Character.codePointAt(text, 0);
            do {
                int iCharCount = Character.charCount(iCodePointAt);
                if (i3 + iCharCount < i2) {
                    iCodePointAt = Character.codePointAt(text, i3 + iCharCount);
                }
                i3 += iCharCount;
            } while (i3 < i2);
        }
        if (i3 != i) {
            Selection.setSelection(getEditableText(), i3);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            if (!this.A07) {
                Context context = getContext();
                ClipData clipDataA00 = AbstractC18000lS.A00(context);
                boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
                AbstractC18000lS.A01(clipDataA00, context);
                C867041s c867041s = this.A02;
                if (c867041s != null) {
                    c867041s.A00();
                }
                return zOnTextContextMenuItem;
            }
            C867041s c867041s2 = this.A02;
            if (c867041s2 != null) {
                c867041s2.A00();
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-454387802);
        if (motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            motionEvent.getY();
            if (A06(x)) {
                A04();
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-591905704, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.A09 = true;
        super.setText(charSequence, bufferType);
    }

    public BetterEditTextView(Context context) {
        super(context);
        this.A0E = false;
        this.A09 = false;
        this.A0D = false;
        this.A0C = null;
        A02(context, null);
    }

    public BetterEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0E = false;
        this.A09 = false;
        this.A0D = false;
        this.A0C = null;
        A02(context, attributeSet);
    }
}
