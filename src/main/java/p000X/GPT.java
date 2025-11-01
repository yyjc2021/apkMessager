package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GPT {
    public final C273418w A00 = C273518x.A00(49204);

    public static final Intent A00(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        Intent intentA08 = AnonymousClass001.A08("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
        intentA08.putExtra("android.provider.extra.APP_PACKAGE", ((PackageItemInfo) applicationInfo).packageName);
        intentA08.putExtra("app_uid", applicationInfo.uid);
        return intentA08;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0093 A[Catch: Exception -> 0x009f, all -> 0x00a5, TRY_LEAVE, TryCatch #6 {all -> 0x00a5, blocks: (B:130:0x0036, B:132:0x003a, B:134:0x0040, B:148:0x0075, B:150:0x008e, B:151:0x0093, B:135:0x0045, B:137:0x004b, B:139:0x004f, B:140:0x0054, B:146:0x006d, B:143:0x005a, B:145:0x006a, B:155:0x009b, B:156:0x009e, B:158:0x00a0, B:159:0x00a4), top: B:239:0x002a, outer: #1, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00bc A[Catch: all -> 0x01c0, TRY_LEAVE, TryCatch #1 {all -> 0x01c0, blocks: (B:127:0x0025, B:129:0x002a, B:164:0x00b0, B:161:0x00a6, B:225:0x01ae, B:226:0x01b1, B:165:0x00b3, B:169:0x00bc, B:216:0x0191, B:218:0x0199, B:222:0x01a3, B:171:0x00ee, B:173:0x00f3, B:206:0x015e, B:203:0x0152, B:207:0x0161, B:211:0x0168, B:213:0x0188, B:174:0x00ff, B:176:0x0103, B:178:0x0109, B:192:0x013e, B:193:0x0143, B:179:0x010e, B:181:0x0114, B:183:0x0118, B:184:0x011d, B:190:0x0136, B:187:0x0123, B:189:0x0133, B:197:0x0149, B:198:0x014c, B:200:0x014e, B:201:0x0150, B:170:0x00c4, B:220:0x01a1, B:212:0x0170, B:130:0x0036, B:132:0x003a, B:134:0x0040, B:148:0x0075, B:150:0x008e, B:151:0x0093, B:135:0x0045, B:137:0x004b, B:139:0x004f, B:140:0x0054, B:146:0x006d, B:143:0x005a, B:145:0x006a, B:155:0x009b, B:156:0x009e, B:158:0x00a0, B:159:0x00a4), top: B:235:0x0025, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00ee A[Catch: all -> 0x01c0, TRY_ENTER, TryCatch #1 {all -> 0x01c0, blocks: (B:127:0x0025, B:129:0x002a, B:164:0x00b0, B:161:0x00a6, B:225:0x01ae, B:226:0x01b1, B:165:0x00b3, B:169:0x00bc, B:216:0x0191, B:218:0x0199, B:222:0x01a3, B:171:0x00ee, B:173:0x00f3, B:206:0x015e, B:203:0x0152, B:207:0x0161, B:211:0x0168, B:213:0x0188, B:174:0x00ff, B:176:0x0103, B:178:0x0109, B:192:0x013e, B:193:0x0143, B:179:0x010e, B:181:0x0114, B:183:0x0118, B:184:0x011d, B:190:0x0136, B:187:0x0123, B:189:0x0133, B:197:0x0149, B:198:0x014c, B:200:0x014e, B:201:0x0150, B:170:0x00c4, B:220:0x01a1, B:212:0x0170, B:130:0x0036, B:132:0x003a, B:134:0x0040, B:148:0x0075, B:150:0x008e, B:151:0x0093, B:135:0x0045, B:137:0x004b, B:139:0x004f, B:140:0x0054, B:146:0x006d, B:143:0x005a, B:145:0x006a, B:155:0x009b, B:156:0x009e, B:158:0x00a0, B:159:0x00a4), top: B:235:0x0025, inners: #2, #4, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        long j;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        int i;
        Object obj;
        Object obj2;
        boolean zA0F;
        boolean zBooleanValue2;
        Boolean bool2;
        Boolean boolBZU2;
        long j2;
        C24750yX.A0H(fbUserSession, 0, threadKey);
        Intent intentPutExtra = null;
        C33645Ft9 c33645Ft9 = (C33645Ft9) C1Y5.A00("com_facebook_messaging_bubbles_plugins_interfaces_threadviewintentcreator_BubblesThreadViewIntentCreatorInterfaceSpec", "All", new Object[]{fbUserSession, threadKey});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32768FbF c32768FbF = c33645Ft9.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32768FbF.A03;
        c1ye.A05("messaging.bubbles.threadviewintentcreator.BubblesThreadViewIntentCreatorInterfaceSpec", "createIntent");
        try {
            if (c32768FbF.A05 != null) {
                obj = c32768FbF.A05;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                c1ye.A00();
                Preconditions.checkNotNull(intentPutExtra, "Thread view bubble intent must not be null. Plugin impl for thread type %s should exist and return a not null intent", threadKey.A06);
                C24750yX.A0C(intentPutExtra);
                return intentPutExtra;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = c32768FbF.A03;
                c1ye.A02("messaging.msys.thread.bubbles.intent.threadviewintentcreator.StaxBubblesThreadViewIntentCreator");
                try {
                    C4H2 c4h2 = c32768FbF.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.thread.bubbles.plugins.intent.MsysThreadBubblesIntentKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        int i3 = FRY.A00;
                        if (i3 != i2 || (bool = FRY.A01) == null) {
                            if (FRY.A01 == null || i3 != i2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.msys.thread.bubbles.intent.MsysThreadBubblesIntentKillSwitch");
                                try {
                                    try {
                                        FRY.A01 = true;
                                        FRY.A00 = i2;
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FRY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey2 = c32768FbF.A02;
                        FbUserSession fbUserSession2 = c32768FbF.A00;
                        C24750yX.A0G(threadKey2, 0);
                        C24750yX.A0G(fbUserSession2, 1);
                        if (C126565xc.A00(threadKey2, (C126565xc) AbstractC272018e.A05(100098))) {
                            c32768FbF.A05 = C1Y5.A02;
                        } else {
                            c32768FbF.A05 = C1Y5.A03;
                        }
                        C18P.A17(c1ye);
                        obj = c32768FbF.A05;
                        obj2 = C1Y5.A03;
                        try {
                            try {
                                if (obj != obj2) {
                                    if (c32768FbF.A04 == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye = c32768FbF.A03;
                                        c1ye.A02("messaging.bubbles.threadviewintentcreator.fallback.FallbackBubblesThreadViewIntentCreator");
                                        try {
                                            try {
                                                C4H2 c4h22 = c32768FbF.A01;
                                                if (c4h22 == null || (boolBZU2 = c4h22.BZU("com.facebook.messaging.bubbles.plugins.threadviewintentcreator.BubblesThreadviewintentcreatorKillSwitch")) == null) {
                                                    int i4 = C1Y5.A00;
                                                    int i5 = FR0.A00;
                                                    if (i5 != i4 || (bool2 = FR0.A01) == null) {
                                                        if (FR0.A01 == null || i5 != i4) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A03("messaging.bubbles.threadviewintentcreator.BubblesThreadviewintentcreatorKillSwitch");
                                                            try {
                                                                try {
                                                                    FR0.A01 = true;
                                                                    FR0.A00 = i4;
                                                                } catch (Exception e2) {
                                                                    throw e2;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue2 = FR0.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue2 = bool2.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue2 = boolBZU2.booleanValue();
                                                }
                                                if (zBooleanValue2) {
                                                    c32768FbF.A04 = C1Y5.A02;
                                                } else {
                                                    c32768FbF.A04 = obj2;
                                                }
                                                C18P.A17(c1ye);
                                            } catch (Exception e3) {
                                                c32768FbF.A04 = obj2;
                                                throw e3;
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c32768FbF.A04 != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.bubbles.threadviewintentcreator.fallback.FallbackBubblesThreadViewIntentCreator", "createIntent");
                                        ThreadKey threadKey3 = c32768FbF.A02;
                                        C24750yX.A0G(threadKey3, 0);
                                        intentPutExtra = AnonymousClass001.A08("com.facebook.orca.THREAD_VIEW_BUBBLE").putExtra("thread_key_string", threadKey3.A0z());
                                        C24750yX.A0C(intentPutExtra);
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                } else {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.msys.thread.bubbles.intent.threadviewintentcreator.StaxBubblesThreadViewIntentCreator", "createIntent");
                                    ThreadKey threadKey4 = c32768FbF.A02;
                                    C24750yX.A0G(threadKey4, 0);
                                    intentPutExtra = AnonymousClass001.A08("com.facebook.orca.STAX_THREAD_VIEW_BUBBLE").putExtra("thread_key_string", threadKey4.A0z()).putExtra(C18M.A00(12), EnumC28021Bz.A0T.toString());
                                    C24750yX.A0C(intentPutExtra);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                c1ye.A00();
                                Preconditions.checkNotNull(intentPutExtra, "Thread view bubble intent must not be null. Plugin impl for thread type %s should exist and return a not null intent", threadKey.A06);
                                C24750yX.A0C(intentPutExtra);
                                return intentPutExtra;
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e4) {
                            throw e4;
                        }
                    }
                } catch (Exception e5) {
                    c32768FbF.A05 = C1Y5.A03;
                    throw e5;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }
}
