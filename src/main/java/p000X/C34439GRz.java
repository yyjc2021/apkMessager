package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.threadsettingsentrypoint.UgcCreationThreadSettingsActionButtonHeaderImplementation;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.editcommunitybutton.CommunityMessagingEditCommunityButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.actionbuttonheader.CommunityMessagingActionButtonHeaderImplementation;
import com.facebook.messaging.cutover.plugins.threadsettingse2eeactionbutton.E2EEPrivacyDisclosureThreadSettingsButtonImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GRz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34439GRz {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public UgcCreationThreadSettingsActionButtonHeaderImplementation A05;
    public CommunityMessagingEditCommunityButtonImplementation A06;
    public CommunityMessagingActionButtonHeaderImplementation A07;
    public E2EEPrivacyDisclosureThreadSettingsButtonImpl A08;
    public ThreadKey A09;
    public ThreadSummary A0A;
    public C1YE A0B;
    public User A0C;
    public Capabilities A0D;
    public C33901cz A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(C34439GRz c34439GRz) {
        int i = c34439GRz.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04(c34439GRz) ? 1 : 0);
            int i3 = A1N;
            if (A03(c34439GRz)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02(c34439GRz)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01(c34439GRz)) {
                i5 = i4 + 1;
            }
            c34439GRz.A00 = i5;
            i2 = i5;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089 A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #2 {Exception -> 0x0093, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:20:0x005a, B:22:0x005e, B:25:0x0068, B:27:0x0070, B:32:0x008c, B:33:0x0090, B:30:0x0088, B:31:0x0089, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:47:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C34439GRz c34439GRz) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34439GRz.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34439GRz.A0B;
            String strA00 = AbstractC165597oP.A00(155);
            c1ye.A02("messaging.aibot.botpicker.ugcbot.creation.threadsettingsentrypoint.UgcCreationThreadSettingsActionButtonHeaderImplementation");
            try {
                try {
                    C4H2 c4h2 = c34439GRz.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33562Frg.A00 != i || (bool = AbstractC33562Frg.A01) == null) ? AbstractC33562Frg.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34439GRz.A03;
                        Capabilities capabilities = c34439GRz.A0D;
                        C33901cz c33901cz = c34439GRz.A0E;
                        Context context = c34439GRz.A01;
                        AbstractC93764aE.A0j(1, capabilities, c33901cz, context);
                        C5TO c5to = (C5TO) c33901cz.A01(C5TO.class);
                        if ((capabilities.A00(252) || (c5to != null && c5to.A0A)) && !AbstractC31971Xk.A00(context)) {
                            if (((C34781ei) C272118f.A01(67762)).A0v()) {
                                ThreadKey threadKey = c34439GRz.A09;
                                C24750yX.A0G(fbUserSession, 4);
                                UgcCreationThreadSettingsActionButtonHeaderImplementation ugcCreationThreadSettingsActionButtonHeaderImplementation = new UgcCreationThreadSettingsActionButtonHeaderImplementation();
                                ugcCreationThreadSettingsActionButtonHeaderImplementation.A00 = context;
                                ugcCreationThreadSettingsActionButtonHeaderImplementation.A03 = c33901cz;
                                ugcCreationThreadSettingsActionButtonHeaderImplementation.A02 = threadKey;
                                ugcCreationThreadSettingsActionButtonHeaderImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c34439GRz.A05 = ugcCreationThreadSettingsActionButtonHeaderImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c34439GRz.A0F = obj;
                        }
                    }
                } catch (Exception e) {
                    c34439GRz.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34439GRz.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003e, B:18:0x0042, B:20:0x004c, B:22:0x005a, B:23:0x0076, B:13:0x0028, B:10:0x0021), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C34439GRz c34439GRz) {
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (c34439GRz.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34439GRz.A0B;
            c1ye.A02("messaging.communitymessaging.communityinfo.editcommunitybutton.CommunityMessagingEditCommunityButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = c34439GRz.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = c34439GRz.A01;
                        ThreadSummary threadSummary = c34439GRz.A0A;
                        FbUserSession fbUserSession = c34439GRz.A03;
                        C24750yX.A0G(fbUserSession, 2);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                            obj = C1Y5.A03;
                            c34439GRz.A0G = obj;
                        } else {
                            long jA0w = threadKey.A0w();
                            if (threadSummary.A0c == EnumC28011By.A0E && ((C52712Wn) c29931LmA0L.get()).A00(28, jA0w)) {
                                C24750yX.A0G(context, 3);
                                CommunityMessagingEditCommunityButtonImplementation communityMessagingEditCommunityButtonImplementation = new CommunityMessagingEditCommunityButtonImplementation();
                                communityMessagingEditCommunityButtonImplementation.A01 = fbUserSession;
                                communityMessagingEditCommunityButtonImplementation.A03 = threadSummary;
                                communityMessagingEditCommunityButtonImplementation.A00 = context;
                                communityMessagingEditCommunityButtonImplementation.A02 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c34439GRz.A06 = communityMessagingEditCommunityButtonImplementation;
                                obj = C1Y5.A02;
                            }
                            c34439GRz.A0G = obj;
                        }
                    }
                } catch (Exception e) {
                    c34439GRz.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34439GRz.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f A[Catch: Exception -> 0x00a9, all -> 0x00af, TRY_ENTER, TryCatch #0 {Exception -> 0x00a9, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0047, B:21:0x004b, B:23:0x0051, B:25:0x0057, B:27:0x0061, B:29:0x0067, B:31:0x006f, B:33:0x0077, B:35:0x007d, B:37:0x0083, B:39:0x0089, B:42:0x00a2, B:43:0x00a6, B:41:0x009f, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:55:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C34439GRz c34439GRz) {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Community community;
        HeterogeneousMap heterogeneousMapB06;
        Boolean boolBZU;
        if (c34439GRz.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34439GRz.A0B;
            String strA00 = AbstractC165597oP.A00(85);
            c1ye.A02("messaging.communitymessaging.threadsettings.actionbuttonheader.CommunityMessagingActionButtonHeaderImplementation");
            try {
                try {
                    C4H2 c4h2 = c34439GRz.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33575Frt.A00 != i || (bool = AbstractC33575Frt.A01) == null) ? AbstractC33575Frt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34439GRz.A01;
                        Capabilities capabilities = c34439GRz.A0D;
                        ThreadSummary threadSummary = c34439GRz.A0A;
                        C33901cz c33901cz = c34439GRz.A0E;
                        C18O.A1L(capabilities, 1, c33901cz);
                        if (threadSummary == null || (threadKey = threadSummary.A0g) == null || AbstractC165617oR.A0j(threadKey) == null || !ECF.A1b(threadSummary) || (community = (Community) c33901cz.A01(Community.class)) == null || AbstractC26328Cbf.A00(community) || !capabilities.A00(81) || !capabilities.A00(60) || (heterogeneousMapB06 = threadSummary.B06()) == null || AbstractC181978hM.A01(heterogeneousMapB06) || AbstractC181978hM.A00(heterogeneousMapB06)) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = c34439GRz.A03;
                            C18O.A1M(fbUserSession, 1, context);
                            CommunityMessagingActionButtonHeaderImplementation communityMessagingActionButtonHeaderImplementation = new CommunityMessagingActionButtonHeaderImplementation();
                            communityMessagingActionButtonHeaderImplementation.A01 = fbUserSession;
                            communityMessagingActionButtonHeaderImplementation.A02 = threadSummary;
                            communityMessagingActionButtonHeaderImplementation.A03 = c33901cz;
                            communityMessagingActionButtonHeaderImplementation.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34439GRz.A07 = communityMessagingActionButtonHeaderImplementation;
                            obj = C1Y5.A02;
                        }
                        c34439GRz.A0H = obj;
                    }
                } catch (Exception e) {
                    c34439GRz.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34439GRz.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[Catch: Exception -> 0x00aa, all -> 0x00b0, TryCatch #1 {Exception -> 0x00aa, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:15:0x0038, B:18:0x0064, B:20:0x0068, B:23:0x0072, B:29:0x007f, B:33:0x0088, B:35:0x008e, B:32:0x0085, B:28:0x007e, B:31:0x0083, B:10:0x0025, B:12:0x002d, B:13:0x0032), top: B:47:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C34439GRz c34439GRz) {
        boolean zBooleanValue;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (c34439GRz.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34439GRz.A0B;
            String strA00 = AbstractC165597oP.A00(50);
            c1ye.A02("messaging.cutover.threadsettingse2eeactionbutton.E2EEPrivacyDisclosureThreadSettingsButtonImpl");
            try {
                try {
                    C4H2 c4h2 = c34439GRz.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182668ik.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182668ik.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c34439GRz.A01;
                        ThreadSummary threadSummary = c34439GRz.A0A;
                        FbUserSession fbUserSession = c34439GRz.A03;
                        User user = c34439GRz.A0C;
                        C24750yX.A0G(fbUserSession, 2);
                        AbstractC272018e.A05(68485);
                        GE9 ge9A0X = ECI.A0X(fbUserSession);
                        if (!C18N.A1V(C1DO.A07, C1CO.A08(), 2342159457374448754L) || threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A15()) {
                            obj = C1Y5.A03;
                            c34439GRz.A0I = obj;
                        } else {
                            if (!((C34421dv) C272118f.A01(67655)).A01() && ((user == null || !user.A07) && !ge9A0X.A02(threadKey))) {
                                ThreadKey threadKey2 = c34439GRz.A09;
                                C0X0 c0x0 = c34439GRz.A02;
                                C24750yX.A0G(context, 1);
                                E2EEPrivacyDisclosureThreadSettingsButtonImpl e2EEPrivacyDisclosureThreadSettingsButtonImpl = new E2EEPrivacyDisclosureThreadSettingsButtonImpl();
                                e2EEPrivacyDisclosureThreadSettingsButtonImpl.A00 = context;
                                e2EEPrivacyDisclosureThreadSettingsButtonImpl.A03 = threadKey2;
                                e2EEPrivacyDisclosureThreadSettingsButtonImpl.A01 = c0x0;
                                e2EEPrivacyDisclosureThreadSettingsButtonImpl.A02 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c34439GRz.A08 = e2EEPrivacyDisclosureThreadSettingsButtonImpl;
                                obj = C1Y5.A02;
                            }
                            c34439GRz.A0I = obj;
                        }
                    }
                } catch (Exception e) {
                    c34439GRz.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34439GRz.A0I != C1Y5.A03;
    }
}
