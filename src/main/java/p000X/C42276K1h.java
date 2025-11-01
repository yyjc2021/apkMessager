package p000X;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.K1h */
/* loaded from: classes8.dex */
public final class C42276K1h implements TextView.OnEditorActionListener {

    /* renamed from: $t */
    public final int f2338$t;
    public final Object A00;
    public final Object A01;

    public C42276K1h(Object obj, Object obj2, int i) {
        this.f2338$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C36894Hf4 c36894Hf4;
        switch (this.f2338$t) {
            case 0:
                if (i != 6) {
                    return false;
                }
                AbstractC22359AkK.A1A((View) this.A00, (InputMethodManager) this.A01);
                return false;
            case 1:
                if (!IUX.A05(textView, i)) {
                    return false;
                }
                C36597Ha8.A0A((L02) this.A01, (C118825ig) this.A00);
                return true;
            case 2:
                C37457Hr2 c37457Hr2 = ((C38424IKv) this.A01).A01;
                CharSequence charSequenceA01 = ((C36894Hf4) this.A00).A01();
                C24750yX.A0G(charSequenceA01, 0);
                c37457Hr2.A01(null, AbstractC93744aC.A0r(charSequenceA01));
                return true;
            case 3:
                C37451Hqs c37451Hqs = ((IL1) this.A01).A01;
                c36894Hf4 = (C36894Hf4) this.A00;
                c37451Hqs.A02(c36894Hf4.A01());
                c36894Hf4.A02();
                break;
            default:
                if (keyEvent != null && keyEvent.getAction() != 0) {
                    return false;
                }
                Function1 function1 = ((INS) this.A01).A03;
                c36894Hf4 = (C36894Hf4) this.A00;
                function1.invoke(c36894Hf4.A01().toString());
                break;
        }
        c36894Hf4.A03();
        return true;
    }
}
