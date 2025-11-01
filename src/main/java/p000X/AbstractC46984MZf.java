package p000X;

import android.app.Activity;
import android.text.Html;
import android.text.Spanned;

/* renamed from: X.MZf */
/* loaded from: classes9.dex */
public abstract class AbstractC46984MZf {
    public int A00() {
        return 2132024882;
    }

    public int A01() {
        return 2132024878;
    }

    public int A02() {
        return 2132024883;
    }

    public Spanned A03(Activity activity, String str, boolean z) {
        if (this instanceof LtK) {
            return Html.fromHtml(activity.getResources().getString(2132024886));
        }
        return C0WA.A00(activity.getResources(), new String[]{str}, z ? 2132024885 : 2132024888);
    }
}
