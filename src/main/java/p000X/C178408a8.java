package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8a8 */
/* loaded from: classes5.dex */
public final class C178408a8 {
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Context A06;
    public final FbUserSession A07;
    public final AbstractC90674Kz A08;
    public final InterfaceC187048r6 A09;
    public final C181488gO A0B;
    public final C4H2 A0C = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0A = C1YE.A01;

    public C178408a8(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        this.A06 = context;
        this.A08 = abstractC90674Kz;
        this.A09 = interfaceC187048r6;
        this.A0B = c181488gO;
        this.A07 = fbUserSession;
    }

    public static int A00(C178408a8 c178408a8) {
        int i = c178408a8.A00;
        if (i == -1) {
            i = A02(c178408a8) ? 1 : 0;
            if (A03(c178408a8)) {
                i++;
            }
            if (A04(c178408a8)) {
                i++;
            }
            if (A01(c178408a8)) {
                i++;
            }
            if (A05(c178408a8)) {
                i++;
            }
            c178408a8.A00 = i;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0034 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:43:0x0013, B:45:0x001b, B:53:0x0037, B:55:0x0057, B:57:0x0061, B:58:0x0063, B:52:0x0034, B:46:0x0020, B:48:0x0028, B:49:0x002d), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C178408a8 c178408a8) {
        boolean zBooleanValue;
        if (c178408a8.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A02("messaging.pinnedmessages.production.textbubblecomponent.PinnedMessagesListSelfTextBubble");
            try {
                try {
                    Boolean boolBZU = c178408a8.A0C.BZU("com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C8YY.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178408a8.A0B;
                        FbUserSession fbUserSession = c178408a8.A07;
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C183868ky c183868ky = (C183868ky) C1C7.A02(null, fbUserSession, 115408);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        Object obj = (c183868ky.A07(message) || !c181488gO.A04.A02("isUsedInPinnedMessagesV2ListRendering")) ? C1Y5.A03 : C1Y5.A02;
                        c178408a8.A01 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178408a8.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178408a8.A01 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0054 A[Catch: Exception -> 0x0068, all -> 0x006e, TryCatch #1 {Exception -> 0x0068, blocks: (B:51:0x0013, B:53:0x001b, B:61:0x0035, B:64:0x0048, B:70:0x0057, B:72:0x0063, B:73:0x0065, B:68:0x0053, B:69:0x0054, B:54:0x0020, B:56:0x0026, B:58:0x002a, B:59:0x002f), top: B:89:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C178408a8 c178408a8) {
        boolean zA00;
        Boolean bool;
        if (c178408a8.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A02("messaging.powerups.celebration.bubble.CelebrationTextBubble");
            try {
                try {
                    Boolean boolBZU = c178408a8.A0C.BZU("com.facebook.messaging.powerups.plugins.celebration.PowerupsCelebrationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136216a3.A00 != i || (bool = AbstractC136216a3.A01) == null) ? AbstractC136216a3.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178408a8.A0B;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message != null) {
                            C272118f.A01(68077);
                            if (C8aP.A00(c181488gO) != null) {
                                C272118f.A01(68076);
                                Object obj = message.A0B().A00() == EnumC113145Sj.A0B ? C1Y5.A02 : C1Y5.A03;
                                c178408a8.A02 = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178408a8.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178408a8.A02 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0048 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #1 {Exception -> 0x0056, blocks: (B:48:0x0013, B:50:0x001b, B:58:0x0035, B:64:0x004b, B:66:0x0051, B:67:0x0053, B:62:0x0047, B:63:0x0048, B:51:0x0020, B:53:0x0026, B:55:0x002a, B:56:0x002f), top: B:83:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C178408a8 c178408a8) {
        boolean zA00;
        Boolean bool;
        if (c178408a8.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A02("messaging.powerups.fire.bubble.FirePowerUpTextBubble");
            try {
                try {
                    Boolean boolBZU = c178408a8.A0C.BZU("com.facebook.messaging.powerups.plugins.fire.PowerupsFireKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181558gX.A00 != i || (bool = AbstractC181558gX.A01) == null) ? AbstractC181558gX.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178408a8.A0B;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message != null) {
                            C272118f.A01(68075);
                            Object obj = C8YL.A00(message) ? C1Y5.A02 : C1Y5.A03;
                            c178408a8.A03 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178408a8.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178408a8.A03 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0048 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #1 {Exception -> 0x0056, blocks: (B:48:0x0013, B:50:0x001b, B:58:0x0035, B:64:0x004b, B:66:0x0051, B:67:0x0053, B:62:0x0047, B:63:0x0048, B:51:0x0020, B:53:0x0026, B:55:0x002a, B:56:0x002f), top: B:83:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C178408a8 c178408a8) {
        boolean zA00;
        Boolean bool;
        if (c178408a8.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A02("messaging.powerups.giftbox.bubble.GiftBoxTextBubble");
            try {
                try {
                    Boolean boolBZU = c178408a8.A0C.BZU("com.facebook.messaging.powerups.plugins.giftbox.PowerupsGiftboxKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136236a5.A00 != i || (bool = AbstractC136236a5.A01) == null) ? AbstractC136236a5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178408a8.A0B;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message != null) {
                            C272118f.A01(68074);
                            Object obj = C8YM.A00(message) ? C1Y5.A02 : C1Y5.A03;
                            c178408a8.A04 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178408a8.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178408a8.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0053, B:58:0x0055, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C178408a8 c178408a8) {
        boolean zA00;
        Boolean bool;
        if (c178408a8.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A02("messaging.powerupsavatar.common.textbubble.AvatarPowerUpTextBubble");
            try {
                try {
                    Boolean boolBZU = c178408a8.A0C.BZU("com.facebook.messaging.powerupsavatar.plugins.common.CommonAvatarPowerUpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6X5.A00 != i || (bool = C6X5.A01) == null) ? C6X5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178408a8.A0B;
                        C24750yX.A0G(c181488gO, 0);
                        C8YO c8yo = (C8YO) C272118f.A01(68071);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        Object obj = c8yo.A01(message) ? C1Y5.A02 : C1Y5.A03;
                        c178408a8.A05 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178408a8.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178408a8.A05 != C1Y5.A03;
    }
}
