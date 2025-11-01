package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.NkD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49223NkD implements HQT {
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
    public Object A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0K;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            this.A00 = i3;
            i2 = i3;
        }
        String[] strArr2 = new String[i2];
        char c = 0;
        if (A00()) {
            strArr2[0] = "search_in_conversation_row";
            c = 1;
        }
        if (A01()) {
            strArr2[c] = "shared_media";
        }
        this.A0K = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        long j;
        C35533Gtw c35533GtwA00;
        boolean zA0F;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (AbstractC44810L6p.A1Z(str) && A00()) {
                AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } else {
                if (!AbstractC44810L6p.A1W(str) || !A01()) {
                    return null;
                }
                AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        Context context = this.A01;
                        User user = this.A0D;
                        c35533GtwA00 = ThreadSettingsSharedContentRow.A00(context, this.A03, this.A06, this.A0B, user);
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
            return c35533GtwA00;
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
