package p000X;

import android.view.KeyEvent;
import android.widget.EditText;

/* renamed from: X.Hma */
/* loaded from: classes8.dex */
public final class C37288Hma extends EditText {
    public C41681s6 A00;
    public C89744Gn A01;
    public C89744Gn A02;
    public C42145JyQ A03;
    public Integer A04;

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        C89744Gn c89744Gn = this.A01;
        if (c89744Gn != null) {
            C127395zN c127395zN = new C127395zN();
            c127395zN.A01 = i;
            c127395zN.A00 = i2;
            c89744Gn.A00(c127395zN);
        }
    }
}
