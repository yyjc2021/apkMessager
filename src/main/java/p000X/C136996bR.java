package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136996bR {
    public int A00;
    public C179938d4 A01;
    public ImmutableList A02;
    public final AbstractC90674Kz A03;
    public final C273418w A04;
    public final C273418w A05;
    public final HashMap A06;
    public final C0K4 A07;
    public final FbUserSession A08;

    public C136996bR(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A08 = fbUserSession;
        this.A03 = abstractC90674Kz;
        this.A04 = C273318u.A00(67202);
        this.A05 = C273318u.A00(67370);
        this.A07 = AnonymousClass016.A01(new C186568qF(this, 41));
        this.A06 = new HashMap();
    }

    public static Iterator A00(C136996bR c136996bR, Object obj, C0MR c0mr, int i) {
        return C09O.A09(C09O.A05(new C29969E3k(i, obj, c136996bR), c0mr), c136996bR.A00).iterator();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b7 A[PHI: r4
      0x01b7: PHI (r4v7 boolean) = (r4v4 boolean), (r4v9 boolean) binds: [B:97:0x0194, B:93:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[Catch: all -> 0x01ff, TryCatch #8 {all -> 0x01ff, blocks: (B:3:0x0030, B:5:0x0034, B:42:0x00ae, B:44:0x00b6, B:39:0x00a4, B:90:0x016b, B:91:0x0171, B:45:0x00bc, B:47:0x00c2, B:49:0x00d4, B:50:0x00dc, B:52:0x00e0, B:71:0x0131, B:73:0x0139, B:88:0x0163, B:74:0x013f, B:76:0x0143, B:53:0x00ec, B:55:0x00f4, B:69:0x012a, B:70:0x012f, B:56:0x00f9, B:58:0x00ff, B:60:0x0103, B:61:0x0108, B:67:0x0122, B:64:0x010e, B:66:0x011f, B:82:0x015a, B:83:0x015d, B:85:0x015f, B:86:0x0161, B:6:0x0040, B:8:0x0048, B:22:0x007e, B:24:0x0082, B:26:0x0086, B:28:0x008c, B:29:0x0091, B:9:0x004d, B:11:0x0053, B:13:0x0057, B:14:0x005c, B:20:0x0076, B:17:0x0062, B:19:0x0073, B:33:0x0099, B:34:0x009c, B:36:0x009e, B:37:0x00a2), top: B:127:0x0030, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc A[Catch: all -> 0x01ff, TryCatch #8 {all -> 0x01ff, blocks: (B:3:0x0030, B:5:0x0034, B:42:0x00ae, B:44:0x00b6, B:39:0x00a4, B:90:0x016b, B:91:0x0171, B:45:0x00bc, B:47:0x00c2, B:49:0x00d4, B:50:0x00dc, B:52:0x00e0, B:71:0x0131, B:73:0x0139, B:88:0x0163, B:74:0x013f, B:76:0x0143, B:53:0x00ec, B:55:0x00f4, B:69:0x012a, B:70:0x012f, B:56:0x00f9, B:58:0x00ff, B:60:0x0103, B:61:0x0108, B:67:0x0122, B:64:0x010e, B:66:0x011f, B:82:0x015a, B:83:0x015d, B:85:0x015f, B:86:0x0161, B:6:0x0040, B:8:0x0048, B:22:0x007e, B:24:0x0082, B:26:0x0086, B:28:0x008c, B:29:0x0091, B:9:0x004d, B:11:0x0053, B:13:0x0057, B:14:0x005c, B:20:0x0076, B:17:0x0062, B:19:0x0073, B:33:0x0099, B:34:0x009c, B:36:0x009e, B:37:0x00a2), top: B:127:0x0030, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017c A[PHI: r4
      0x017c: PHI (r4v4 boolean) = (r4v1 boolean), (r4v9 boolean) binds: [B:95:0x0178, B:93:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, C179938d4 c179938d4, ThreadSummary threadSummary, boolean z) {
        Object obj;
        Object obj2;
        boolean z2;
        long j;
        long j2;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        C0M4 c0m4;
        int i;
        boolean zBooleanValue2;
        Boolean bool2;
        ThreadSummary threadSummary2;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 0);
        this.A01 = c179938d4;
        this.A02 = null;
        this.A06.clear();
        C179998dA c179998dA = ((C179988d9) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_actionbar_ComposerActionBarMaxButtonCountOverrideInterfaceSpec", "All", new Object[]{threadSummary})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c179998dA.A04;
        c1ye.A05("messaging.composer.actionbar.ComposerActionBarMaxButtonCountOverrideInterfaceSpec", "shouldIncreaseActionBarMaxButtonCount");
        try {
            if (c179998dA.A01 != null) {
                obj = c179998dA.A01;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                this.A00 = i;
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.publicchats.composer.managedchannelactionbarmaxbuttoncountoverride.ManagedChannelActionBarMaxButtonCountOverrideImplementation");
            try {
                try {
                    Boolean boolBZU = c179998dA.A02.BZU("com.facebook.messaging.publicchats.plugins.composer.PublicchatsComposerKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue2 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC180008dB.A00;
                        if (i3 != i2 || (bool2 = AbstractC180008dB.A01) == null) {
                            if (AbstractC180008dB.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.publicchats.composer.PublicchatsComposerKillSwitch");
                                try {
                                    try {
                                        AbstractC180008dB.A01 = true;
                                        AbstractC180008dB.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                }
                            }
                            zBooleanValue2 = AbstractC180008dB.A01.booleanValue();
                        } else {
                            zBooleanValue2 = bool2.booleanValue();
                        }
                    }
                    if (!zBooleanValue2 || (threadSummary2 = c179998dA.A03) == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A1J()) {
                        c179998dA.A01 = C1Y5.A03;
                    } else {
                        c179998dA.A01 = C1Y5.A02;
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, -1763805368);
                    }
                    obj = c179998dA.A01;
                    obj2 = C1Y5.A03;
                    if (obj == obj2) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.publicchats.composer.managedchannelactionbarmaxbuttoncountoverride.ManagedChannelActionBarMaxButtonCountOverrideImplementation", "shouldIncreaseActionBarMaxButtonCount");
                        z2 = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        if (z2) {
                            this.A05.A00.get();
                            if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36314889085789224L)) {
                                c0m4 = ((C84653wc) this.A04.A00.get()).A00.A00;
                            } else {
                                C84653wc c84653wc = (C84653wc) this.A04.A00.get();
                                if (!z) {
                                    boolean z3 = ((C137006bS) this.A07.getValue()).A03();
                                    if (!z2) {
                                        c0m4 = c84653wc.A00.A00;
                                        if (C18N.A1V(C1DO.A07, C1CO.A09(c0m4), 36314889085789224L)) {
                                        }
                                        i--;
                                    }
                                    i = ((C137896d5) c84653wc.A00.A00.get()).A01() ? 3 : 4;
                                    if (z3) {
                                        i--;
                                    }
                                }
                            }
                            i = 4;
                            if (((C137896d5) c0m4.get()).A01()) {
                                i = 3;
                            }
                            i--;
                        }
                    } else {
                        if (c179998dA.A00 == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.composer.actionbar.actionbarmaxbuttoncountoverride.ActionbarMaxButtonCountOverrideDefaultImplementation");
                            try {
                                try {
                                    Boolean boolBZU2 = c179998dA.A02.BZU("com.facebook.messaging.composer.plugins.actionbar.ComposerActionbarKillSwitch");
                                    if (boolBZU2 != null) {
                                        zBooleanValue = boolBZU2.booleanValue();
                                    } else {
                                        int i4 = C1Y5.A00;
                                        int i5 = AbstractC180018dC.A00;
                                        if (i5 != i4 || (bool = AbstractC180018dC.A01) == null) {
                                            if (AbstractC180018dC.A01 == null || i5 != i4) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A03("messaging.composer.actionbar.ComposerActionbarKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC180018dC.A01 = true;
                                                        AbstractC180018dC.A00 = i4;
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue = AbstractC180018dC.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    }
                                    if (zBooleanValue) {
                                        c179998dA.A00 = C1Y5.A02;
                                    } else {
                                        c179998dA.A00 = obj2;
                                    }
                                    long j4 = c1ye.A00;
                                    if (Systrace.A0F(j4)) {
                                        C0CT.A00(j4, -1763805368);
                                    }
                                } catch (Exception e3) {
                                    c179998dA.A00 = obj2;
                                    throw e3;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                            }
                        }
                        if (c179998dA.A00 != obj2) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.actionbar.actionbarmaxbuttoncountoverride.ActionbarMaxButtonCountOverrideDefaultImplementation", "shouldIncreaseActionBarMaxButtonCount");
                            z2 = false;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (z2) {
                            }
                        } else {
                            c1ye.A00();
                            z2 = false;
                            this.A05.A00.get();
                            if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36314889085789224L)) {
                            }
                            i = 4;
                            if (((C137896d5) c0m4.get()).A01()) {
                            }
                            i--;
                        }
                    }
                    this.A00 = i;
                    return;
                } catch (Exception e4) {
                    c179998dA.A01 = C1Y5.A03;
                    throw e4;
                }
            } catch (Throwable th) {
                th = th;
                j2 = c1ye.A00;
                if (!Systrace.A0F(j2)) {
                    throw th;
                }
            }
            C0CT.A00(j2, -1763805368);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
