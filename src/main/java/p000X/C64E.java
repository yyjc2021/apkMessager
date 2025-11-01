package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.plugins.fbpendingstories.impl.MontageFbPendingStoriesHelperImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.64E */
/* loaded from: classes4.dex */
public final class C64E {
    public final Context A00;
    public final C1Ae A01;

    public C64E(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00e7 A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #2 {all -> 0x0113, blocks: (B:82:0x0041, B:84:0x0045, B:104:0x00b7, B:120:0x00de, B:117:0x00d2, B:134:0x010b, B:135:0x010e, B:121:0x00e1, B:123:0x00e7, B:125:0x00f6, B:131:0x0100, B:85:0x0053, B:87:0x0057, B:89:0x005d, B:103:0x009b, B:105:0x00ba, B:107:0x00c1, B:106:0x00bf, B:90:0x0062, B:92:0x0068, B:94:0x006c, B:95:0x0071, B:101:0x0093, B:98:0x0077, B:100:0x0090, B:111:0x00c7, B:112:0x00ca, B:114:0x00cc, B:115:0x00d0, B:124:0x00f0, B:129:0x00fe), top: B:144:0x0041, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x010f A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00(FbUserSession fbUserSession) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36314781713638197L)) {
            return null;
        }
        C7XJ c7xj = (C7XJ) C1Y5.A00("com_facebook_messaging_montage_composer_plugins_interfaces_fbpendingstory_MontageFbPendingStoriesHelperSpec", "All", new Object[]{fbUserSession, this.A00});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C7Rj c7Rj = c7xj.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c7Rj.A04;
        c1ye.A05("messaging.montage.composer.fbpendingstory.MontageFbPendingStoriesHelperSpec", "getMontageCardsFromPendingStory");
        try {
            if (c7Rj.A05 == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = c7Rj.A04;
                c1ye2.A02("messaging.montage.composer.fbpendingstories.impl.MontageFbPendingStoriesHelperImpl");
                try {
                    try {
                        C4H2 c4h2 = c7Rj.A02;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.montage.composer.plugins.fbpendingstories.MontageFbPendingStoriesHelperKillSwtich")) == null) {
                            int i2 = C1Y5.A00;
                            int i3 = C7O8.A00;
                            if (i3 != i2 || (bool = C7O8.A01) == null) {
                                if (C7O8.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A03("messaging.montage.composer.fbpendingstories.MontageFbPendingStoriesHelperKillSwtich");
                                    try {
                                        try {
                                            C7O8.A01 = Boolean.valueOf(C18N.A1V(c1do, C1CO.A08(), 36314781713638197L));
                                            C7O8.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye2.A01();
                                    }
                                }
                                zBooleanValue = C7O8.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            zBooleanValue = boolBZU.booleanValue();
                        }
                        if (zBooleanValue) {
                            Context context = c7Rj.A00;
                            FbUserSession fbUserSession2 = c7Rj.A01;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(fbUserSession2, 2);
                            MontageFbPendingStoriesHelperImpl montageFbPendingStoriesHelperImpl = new MontageFbPendingStoriesHelperImpl();
                            montageFbPendingStoriesHelperImpl.A00 = context;
                            montageFbPendingStoriesHelperImpl.A01 = fbUserSession2;
                            montageFbPendingStoriesHelperImpl.A02 = C273318u.A01(context, 98833);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c7Rj.A03 = montageFbPendingStoriesHelperImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c7Rj.A05 = obj;
                        C18P.A17(c1ye2);
                        if (c7Rj.A05 != C1Y5.A03) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.montage.composer.fbpendingstories.impl.MontageFbPendingStoriesHelperImpl", "getMontageCardsFromPendingStory");
                        try {
                            try {
                                ImmutableList immutableListA00 = c7Rj.A03.A00();
                                C18P.A18(c1ye);
                                return immutableListA00;
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        c7Rj.A05 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c7Rj.A05 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
