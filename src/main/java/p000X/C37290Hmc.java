package p000X;

import android.graphics.Typeface;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

/* renamed from: X.Hmc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37290Hmc extends EditText implements TextView.OnEditorActionListener {
    public Typeface A00;
    public TextWatcher A01;
    public View.OnLayoutChangeListener A02;
    public C89744Gn A03;
    public C89744Gn A04;
    public I06 A05;
    public C47743MnS A06;

    @Override // android.view.View
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener onLayoutChangeListener) {
        super.addOnLayoutChangeListener(onLayoutChangeListener);
        this.A02 = onLayoutChangeListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C89744Gn c89744Gn = this.A03;
        if (c89744Gn == null) {
            return false;
        }
        JRT jrt = new JRT();
        jrt.A02 = textView;
        jrt.A00 = i;
        jrt.A01 = keyEvent;
        return AnonymousClass001.A1U(c89744Gn.A00(jrt));
    }
}
