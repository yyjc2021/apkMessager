package p000X;

import android.text.style.URLSpan;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LIt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44998LIt extends URLSpan {
    public MWJ A00;

    @NeverInline
    public C44998LIt() {
        super("about:blank");
        this.A00 = new C46457M2o(this, 1);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        MWJ mwj = this.A00;
        if (mwj != null) {
            mwj.A00();
        }
    }
}
