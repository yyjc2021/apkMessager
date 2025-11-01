package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.8dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180248dk {
    public long A00;
    public ScheduledFuture A01;
    public ScheduledFuture A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final C180258dl A08;
    public final UserKey A09;
    public final UserKey A0A;
    public final Integer A0B;
    public final Runnable A0C;
    public final Runnable A0D;

    public C180248dk(Context context, FbUserSession fbUserSession, ThreadKey threadKey, UserKey userKey, UserKey userKey2, Integer num) {
        C24750yX.A0G(context, 2);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A08 = (C180258dl) AbstractC272018e.A05(66617);
        this.A06 = C273518x.A00(16429);
        this.A05 = C273518x.A00(131160);
        this.A0A = userKey;
        this.A09 = userKey2;
        this.A07 = threadKey;
        this.A0D = new Runnable() { // from class: X.8dm
            public static final String __redex_internal_original_name = "ConversationTypingContext$sendActiveStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                Long lA0c;
                C21317AGz c21317AGz;
                C180248dk c180248dk = this.A00;
                synchronized (c180248dk) {
                    c180248dk.A00 = C273418w.A00(c180248dk.A05);
                }
                C180258dl c180258dl = c180248dk.A08;
                Integer num2 = C0RG.A01;
                String strA0g = null;
                Integer num3 = C0RG.A00;
                Integer num4 = c180248dk.A0B;
                UserKey userKey3 = c180248dk.A0A;
                String str = userKey3 != null ? userKey3.f3830id : null;
                ThreadKey threadKey2 = c180248dk.A07;
                if (num4 == num2) {
                    strA0g = C18O.A0g(threadKey2);
                } else {
                    UserKey userKey4 = c180248dk.A09;
                    if (userKey4 != null) {
                        strA0g = userKey4.f3830id;
                    }
                }
                if (((C27U) C273418w.A0D(c180258dl.A00)).A04()) {
                    EnumC198559Zm enumC198559Zm = EnumC198559Zm.TYPING;
                    if (num4 == num2) {
                        EnumC198549Zl enumC198549Zl = EnumC198549Zl.GROUP;
                        c21317AGz = new C21317AGz();
                        c21317AGz.threadId = strA0g;
                        c21317AGz.threadType = enumC198549Zl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lA0c = null;
                    } else {
                        lA0c = strA0g != null ? C18O.A0c(strA0g) : null;
                        c21317AGz = null;
                    }
                    Long lA0c2 = str != null ? C18O.A0c(str) : null;
                    AGw aGw = new AGw();
                    aGw.recipient = lA0c;
                    aGw.sender = lA0c2;
                    aGw.state = enumC198559Zm;
                    aGw.attribution = null;
                    aGw.threadKey = c21317AGz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    try {
                        byte[] bArrA00 = new C58962lG(new C58952lF()).A00(aGw);
                        int length = bArrA00.length;
                        byte[] bArr = new byte[length + 1];
                        System.arraycopy(bArrA00, 0, bArr, 1, length);
                        ((C83463u8) C273418w.A0D(c180258dl.A01)).A00(null, num3, "/t_st", bArr);
                    } catch (C79233mE e) {
                        e.getMessage();
                    }
                }
            }
        };
        this.A0C = new Runnable() { // from class: X.8dn
            public static final String __redex_internal_original_name = "ConversationTypingContext$cancelTypingStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                Long lA0c;
                C21317AGz c21317AGz;
                C180248dk c180248dk = this.A00;
                synchronized (c180248dk) {
                    c180248dk.A00 = 0L;
                    ScheduledFuture scheduledFuture = c180248dk.A01;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                }
                C180258dl c180258dl = c180248dk.A08;
                Integer num2 = C0RG.A00;
                String strA0g = null;
                Integer num3 = c180248dk.A0B;
                UserKey userKey3 = c180248dk.A0A;
                String str = userKey3 != null ? userKey3.f3830id : null;
                ThreadKey threadKey2 = c180248dk.A07;
                Integer num4 = C0RG.A01;
                if (num3 == num4) {
                    strA0g = C18O.A0g(threadKey2);
                } else {
                    UserKey userKey4 = c180248dk.A09;
                    if (userKey4 != null) {
                        strA0g = userKey4.f3830id;
                    }
                }
                if (((C27U) C273418w.A0D(c180258dl.A00)).A04()) {
                    EnumC198559Zm enumC198559Zm = EnumC198559Zm.IDLE;
                    if (num3 == num4) {
                        EnumC198549Zl enumC198549Zl = EnumC198549Zl.GROUP;
                        c21317AGz = new C21317AGz();
                        c21317AGz.threadId = strA0g;
                        c21317AGz.threadType = enumC198549Zl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lA0c = null;
                    } else {
                        lA0c = strA0g != null ? C18O.A0c(strA0g) : null;
                        c21317AGz = null;
                    }
                    Long lA0c2 = str != null ? C18O.A0c(str) : null;
                    AGw aGw = new AGw();
                    aGw.recipient = lA0c;
                    aGw.sender = lA0c2;
                    aGw.state = enumC198559Zm;
                    aGw.attribution = null;
                    aGw.threadKey = c21317AGz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    try {
                        byte[] bArrA00 = new C58962lG(new C58952lF()).A00(aGw);
                        int length = bArrA00.length;
                        byte[] bArr = new byte[length + 1];
                        System.arraycopy(bArrA00, 0, bArr, 1, length);
                        ((C83463u8) C273418w.A0D(c180258dl.A01)).A00(null, num2, "/t_st", bArr);
                    } catch (C79233mE e) {
                        e.getMessage();
                    }
                }
            }
        };
        this.A0B = num;
    }

    public static final boolean A00(C180248dk c180248dk) {
        UserKey userKey = c180248dk.A09;
        if (userKey == null || userKey.type != EnumC27841Bf.FACEBOOK) {
            ThreadKey threadKey = c180248dk.A07;
            if (!threadKey.A1L() && !threadKey.A1P() && !threadKey.A1H()) {
                return false;
            }
        }
        UserKey userKey2 = c180248dk.A0A;
        return userKey2 != null && userKey2.type == EnumC27841Bf.FACEBOOK;
    }

    public final synchronized void A01() {
        try {
            if (A00(this)) {
                ScheduledFuture scheduledFuture = this.A01;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledFuture scheduledFuture2 = this.A02;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                this.A02 = AbstractC93754aD.A0z(this.A06).schedule(this.A0C, 0L, TimeUnit.MILLISECONDS);
            }
        } finally {
        }
    }
}
