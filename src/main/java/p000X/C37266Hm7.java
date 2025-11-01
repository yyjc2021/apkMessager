package p000X;

import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import com.facebook.resources.p103ui.DigitEditText;

/* renamed from: X.Hm7 */
/* loaded from: classes8.dex */
public final class C37266Hm7 extends BaseInputConnection {
    public final /* synthetic */ DigitEditText A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37266Hm7(DigitEditText digitEditText, DigitEditText digitEditText2) {
        super(digitEditText2, false);
        this.A00 = digitEditText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        C40867JVt c40867JVt = this.A00.A00;
        if (c40867JVt != null) {
            c40867JVt.A00();
        }
        return super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        C40867JVt c40867JVt;
        if (keyEvent.getKeyCode() == 67 && keyEvent.getAction() == 0 && (c40867JVt = this.A00.A00) != null) {
            c40867JVt.A00();
        }
        return super.sendKeyEvent(keyEvent);
    }
}
