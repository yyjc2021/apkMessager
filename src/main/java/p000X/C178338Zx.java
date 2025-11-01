package p000X;

import android.content.Context;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.magicwords.plugins.consumption.spannable.MagicWordMessageSpannable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.plugins.mention.spannable.NoteMentionSpannable;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178338Zx {
    public MagicWordMessageSpannable A01;
    public NoteMentionSpannable A02;
    public Object A03;
    public Object A04;
    public final Spannable A05;
    public final ThreadKey A06;
    public final C181488gO A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final InterfaceC165037nE A0C;
    public final Capabilities A0D;
    public final C4H2 A0B = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A07 = C1YE.A01;

    public C178338Zx(Context context, Spannable spannable, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO, Capabilities capabilities) {
        this.A05 = spannable;
        this.A08 = c181488gO;
        this.A09 = context;
        this.A0C = interfaceC165037nE;
        this.A0D = capabilities;
        this.A06 = threadKey;
        this.A0A = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0052, B:19:0x005e, B:18:0x005c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:33:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C178338Zx c178338Zx) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178338Zx.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178338Zx.A07;
            c1ye.A02("messaging.magicwords.consumption.spannable.MagicWordMessageSpannable");
            try {
                try {
                    Boolean boolBZU = c178338Zx.A0B.BZU("com.facebook.messaging.magicwords.plugins.consumption.MagicWordsConsumptionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180288do.A00 != i || (bool = AbstractC180288do.A01) == null) ? AbstractC180288do.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c178338Zx.A0A;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(67916);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158108753208760L)) {
                            c178338Zx.A01 = new MagicWordMessageSpannable(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178338Zx.A03 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178338Zx.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178338Zx.A03 != C1Y5.A03;
    }

    public static boolean A01(C178338Zx c178338Zx) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178338Zx.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178338Zx.A07;
            c1ye.A02("presence.note.mention.spannable.NoteMentionSpannable");
            try {
                try {
                    Boolean boolBZU = c178338Zx.A0B.BZU("com.facebook.presence.note.plugins.mention.NoteMentionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178108Za.A00 != i || (bool = AbstractC178108Za.A01) == null) ? AbstractC178108Za.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c178338Zx.A02 = new NoteMentionSpannable(c178338Zx.A05, c178338Zx.A0A, c178338Zx.A08);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c178338Zx.A04 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178338Zx.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178338Zx.A04 != C1Y5.A03;
    }
}
