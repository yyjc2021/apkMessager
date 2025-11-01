package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.plugins.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tdm */
/* loaded from: classes11.dex */
public final class C58853Tdm implements HQS {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public HRZ A09;
    public InterfaceC30126E9m A0A;
    public HPU A0B;
    public InterfaceC30127E9n A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public ThreadSettingsFacebookProfileActionButton A0G;
    public Object A0H;
    public String[] A0I;

    /* JADX WARN: Removed duplicated region for block: B:56:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0044, B:57:0x0052, B:56:0x0050, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.profile.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.profile.plugins.core.ProfileCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58309T8w.A00 != i || (bool = AbstractC58309T8w.A01) == null) ? AbstractC58309T8w.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A0E;
                        User user = this.A0D;
                        FbUserSession fbUserSession = this.A04;
                        if (ThreadSettingsFacebookProfileActionButton.A00(fbUserSession, this.A07, user, capabilities)) {
                            this.A0G = new ThreadSettingsFacebookProfileActionButton(fbUserSession, this.A01);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            if (!str.equals("facebook_profile") || !A00()) {
                return null;
            }
            AbstractC56224RyX.A14(c1ye, strA0i, atomicIntegerA15);
            try {
                try {
                    ThreadSettingsFacebookProfileActionButton threadSettingsFacebookProfileActionButton = this.A0G;
                    Context context = this.A01;
                    C0X0 c0x0 = this.A03;
                    ThreadKey threadKey = this.A06;
                    User user = this.A0D;
                    return threadSettingsFacebookProfileActionButton.A01(context, c0x0, this.A04, threadKey, this.A09, user);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0I;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "facebook_profile";
            }
            this.A0I = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        return AbstractC56224RyX.A0d(this.A08);
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        return AbstractC56226RyZ.A0d(this.A08);
    }
}
