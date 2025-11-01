package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.plugins.quicksnaprefresh.InboxTrayMsgrQuicksnapLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.ainotes.TrayAiNotesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.closeconnections.TrayCloseConnectionsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.memories.TrayMemoriesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.montage.TrayMontageLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.noteprompts.TrayNotePromptsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.notes.TrayNotesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.presence.TrayPresenceLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.unreadreels.TrayUnreadReelsLoaderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1go */
/* loaded from: classes2.dex */
public final class C35901go {
    public InboxTrayMsgrQuicksnapLoaderImpl A00;
    public TrayAiNotesLoaderImpl A01;
    public TrayCloseConnectionsLoaderImpl A02;
    public TrayMemoriesLoaderImpl A03;
    public TrayMontageLoaderImpl A04;
    public TrayNotePromptsLoaderImpl A05;
    public TrayNotesLoaderImpl A06;
    public TrayPresenceLoaderImpl A07;
    public TrayUnreadReelsLoaderImpl A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public final FbUserSession A0I;
    public final C4H2 A0J = C1Y9.A02;
    public final C1YE A0K = C1YE.A01;
    public final Context A0L;

    public C35901go(FbUserSession fbUserSession, Context context) {
        this.A0L = context;
        this.A0I = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x004c, B:55:0x005a, B:54:0x0058, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c35901go.A0A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326399597894730L)) {
                            c35901go.A01 = new TrayAiNotesLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0A = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0A = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005a A[Catch: Exception -> 0x005f, all -> 0x0065, TryCatch #0 {Exception -> 0x005f, blocks: (B:44:0x0013, B:46:0x001b, B:54:0x0035, B:56:0x0048, B:58:0x004e, B:60:0x005c, B:59:0x005a, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:74:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c35901go.A0B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("CLOSECONNECTIONS");
                        if (boolA01 == null || boolA01.booleanValue()) {
                            c35901go.A02 = new TrayCloseConnectionsLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0B = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0B = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0085 A[Catch: Exception -> 0x008a, all -> 0x0090, TryCatch #1 {Exception -> 0x008a, blocks: (B:46:0x0013, B:48:0x001b, B:56:0x0035, B:58:0x004c, B:63:0x0079, B:65:0x0087, B:59:0x0051, B:61:0x0068, B:64:0x0085, B:49:0x0020, B:51:0x0026, B:53:0x002a, B:54:0x002f), top: B:79:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        boolean zAc4;
        if (c35901go.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.memories.TrayMemoriesLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        C24750yX.A0G(fbUserSession, 0);
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("MEMORIES");
                        if (boolA01 != null) {
                            zAc4 = boolA01.booleanValue();
                        } else {
                            AbstractC272018e.A05(67996);
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525539159089L)) {
                                zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525540142132L);
                            }
                            c35901go.A03 = new TrayMemoriesLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                            c35901go.A0C = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                        if (zAc4) {
                            c35901go.A03 = new TrayMemoriesLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0C = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0C = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0068 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:44:0x0013, B:46:0x001b, B:54:0x0035, B:56:0x0048, B:59:0x005c, B:61:0x006a, B:57:0x004d, B:60:0x0068, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:75:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c35901go.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.montage.TrayMontageLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("MONTAGE");
                        if (boolA01 != null ? boolA01.booleanValue() : ((C36251hR) C272118f.A01(98436)).A00()) {
                            c35901go.A04 = new TrayMontageLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0D = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0069 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:45:0x0013, B:47:0x001b, B:55:0x0035, B:57:0x004c, B:60:0x005d, B:62:0x006b, B:58:0x0051, B:61:0x0069, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:76:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        boolean zA03;
        if (c35901go.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.noteprompts.TrayNotePromptsLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        C24750yX.A0G(fbUserSession, 0);
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("NOTEPROMPTS");
                        if (boolA01 != null) {
                            zA03 = boolA01.booleanValue();
                        } else {
                            AbstractC272018e.A05(68418);
                            zA03 = C35791gc.A03(fbUserSession);
                        }
                        if (zA03) {
                            c35901go.A05 = new TrayNotePromptsLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0E = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0069 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:45:0x0013, B:47:0x001b, B:55:0x0035, B:57:0x004c, B:60:0x005d, B:62:0x006b, B:58:0x0051, B:61:0x0069, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:76:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        boolean zA04;
        if (c35901go.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.notes.TrayNotesLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        C24750yX.A0G(fbUserSession, 0);
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("NOTES");
                        if (boolA01 != null) {
                            zA04 = boolA01.booleanValue();
                        } else {
                            AbstractC272018e.A05(68418);
                            zA04 = C35791gc.A04(fbUserSession);
                        }
                        if (zA04) {
                            c35901go.A06 = new TrayNotesLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0F = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0F = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005a A[Catch: Exception -> 0x005f, all -> 0x0065, TryCatch #0 {Exception -> 0x005f, blocks: (B:44:0x0013, B:46:0x001b, B:54:0x0035, B:56:0x0048, B:58:0x004e, B:60:0x005c, B:59:0x005a, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:74:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c35901go.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.presence.TrayPresenceLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("ACTIVENOW");
                        if (boolA01 == null || boolA01.booleanValue()) {
                            c35901go.A07 = new TrayPresenceLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0G = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0075 A[Catch: Exception -> 0x007a, all -> 0x0080, TryCatch #1 {Exception -> 0x007a, blocks: (B:44:0x0013, B:46:0x001b, B:54:0x0035, B:56:0x004c, B:59:0x0069, B:61:0x0077, B:57:0x0051, B:60:0x0075, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:75:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C35901go c35901go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        boolean zAc4;
        if (c35901go.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35901go.A0K;
            c1ye.A02("messaging.tray.loader.unreadreels.TrayUnreadReelsLoaderImpl");
            try {
                try {
                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.tray.plugins.loader.TrayLoaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC35921gq.A00 != i || (bool = AbstractC35921gq.A01) == null) ? AbstractC35921gq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c35901go.A0I;
                        C24750yX.A0G(fbUserSession, 0);
                        Boolean boolA01 = ((C35931gr) C272118f.A01(68331)).A01("UNREADREELS");
                        if (boolA01 != null) {
                            zAc4 = boolA01.booleanValue();
                        } else {
                            C1C7.A02(null, fbUserSession, 67461);
                            zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341792024895185L);
                        }
                        if (zAc4) {
                            c35901go.A08 = new TrayUnreadReelsLoaderImpl(fbUserSession, c35901go.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c35901go.A0H = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c35901go.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35901go.A0H != C1Y5.A03;
    }
}
