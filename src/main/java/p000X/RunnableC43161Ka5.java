package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.zero.internal.ZeroE2ETestActivity;

/* renamed from: X.Ka5 */
/* loaded from: classes8.dex */
public final class RunnableC43161Ka5 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroE2ETestActivity$7";
    public final /* synthetic */ ZeroE2ETestActivity A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public RunnableC43161Ka5(ZeroE2ETestActivity zeroE2ETestActivity, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        this.A00 = zeroE2ETestActivity;
        this.A07 = z;
        this.A05 = z2;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A06 = z3;
        this.A04 = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        ZeroE2ETestActivity zeroE2ETestActivity = this.A00;
        zeroE2ETestActivity.A05.setText(Boolean.toString(this.A07));
        zeroE2ETestActivity.A03.setText(Boolean.toString(this.A05));
        zeroE2ETestActivity.A01.setText(this.A01);
        zeroE2ETestActivity.A02.setText(this.A02);
        zeroE2ETestActivity.A04.setText(this.A03);
        zeroE2ETestActivity.A0A.setText(Boolean.toString(this.A06));
        zeroE2ETestActivity.A06.setText(this.A04);
        C0M4 c0m4 = zeroE2ETestActivity.A0P;
        C50e c50eA13 = AbstractC36435HSq.A13(c0m4);
        FbUserSession fbUserSession = zeroE2ETestActivity.A0B;
        AnonymousClass066.A00(fbUserSession);
        C57261Sjt c57261SjtA09 = c50eA13.A09(fbUserSession, "e2e_test");
        TextView textView = zeroE2ETestActivity.A09;
        C50e c50eA132 = AbstractC36435HSq.A13(c0m4);
        if (c50eA132.A0H()) {
            str = !AbstractC57703Std.A00((String) C50h.A02.get(C50e.A00(c50eA132).getState())) ? "headWind-SDK" : "SDK";
        } else {
            str = "non-SDK";
        }
        textView.setText(str);
        TextView textView2 = zeroE2ETestActivity.A08;
        String str2 = StrictModeDI.empty;
        textView2.setText(c57261SjtA09 == null ? StrictModeDI.empty : c57261SjtA09.A03);
        C50e c50eA133 = AbstractC36435HSq.A13(c0m4);
        FbUserSession fbUserSession2 = zeroE2ETestActivity.A0B;
        AnonymousClass066.A00(fbUserSession2);
        C57261Sjt c57261SjtA08 = c50eA133.A08(fbUserSession2, "e2e_test");
        TextView textView3 = zeroE2ETestActivity.A07;
        if (c57261SjtA08 != null) {
            str2 = c57261SjtA08.A03;
        }
        textView3.setText(str2);
    }
}
