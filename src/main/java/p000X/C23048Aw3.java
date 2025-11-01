package p000X;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;
import java.util.List;

/* renamed from: X.Aw3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23048Aw3 extends InputConnectionWrapper {
    public int A00;
    public C41681s6 A01;
    public List A02;

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        if (keyEvent.getKeyCode() == 67) {
            C41681s6 c41681s6 = this.A01;
            List list = this.A02;
            int i = this.A00;
            CharSequence charSequenceA06 = C25508Bxk.A06(c41681s6, (C57162hE) list.get(i));
            if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67 && i > 0 && (charSequenceA06 == null || charSequenceA06.length() == 0)) {
                AbstractC22357AkI.A1I(c41681s6, list, i - 1);
            }
        }
        return super.sendKeyEvent(keyEvent);
    }
}
