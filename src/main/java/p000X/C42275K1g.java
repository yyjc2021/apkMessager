package p000X;

import android.view.KeyEvent;
import android.widget.TextView;
import com.facebook.p116ui.search.SearchEditText;

/* renamed from: X.K1g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42275K1g implements TextView.OnEditorActionListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C89744Gn A01;
    public final /* synthetic */ SearchEditText A02;

    public C42275K1g(C89744Gn c89744Gn, SearchEditText searchEditText, int i) {
        this.A01 = c89744Gn;
        this.A00 = i;
        this.A02 = searchEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        C89744Gn c89744Gn = this.A01;
        if (c89744Gn != null) {
            CharSequence text = textView.getText();
            JRS jrs = new JRS();
            jrs.A01 = textView;
            jrs.A00 = i;
            jrs.A02 = text;
            c89744Gn.A00(jrs);
        }
        if (i != this.A00) {
            return false;
        }
        this.A02.A07();
        return true;
    }
}
