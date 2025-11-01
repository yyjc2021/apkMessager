package p000X;

import android.app.Activity;
import android.text.Html;
import android.text.Spanned;

/* loaded from: classes8.dex */
public final class IY1 extends LtK {
    @Override // p000X.AbstractC46984MZf
    public int A00() {
        return 2132024881;
    }

    @Override // p000X.AbstractC46984MZf
    public int A01() {
        return 2132024879;
    }

    @Override // p000X.AbstractC46984MZf
    public int A02() {
        return 2132024884;
    }

    @Override // p000X.AbstractC46984MZf
    public Spanned A03(Activity activity, String str, boolean z) {
        return Html.fromHtml(activity.getResources().getString(2132024887));
    }
}
