package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.dismissthreadviewbannerclicklistener.C0133x9b59f80e;
import com.facebook.messaging.groups.plugins.core.banner.highlightssetting.dismissclicklistener.C0143x9bcdd23e;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.82b, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82b {
    public C0133x9b59f80e A01;
    public C0143x9bcdd23e A02;
    public int[] A03;
    public Object A04;
    public Object A05;
    public final Context A07;
    public final FbUserSession A08;
    public final C4H2 A09 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A06 = C1YE.A01;

    public C82b(FbUserSession fbUserSession, Context context) {
        this.A07 = context;
        this.A08 = fbUserSession;
    }

    public static boolean A00(C82b c82b) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c82b.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c82b.A06;
            c1ye.A02("messaging.communitymessaging.groupchatupgrades.dismissthreadviewbannerclicklistener.GroupChatUpgradeDismissThreadViewBannerClickListenerImplementation");
            try {
                try {
                    Boolean boolBZU = c82b.A09.BZU("com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.CommunitymessagingGroupchatupgradesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCQ.A00 != i || (bool = LCQ.A01) == null) ? LCQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c82b.A08;
                        C24750yX.A0G(fbUserSession, 1);
                        C0133x9b59f80e c0133x9b59f80e = new C0133x9b59f80e();
                        c0133x9b59f80e.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c82b.A01 = c0133x9b59f80e;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c82b.A04 = obj;
                } catch (Exception e) {
                    c82b.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c82b.A04 != C1Y5.A03;
    }

    public static boolean A01(C82b c82b) {
        boolean zBooleanValue;
        Object obj;
        if (c82b.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c82b.A06;
            c1ye.A02("messaging.groups.core.banner.highlightssetting.dismissclicklistener.HighlightsSettingThreadViewBannerDismissButtonClickListenerImplementation");
            try {
                try {
                    Boolean boolBZU = c82b.A09.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5S6.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5S6.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c82b.A08;
                        C24750yX.A0G(fbUserSession, 1);
                        C0143x9bcdd23e c0143x9bcdd23e = new C0143x9bcdd23e();
                        c0143x9bcdd23e.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c82b.A02 = c0143x9bcdd23e;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c82b.A05 = obj;
                } catch (Exception e) {
                    c82b.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c82b.A05 != C1Y5.A03;
    }
}
