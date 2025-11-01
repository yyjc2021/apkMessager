package p000X;

import android.graphics.Typeface;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class LJQ extends EditText implements TextView.OnEditorActionListener {
    public Typeface A00;
    public TextWatcher A01;
    public C89744Gn A02;
    public C89744Gn A03;
    public C45239LaT A04;
    public C47923MqY A05;
    public boolean A06;
    public boolean A07;

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C89744Gn c89744Gn = this.A02;
        if (c89744Gn == null) {
            return false;
        }
        JRT jrt = new JRT();
        jrt.A02 = textView;
        jrt.A00 = i;
        jrt.A01 = keyEvent;
        return AnonymousClass001.A1U(c89744Gn.A00(jrt));
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        this.A07 = true;
        super.setInputType(i);
        this.A07 = false;
    }
}
