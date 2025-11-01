package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cutover.plugins.threadsettingsviewpreviouschat.ThreadSettingsViewPreviousChatRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class Nk4 implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public ThreadSettingsViewPreviousChatRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:16:0x0043, B:15:0x0041, B:10:0x0021), top: B:28:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.cutover.threadsettingsviewpreviouschat.ThreadSettingsViewPreviousChatRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.cutover.plugins.CutoverKillSwitch")) == null) ? AbstractC44813L6s.A1H(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        if (AbstractC33066FjO.A00(fbUserSession, threadKey, this.A06)) {
                            this.A0I = new ThreadSettingsViewPreviousChatRow(this.A01, fbUserSession, threadKey, this.A0D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0K;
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
                strArr[0] = "view_previous_chat";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!str.equals("view_previous_chat") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.cutover.threadsettingsviewpreviouschat.ThreadSettingsViewPreviousChatRow", strA0Y);
            try {
                try {
                    return this.A0I.A00();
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

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
