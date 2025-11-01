package p000X;

import android.graphics.Rect;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7yJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7yJ extends EditText implements TextView.OnEditorActionListener {
    public int A00;
    public TextWatcher A01;
    public ViewTreeObserver.OnWindowFocusChangeListener A02;
    public C41681s6 A03;
    public C89744Gn A04;
    public C89744Gn A05;
    public C89744Gn A06;
    public C89744Gn A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public AtomicReference A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A00(InputMethodManager inputMethodManager, C7yJ c7yJ) {
        boolean z;
        if (c7yJ.isFocused()) {
            if (inputMethodManager.isActive(c7yJ)) {
                z = false;
                inputMethodManager.showSoftInput(c7yJ, 0);
            } else {
                c7yJ.post(new RunnableC21551ARb(inputMethodManager, c7yJ));
                z = true;
            }
            c7yJ.A0C = z;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        if (this.A0B) {
            return 0;
        }
        return super.getAutofillType();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C24750yX.A0G(editorInfo, 0);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C89744Gn c89744Gn = this.A05;
        if (c89744Gn == null) {
            return inputConnectionOnCreateInputConnection;
        }
        C80A c80a = new C80A();
        c80a.A01 = inputConnectionOnCreateInputConnection;
        c80a.A00 = editorInfo;
        return (InputConnection) c89744Gn.A00(c80a);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C24750yX.A0G(textView, 0);
        C89744Gn c89744Gn = this.A04;
        if (c89744Gn == null) {
            return false;
        }
        JRT jrt = new JRT();
        jrt.A02 = textView;
        jrt.A00 = i;
        jrt.A01 = keyEvent;
        Boolean bool = (Boolean) c89744Gn.A00(jrt);
        C24750yX.A0C(bool);
        return bool.booleanValue();
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(1610082103);
        super.onFocusChanged(z, i, rect);
        C89744Gn c89744Gn = this.A06;
        if (c89744Gn != null) {
            JLE jle = new JLE();
            jle.A00 = z;
            c89744Gn.A00(jle);
        }
        C0DX.A0C(1588295039, iA06);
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
        int iA06 = C0DX.A06(273990672);
        super.onMeasure(i, i2);
        this.A00 = getLineCount();
        C0DX.A0C(-1709688581, iA06);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        C89744Gn c89744Gn = this.A07;
        if (c89744Gn != null) {
            C127395zN c127395zN = new C127395zN();
            c127395zN.A01 = i;
            c127395zN.A00 = i2;
            c89744Gn.A00(c127395zN);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C41681s6 c41681s6;
        C89744Gn c89744Gn;
        C24750yX.A0G(charSequence, 0);
        super.onTextChanged(charSequence, i, i2, i3);
        AtomicReference atomicReference = this.A0A;
        if (atomicReference != null) {
            atomicReference.set(charSequence);
        }
        C89744Gn c89744Gn2 = this.A08;
        if (c89744Gn2 != null) {
            String string = charSequence.toString();
            C27484Cvt c27484Cvt = new C27484Cvt();
            c27484Cvt.A00 = this;
            c27484Cvt.A01 = string;
            c89744Gn2.A00(c27484Cvt);
        }
        if (this.A0D && (c89744Gn = this.A09) != null) {
            String string2 = charSequence.toString();
            C206739rG c206739rG = new C206739rG();
            c206739rG.A00 = this;
            c206739rG.A01 = string2;
            c89744Gn.A00(c206739rG);
            this.A0D = false;
        }
        int lineCount = getLineCount();
        int i4 = this.A00;
        if (i4 == -1 || i4 == lineCount || (c41681s6 = this.A03) == null || c41681s6.A02 == null) {
            return;
        }
        c41681s6.A0T(new C52122Sr(new Object[0], 0), "updateState:TextInputComponent.remeasureForUpdatedText");
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322 && this.A09 != null) {
            this.A0D = true;
        }
        return super.onTextContextMenuItem(i);
    }
}
