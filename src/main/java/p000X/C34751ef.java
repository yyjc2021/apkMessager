package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.activenow.plugins.buttons.loaderstoriestab.ActiveNowLoaderStoriesTabImpl;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34751ef {
    public ActiveNowLoaderStoriesTabImpl A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C33961d5 A06;
    public final EnumC34711eb A07;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C34751ef(Context context, FbUserSession fbUserSession, C33961d5 c33961d5, EnumC34711eb enumC34711eb) {
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A06 = c33961d5;
        this.A07 = enumC34711eb;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.2ww] */
    public static ActiveNowLoaderStoriesTabImpl A00(Context context, FbUserSession fbUserSession, C33961d5 c33961d5) {
        C18P.A1I(context, c33961d5);
        ActiveNowLoaderStoriesTabImpl activeNowLoaderStoriesTabImpl = new ActiveNowLoaderStoriesTabImpl();
        activeNowLoaderStoriesTabImpl.A00 = context;
        activeNowLoaderStoriesTabImpl.A03 = c33961d5;
        activeNowLoaderStoriesTabImpl.A01 = fbUserSession;
        final C3C4 c3c4 = new C3C4();
        c3c4.A00 = context;
        c3c4.A06 = c33961d5;
        c3c4.A01 = fbUserSession;
        c3c4.A02 = C273318u.A01(context, 98341);
        c3c4.A03 = C273518x.A00(65608);
        c3c4.A07 = true;
        c3c4.A04 = new C64972wu(null, null, AnonymousClass001.A0x());
        c3c4.A05 = new AbstractC882749i() { // from class: X.2ww
            @Override // p000X.AbstractC882749i
            public void A02() {
                C3C4 c3c42 = c3c4;
                ((C48Q) C273418w.A0D(c3c42.A02)).DCN(Boolean.valueOf(c3c42.A07));
                c3c42.A07 = false;
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        activeNowLoaderStoriesTabImpl.A02 = c3c4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return activeNowLoaderStoriesTabImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0048, B:21:0x0057, B:22:0x0063, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:36:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C34751ef c34751ef) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c34751ef.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34751ef.A02;
            c1ye.A02("messaging.highlightstab.activenow.buttons.loaderstoriestab.ActiveNowLoaderStoriesTabImpl");
            try {
                try {
                    Boolean boolBZU = c34751ef.A05.BZU("com.facebook.messaging.highlightstab.activenow.plugins.buttons.HighlightstabActivenowButtonsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC45321yx.A00 != i || (bool = AbstractC45321yx.A01) == null) ? AbstractC45321yx.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC34711eb enumC34711eb = c34751ef.A07;
                        FbUserSession fbUserSession = c34751ef.A04;
                        C24750yX.A0G(enumC34711eb, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        if (enumC34711eb == EnumC34711eb.A0C && C18N.A1X(C1CO.A03(), 72342384729400043L)) {
                            c34751ef.A00 = A00(c34751ef.A03, fbUserSession, c34751ef.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c34751ef.A01 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c34751ef.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34751ef.A01 != C1Y5.A03;
    }
}
