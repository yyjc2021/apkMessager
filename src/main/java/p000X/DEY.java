package p000X;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public final class DEY implements TextWatcher {
    public String A00 = "";
    public final C41681s6 A01;
    public final C57162hE A02;

    public DEY(C41681s6 c41681s6, C57162hE c57162hE) {
        this.A01 = c41681s6;
        this.A02 = c57162hE;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        C41681s6 c41681s6 = this.A01;
        C57162hE c57162hE = this.A02;
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1410879082, c57162hE);
        if ((eventTrigger == null ? null : (Number) eventTrigger.A00(new Ca4(), C18N.A1Z())).intValue() > 3) {
            C169037vG.A0D(c41681s6, c57162hE, this.A00);
        }
        CharSequence charSequenceA08 = C169037vG.A08(c41681s6, c57162hE);
        if (charSequenceA08 == null || (string = charSequenceA08.toString()) == null) {
            string = "";
        }
        this.A00 = string;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
