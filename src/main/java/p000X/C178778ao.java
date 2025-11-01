package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.multireact.reactiondecoration.MultiReactPillDecoration;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.plugins.reactions.suggestion.CustomReactionSuggestionImplementation;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178778ao {
    public MultiReactPillDecoration A01;
    public CustomReactionSuggestionImplementation A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Context A06;
    public final C0X0 A07;
    public final FbUserSession A08;
    public final AbstractC90674Kz A09;
    public final InterfaceC187048r6 A0A;
    public final InterfaceC165037nE A0C;
    public final InterfaceC21989Adm A0D;
    public final C181488gO A0E;
    public final Capabilities A0F;
    public final C4H2 A0G = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0B = C1YE.A01;

    public C178778ao(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, InterfaceC21989Adm interfaceC21989Adm, C181488gO c181488gO, Capabilities capabilities) {
        this.A06 = context;
        this.A08 = fbUserSession;
        this.A0E = c181488gO;
        this.A0A = interfaceC187048r6;
        this.A07 = c0x0;
        this.A0C = interfaceC165037nE;
        this.A0D = interfaceC21989Adm;
        this.A09 = abstractC90674Kz;
        this.A0F = capabilities;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[Catch: Exception -> 0x0086, all -> 0x008c, TryCatch #0 {Exception -> 0x0086, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0052, B:19:0x0061, B:20:0x0069, B:25:0x0076, B:26:0x0083, B:24:0x0073, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:40:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C178778ao c178778ao) {
        boolean zA00;
        Boolean bool;
        Object obj;
        EnumC52332Tp enumC52332Tp;
        if (c178778ao.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178778ao.A0B;
            c1ye.A02("messaging.communitymessaging.multireact.reactiondecoration.MultiReactPillDecoration");
            try {
                try {
                    Boolean boolBZU = c178778ao.A0G.BZU("com.facebook.messaging.communitymessaging.plugins.multireact.CommunitymessagingMultireactKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178668ac.A00 != i || (bool = AbstractC178668ac.A01) == null) ? AbstractC178668ac.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178778ao.A0E;
                        Capabilities capabilities = c178778ao.A0F;
                        Context context = c178778ao.A06;
                        FbUserSession fbUserSession = c178778ao.A08;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(capabilities, 1);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c181488gO.A04.A02("reactionEnabled")) {
                            C272118f.A01(67853);
                            ThreadKey threadKey = c181488gO.A03.A0V;
                            ThreadSummary threadSummary = c181488gO.A05;
                            Boolean boolValueOf = null;
                            if (threadSummary != null) {
                                boolValueOf = Boolean.valueOf(threadSummary.A2W);
                                enumC52332Tp = threadSummary.A0U;
                            } else {
                                enumC52332Tp = null;
                            }
                            if (C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf)) {
                                c178778ao.A01 = new MultiReactPillDecoration(context, c178778ao.A07, fbUserSession, c178778ao.A0A, c181488gO, capabilities);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c178778ao.A03 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178778ao.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178778ao.A03 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #1 {Exception -> 0x0093, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x004e, B:17:0x0052, B:19:0x005c, B:20:0x005e, B:22:0x006e, B:24:0x0083, B:26:0x0089, B:29:0x0090, B:28:0x008e, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:43:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #1 {Exception -> 0x0093, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x004e, B:17:0x0052, B:19:0x005c, B:20:0x005e, B:22:0x006e, B:24:0x0083, B:26:0x0089, B:29:0x0090, B:28:0x008e, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:43:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C178778ao c178778ao) {
        boolean zBooleanValue;
        Object obj;
        long j;
        Boolean boolValueOf;
        EnumC52332Tp enumC52332Tp;
        Message message;
        if (c178778ao.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178778ao.A0B;
            c1ye.A02("messaging.reactions.reactions.messagepill.ReactionsPillDecoration");
            try {
                try {
                    Boolean boolBZU = c178778ao.A0G.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178778ao.A0E;
                        Capabilities capabilities = c178778ao.A0F;
                        FbUserSession fbUserSession = c178778ao.A08;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(capabilities, 1);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c181488gO.A04.A02("reactionEnabled")) {
                            ThreadSummary threadSummary = c181488gO.A05;
                            if (threadSummary != null) {
                                boolValueOf = Boolean.valueOf(threadSummary.A2W);
                                enumC52332Tp = threadSummary.A0U;
                                if (enumC52332Tp == null) {
                                }
                                C272118f.A01(67853);
                                message = c181488gO.A03;
                                if (C113245Sz.A00(enumC52332Tp, message.A0V, capabilities, boolValueOf)) {
                                    InterfaceC22243AiN interfaceC22243AiN = new C177528Vl(threadSummary, capabilities, message.A0l, message.A00().A01).A01;
                                    if (!interfaceC22243AiN.BaN() && !interfaceC22243AiN.BaM()) {
                                        obj = C1Y5.A02;
                                    }
                                    c178778ao.A04 = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                }
                            } else {
                                boolValueOf = null;
                            }
                            enumC52332Tp = EnumC52332Tp.A0E;
                            C272118f.A01(67853);
                            message = c181488gO.A03;
                            if (C113245Sz.A00(enumC52332Tp, message.A0V, capabilities, boolValueOf)) {
                            }
                        } else {
                            obj = C1Y5.A03;
                            c178778ao.A04 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178778ao.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178778ao.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b A[EDGE_INSN: B:101:0x011b->B:75:0x011b BREAK  A[LOOP:0: B:50:0x00cb->B:104:0x00cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[Catch: Exception -> 0x0131, all -> 0x0137, TryCatch #2 {Exception -> 0x0131, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0050, B:16:0x0052, B:21:0x005d, B:23:0x0061, B:25:0x0067, B:27:0x006b, B:29:0x006f, B:31:0x0073, B:33:0x0080, B:34:0x0088, B:36:0x008e, B:38:0x0094, B:40:0x009d, B:84:0x012e, B:41:0x00ac, B:43:0x00b3, B:45:0x00bb, B:47:0x00bf, B:49:0x00c5, B:50:0x00cb, B:52:0x00d1, B:54:0x00db, B:56:0x00e3, B:58:0x00e7, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:75:0x011b, B:77:0x0121, B:62:0x00f2, B:64:0x00f6, B:67:0x00fc, B:82:0x012b, B:83:0x012c, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:98:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1 A[Catch: Exception -> 0x0131, all -> 0x0137, TryCatch #2 {Exception -> 0x0131, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0050, B:16:0x0052, B:21:0x005d, B:23:0x0061, B:25:0x0067, B:27:0x006b, B:29:0x006f, B:31:0x0073, B:33:0x0080, B:34:0x0088, B:36:0x008e, B:38:0x0094, B:40:0x009d, B:84:0x012e, B:41:0x00ac, B:43:0x00b3, B:45:0x00bb, B:47:0x00bf, B:49:0x00c5, B:50:0x00cb, B:52:0x00d1, B:54:0x00db, B:56:0x00e3, B:58:0x00e7, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:75:0x011b, B:77:0x0121, B:62:0x00f2, B:64:0x00f6, B:67:0x00fc, B:82:0x012b, B:83:0x012c, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:98:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012c A[Catch: Exception -> 0x0131, all -> 0x0137, TryCatch #2 {Exception -> 0x0131, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0050, B:16:0x0052, B:21:0x005d, B:23:0x0061, B:25:0x0067, B:27:0x006b, B:29:0x006f, B:31:0x0073, B:33:0x0080, B:34:0x0088, B:36:0x008e, B:38:0x0094, B:40:0x009d, B:84:0x012e, B:41:0x00ac, B:43:0x00b3, B:45:0x00bb, B:47:0x00bf, B:49:0x00c5, B:50:0x00cb, B:52:0x00d1, B:54:0x00db, B:56:0x00e3, B:58:0x00e7, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:75:0x011b, B:77:0x0121, B:62:0x00f2, B:64:0x00f6, B:67:0x00fc, B:82:0x012b, B:83:0x012c, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:98:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C178778ao c178778ao) {
        boolean zBooleanValue;
        Object obj;
        long j;
        Boolean boolValueOf;
        String str;
        C4GG it;
        ThreadKey threadKey;
        if (c178778ao.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178778ao.A0B;
            c1ye.A02("messaging.reactions.reactions.suggestion.CustomReactionSuggestionImplementation");
            try {
                try {
                    Boolean boolBZU = c178778ao.A0G.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178778ao.A0E;
                        Capabilities capabilities = c178778ao.A0F;
                        FbUserSession fbUserSession = c178778ao.A08;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(capabilities, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918d = new C271918d(68582);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if ((ThreadKey.A0q(threadSummary != null ? threadSummary.A0i : null) || (threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A1L())) && c181488gO.A0d && c181488gO.A0e && !c181488gO.A0g) {
                            C272118f.A01(67853);
                            Message message = c181488gO.A03;
                            ThreadKey threadKey2 = message.A0V;
                            EnumC52332Tp enumC52332Tp = null;
                            if (threadSummary != null) {
                                boolValueOf = Boolean.valueOf(threadSummary.A2W);
                                enumC52332Tp = threadSummary.A0U;
                            } else {
                                boolValueOf = null;
                            }
                            if (C113245Sz.A00(enumC52332Tp, threadKey2, capabilities, boolValueOf)) {
                                obj = C1Y5.A03;
                                c178778ao.A05 = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } else if (c181488gO.A05()) {
                                c271918d.get();
                                if (!C189338vy.A00()) {
                                    SecretString secretString = c181488gO.A0A;
                                    if (secretString == null || !AbstractC29281Ij.A0A(secretString.A00)) {
                                        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
                                        if (secretString == null || (str = secretString.A00) == null) {
                                            str = "";
                                        }
                                        if (interfaceC77103i2.Bbp(str)) {
                                            if (c181488gO.A02 == null && !c181488gO.A03()) {
                                                ImmutableList immutableList = message.A10;
                                                it = immutableList.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    EnumC55002cn enumC55002cn = ((Attachment) it.next()).A04;
                                                    if (enumC55002cn != null && enumC55002cn.equals(EnumC55002cn.STICKER)) {
                                                        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                                                            Iterator<E> it2 = immutableList.iterator();
                                                            while (it2.hasNext()) {
                                                                if (AbstractC189818ws.A00(((Attachment) it2.next()).A0K)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!c181488gO.A05() || c181488gO.A01 != null) {
                                                }
                                                c178778ao.A05 = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            }
                                        }
                                    } else if (c181488gO.A02 == null) {
                                        ImmutableList immutableList2 = message.A10;
                                        it = immutableList2.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                            }
                                        }
                                        if (!c181488gO.A05()) {
                                        }
                                    }
                                }
                                c178778ao.A02 = new CustomReactionSuggestionImplementation(c178778ao.A07, fbUserSession, c178778ao.A0A, c181488gO, capabilities);
                                obj = C1Y5.A02;
                                c178778ao.A05 = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178778ao.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178778ao.A05 != C1Y5.A03;
    }
}
