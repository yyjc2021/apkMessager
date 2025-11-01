package p000X;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* renamed from: X.Hm9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37268Hm9 extends InputConnectionWrapper {
    public final /* synthetic */ TokenizedAutoCompleteTextView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37268Hm9(InputConnection inputConnection, TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        super(inputConnection, true);
        this.A00 = tokenizedAutoCompleteTextView;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        if (i == 1 && i2 == 0 && !TokenizedAutoCompleteTextView.A08(this.A00, true)) {
            return true;
        }
        return super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i) {
        C34022G0n c34022G0n;
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A00;
        if (AbstractC29281Ij.A0A(tokenizedAutoCompleteTextView.A0B.A01(tokenizedAutoCompleteTextView.getText())) && i == 6 && (c34022G0n = tokenizedAutoCompleteTextView.A09) != null) {
            C30607EVz c30607EVz = c34022G0n.A01.A00;
            NavigationTrigger navigationTrigger = C30607EVz.A1A;
            HRH hrh = c30607EVz.A0N;
            if (hrh != null) {
                hrh.D4d();
            }
        }
        return super.performEditorAction(i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 67 || keyEvent.getAction() != 0) {
            return super.sendKeyEvent(keyEvent);
        }
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A00;
        return TokenizedAutoCompleteTextView.A07(tokenizedAutoCompleteTextView) && TokenizedAutoCompleteTextView.A08(tokenizedAutoCompleteTextView, false) && super.sendKeyEvent(keyEvent);
    }
}
