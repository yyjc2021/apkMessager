package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes8.dex */
public final class IZI extends AbstractC41979JtA {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public KDA A06;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(ThreadKey threadKey, C6HZ c6hz, JZM jzm, C6HV c6hv, Boolean bool) {
        if ((c6hv == null || !C6HW.A03(c6hv)) && !bool.booleanValue()) {
            if (threadKey != null) {
                boolean z = ThreadKey.A0t(threadKey) ? false : true;
                boolean zA1W = C18O.A1W(jzm.A00, EnumC39799Iv6.A05);
                boolean zA0I = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0A, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J});
                if (c6hz == C6HZ.A06) {
                    if (z) {
                        zA1W = jzm.A03;
                        if (!zA1W && !zA0I) {
                            return true;
                        }
                    }
                } else if (z) {
                    if (!zA1W) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(ThreadKey threadKey, JZM jzm, Boolean bool) {
        boolean z;
        if (bool.booleanValue()) {
            return false;
        }
        if (threadKey != null) {
            z = ThreadKey.A0t(threadKey) ? false : true;
        }
        return z && jzm.A03 && !AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A06, EnumC39851Ivw.A08, EnumC39851Ivw.A0D, EnumC39851Ivw.A0A, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T});
    }
}
