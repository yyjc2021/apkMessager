package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26713CiM {
    public final E9E A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C26713CiM(C0X0 c0x0, Pj8 pj8, FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, String str5) {
        C27994DHq c27994DHq;
        switch (str.hashCode()) {
            case -1045232388:
                if (str.equals("GroupChats")) {
                    C27994DHq c27994DHq2 = new C27994DHq();
                    c27994DHq2.A04 = C1Y9.A02;
                    c27994DHq2.A00 = -1;
                    c27994DHq2.A06 = C1YE.A01;
                    c27994DHq2.A07 = migColorScheme;
                    c27994DHq2.A01 = c0x0;
                    c27994DHq2.A05 = threadSummary;
                    c27994DHq2.A08 = str2;
                    c27994DHq2.A09 = str4;
                    c27994DHq2.A03 = fbUserSession;
                    c27994DHq2.A02 = pj8;
                    c27994DHq = c27994DHq2;
                    break;
                }
                throw C18P.A0h(str);
            case -39500040:
                if (str.equals(ECE.A00(384))) {
                    C27995DHr c27995DHr = new C27995DHr();
                    c27995DHr.A04 = C1Y9.A02;
                    c27995DHr.A00 = -1;
                    c27995DHr.A06 = C1YE.A01;
                    c27995DHr.A07 = migColorScheme;
                    c27995DHr.A01 = c0x0;
                    c27995DHr.A05 = threadSummary;
                    c27995DHr.A0A = str2;
                    c27995DHr.A08 = str3;
                    c27995DHr.A0B = str4;
                    c27995DHr.A09 = str5;
                    c27995DHr.A03 = fbUserSession;
                    c27995DHr.A02 = pj8;
                    c27994DHq = c27995DHr;
                    break;
                }
                throw C18P.A0h(str);
            case 998411641:
                if (str.equals(ECE.A00(372))) {
                    C27993DHp c27993DHp = new C27993DHp();
                    c27993DHp.A03 = C1Y9.A02;
                    c27993DHp.A00 = -1;
                    c27993DHp.A05 = C1YE.A01;
                    c27993DHp.A06 = migColorScheme;
                    c27993DHp.A01 = c0x0;
                    c27993DHp.A04 = threadSummary;
                    c27993DHp.A07 = str2;
                    c27993DHp.A08 = str4;
                    c27993DHp.A02 = fbUserSession;
                    c27994DHq = c27993DHp;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27994DHq;
    }
}
