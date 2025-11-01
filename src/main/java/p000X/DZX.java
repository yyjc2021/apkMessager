package p000X;

import android.text.Editable;
import android.view.KeyEvent;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.widget.text.BetterEditTextView;

/* loaded from: classes6.dex */
public final class DZX implements EBO {
    public InterfaceC161447h8 A00;
    public EBB A01;
    public boolean A02;

    @Override // p000X.EBO
    public void A7k(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A01.CqJ(charSequence);
    }

    @Override // p000X.EBO
    public void AOw(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        AbstractC93754aD.A0U(((C136726b0) this.A01).A00).A02.dispatchKeyEvent(keyEvent);
    }

    @Override // p000X.EBO
    public int AwA() {
        return 0;
    }

    @Override // p000X.EBO
    public C7sY BCr() {
        InterfaceC161447h8 interfaceC161447h8 = this.A00;
        int selectionStart = ((OneLineComposerView) ((C136686aw) interfaceC161447h8).A00).A0Z.A0P.A02.getSelectionStart();
        int selectionEnd = ((OneLineComposerView) ((C136686aw) interfaceC161447h8).A00).A0Z.A0P.A02.getSelectionEnd();
        if (selectionStart >= 0 && selectionEnd >= 0) {
            return new C7sY(selectionStart, selectionEnd);
        }
        int length = getText().length();
        return new C7sY(length, length);
    }

    @Override // p000X.EBO
    public void BSO() {
    }

    @Override // p000X.EBO
    public boolean BaJ() {
        return !C866241k.A00(((OneLineComposerView) ((C136686aw) this.A00).A00).A0Z.A0P).A01;
    }

    @Override // p000X.EBO
    public void CqE(CharSequence charSequence, int i, int i2, boolean z) {
        C24750yX.A0G(charSequence, 2);
        this.A01.CqD(charSequence, i, i2);
    }

    @Override // p000X.EBO
    public void CrI() {
        ((C136726b0) this.A01).A00.A1h();
    }

    @Override // p000X.EBO
    public void D4U(int i, int i2) {
        BetterEditTextView betterEditTextView = AbstractC93754aD.A0U(((C136726b0) this.A01).A00).A02;
        int length = betterEditTextView.getText().length();
        betterEditTextView.setSelection(AbstractC066207a.A02(i, 0, length), AbstractC066207a.A02(i2, 0, length));
    }

    @Override // p000X.EBO
    public void D4p(int i, int i2, Object obj) {
        C24750yX.A0G(obj, 0);
        C866241k c866241kA0U = AbstractC93754aD.A0U(((C136726b0) this.A01).A00);
        C866241k.A00(c866241kA0U).A01 = false;
        Editable text = c866241kA0U.A02.getText();
        C24750yX.A0C(text);
        text.setSpan(obj, i, i2, 33);
        C866241k.A00(c866241kA0U).A01 = true;
    }

    @Override // p000X.EBO
    public void D5L(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        AbstractC93754aD.A0U(((C136726b0) this.A01).A00).A02.setText(charSequence);
    }

    @Override // p000X.EBO
    public void D5M(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        EBB ebb = this.A01;
        boolean z = this.A02;
        C136646ar c136646ar = ((C136726b0) ebb).A00;
        OneLineComposerView oneLineComposerView = (OneLineComposerView) c136646ar.A0B;
        if (z) {
            oneLineComposerView.A0Z.A0P.A05(charSequence);
            return;
        }
        oneLineComposerView.A10 = false;
        oneLineComposerView.A0Z.A0P.A05(charSequence);
        ((OneLineComposerView) c136646ar.A0B).A10 = true;
    }

    @Override // p000X.EBO
    public void D9b() {
    }

    @Override // p000X.EBO
    public void clearFocus() {
        ((C136726b0) this.A01).A00.A0B.clearFocus();
    }

    @Override // p000X.EBO
    public int getSpanStart(Object obj) {
        C24750yX.A0G(obj, 0);
        Editable text = AbstractC93754aD.A0U(((C136726b0) this.A01).A00).A02.getText();
        C24750yX.A0C(text);
        return text.getSpanStart(obj);
    }

    @Override // p000X.EBO
    public CharSequence getText() {
        String str = ((OneLineComposerView) ((C136686aw) this.A00).A00).A0Z.A0P.A01().A00;
        return str == null ? "" : str;
    }

    @Override // p000X.EBO
    public void removeSpan(Object obj) {
        C24750yX.A0G(obj, 0);
        AbstractC93754aD.A0U(((C136726b0) this.A01).A00).A07(obj);
    }
}
