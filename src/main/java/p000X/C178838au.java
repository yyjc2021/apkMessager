package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.sharetostory.sharetostorybutton.ShareToStoryButtonDecoration;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178838au {
    public ShareToStoryButtonDecoration A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final C0X0 A05;
    public final FbUserSession A06;
    public final InterfaceC187048r6 A07;
    public final C181488gO A09;
    public final Context A0A;
    public final AbstractC90674Kz A0C;
    public final InterfaceC22117Afz A0D;
    public final C178368a2 A0E;
    public final C4H2 A0B = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A08 = C1YE.A01;

    public C178838au(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC22117Afz interfaceC22117Afz, C178368a2 c178368a2, C181488gO c181488gO) {
        this.A0A = context;
        this.A09 = c181488gO;
        this.A07 = interfaceC187048r6;
        this.A05 = c0x0;
        this.A0C = abstractC90674Kz;
        this.A0E = c178368a2;
        this.A0D = interfaceC22117Afz;
        this.A06 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081 A[Catch: Exception -> 0x0163, all -> 0x0169, TryCatch #2 {Exception -> 0x0163, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:20:0x0079, B:22:0x0081, B:24:0x008f, B:26:0x00a4, B:29:0x00b6, B:31:0x00bc, B:33:0x00c0, B:35:0x00c6, B:37:0x00db, B:39:0x00e1, B:45:0x00f0, B:47:0x00f6, B:49:0x00fa, B:51:0x00fe, B:54:0x0110, B:56:0x011a, B:58:0x011e, B:60:0x0122, B:62:0x0126, B:64:0x012c, B:66:0x0132, B:68:0x0138, B:70:0x0153, B:72:0x0160, B:44:0x00ed, B:41:0x00e5, B:19:0x0078, B:43:0x00eb, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:88:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6 A[Catch: Exception -> 0x0163, all -> 0x0169, TryCatch #2 {Exception -> 0x0163, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:20:0x0079, B:22:0x0081, B:24:0x008f, B:26:0x00a4, B:29:0x00b6, B:31:0x00bc, B:33:0x00c0, B:35:0x00c6, B:37:0x00db, B:39:0x00e1, B:45:0x00f0, B:47:0x00f6, B:49:0x00fa, B:51:0x00fe, B:54:0x0110, B:56:0x011a, B:58:0x011e, B:60:0x0122, B:62:0x0126, B:64:0x012c, B:66:0x0132, B:68:0x0138, B:70:0x0153, B:72:0x0160, B:44:0x00ed, B:41:0x00e5, B:19:0x0078, B:43:0x00eb, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:88:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb A[Catch: Exception -> 0x0163, all -> 0x0169, TryCatch #2 {Exception -> 0x0163, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:20:0x0079, B:22:0x0081, B:24:0x008f, B:26:0x00a4, B:29:0x00b6, B:31:0x00bc, B:33:0x00c0, B:35:0x00c6, B:37:0x00db, B:39:0x00e1, B:45:0x00f0, B:47:0x00f6, B:49:0x00fa, B:51:0x00fe, B:54:0x0110, B:56:0x011a, B:58:0x011e, B:60:0x0122, B:62:0x0126, B:64:0x012c, B:66:0x0132, B:68:0x0138, B:70:0x0153, B:72:0x0160, B:44:0x00ed, B:41:0x00e5, B:19:0x0078, B:43:0x00eb, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:88:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C178838au c178838au) {
        boolean zA00;
        Boolean bool;
        ThreadSummary threadSummary;
        if (c178838au.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178838au.A08;
            c1ye.A02("messaging.forward.forward.messagebutton.ForwardButtonMessageDecoration");
            try {
                try {
                    Boolean boolBZU = c178838au.A0B.BZU("com.facebook.messaging.forward.plugins.forward.MessageForwardKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178848av.A00 != i || (bool = AbstractC178848av.A01) == null) ? AbstractC178848av.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178838au.A0A;
                        C181488gO c181488gO = c178838au.A09;
                        C178368a2 c178368a2 = c178838au.A0E;
                        FbUserSession fbUserSession = c178838au.A06;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(c178368a2, 2);
                        C24750yX.A0G(fbUserSession, 3);
                        C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                        Integer num = C1C7.A00;
                        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68317);
                        C27801Bb c27801Bb = new C27801Bb(context, 68367);
                        if (!c34331dm.A03(fbUserSession, 45)) {
                            if (((C40851JVd) C272118f.A01(115407)).A00(fbUserSession)) {
                                C178388a4 c178388a4 = (C178388a4) c29931Lm.get();
                                boolean z = c178368a2.A03;
                                if (!c181488gO.A03()) {
                                    Message message = c181488gO.A03;
                                    C24750yX.A0B(message);
                                    if (((C82893st) c178388a4.A07.A00.get()).A04(message) || (C178858aw.A00((C178858aw) c178388a4.A04.A00.get(), message) && (z || C2A7.A01(message) != null || message.A09 != null || c181488gO.A01()))) {
                                        C178858aw c178858aw = (C178858aw) c178388a4.A04.A00.get();
                                        Message message2 = c181488gO.A03;
                                        C24750yX.A0B(message2);
                                        Object obj = (!C178858aw.A00(c178858aw, message2) || ((c181488gO.A03() || c181488gO.A02 != null) && c178388a4.A02(c181488gO)) || ((C2A7.A01(message2) != null && c181488gO.A0m && !c181488gO.A0a && C18N.A1X(C273418w.A09(c178388a4.A0A), 2342155145226097105L)) || !c181488gO.A04.A02("MESSAGE_FORWARD_ENABLED") || (((threadSummary = c181488gO.A05) != null && threadSummary.A2L) || ((message2.A0o != null && AbstractC182408iA.A07(message2)) || ((C2TH.A04(threadSummary) && !(C2TH.A07(threadSummary) && ((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c178388a4.A02.A00.get())).Ac4(36318990784871228L))) || ((C182088hX) c27801Bb.get()).A01(fbUserSession, c181488gO, null)))))) ? C1Y5.A03 : C1Y5.A02;
                                        c178838au.A02 = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178838au.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178838au.A02 != C1Y5.A03;
    }

    public static boolean A01(C178838au c178838au) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178838au.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178838au.A08;
            c1ye.A02("messaging.integrity.frx.reportonmediabubble.reportonmediabubble.ReportOnMediaBubbleDecoration");
            try {
                try {
                    Boolean boolBZU = c178838au.A0B.BZU("com.facebook.messaging.integrity.frx.plugins.reportonmediabubble.ReportOnMediaBubbleKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178868ax.A00;
                        if (i2 != i || (bool = AbstractC178868ax.A01) == null) {
                            if (AbstractC178868ax.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.integrity.frx.reportonmediabubble.ReportOnMediaBubbleKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(67131);
                                        AbstractC178868ax.A01 = false;
                                        AbstractC178868ax.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178868ax.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178838au.A09;
                        FbUserSession fbUserSession = c178838au.A06;
                        Context context = c178838au.A0A;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0H(fbUserSession, 1, context);
                        C199469bg c199469bg = (C199469bg) AbstractC272018e.A07(context, 66866);
                        Message message = c181488gO.A03;
                        if (message != null && message.A0V != null) {
                            ((C181278g2) AbstractC93754aD.A0m(c199469bg.A00, fbUserSession, 66539)).A00(message);
                        }
                    }
                    c178838au.A03 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c178838au.A03 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178838au.A03 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[Catch: Exception -> 0x0137, all -> 0x013d, TryCatch #3 {Exception -> 0x0137, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x005f, B:25:0x0063, B:28:0x006d, B:30:0x0089, B:36:0x0094, B:37:0x0096, B:40:0x009e, B:42:0x00a6, B:44:0x00b4, B:54:0x00d4, B:56:0x00e6, B:58:0x00fa, B:60:0x0102, B:46:0x00be, B:48:0x00c2, B:50:0x00c8, B:52:0x00ce, B:62:0x0111, B:65:0x0117, B:68:0x011d, B:70:0x012d, B:69:0x012b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:74:0x0133, B:75:0x0136), top: B:95:0x0013, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111 A[Catch: Exception -> 0x0137, all -> 0x013d, TRY_ENTER, TryCatch #3 {Exception -> 0x0137, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x005f, B:25:0x0063, B:28:0x006d, B:30:0x0089, B:36:0x0094, B:37:0x0096, B:40:0x009e, B:42:0x00a6, B:44:0x00b4, B:54:0x00d4, B:56:0x00e6, B:58:0x00fa, B:60:0x0102, B:46:0x00be, B:48:0x00c2, B:50:0x00c8, B:52:0x00ce, B:62:0x0111, B:65:0x0117, B:68:0x011d, B:70:0x012d, B:69:0x012b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:74:0x0133, B:75:0x0136), top: B:95:0x0013, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b A[Catch: Exception -> 0x0137, all -> 0x013d, TryCatch #3 {Exception -> 0x0137, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x005f, B:25:0x0063, B:28:0x006d, B:30:0x0089, B:36:0x0094, B:37:0x0096, B:40:0x009e, B:42:0x00a6, B:44:0x00b4, B:54:0x00d4, B:56:0x00e6, B:58:0x00fa, B:60:0x0102, B:46:0x00be, B:48:0x00c2, B:50:0x00c8, B:52:0x00ce, B:62:0x0111, B:65:0x0117, B:68:0x011d, B:70:0x012d, B:69:0x012b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:74:0x0133, B:75:0x0136), top: B:95:0x0013, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C178838au c178838au) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        boolean z;
        InterfaceC90164Io interfaceC90164IoA08;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        String str;
        String str2;
        Capabilities capabilities;
        if (c178838au.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178838au.A08;
            c1ye.A02("messaging.publicchats.sharetostory.sharetostorybutton.ShareToStoryButtonDecoration");
            try {
                try {
                    Boolean boolBZU = c178838au.A0B.BZU("com.facebook.messaging.publicchats.plugins.sharetostory.PublicchatsSharetostoryKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178878ay.A00;
                        if (i2 != i || (bool = AbstractC178878ay.A01) == null) {
                            if (AbstractC178878ay.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.publicchats.sharetostory.PublicchatsSharetostoryKillSwitch");
                                try {
                                    try {
                                        AbstractC178878ay.A01 = true;
                                        AbstractC178878ay.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC178878ay.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178838au.A09;
                        FbUserSession fbUserSession = c178838au.A06;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (threadSummary == null || (capabilities = threadSummary.A13) == null) {
                            z = false;
                            C4A5 c4a5A03 = C1CO.A03();
                            interfaceC90164IoA08 = C1CO.A08();
                            boolean zA1X = C18N.A1X(c4a5A03, 72342041132212385L);
                            if (C18N.A1X(interfaceC90164IoA08, 36318990789327722L)) {
                                boolean z2 = c181488gO.A0d;
                                boolean zA0l = ThreadKey.A0l(threadSummary != null ? threadSummary.A0i : null);
                                if (z || !zA0l) {
                                    obj = C1Y5.A03;
                                    c178838au.A04 = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                } else if (c181488gO.A00() != C2A9.A0N) {
                                    Message message = c181488gO.A03;
                                    C24750yX.A0B(message);
                                    ImmutableList immutableList = message.A18;
                                    boolean zA1X2 = false;
                                    if ((!AbstractC165607oQ.A1a(immutableList) && AbstractC93734aB.A0r(immutableList, 0).A0R == C5VO.A0G) || ((interfaceC22304AjR = message.A09) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c138736efAyI = c118265hNBG0.AyI()) != null && c138736efAyI.A0x() != null)) {
                                        try {
                                            str = C18N.A0D().getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
                                        } catch (Exception unused) {
                                        }
                                        if (str != null && (str2 = C18N.A1b(new C03L("\\.").A04(str, 2), 0)[0]) != null) {
                                            if (Integer.parseInt(str2) > 533) {
                                                zA1X2 = C18N.A1X(C1CO.A08(), 36318990789262185L);
                                                if (zA1X2) {
                                                    if ((c181488gO.A0i || zA1X) && (c181488gO.A0d || z2)) {
                                                        c178838au.A01 = new ShareToStoryButtonDecoration(c178838au.A0A, fbUserSession, c178838au.A07, c181488gO);
                                                        obj = C1Y5.A02;
                                                    }
                                                    c178838au.A04 = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    obj = C1Y5.A03;
                                    c178838au.A04 = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                }
                            }
                        } else {
                            z = true;
                            if (!capabilities.A00(223)) {
                            }
                            C4A5 c4a5A032 = C1CO.A03();
                            interfaceC90164IoA08 = C1CO.A08();
                            boolean zA1X3 = C18N.A1X(c4a5A032, 72342041132212385L);
                            if (C18N.A1X(interfaceC90164IoA08, 36318990789327722L)) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    c178838au.A04 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178838au.A04 != C1Y5.A03;
    }
}
