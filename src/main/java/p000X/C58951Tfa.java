package p000X;

import android.view.View;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.Tfa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58951Tfa implements U9S {
    public U87 A00;
    public C58817TdB A01;

    public final void A00(String str) {
        C58817TdB c58817TdB = this.A01;
        if (str == null || str.length() == 0) {
            c58817TdB.A01.setVisibility(8);
            return;
        }
        BetterTextView betterTextView = c58817TdB.A01;
        betterTextView.setVisibility(0);
        betterTextView.setText(str);
    }

    @Override // p000X.U9S
    public void ABa(InterfaceC60071U6g interfaceC60071U6g) {
        C24750yX.A0G(interfaceC60071U6g, 0);
        this.A00.ABb(interfaceC60071U6g, this);
    }

    @Override // p000X.U9S
    public View BNo() {
        return this.A01.A00;
    }
}
