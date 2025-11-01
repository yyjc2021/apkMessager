package p000X;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;
import java.util.List;

/* renamed from: X.Aw4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23049Aw4 extends InputConnectionWrapper {
    public int A00;
    public C41681s6 A01;
    public C57162hE A02;
    public List A03;

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        CharSequence charSequence;
        C57162hE c57162hE;
        C24750yX.A0G(keyEvent, 0);
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67 && (((charSequence = (CharSequence) this.A03.get(this.A00)) == null || charSequence.length() == 0) && (c57162hE = this.A02) != null)) {
            C25508Bxk.A08(this.A01, c57162hE);
        }
        return super.sendKeyEvent(keyEvent);
    }
}
