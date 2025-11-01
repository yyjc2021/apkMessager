package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.deleteitem.ThreadedRepliesTitleBarDeleteThreadMenuItemImpl;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.reporttoadmins.ReportToAdminsMenuImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.reporttofacebook.ReportToFacebookMenuImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRt {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadedRepliesTitleBarDeleteThreadMenuItemImpl A05;
    public ReportToAdminsMenuImplementation A06;
    public ReportToFacebookMenuImplementation A07;
    public ThreadSummary A08;
    public C1YE A09;
    public InterfaceC141096ir A0A;
    public InterfaceC36401HRb A0B;
    public Capabilities A0C;
    public int[] A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;

    /* JADX WARN: Removed duplicated region for block: B:66:0x0097 A[Catch: Exception -> 0x009c, all -> 0x00a2, TRY_LEAVE, TryCatch #1 {Exception -> 0x009c, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:57:0x0036, B:59:0x004d, B:61:0x0059, B:63:0x0068, B:65:0x0070, B:66:0x0097, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:78:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(TRt tRt) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (tRt.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRt.A09;
            c1ye.A02("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.deleteitem.ThreadedRepliesTitleBarDeleteThreadMenuItemImpl");
            try {
                try {
                    C4H2 c4h2 = tRt.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.CommunitymessagingThreadedrepliesTitlebaroptionsmenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58301T8o.A00 != i || (bool = AbstractC58301T8o.A01) == null) ? AbstractC58301T8o.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = tRt.A01;
                        ThreadSummary threadSummary = tRt.A08;
                        Capabilities capabilities = tRt.A0C;
                        FbUserSession fbUserSession = tRt.A03;
                        C24750yX.A0H(threadSummary, 1, capabilities);
                        C24750yX.A0G(fbUserSession, 3);
                        if (threadSummary.A0i.A1I()) {
                            C272118f.A01(67757);
                            if (C113005Rn.A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36320794665894732L) && capabilities.A00(74)) {
                                C0X0 c0x0 = tRt.A02;
                                InterfaceC141096ir interfaceC141096ir = tRt.A0A;
                                InterfaceC36401HRb interfaceC36401HRb = tRt.A0B;
                                C24750yX.A0G(context, 1);
                                AbstractC22361AkM.A0y(3, c0x0, interfaceC141096ir, interfaceC36401HRb);
                                ThreadedRepliesTitleBarDeleteThreadMenuItemImpl threadedRepliesTitleBarDeleteThreadMenuItemImpl = new ThreadedRepliesTitleBarDeleteThreadMenuItemImpl();
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A00 = context;
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A03 = threadSummary;
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A01 = c0x0;
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A04 = interfaceC141096ir;
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A05 = interfaceC36401HRb;
                                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A02 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                tRt.A05 = threadedRepliesTitleBarDeleteThreadMenuItemImpl;
                                tRt.A0E = C1Y5.A02;
                            } else {
                                tRt.A0E = C1Y5.A03;
                            }
                        }
                    }
                } catch (Exception e) {
                    tRt.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRt.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006d A[Catch: Exception -> 0x0072, all -> 0x0078, TRY_LEAVE, TryCatch #1 {Exception -> 0x0072, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0045, B:59:0x004d, B:61:0x0066, B:62:0x006d, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:74:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TRt tRt) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (tRt.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRt.A09;
            c1ye.A02("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.reporttoadmins.ReportToAdminsMenuImplementation");
            try {
                try {
                    C4H2 c4h2 = tRt.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.CommunitymessagingThreadedrepliesTitlebaroptionsmenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58301T8o.A00 != i || (bool = AbstractC58301T8o.A01) == null) ? AbstractC58301T8o.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = tRt.A08;
                        Capabilities capabilities = tRt.A0C;
                        AbstractC93754aD.A1N(threadSummary, capabilities, 1);
                        if (threadSummary.A0i.A1I() && capabilities.A00(88)) {
                            Context context = tRt.A01;
                            C0X0 c0x0 = tRt.A02;
                            FbUserSession fbUserSession = tRt.A03;
                            AbstractC165637oT.A11(1, context, c0x0, fbUserSession);
                            ReportToAdminsMenuImplementation reportToAdminsMenuImplementation = new ReportToAdminsMenuImplementation();
                            reportToAdminsMenuImplementation.A00 = context;
                            reportToAdminsMenuImplementation.A01 = c0x0;
                            reportToAdminsMenuImplementation.A03 = threadSummary;
                            reportToAdminsMenuImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tRt.A06 = reportToAdminsMenuImplementation;
                            tRt.A0F = C1Y5.A02;
                        } else {
                            tRt.A0F = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    tRt.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRt.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006d A[Catch: Exception -> 0x0072, all -> 0x0078, TRY_LEAVE, TryCatch #1 {Exception -> 0x0072, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0045, B:59:0x004d, B:61:0x0066, B:62:0x006d, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:74:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(TRt tRt) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (tRt.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRt.A09;
            c1ye.A02("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.reporttofacebook.ReportToFacebookMenuImplementation");
            try {
                try {
                    C4H2 c4h2 = tRt.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.CommunitymessagingThreadedrepliesTitlebaroptionsmenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58301T8o.A00 != i || (bool = AbstractC58301T8o.A01) == null) ? AbstractC58301T8o.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = tRt.A08;
                        Capabilities capabilities = tRt.A0C;
                        AbstractC93754aD.A1N(threadSummary, capabilities, 1);
                        if (threadSummary.A0i.A1I() && capabilities.A00(17)) {
                            Context context = tRt.A01;
                            C0X0 c0x0 = tRt.A02;
                            FbUserSession fbUserSession = tRt.A03;
                            AbstractC165637oT.A11(1, context, c0x0, fbUserSession);
                            ReportToFacebookMenuImplementation reportToFacebookMenuImplementation = new ReportToFacebookMenuImplementation();
                            reportToFacebookMenuImplementation.A00 = context;
                            reportToFacebookMenuImplementation.A01 = c0x0;
                            reportToFacebookMenuImplementation.A03 = threadSummary;
                            reportToFacebookMenuImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tRt.A07 = reportToFacebookMenuImplementation;
                            tRt.A0G = C1Y5.A02;
                        } else {
                            tRt.A0G = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    tRt.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRt.A0G != C1Y5.A03;
    }
}
