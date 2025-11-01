package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger;
import com.facebook.messaging.nativepagereply.plugins.core.badgehandler.BusinessInboxProfileBadgeHandlerImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124345tK {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C124215t5 A01;

    public C124345tK(FbUserSession fbUserSession, C124215t5 c124215t5) {
        this.A01 = c124215t5;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9 A[Catch: all -> 0x00dc, TRY_LEAVE, TryCatch #4 {all -> 0x00dc, blocks: (B:3:0x003f, B:5:0x0043, B:17:0x007f, B:28:0x00a0, B:25:0x0094, B:40:0x00d4, B:41:0x00d7, B:29:0x00a3, B:31:0x00a9, B:33:0x00c2, B:37:0x00c9, B:6:0x0051, B:8:0x0055, B:10:0x005b, B:16:0x0073, B:19:0x0086, B:20:0x008a, B:18:0x0083, B:11:0x0060, B:13:0x0068, B:14:0x006d, B:22:0x008e, B:23:0x0092, B:32:0x00b2, B:35:0x00c7), top: B:51:0x003f, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        long j;
        int i;
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        C124215t5 c124215t5 = this.A01;
        FbUserSession fbUserSession = this.A00;
        ((InterfaceC88614Az) C273418w.A0D(c124215t5.A02)).DDo(C0RG.A0N, C0RG.A01, new RunnableC124355tL(fbUserSession, c124215t5), "settings_badging");
        C66F c66f = (C66F) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_badge_BadgeHandlerInterfaceSpec", "BadgeHandler", new Object[]{fbUserSession});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C66G c66g = c66f.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c66g.A03;
        c1ye.A05("messaging.navigation.home.tabs.badge.BadgeHandlerInterfaceSpec", "onBadgeCountUpdated");
        try {
            if (c66g.A04 != null) {
                if (c66g.A04 != C1Y5.A03) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c66g.A03;
            c1ye2.A02("messaging.nativepagereply.core.badgehandler.BusinessInboxProfileBadgeHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = c66g.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i2);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye2, atomicIntegerA15, i2);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession2 = c66g.A00;
                        C24750yX.A0G(fbUserSession2, 1);
                        BusinessInboxProfileBadgeHandlerImplementation businessInboxProfileBadgeHandlerImplementation = new BusinessInboxProfileBadgeHandlerImplementation();
                        businessInboxProfileBadgeHandlerImplementation.A00 = fbUserSession2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c66g.A02 = businessInboxProfileBadgeHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c66g.A04 = obj;
                    C18P.A17(c1ye2);
                    if (c66g.A04 != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.core.badgehandler.BusinessInboxProfileBadgeHandlerImplementation", "onBadgeCountUpdated");
                        try {
                            try {
                                ((ProfileBadgeImpressionLogger) C272118f.A01(49431)).A00(c66g.A02.A00, 1);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    c66g.A04 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
