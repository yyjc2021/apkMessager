package p000X;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.common.dextricks.StringTreeSet;

/* loaded from: classes11.dex */
public final class THE {
    public Rect A00;
    public Handler A01;
    public View A02;
    public View A03;
    public C56618SLt A04;
    public C56619SLu A05;
    public Runnable A06;

    public static final void A00(THE the) {
        the.A01.removeCallbacksAndMessages(null);
        C56619SLu c56619SLu = the.A05;
        c56619SLu.A07(the.A00);
        c56619SLu.A02.setVisibility(0);
        C56618SLt c56618SLt = the.A04;
        c56618SLt.A06();
        InputMethodManager inputMethodManager = c56618SLt.A02;
        if (inputMethodManager != null) {
            AbstractC22359AkK.A1A(c56618SLt.A00, inputMethodManager);
        }
        S15.A02(c56618SLt, 8, true);
        S15.A02(c56618SLt, 16, true);
        c56618SLt.A08(true);
        c56618SLt.A04();
    }

    public final void A01() {
        this.A01.removeCallbacksAndMessages(null);
        C56618SLt c56618SLt = this.A04;
        c56618SLt.A06();
        S15.A02(c56618SLt, 8, false);
        S15.A02(c56618SLt, 16, false);
        c56618SLt.A08(false);
        c56618SLt.A04();
        this.A05.A08(true);
        if (c56618SLt.A04) {
            return;
        }
        c56618SLt.A03();
    }

    public final void A02() {
        this.A01.removeCallbacksAndMessages(null);
        C56619SLu c56619SLu = this.A05;
        c56619SLu.A02.setVisibility(4);
        c56619SLu.A07(this.A00);
        C56618SLt c56618SLt = this.A04;
        c56618SLt.A06();
        InputMethodManager inputMethodManager = c56618SLt.A02;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(c56618SLt.A00.getWindowToken(), 0);
        }
        S15.A02(c56618SLt, 8, true);
        S15.A02(c56618SLt, 16, true);
        c56618SLt.A08(false);
        c56618SLt.A04();
        if (c56618SLt.A04) {
            return;
        }
        c56618SLt.A03();
    }

    public final void A03(boolean z) {
        C56619SLu c56619SLu;
        int iArgb = 0;
        View view = this.A02;
        if (z) {
            view.setBackgroundDrawable(new ColorDrawable(Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 255, 0)));
            c56619SLu = this.A05;
            iArgb = Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 255);
        } else {
            view.setBackgroundDrawable(new ColorDrawable(0));
            c56619SLu = this.A05;
        }
        AbstractC165617oR.A11(((S15) c56619SLu).A00, iArgb);
    }

    public final boolean A04() {
        return this.A04.A09() && this.A05.A09();
    }

    public final boolean A05() {
        if (!this.A04.A09()) {
            return false;
        }
        C56619SLu c56619SLu = this.A05;
        return !c56619SLu.A09() && c56619SLu.A02.getVisibility() == 0;
    }
}
