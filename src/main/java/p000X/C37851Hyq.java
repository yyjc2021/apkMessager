package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Hyq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37851Hyq extends C1XE {
    public WeakReference A00;
    public WeakReference A01;
    public WeakReference A02;
    public final SimpleDateFormat A07 = new SimpleDateFormat("mm:ss.SSS", Locale.US);
    public final Date A08 = new Date();
    public final AtomicBoolean A09 = AbstractC93744aC.A10();
    public final C0M4 A03 = C271818c.A00(65750);
    public final UAL A04 = (UAL) C272118f.A01(114689);
    public final AbstractC56277RzT A05 = new C39077Ifo(this, 1);
    public final Runnable A0A = new RunnableC42909KQn(this);
    public final Runnable A06 = new RunnableC42910KQo(this);

    public static void A00(C37851Hyq c37851Hyq) {
        WeakReference weakReference;
        WeakReference weakReference2 = c37851Hyq.A00;
        if (weakReference2 == null || weakReference2.get() == null || (weakReference = c37851Hyq.A02) == null || weakReference.get() == null) {
            return;
        }
        ((TextView) weakReference2.get()).setText(" ");
        AbstractC36435HSq.A0h(c37851Hyq.A00).setVisibility(8);
        WindowManager windowManager = ((C1XE) c37851Hyq).A08;
        windowManager.removeView(AbstractC36435HSq.A0h(c37851Hyq.A02));
        View viewA0h = AbstractC36435HSq.A0h(c37851Hyq.A02);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 24, -3);
        layoutParams.gravity = 51;
        windowManager.addView(viewA0h, layoutParams);
    }

    @Override // p000X.C1XE
    public C65962yk A01() {
        Context context = super.A07;
        LinearLayout linearLayout = new LinearLayout(context);
        AbstractC36437HSs.A1J(linearLayout, -1, -2);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setTextSize(8.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(5);
        this.A00 = AbstractC93734aB.A1C(textView);
        C65962yk c65962yk = new C65962yk(context);
        c65962yk.setVisibility(8);
        AbstractC165617oR.A11(c65962yk, Color.argb(128, 0, 0, 0));
        c65962yk.setTypeface(c65962yk.getTypeface(), 1);
        c65962yk.setTextSize(8.0f);
        this.A01 = AbstractC93734aB.A1C(c65962yk);
        linearLayout.addView(textView);
        linearLayout.addView(c65962yk);
        this.A02 = AbstractC93734aB.A1C(linearLayout);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 24, -3);
        layoutParams.gravity = 51;
        super.A08.addView(linearLayout, layoutParams);
        return c65962yk;
    }

    @Override // p000X.C1XE
    public void A03(FbUserSession fbUserSession, C28R c28r, String str) {
        this.A04.Chx(this.A05);
        super.A03(fbUserSession, c28r, str);
    }

    public void A06(C28R c28r, String str, long j) {
        Date date = this.A08;
        if (j <= 0) {
            j = C18P.A0E(this.A03);
        }
        date.setTime(j);
        String strA0k = this.A07.format(date);
        if (str != null) {
            strA0k = AbstractC10760Rg.A0k(strA0k, " ", str);
        }
        super.A04(c28r, strA0k);
    }

    public void A07(boolean z) {
        this.A09.set(z);
        super.A02.post(this.A0A);
    }
}
