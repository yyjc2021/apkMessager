package p000X;

import android.graphics.RectF;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import java.util.List;

/* renamed from: X.Nao */
/* loaded from: classes9.dex */
public final class C48776Nao implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f2820$t;
    public final Object A00;
    public final Object A01;

    public C48776Nao(Object obj, Object obj2, int i) {
        this.f2820$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        boolean z;
        switch (this.f2820$t) {
            case 1:
                LMD lmd = (LMD) this.A00;
                List list = C44C.A0J;
                String strA0p = AbstractC22356AkH.A0p(lmd.A0D);
                if (strA0p != null && strA0p.length() != 0) {
                    if (strA0p.matches("[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+")) {
                        string = null;
                        z = true;
                    } else {
                        string = lmd.A01.getString(2132030502);
                        z = false;
                    }
                    lmd.A0A(z, string);
                }
                C48342Mzd c48342Mzd = lmd.A09;
                if (c48342Mzd != null) {
                    c48342Mzd.A00();
                    break;
                }
                break;
            case 3:
                ((LSu) this.A01).A1Y(false);
                LT1 lt1 = (LT1) this.A00;
                C47823Moq c47823Moq = lt1.A0C;
                LTG.A03(c47823Moq.A00, lt1.A1Z());
                break;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        switch (this.f2820$t) {
            case 0:
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                IRD ird = (IRD) this.A01;
                RectF rectF = IRD.A08;
                C45042LLk c45042LLk = (C45042LLk) ird.A01.A00.A04.getValue();
                c45042LLk.A01.A00(c45042LLk.A00, string);
                ((C2JG) this.A00).A03(Integer.valueOf(string.length()));
                break;
            case 2:
                C26779CjQ c26779CjQ = (C26779CjQ) this.A01;
                String strValueOf = String.valueOf(charSequence);
                C24750yX.A0G(strValueOf, 0);
                c26779CjQ.A00.A09 = strValueOf;
                C41681s6 c41681s6 = (C41681s6) this.A00;
                String strValueOf2 = String.valueOf(charSequence);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(new C52122Sr(new Object[]{strValueOf2}, 5), "updateState:MuteMemberOptionsLayout.handleAdminNotesChange");
                    break;
                }
                break;
        }
    }
}
