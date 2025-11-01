package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GDr */
/* loaded from: classes7.dex */
public abstract class AbstractC34230GDr {
    public ImmutableList A00 = C18N.A0c();

    public void A00() {
        if (this instanceof C32162F3a) {
            C32162F3a c32162F3a = (C32162F3a) this;
            c32162F3a.A09 = false;
            C32163F3b c32163F3b = c32162F3a.A06;
            if (c32163F3b != null) {
                c32163F3b.A00();
                return;
            }
            return;
        }
        if (!(this instanceof C32163F3b)) {
            ((F3Z) this).A01 = false;
            return;
        }
        C32163F3b c32163F3b2 = (C32163F3b) this;
        ((F3Z) c32163F3b2).A01 = false;
        c32163F3b2.A02.A01 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() {
        boolean z;
        C32164F3c c32164F3c;
        if (this instanceof C32163F3b) {
            C32163F3b c32163F3b = (C32163F3b) this;
            Long l = c32163F3b.A05;
            if (l == null) {
                return;
            }
            c32163F3b.A02.A0C(c32163F3b.A00, c32163F3b.A01, new GnI(c32163F3b, 2), c32163F3b.A06, l.longValue());
            z = true;
            c32164F3c = c32163F3b;
        } else {
            if (this instanceof C32162F3a) {
                C32162F3a c32162F3a = (C32162F3a) this;
                c32162F3a.A04.A01();
                c32162F3a.A09 = true;
                return;
            }
            C32164F3c c32164F3c2 = (C32164F3c) this;
            C41331rM c41331rM = c32164F3c2.A02;
            FbUserSession fbUserSession = c32164F3c2.A00;
            String str = c32164F3c2.A06;
            ThreadSummary threadSummary = c32164F3c2.A01;
            boolean z2 = c32164F3c2.A07;
            String str2 = c32164F3c2.A05;
            z = true;
            if (str2 != null) {
                boolean z3 = str2.equals(EnumC32536FOm.A0E.loggingName);
                c41331rM.A0D(fbUserSession, threadSummary, new GnI(c32164F3c2, 0), str, Long.MAX_VALUE, z2, z3);
                c32164F3c = c32164F3c2;
            }
        }
        ((F3Z) c32164F3c).A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        boolean z;
        if (this instanceof C32162F3a) {
            C32162F3a c32162F3a = (C32162F3a) this;
            F3Z f3z = c32162F3a.A04;
            if (!f3z.A02) {
                f3z = c32162F3a.A06;
                if (f3z == null) {
                    ThreadSummary threadSummary = c32162F3a.A02;
                    String strA0n = AbstractC93744aC.A0n(threadSummary.A0i);
                    if (threadSummary.A2M) {
                        return;
                    }
                    C41331rM.A07(c32162F3a.A00, new Gn9(c32162F3a), C18O.A0c(strA0n));
                    return;
                }
                if (!f3z.A02) {
                    return;
                }
            }
            f3z.A02();
            return;
        }
        if (!(this instanceof C32164F3c)) {
            C32163F3b c32163F3b = (C32163F3b) this;
            c32163F3b.A02.A0G(c32163F3b.A00, c32163F3b.A05, c32163F3b.A06, String.valueOf(c32163F3b.A04), 2);
            return;
        }
        C32164F3c c32164F3c = (C32164F3c) this;
        ((F3Z) c32164F3c).A03 = true;
        Long l = c32164F3c.A04;
        if (l != null) {
            long jLongValue = l.longValue();
            C41331rM c41331rM = c32164F3c.A02;
            FbUserSession fbUserSession = c32164F3c.A00;
            String str = c32164F3c.A06;
            ThreadSummary threadSummary2 = c32164F3c.A01;
            long j = jLongValue - 1;
            boolean z2 = c32164F3c.A07;
            String str2 = c32164F3c.A05;
            if (str2 != null) {
                z = str2.equals(EnumC32536FOm.A0E.loggingName);
            }
            c41331rM.A0D(fbUserSession, threadSummary2, new GnI(c32164F3c, 1), str, j, z2, z);
        }
    }

    public abstract void A03(Bundle bundle);
}
