package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockfacebooknative.BlockUserOnFacebookNativeRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockmessagesandcalls.BlockMessagesAndCallsRowImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.learnmore.LearnMoreRowImplementation;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GT1 {
    public int A00;
    public Context A01;
    public Resources A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadSummary A05;
    public C1YE A06;
    public FNA A07;
    public BlockUserOnFacebookNativeRowImplementation A08;
    public BlockMessagesAndCallsRowImplementation A09;
    public LearnMoreRowImplementation A0A;
    public User A0B;
    public ImmutableMap A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(GT1 gt1) {
        int i = gt1.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A05(gt1) ? 1 : 0);
            int i3 = A1N;
            if (A03(gt1)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02(gt1)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A04(gt1)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A01(gt1)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A08(gt1)) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A07(gt1)) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A06(gt1)) {
                i9 = i8 + 1;
            }
            gt1.A00 = i9;
            i2 = i9;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002b A[Catch: Exception -> 0x007e, all -> 0x0084, TryCatch #0 {Exception -> 0x007e, blocks: (B:38:0x0015, B:40:0x0019, B:42:0x001f, B:47:0x002e, B:49:0x004a, B:50:0x007b, B:46:0x002b, B:43:0x0024), top: B:62:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(GT1 gt1) {
        Object obj;
        Boolean boolBZU;
        if (gt1.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockfacebooknative.BlockUserOnFacebookNativeRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = gt1.A01;
                        User user = gt1.A0B;
                        FbUserSession fbUserSession = gt1.A03;
                        AbstractC93754aD.A1N(context, user, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        if (((Fh6) AbstractC272018e.A07(context, 100127)).A00(fbUserSession, user)) {
                            Resources resources = gt1.A02;
                            FNA fna = gt1.A07;
                            ImmutableMap immutableMap = gt1.A0C;
                            AbstractC22361AkM.A0y(2, resources, fna, immutableMap);
                            BlockUserOnFacebookNativeRowImplementation blockUserOnFacebookNativeRowImplementation = new BlockUserOnFacebookNativeRowImplementation();
                            blockUserOnFacebookNativeRowImplementation.A00 = resources;
                            blockUserOnFacebookNativeRowImplementation.A05 = user;
                            blockUserOnFacebookNativeRowImplementation.A04 = fna;
                            blockUserOnFacebookNativeRowImplementation.A06 = immutableMap;
                            blockUserOnFacebookNativeRowImplementation.A01 = fbUserSession;
                            blockUserOnFacebookNativeRowImplementation.A03 = C273518x.A00(99183);
                            blockUserOnFacebookNativeRowImplementation.A02 = C273318u.A00(99152);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt1.A08 = blockUserOnFacebookNativeRowImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        gt1.A0D = obj;
                    }
                } catch (Exception e) {
                    gt1.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002b A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:41:0x0015, B:43:0x0019, B:45:0x001f, B:50:0x002e, B:52:0x0053, B:54:0x005f, B:56:0x0065, B:57:0x0067, B:49:0x002b, B:46:0x0024), top: B:69:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(GT1 gt1) {
        Boolean boolBZU;
        if (gt1.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockiguser.BlockIGUserOnMessengerRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = gt1.A01;
                        User user = gt1.A0B;
                        FbUserSession fbUserSession = gt1.A03;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(user, 1, fbUserSession);
                        Object obj = (((AnonymousClass497) C272118f.A01(65648)).Aa9() == C0RG.A00 && ((Fh6) AbstractC22352AkD.A0J(context, 100127).get()).A01(fbUserSession, user) && user.A0C()) ? C1Y5.A02 : C1Y5.A03;
                        gt1.A0E = obj;
                    }
                } catch (Exception e) {
                    gt1.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0074 A[Catch: Exception -> 0x009c, all -> 0x00a2, TryCatch #1 {Exception -> 0x009c, blocks: (B:56:0x0015, B:58:0x0019, B:60:0x001f, B:63:0x002a, B:65:0x0048, B:67:0x004e, B:69:0x0052, B:72:0x005b, B:74:0x0061, B:76:0x0067, B:82:0x0070, B:86:0x0079, B:85:0x0076, B:81:0x006f, B:84:0x0074, B:61:0x0024), top: B:98:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(GT1 gt1) {
        Object obj;
        Boolean boolBZU;
        if (gt1.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockmessagesandcalls.BlockMessagesAndCallsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = gt1.A01;
                        User user = gt1.A0B;
                        ThreadSummary threadSummary = gt1.A05;
                        FbUserSession fbUserSession = gt1.A03;
                        AbstractC22360AkL.A0x(0, 1, context, user, fbUserSession);
                        if (!((Fh6) AbstractC272018e.A07(context, 100127)).A01(fbUserSession, user) || user.A0D() || user.A1e || user.A0C()) {
                            obj = C1Y5.A03;
                            gt1.A0F = obj;
                        } else {
                            C272118f.A01(99183);
                            if ((C182508iO.A00(fbUserSession) || AbstractC93764aE.A1G() || user.A05) && (threadSummary == null || threadSummary.A0l == null)) {
                                Resources resources = gt1.A02;
                                FNA fna = gt1.A07;
                                ImmutableMap immutableMap = gt1.A0C;
                                AbstractC22361AkM.A0y(2, resources, fna, immutableMap);
                                BlockMessagesAndCallsRowImplementation blockMessagesAndCallsRowImplementation = new BlockMessagesAndCallsRowImplementation();
                                blockMessagesAndCallsRowImplementation.A00 = context;
                                blockMessagesAndCallsRowImplementation.A01 = resources;
                                blockMessagesAndCallsRowImplementation.A04 = user;
                                blockMessagesAndCallsRowImplementation.A03 = fna;
                                blockMessagesAndCallsRowImplementation.A05 = immutableMap;
                                blockMessagesAndCallsRowImplementation.A02 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gt1.A09 = blockMessagesAndCallsRowImplementation;
                                obj = C1Y5.A02;
                            }
                            gt1.A0F = obj;
                        }
                    }
                } catch (Exception e) {
                    gt1.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002b A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:38:0x0015, B:40:0x0019, B:42:0x001f, B:47:0x002e, B:49:0x003a, B:50:0x003c, B:46:0x002b, B:43:0x0024), top: B:62:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(GT1 gt1) {
        Boolean boolBZU;
        if (gt1.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockpage.BlockPageOnMessengerRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        User user = gt1.A0B;
                        C24750yX.A0G(user, 0);
                        Object obj = user.A0D() ? C1Y5.A02 : C1Y5.A03;
                        gt1.A0G = obj;
                    }
                } catch (Exception e) {
                    gt1.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x006a A[Catch: Exception -> 0x007c, all -> 0x0082, TryCatch #2 {Exception -> 0x007c, blocks: (B:56:0x0015, B:58:0x0019, B:60:0x001f, B:63:0x002a, B:65:0x0048, B:67:0x004e, B:69:0x0052, B:72:0x005b, B:78:0x0066, B:82:0x006f, B:84:0x0075, B:86:0x0079, B:81:0x006c, B:77:0x0065, B:80:0x006a, B:61:0x0024), top: B:98:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(GT1 gt1) {
        Object obj;
        Boolean boolBZU;
        if (gt1.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockuser.BlockUserOnMessengerRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = gt1.A01;
                        User user = gt1.A0B;
                        ThreadSummary threadSummary = gt1.A05;
                        FbUserSession fbUserSession = gt1.A03;
                        AbstractC22360AkL.A0x(0, 1, context, user, fbUserSession);
                        if (!((Fh6) AbstractC272018e.A07(context, 100127)).A01(fbUserSession, user) || user.A0D() || user.A1e || user.A0C()) {
                            obj = C1Y5.A03;
                            gt1.A0H = obj;
                        } else {
                            C272118f.A01(99183);
                            if (!C182508iO.A00(fbUserSession) && ((threadSummary == null || threadSummary.A0l == null) && !AbstractC93764aE.A1G() && !user.A05)) {
                                obj = C1Y5.A02;
                            }
                            gt1.A0H = obj;
                        }
                    }
                } catch (Exception e) {
                    gt1.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:40:0x0015, B:42:0x0019, B:44:0x001f, B:47:0x002a, B:49:0x003b, B:51:0x0044, B:53:0x0053, B:55:0x005a, B:54:0x0058, B:45:0x0024), top: B:67:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(GT1 gt1) {
        Object obj;
        Boolean boolBZU;
        if (gt1.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.learnmore.LearnMoreRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt1.A05;
                        FbUserSession fbUserSession = gt1.A03;
                        C24750yX.A0G(fbUserSession, 3);
                        C271918d c271918dA00 = C271918d.A00(49370);
                        if (threadSummary != null) {
                            c271918dA00.get();
                            if (C137956dC.A00(fbUserSession, threadSummary)) {
                                obj = C1Y5.A03;
                            }
                            gt1.A0I = obj;
                        }
                        Resources resources = gt1.A02;
                        C24750yX.A0G(resources, 1);
                        LearnMoreRowImplementation learnMoreRowImplementation = new LearnMoreRowImplementation();
                        learnMoreRowImplementation.A00 = resources;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt1.A0A = learnMoreRowImplementation;
                        obj = C1Y5.A02;
                        gt1.A0I = obj;
                    }
                } catch (Exception e) {
                    gt1.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:39:0x0015, B:41:0x0019, B:43:0x001f, B:48:0x002e, B:50:0x003f, B:52:0x0048, B:53:0x004a, B:47:0x002b, B:44:0x0024), top: B:65:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(GT1 gt1) {
        Boolean boolBZU;
        if (gt1.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.pagebanuser.PageBanUserRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt1.A05;
                        FbUserSession fbUserSession = gt1.A03;
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918dA00 = C271918d.A00(49370);
                        if (threadSummary != null) {
                            c271918dA00.get();
                            Object obj = C137956dC.A00(fbUserSession, threadSummary) ? C1Y5.A02 : C1Y5.A03;
                            gt1.A0J = obj;
                        }
                    }
                } catch (Exception e) {
                    gt1.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002b A[Catch: Exception -> 0x005c, all -> 0x0062, TryCatch #1 {Exception -> 0x005c, blocks: (B:41:0x0015, B:43:0x0019, B:45:0x001f, B:50:0x002e, B:52:0x003f, B:54:0x0048, B:56:0x0057, B:57:0x0059, B:49:0x002b, B:46:0x0024), top: B:69:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(GT1 gt1) {
        Boolean boolBZU;
        if (gt1.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt1.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.pageblockusermessagesandcalls.PageBlockUserMessagesAndCallsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = gt1.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt1.A05;
                        FbUserSession fbUserSession = gt1.A03;
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918dA00 = C271918d.A00(49370);
                        if (threadSummary != null) {
                            c271918dA00.get();
                            Object obj = (!C137956dC.A00(fbUserSession, threadSummary) || C18N.A1X(C1CO.A08(), 36325209891952837L)) ? C1Y5.A03 : C1Y5.A02;
                            gt1.A0K = obj;
                        }
                    }
                } catch (Exception e) {
                    gt1.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt1.A0K != C1Y5.A03;
    }
}
