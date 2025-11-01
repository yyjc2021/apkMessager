package p000X;

import android.graphics.Rect;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hmd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37291Hmd extends EditText implements TextView.OnEditorActionListener {
    public int A00;
    public TextWatcher A01;
    public ViewTreeObserver.OnWindowFocusChangeListener A02;
    public C41681s6 A03;
    public C2JG A04;
    public AtomicReference A05;
    public AtomicReference A06;
    public AtomicReference A07;
    public Function1 A08;
    public Function2 A09;
    public Function2 A0A;
    public Function2 A0B;
    public Function2 A0C;
    public Function3 A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    @NeverInline
    public static final void A00(InputMethodManager inputMethodManager, C37291Hmd c37291Hmd) {
        boolean z;
        if (c37291Hmd.isFocused()) {
            if (inputMethodManager.isActive(c37291Hmd)) {
                z = false;
                inputMethodManager.showSoftInput(c37291Hmd, 0);
            } else {
                c37291Hmd.post(new KUM(inputMethodManager, c37291Hmd));
                z = true;
            }
            c37291Hmd.A0F = z;
        }
    }

    public final void A01(List list) {
        Object objA0p;
        if (list != null) {
            List listA0j = AbstractC12100Xa.A0j(list);
            if (listA0j.isEmpty()) {
                return;
            }
            if (listA0j.size() == 1) {
                objA0p = C18N.A0p(listA0j);
            } else {
                C42134JyF c42134JyF = new C42134JyF();
                c42134JyF.A00 = AnonymousClass001.A0v(listA0j);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0p = c42134JyF;
            }
            C42134JyF c42134JyF2 = (TextWatcher) objA0p;
            this.A01 = c42134JyF2;
            addTextChangedListener(c42134JyF2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        if (this.A0E) {
            return 0;
        }
        return super.getAutofillType();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnection;
        C24750yX.A0G(editorInfo, 0);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        Function2 function2 = this.A09;
        return (function2 == null || (inputConnection = (InputConnection) function2.invoke(inputConnectionOnCreateInputConnection, editorInfo)) == null) ? inputConnectionOnCreateInputConnection : inputConnection;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C24750yX.A0G(textView, 0);
        Function3 function3 = this.A0D;
        if (function3 != null) {
            return AnonymousClass001.A1U(function3.invoke(textView, keyEvent, Integer.valueOf(i)));
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(-619583530);
        super.onFocusChanged(z, i, rect);
        Function1 function1 = this.A08;
        if (function1 != null) {
            AbstractC165617oR.A1Z(function1, z);
        }
        C0DX.A0C(-1838737830, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(1787350114);
        super.onMeasure(i, i2);
        this.A00 = getLineCount();
        C0DX.A0C(1883856811, iA06);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        Function2 function2 = this.A0A;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C2JG c2jg;
        Function2 function2;
        C24750yX.A0G(charSequence, 0);
        super.onTextChanged(charSequence, i, i2, i3);
        AtomicReference atomicReference = this.A05;
        if (atomicReference != null) {
            atomicReference.set(charSequence);
        }
        AtomicReference atomicReference2 = this.A07;
        if (atomicReference2 != null) {
            atomicReference2.set(charSequence.toString());
        }
        AtomicReference atomicReference3 = this.A06;
        if (atomicReference3 != null) {
            atomicReference3.set(SpannedString.valueOf(charSequence));
        }
        Function2 function22 = this.A0B;
        if (function22 != null) {
            function22.invoke(this, charSequence.toString());
        }
        if (this.A0G && (function2 = this.A0C) != null) {
            function2.invoke(this, charSequence.toString());
            this.A0G = false;
        }
        int lineCount = getLineCount();
        int i4 = this.A00;
        if (i4 == -1 || i4 == lineCount || this.A03 == null || (c2jg = this.A04) == null) {
            return;
        }
        c2jg.A05(C43831Km3.A00);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322 && this.A0C != null) {
            this.A0G = true;
        }
        return super.onTextContextMenuItem(i);
    }
}
