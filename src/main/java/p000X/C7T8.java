package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7T8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7T8 {
    public View A00;
    public FbUserSession A01;
    public ComposerTopSheetOpenParams A02;
    public C7YX A03;
    public boolean A04;

    @NeverInline
    public final void A00() {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        C7YX c7yx = this.A03;
        c7yx.A00.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        c7yx.A01.A07(r3.getMeasuredHeight());
    }
}
