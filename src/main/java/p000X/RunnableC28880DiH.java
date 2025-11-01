package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DiH */
/* loaded from: classes6.dex */
public final class RunnableC28880DiH implements Runnable {
    public static final String __redex_internal_original_name = "KeyVerificationFragment$updateContent$1";
    public final /* synthetic */ B67 A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ Long A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;

    public RunnableC28880DiH(B67 b67, Integer num, Long l, String str, List list) {
        this.A00 = b67;
        this.A01 = num;
        this.A02 = l;
        this.A04 = list;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        B67 b67 = this.A00;
        LithoView lithoView = b67.A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = b67.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Integer num = this.A01;
                Long l = this.A02;
                MigColorScheme migColorScheme = b67.A06;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C33151bO c33151bO = b67.A07;
                    if (c33151bO == null) {
                        str = "darkModeUtils";
                    } else {
                        boolean zA00 = c33151bO.A00();
                        C26942Cm5 c26942Cm5 = new C26942Cm5(b67);
                        List list = this.A04;
                        String str2 = this.A03;
                        C27234Cr8 c27234Cr8 = new C27234Cr8(b67, str2, list);
                        C27235Cr9 c27235Cr9 = new C27235Cr9(b67, str2, list);
                        C27591CyC c27591CyC = b67.A03;
                        if (c27591CyC != null) {
                            C24750yX.A0G(num, 2);
                            C24767Bl6 c24767Bl6 = new C24767Bl6();
                            c24767Bl6.A00 = fbUserSession;
                            c24767Bl6.A06 = num;
                            c24767Bl6.A07 = l;
                            c24767Bl6.A05 = migColorScheme;
                            c24767Bl6.A08 = zA00;
                            c24767Bl6.A01 = c26942Cm5;
                            c24767Bl6.A02 = c27234Cr8;
                            c24767Bl6.A03 = c27235Cr9;
                            c24767Bl6.A04 = c27591CyC;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24767Bl6);
                            return;
                        }
                        str = "keyVerificationLogger";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
