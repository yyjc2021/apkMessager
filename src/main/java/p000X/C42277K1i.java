package p000X;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.K1i */
/* loaded from: classes8.dex */
public final class C42277K1i implements TextView.OnEditorActionListener {

    /* renamed from: $t */
    public final int f2339$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42277K1i(int i, Object obj, Object obj2, Object obj3) {
        this.f2339$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        Function0 function0;
        if (this.f2339$t != 0) {
            C38498INr c38498INr = (C38498INr) this.A02;
            C36894Hf4 c36894Hf4 = c38498INr.A02;
            CharSequence charSequenceA01 = c36894Hf4.A01();
            c36894Hf4.A03();
            ((C2JG) this.A00).A05(C43935Knj.A00);
            if (!AbstractC18140lj.A0a(charSequenceA01, (CharSequence) AbstractC22352AkD.A0n(this.A01)) && (function0 = c38498INr.A05) != null) {
                function0.invoke();
            }
            c38498INr.A09.invoke(c36894Hf4.A01());
            return true;
        }
        String string = textView.getText().toString();
        int length = string.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            int i3 = length;
            if (!z) {
                i3 = i2;
            }
            boolean zA1K = AbstractC93764aE.A1K(string, i3);
            if (z) {
                if (!zA1K) {
                    break;
                }
                length--;
            } else if (zA1K) {
                i2++;
            } else {
                z = true;
            }
        }
        String strA0o = AbstractC93754aD.A0o(length, i2, string);
        InterfaceC44610KzU interfaceC44610KzU = (InterfaceC44610KzU) this.A02;
        if (interfaceC44610KzU != null) {
            if (i == 3) {
                interfaceC44610KzU.CSC(strA0o);
                C272118f.A01(67762);
                if (C18N.A1X(C1CO.A08(), 36321052379071656L)) {
                    interfaceC44610KzU.CSQ(strA0o);
                }
                InputMethodManager inputMethodManager = (InputMethodManager) ((C41681s6) this.A00).A0C.getSystemService("input_method");
                if (inputMethodManager == null) {
                    return true;
                }
                inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                return true;
            }
            if (i == 4) {
                return interfaceC44610KzU.C7U(EnumC28021Bz.A2D, strA0o, textView.getText().toString().length());
            }
        }
        return false;
    }
}
