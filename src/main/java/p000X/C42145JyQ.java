package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.List;

/* renamed from: X.JyQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42145JyQ implements TextWatcher {
    public List A00;
    public int A01;
    public final /* synthetic */ C37288Hma A02;

    public C42145JyQ(C37288Hma c37288Hma) {
        this.A02 = c37288Hma;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((TextWatcher) list.get(i)).afterTextChanged(editable);
            }
        }
        C37288Hma c37288Hma = this.A02;
        C89744Gn c89744Gn = c37288Hma.A02;
        if (c89744Gn != null) {
            String string = editable.toString();
            C27484Cvt c27484Cvt = new C27484Cvt();
            c27484Cvt.A00 = c37288Hma;
            c27484Cvt.A01 = string;
            c89744Gn.A00(c27484Cvt);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((TextWatcher) list.get(i4)).beforeTextChanged(charSequence, i, i2, i3);
            }
        }
        C37288Hma c37288Hma = this.A02;
        if (c37288Hma.A04 == C0RG.A0C) {
            this.A01 = c37288Hma.getLineCount();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Integer num;
        C24750yX.A0G(charSequence, 0);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((TextWatcher) list.get(i4)).onTextChanged(charSequence, i, i2, i3);
            }
        }
        C37288Hma c37288Hma = this.A02;
        if ((c37288Hma.A04 == C0RG.A0C && this.A01 != c37288Hma.getLineCount()) || (num = c37288Hma.A04) == C0RG.A0N) {
            C41681s6 c41681s6 = c37288Hma.A00;
            String string = charSequence.toString();
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(string, 0), "updateState:EditText.updateInput");
                return;
            }
            return;
        }
        if (num != C0RG.A00) {
            C41681s6 c41681s62 = c37288Hma.A00;
            String string2 = charSequence.toString();
            if (c41681s62.A02 != null) {
                AbstractC22364AkP.A10(c41681s62, string2);
            }
        }
    }
}
