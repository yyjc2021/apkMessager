package p000X;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.cameracore.mediapipeline.services.uicontrol.RawEditableTextListener;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;
import com.facebook.widget.text.BetterEditTextView;

/* renamed from: X.Hca, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36746Hca extends InputConnectionWrapper {
    public final /* synthetic */ BetterEditTextView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36746Hca(InputConnection inputConnection, BetterEditTextView betterEditTextView) {
        super(inputConnection, true);
        this.A00 = betterEditTextView;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        JKN jkn;
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67 && (jkn = this.A00.A01) != null) {
            RawTextInputView rawTextInputView = jkn.A00;
            Editable text = rawTextInputView.getText();
            int iMax = Math.max(text.length() - 1, 0);
            CharSequence charSequenceSubSequence = text.subSequence(0, iMax);
            rawTextInputView.setText(charSequenceSubSequence);
            rawTextInputView.setSelection(iMax);
            K4H k4h = rawTextInputView.A01;
            if (k4h != null) {
                String string = charSequenceSubSequence.toString();
                C24750yX.A0G(string, 0);
                RawEditableTextListener rawEditableTextListener = k4h.A00;
                if (rawEditableTextListener != null) {
                    rawEditableTextListener.onTextChanged(string);
                }
            }
        }
        return super.sendKeyEvent(keyEvent);
    }
}
