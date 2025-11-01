package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.messages.plugins.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener;
import com.facebook.messaging.search.messages.plugins.threadviewopener.defaults.impl.DefaultThreadViewOpener;
import com.facebook.messaging.search.messages.plugins.threadviewopener.openmsys.inchatsearch.OpenInChatSearchThreadViewOpener;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GC0 {
    public C33669FtX A00;

    public static GC0 A00(Context context, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, ImmutableList immutableList, Long l, Long l2, String str, String str2, String str3) {
        C33669FtX c33669FtX = (C33669FtX) C1Y5.A00("com_facebook_messaging_search_messages_plugins_interfaces_threadviewopener_ThreadViewOpenerInterfaceSpec", "All", new Object[]{context, str, immutableList, threadKey, str2, str3, l, c62082rd, fbUserSession, l2});
        GC0 gc0 = new GC0();
        gc0.A00 = c33669FtX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gc0;
    }

    public void A01() {
        GJK gjk = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = gjk.A05;
        c1ye.A05("messaging.search.messages.threadviewopener.ThreadViewOpenerInterfaceSpec", "cancel");
        try {
            try {
                try {
                    if (!GJK.A00(gjk)) {
                        if (GJK.A01(gjk)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.search.messages.threadviewopener.openmsys.inchatsearch.OpenInChatSearchThreadViewOpener", "cancel");
                            gjk.A08.A07 = true;
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.search.messages.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener", "cancel");
                    gjk.A06.A06 = true;
                    C18P.A18(c1ye);
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0139 A[Catch: Exception -> 0x0292, all -> 0x0294, TryCatch #6 {Exception -> 0x0292, blocks: (B:124:0x0022, B:126:0x0033, B:128:0x004e, B:129:0x0068, B:131:0x006e, B:132:0x0072, B:133:0x0095, B:137:0x00cb, B:139:0x00d1, B:141:0x00eb, B:143:0x00fb, B:145:0x0109, B:147:0x011f, B:149:0x0125, B:151:0x012b, B:152:0x0139, B:153:0x0147, B:155:0x014d, B:156:0x0151, B:201:0x0223, B:202:0x023a, B:204:0x0240, B:205:0x0244), top: B:227:0x0018, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        long j;
        int i;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        long j2;
        GJK gjk = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = gjk.A05;
        c1ye2.A05("messaging.search.messages.threadviewopener.ThreadViewOpenerInterfaceSpec", "open");
        try {
            try {
                try {
                    if (GJK.A00(gjk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("messaging.search.messages.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener", "open");
                        InChatSearchThreadViewOpener inChatSearchThreadViewOpener = gjk.A06;
                        C273418w c273418wA0H = ECG.A0H();
                        C273418w c273418wA00 = C273518x.A00(67808);
                        Long l = inChatSearchThreadViewOpener.A04;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            C273418w.A0G(c273418wA0H);
                            FbUserSession fbUserSession = inChatSearchThreadViewOpener.A01;
                            boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72342685377307673L);
                            C273418w.A0G(c273418wA00);
                            if (zA1X) {
                                String str = inChatSearchThreadViewOpener.A05;
                                C144996pk.A00(new ThreadViewOpener(str, "InChatSearchThreadViewOpener"));
                                Context context = inChatSearchThreadViewOpener.A00;
                                ThreadKey threadKey = inChatSearchThreadViewOpener.A02;
                                ImmutableList immutableList = inChatSearchThreadViewOpener.A03;
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                                Iterator<E> it = immutableList.iterator();
                                while (it.hasNext()) {
                                    ECJ.A1G(arrayListA1R, it);
                                }
                                ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA1R);
                                C18Q.A0W(context, threadKey, str);
                                Intent intentPutExtra = GJS.A00(context, threadKey, arrayListA0v).putExtra("anchored_message_id", str).putExtra(C18M.A00(156), jLongValue);
                                C24750yX.A0C(intentPutExtra);
                                AbstractC10200Or.A09(context, intentPutExtra);
                            } else {
                                String str2 = inChatSearchThreadViewOpener.A05;
                                C24750yX.A0G(str2, 1);
                                C144996pk.A00(new MessagePkFetchStart(str2.hashCode()));
                                ((C41331rM) AbstractC272018e.A05(68036)).A0B(fbUserSession, inChatSearchThreadViewOpener.A02, new GnA(c273418wA00, inChatSearchThreadViewOpener, 0), str2, jLongValue);
                            }
                        }
                        j2 = c1ye2.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (GJK.A01(gjk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("messaging.search.messages.threadviewopener.openmsys.inchatsearch.OpenInChatSearchThreadViewOpener", "open");
                        OpenInChatSearchThreadViewOpener openInChatSearchThreadViewOpener = gjk.A08;
                        if (!openInChatSearchThreadViewOpener.A07) {
                            C272118f.A01(67808);
                            String str3 = openInChatSearchThreadViewOpener.A06;
                            C144996pk.A00(new ThreadViewOpener(str3, "OpenInChatSearchThreadViewOpener"));
                            ThreadKey threadKey2 = openInChatSearchThreadViewOpener.A03;
                            if (!threadKey2.A16() || AbstractC22357AkI.A0P(openInChatSearchThreadViewOpener.A02).A1T(C18O.A0g(threadKey2))) {
                                FbUserSession fbUserSession2 = openInChatSearchThreadViewOpener.A01;
                                Context context2 = openInChatSearchThreadViewOpener.A00;
                                ImmutableList immutableList2 = openInChatSearchThreadViewOpener.A04;
                                ArrayList arrayListA1R2 = AnonymousClass177.A1R(immutableList2);
                                Iterator<E> it2 = immutableList2.iterator();
                                while (it2.hasNext()) {
                                    ECJ.A1G(arrayListA1R2, it2);
                                }
                                ArrayList arrayListA0v2 = AnonymousClass001.A0v(arrayListA1R2);
                                C24750yX.A0I(fbUserSession2, context2);
                                C24750yX.A0G(str3, 3);
                                Intent intentPutExtra2 = GJS.A00(context2, threadKey2, arrayListA0v2).putExtra("anchored_message_id", str3);
                                C24750yX.A0C(intentPutExtra2);
                                AbstractC10200Or.A09(context2, intentPutExtra2);
                            } else {
                                C34781ei c34781eiA0P = AbstractC22357AkI.A0P(openInChatSearchThreadViewOpener.A02);
                                FbUserSession fbUserSession3 = openInChatSearchThreadViewOpener.A01;
                                Long l2 = openInChatSearchThreadViewOpener.A05;
                                boolean zA1S = AnonymousClass001.A1S(l2);
                                C24750yX.A0G(fbUserSession3, 0);
                                C1BN.A0A();
                                if (C18N.A1X(C1CO.A08(), 36325471886268950L) && c34781eiA0P.A1M(fbUserSession3, threadKey2, zA1S)) {
                                    C22367AkT c22367AkTA0G = C18O.A0G();
                                    if (c22367AkTA0G != null) {
                                        c22367AkTA0G.A0I(openInChatSearchThreadViewOpener.A00, C2ON.A0W, fbUserSession3, threadKey2, l2, EnumC28021Bz.A2n.toString(), false);
                                    }
                                }
                            }
                        }
                        j2 = c1ye2.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (gjk.A0C == null) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye = gjk.A05;
                                c1ye.A02("messaging.search.messages.threadviewopener.defaults.impl.DefaultThreadViewOpener");
                                try {
                                    C4H2 c4h2 = gjk.A03;
                                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.search.messages.plugins.threadviewopener.defaults.SearchMessagesThreadviewopenerDefaultsKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = AbstractC32624FRw.A00;
                                        if (i3 != i2 || (bool = AbstractC32624FRw.A01) == null) {
                                            if (AbstractC32624FRw.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.search.messages.threadviewopener.defaults.SearchMessagesThreadviewopenerDefaultsKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC32624FRw.A01 = true;
                                                        AbstractC32624FRw.A00 = i2;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            }
                                            zBooleanValue = AbstractC32624FRw.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession4 = gjk.A01;
                                        Context context3 = gjk.A00;
                                        ImmutableList immutableList3 = gjk.A09;
                                        ThreadKey threadKey3 = gjk.A04;
                                        String str4 = gjk.A0D;
                                        String str5 = gjk.A0E;
                                        C24750yX.A0G(fbUserSession4, 1);
                                        AbstractC22363AkO.A1V(context3, immutableList3, threadKey3, str4, str5);
                                        DefaultThreadViewOpener defaultThreadViewOpener = new DefaultThreadViewOpener();
                                        defaultThreadViewOpener.A01 = fbUserSession4;
                                        defaultThreadViewOpener.A00 = context3;
                                        defaultThreadViewOpener.A03 = immutableList3;
                                        defaultThreadViewOpener.A02 = threadKey3;
                                        defaultThreadViewOpener.A04 = str4;
                                        defaultThreadViewOpener.A05 = str5;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        gjk.A07 = defaultThreadViewOpener;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    gjk.A0C = obj;
                                    C18P.A17(c1ye);
                                } catch (Exception e2) {
                                    gjk.A0C = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (gjk.A0C != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.search.messages.threadviewopener.defaults.impl.DefaultThreadViewOpener", "open");
                            DefaultThreadViewOpener defaultThreadViewOpener2 = gjk.A07;
                            C1289265n c1289265n = (C1289265n) AbstractC165627oS.A12(defaultThreadViewOpener2.A00, 68269);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            C4GG c4ggA0e = C18N.A0e(defaultThreadViewOpener2.A03);
                            while (c4ggA0e.hasNext()) {
                                ECJ.A1C(builder, c4ggA0e);
                            }
                            C272118f.A01(67808);
                            String str6 = defaultThreadViewOpener2.A04;
                            C144996pk.A00(new ThreadViewOpener(str6, "DefaultThreadViewOpener"));
                            ThreadKey threadKey4 = defaultThreadViewOpener2.A02;
                            String str7 = defaultThreadViewOpener2.A05;
                            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1V;
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            ImmutableList immutableListBuild = builder.build();
                            c1289265n.A05(threadKey4, new MessageDeepLinkInfo(immutableListBuild, null, str6, "", ECJ.A0m(immutableListBuild, "highlightRanges", hashSetA0x, hashSetA0x), 1L, -1L, false), enumC28021Bz, str7);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
            }
        } finally {
            c1ye2.A00();
        }
    }
}
