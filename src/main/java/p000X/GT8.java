package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagelabel.AiPageThreadSettingSubheading;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.categorysubheading.PageCategoryThreadSettingsSubheading;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitydescriptionsubheading.CommunityDescriptionSubheading;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.privacylevelsubheading.CommunityInfoPrivacyLevelSubheading;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatthreadsettingscontextsubheading.C0135x7b3f5893;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.contextsubheading.CommunityMessagingThreadSettingsContextSubheading;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threaddetails.attributionsubheading.PublicChatsAttributionSubheadingImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.descriptionsubheading.PublicChatsDescriptionSubheadingImplementation;
import com.facebook.messaging.singleowneradditionalprofile.plugins.core.threadsettingscontextsubheading.IdentityReinforcementThreadSettingsContextSubheading;
import com.facebook.messaging.threadsettings.plugins.core.contextsubheading.activestatus.ActiveStatusThreadSettingsContextSubheading;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GT8 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public AiPageThreadSettingSubheading A04;
    public PageCategoryThreadSettingsSubheading A05;
    public CommunityDescriptionSubheading A06;
    public CommunityInfoPrivacyLevelSubheading A07;
    public C0135x7b3f5893 A08;
    public CommunityMessagingThreadSettingsContextSubheading A09;
    public ThreadKey A0A;
    public ThreadSummary A0B;
    public C1YE A0C;
    public PublicChatsAttributionSubheadingImplementation A0D;
    public PublicChatsDescriptionSubheadingImplementation A0E;
    public IdentityReinforcementThreadSettingsContextSubheading A0F;
    public ActiveStatusThreadSettingsContextSubheading A0G;
    public User A0H;
    public Capabilities A0I;
    public C33901cz A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(GT8 gt8) {
        int i = gt8.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01(gt8) ? 1 : 0);
            int i3 = A1N;
            if (A09(gt8)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02(gt8)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0A(gt8)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05(gt8)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A06(gt8)) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A04(gt8)) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03(gt8)) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A07(gt8)) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A08(gt8)) {
                i11 = i10 + 1;
            }
            gt8.A00 = i11;
            i2 = i11;
        }
        return i2;
    }

    public static boolean A01(GT8 gt8) {
        Object obj;
        Boolean boolBZU;
        if (gt8.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            c1ye.A02("messaging.aibot.core.threadsettings.aipagelabel.AiPageThreadSettingSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = gt8.A01;
                        User user = gt8.A0H;
                        C24750yX.A0G(context, 1);
                        AiPageThreadSettingSubheading aiPageThreadSettingSubheading = new AiPageThreadSettingSubheading();
                        aiPageThreadSettingSubheading.A00 = context;
                        aiPageThreadSettingSubheading.A01 = user;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt8.A04 = aiPageThreadSettingSubheading;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    gt8.A0K = obj;
                } catch (Exception e) {
                    gt8.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0K != C1Y5.A03;
    }

    public static boolean A02(GT8 gt8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gt8.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.categorysubheading.PageCategoryThreadSettingsSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = gt8.A0J;
                        C24750yX.A0G(c33901cz, 1);
                        PageCategoryThreadSettingsSubheading pageCategoryThreadSettingsSubheading = new PageCategoryThreadSettingsSubheading();
                        pageCategoryThreadSettingsSubheading.A00 = c33901cz;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt8.A05 = pageCategoryThreadSettingsSubheading;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    gt8.A0L = obj;
                } catch (Exception e) {
                    gt8.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_ENTER, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:23:0x0056, B:24:0x005a, B:22:0x0053, B:10:0x0021), top: B:36:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(GT8 gt8) {
        Object obj;
        String str;
        Boolean boolBZU;
        if (gt8.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            c1ye.A02("messaging.communitymessaging.communityinfo.communitydescriptionsubheading.CommunityDescriptionSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        C33901cz c33901cz = gt8.A0J;
                        ThreadKey threadKey = gt8.A0A;
                        AbstractC93754aD.A1N(c33901cz, threadKey, 1);
                        Community community = (Community) c33901cz.A01(Community.class);
                        if (community == null || (str = community.A0R) == null || AbstractC18130li.A0Q(str) || ThreadKey.A0a(threadKey)) {
                            obj = C1Y5.A03;
                        } else {
                            CommunityDescriptionSubheading communityDescriptionSubheading = new CommunityDescriptionSubheading();
                            communityDescriptionSubheading.A00 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt8.A06 = communityDescriptionSubheading;
                            obj = C1Y5.A02;
                        }
                        gt8.A0M = obj;
                    }
                } catch (Exception e) {
                    gt8.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[Catch: Exception -> 0x0068, all -> 0x006e, TRY_ENTER, TryCatch #0 {Exception -> 0x0068, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:16:0x0034, B:17:0x0036, B:20:0x003c, B:21:0x003e, B:23:0x0044, B:25:0x004c, B:28:0x0061, B:29:0x0065, B:27:0x005e, B:10:0x0021), top: B:41:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(GT8 gt8) {
        Object obj;
        Boolean boolBZU;
        if (gt8.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            c1ye.A02("messaging.communitymessaging.communityinfo.privacylevelsubheading.CommunityInfoPrivacyLevelSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt8.A0B;
                        C33901cz c33901cz = gt8.A0J;
                        C24750yX.A0G(c33901cz, 1);
                        if ((threadSummary != null ? threadSummary.A0c : null) != EnumC28011By.A0E) {
                            obj = C1Y5.A03;
                            gt8.A0N = obj;
                        } else {
                            if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) && c33901cz.A01(Community.class) != null) {
                                Context context = gt8.A01;
                                C24750yX.A0G(context, 1);
                                CommunityInfoPrivacyLevelSubheading communityInfoPrivacyLevelSubheading = new CommunityInfoPrivacyLevelSubheading();
                                communityInfoPrivacyLevelSubheading.A00 = context;
                                communityInfoPrivacyLevelSubheading.A01 = c33901cz;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gt8.A07 = communityInfoPrivacyLevelSubheading;
                                obj = C1Y5.A02;
                            }
                            gt8.A0N = obj;
                        }
                    }
                } catch (Exception e) {
                    gt8.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[Catch: Exception -> 0x00b1, all -> 0x00b7, TryCatch #2 {Exception -> 0x00b1, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0043, B:21:0x004e, B:24:0x005c, B:26:0x0066, B:28:0x007f, B:30:0x0094, B:32:0x00a5, B:36:0x00ae, B:34:0x00ab, B:35:0x00ac, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:48:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(GT8 gt8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gt8.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            String strA00 = AbstractC165597oP.A00(32);
            c1ye.A02("messaging.communitymessaging.requesttojoin.requesttojoinchatthreadsettingscontextsubheading.CommunityMessagingRequestToJoinChatThreadSettingsContextSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26686Chu.A00 != i || (bool = AbstractC26686Chu.A01) == null) ? AbstractC26686Chu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = gt8.A0B;
                        FbUserSession fbUserSession = gt8.A02;
                        C24750yX.A0G(fbUserSession, 1);
                        if (threadSummary != null && threadSummary.A0i.A17() && threadSummary.Aqk().A05 == C2Mz.A02) {
                            C27618Cyj c27618Cyj = (C27618Cyj) C272118f.A01(83061);
                            long j = threadSummary.A06;
                            if (c27618Cyj.A02(fbUserSession, j)) {
                                C0M4 c0m4 = c27618Cyj.A00.A00;
                                if (((G7h) c0m4.get()).A00(j).Ac4(108367866033995779L) || ((G7h) c0m4.get()).A00(j).Ac4(108367883213668366L)) {
                                    Context context = gt8.A01;
                                    C24750yX.A0G(context, 1);
                                    C0135x7b3f5893 c0135x7b3f5893 = new C0135x7b3f5893();
                                    c0135x7b3f5893.A00 = context;
                                    c0135x7b3f5893.A01 = threadSummary;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    gt8.A08 = c0135x7b3f5893;
                                    obj = C1Y5.A02;
                                }
                                gt8.A0O = obj;
                            }
                        } else {
                            obj = C1Y5.A03;
                            gt8.A0O = obj;
                        }
                    }
                } catch (Exception e) {
                    gt8.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8 A[Catch: Exception -> 0x00ad, all -> 0x00b3, TryCatch #1 {Exception -> 0x00ad, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0057, B:22:0x005d, B:24:0x0061, B:26:0x0065, B:28:0x006d, B:30:0x0077, B:36:0x0099, B:38:0x00a3, B:40:0x00aa, B:34:0x0084, B:39:0x00a8, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:52:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(GT8 gt8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        EnumC28011By enumC28011By;
        Boolean boolBZU;
        if (gt8.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            String strA00 = AbstractC165597oP.A00(85);
            c1ye.A02("messaging.communitymessaging.threadsettings.contextsubheading.CommunityMessagingThreadSettingsContextSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33575Frt.A00 != i || (bool = AbstractC33575Frt.A01) == null) ? AbstractC33575Frt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = gt8.A0B;
                        C33901cz c33901cz = gt8.A0J;
                        FbUserSession fbUserSession = gt8.A02;
                        int iA0A = AbstractC165627oS.A0A(c33901cz, fbUserSession, 2);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        Community community = (Community) c33901cz.A02(null, Community.class);
                        String str = community != null ? community.A0U : null;
                        if (threadSummary == null || (enumC28011By = threadSummary.A0c) == null || enumC28011By != EnumC28011By.A0E) {
                            obj = C1Y5.A03;
                            gt8.A0P = obj;
                        } else {
                            Community community2 = (Community) c33901cz.A02(null, Community.class);
                            if (community2 != null) {
                                String str2 = community2.A0T;
                                if (!C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
                                    C24750yX.A0F(str2);
                                    if (AbstractC18130li.A0Q(str2) || str2 == null) {
                                        if (str != null) {
                                            long j = Long.parseLong(str);
                                            C24750yX.A0G((C52712Wn) c29931LmA0L.get(), 1);
                                            if (!r0.A00(iA0A, j)) {
                                            }
                                            gt8.A0P = obj;
                                        }
                                        obj = C1Y5.A03;
                                        gt8.A0P = obj;
                                    }
                                    CommunityMessagingThreadSettingsContextSubheading communityMessagingThreadSettingsContextSubheading = new CommunityMessagingThreadSettingsContextSubheading();
                                    communityMessagingThreadSettingsContextSubheading.A00 = threadSummary;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    gt8.A09 = communityMessagingThreadSettingsContextSubheading;
                                    obj = C1Y5.A02;
                                    gt8.A0P = obj;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    gt8.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0032, B:20:0x004d, B:21:0x0056, B:17:0x0045, B:18:0x0049, B:19:0x004a, B:10:0x0024), top: B:33:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(GT8 gt8) {
        Object obj;
        Boolean boolBZU;
        if (gt8.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.attributionsubheading.PublicChatsAttributionSubheadingImplementation");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt8.A0B;
                        if (C2TH.A04(threadSummary)) {
                            FbUserSession fbUserSession = gt8.A02;
                            Context context = gt8.A01;
                            C24750yX.A0H(fbUserSession, 1, context);
                            PublicChatsAttributionSubheadingImplementation publicChatsAttributionSubheadingImplementation = new PublicChatsAttributionSubheadingImplementation();
                            publicChatsAttributionSubheadingImplementation.A01 = fbUserSession;
                            publicChatsAttributionSubheadingImplementation.A00 = context;
                            if (threadSummary == null) {
                                throw AnonymousClass001.A0O();
                            }
                            publicChatsAttributionSubheadingImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt8.A0D = publicChatsAttributionSubheadingImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        gt8.A0Q = obj;
                    }
                } catch (Exception e) {
                    gt8.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0032, B:16:0x003c, B:18:0x0043, B:17:0x0041, B:10:0x0024), top: B:30:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(GT8 gt8) {
        Object obj;
        Boolean boolBZU;
        if (gt8.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.descriptionsubheading.PublicChatsDescriptionSubheadingImplementation");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = gt8.A0B;
                        if (C2TH.A04(threadSummary)) {
                            PublicChatsDescriptionSubheadingImplementation publicChatsDescriptionSubheadingImplementation = new PublicChatsDescriptionSubheadingImplementation();
                            publicChatsDescriptionSubheadingImplementation.A00 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt8.A0E = publicChatsDescriptionSubheadingImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        gt8.A0R = obj;
                    }
                } catch (Exception e) {
                    gt8.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: Exception -> 0x0092, all -> 0x0098, TryCatch #3 {Exception -> 0x0092, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:26:0x0059, B:28:0x0061, B:30:0x0081, B:32:0x0088, B:31:0x0086, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:36:0x008e, B:37:0x0091), top: B:51:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(GT8 gt8) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gt8.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            c1ye.A02("messaging.singleowneradditionalprofile.core.threadsettingscontextsubheading.IdentityReinforcementThreadSettingsContextSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.singleowneradditionalprofile.plugins.core.SingleowneradditionalprofileCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32626FRy.A00;
                        if (i2 != i || (bool = AbstractC32626FRy.A01) == null) {
                            if (AbstractC32626FRy.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.singleowneradditionalprofile.core.SingleowneradditionalprofileCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC32626FRy.A01 = true;
                                        AbstractC32626FRy.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32626FRy.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = gt8.A0B;
                        User user = gt8.A0H;
                        if (threadSummary == null || user == null || !ThreadKey.A0q(threadSummary.A0i)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = gt8.A01;
                            FbUserSession fbUserSession = gt8.A02;
                            C18O.A1M(context, 1, fbUserSession);
                            IdentityReinforcementThreadSettingsContextSubheading identityReinforcementThreadSettingsContextSubheading = new IdentityReinforcementThreadSettingsContextSubheading();
                            identityReinforcementThreadSettingsContextSubheading.A00 = context;
                            identityReinforcementThreadSettingsContextSubheading.A03 = threadSummary;
                            identityReinforcementThreadSettingsContextSubheading.A04 = user;
                            identityReinforcementThreadSettingsContextSubheading.A01 = fbUserSession;
                            identityReinforcementThreadSettingsContextSubheading.A02 = C273318u.A00(68227);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt8.A0F = identityReinforcementThreadSettingsContextSubheading;
                            obj = C1Y5.A02;
                        }
                        gt8.A0S = obj;
                    }
                } catch (Exception e2) {
                    gt8.A0S = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:20:0x0049, B:22:0x0054, B:24:0x0081, B:23:0x007f, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:36:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(GT8 gt8) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gt8.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gt8.A0C;
            c1ye.A02("messaging.threadsettings.core.contextsubheading.activestatus.ActiveStatusThreadSettingsContextSubheading");
            try {
                try {
                    C4H2 c4h2 = gt8.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadsettings.plugins.core.ThreadsettingsCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33615Fsa.A00 != i || (bool = AbstractC33615Fsa.A01) == null) ? AbstractC33615Fsa.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = gt8.A01;
                        ThreadKey threadKey = gt8.A0A;
                        ThreadSummary threadSummary = gt8.A0B;
                        FbUserSession fbUserSession = gt8.A02;
                        C18O.A1L(threadKey, 1, fbUserSession);
                        if (!ThreadKey.A0m(threadKey) || threadSummary == null || C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00)) {
                            User user = gt8.A0H;
                            Capabilities capabilities = gt8.A0I;
                            C33901cz c33901cz = gt8.A0J;
                            AbstractC22361AkM.A0y(1, context, capabilities, c33901cz);
                            ActiveStatusThreadSettingsContextSubheading activeStatusThreadSettingsContextSubheading = new ActiveStatusThreadSettingsContextSubheading();
                            activeStatusThreadSettingsContextSubheading.A00 = context;
                            activeStatusThreadSettingsContextSubheading.A03 = threadSummary;
                            activeStatusThreadSettingsContextSubheading.A04 = user;
                            activeStatusThreadSettingsContextSubheading.A05 = capabilities;
                            activeStatusThreadSettingsContextSubheading.A06 = c33901cz;
                            activeStatusThreadSettingsContextSubheading.A01 = fbUserSession;
                            activeStatusThreadSettingsContextSubheading.A02 = C273318u.A00(83167);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt8.A0G = activeStatusThreadSettingsContextSubheading;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        gt8.A0T = obj;
                    }
                } catch (Exception e) {
                    gt8.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gt8.A0T != C1Y5.A03;
    }
}
