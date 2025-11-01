package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationimageaccessory.CommunityCreationImageImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationtitlebaraccessory.CommunityCreationTitleBarImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DB3 {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public LifecycleOwner A03;
    public FbUserSession A04;
    public C4H2 A05;
    public InterfaceC875145m A06;
    public C41681s6 A07;
    public C26791Cjc A08;
    public DAT A09;
    public CommunityCreationDescriptionInputImplementation A0A;
    public CommunityCreationGroupChatUpgradesFooterAccessoryImplementation A0B;
    public CommunityCreationImageImplementation A0C;
    public CommunityCreationNameInputImplementation A0D;
    public CommunityCreationRequestToJoinToggleImplementation A0E;
    public CommunityCreationTitleBarImplementation A0F;
    public CommunityCreationVisibilityImplementation A0G;
    public C4CP A0H;
    public C1YE A0I;
    public Long A0J;
    public String A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(DB3 db3) {
        int i = db3.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06(db3) ? 1 : 0);
            int i3 = A1N;
            if (A03(db3)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04(db3)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01(db3)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05(db3)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A07(db3)) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A02(db3)) {
                i8 = i7 + 1;
            }
            db3.A00 = i8;
            i2 = i8;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[Catch: Exception -> 0x007d, all -> 0x0083, TRY_LEAVE, TryCatch #1 {Exception -> 0x007d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0051, B:21:0x0071, B:22:0x0078, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = db3.A04;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(82554);
                        if (C18N.A1X(C1CO.A08(), 36320283564916902L)) {
                            Context context = db3.A01;
                            C41681s6 c41681s6 = db3.A07;
                            DAT dat = db3.A09;
                            AbstractC93764aE.A0k(2, context, c41681s6, dat);
                            CommunityCreationDescriptionInputImplementation communityCreationDescriptionInputImplementation = new CommunityCreationDescriptionInputImplementation();
                            communityCreationDescriptionInputImplementation.A01 = fbUserSession;
                            communityCreationDescriptionInputImplementation.A00 = context;
                            communityCreationDescriptionInputImplementation.A03 = c41681s6;
                            communityCreationDescriptionInputImplementation.A04 = dat;
                            communityCreationDescriptionInputImplementation.A02 = AbstractC22354AkF.A0U(context);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            db3.A0A = communityCreationDescriptionInputImplementation;
                            db3.A0L = C1Y5.A02;
                        } else {
                            db3.A0L = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    db3.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0044, B:21:0x0065, B:22:0x006c, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        String str = db3.A0K;
                        C24750yX.A0G(str, 0);
                        if (str.equals("group_chat_upgrades")) {
                            Context context = db3.A01;
                            C41681s6 c41681s6 = db3.A07;
                            C0X0 c0x0 = db3.A02;
                            FbUserSession fbUserSession = db3.A04;
                            C18Q.A0J(1, context, c41681s6, c0x0, fbUserSession);
                            CommunityCreationGroupChatUpgradesFooterAccessoryImplementation communityCreationGroupChatUpgradesFooterAccessoryImplementation = new CommunityCreationGroupChatUpgradesFooterAccessoryImplementation();
                            communityCreationGroupChatUpgradesFooterAccessoryImplementation.A00 = context;
                            communityCreationGroupChatUpgradesFooterAccessoryImplementation.A04 = c41681s6;
                            communityCreationGroupChatUpgradesFooterAccessoryImplementation.A01 = c0x0;
                            communityCreationGroupChatUpgradesFooterAccessoryImplementation.A02 = fbUserSession;
                            communityCreationGroupChatUpgradesFooterAccessoryImplementation.A03 = AbstractC22354AkF.A0U(context);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            db3.A0B = communityCreationGroupChatUpgradesFooterAccessoryImplementation;
                            db3.A0M = C1Y5.A02;
                        } else {
                            db3.A0M = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    db3.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0M != C1Y5.A03;
    }

    public static boolean A03(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationimageaccessory.CommunityCreationImageImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = db3.A04;
                        Context context = db3.A01;
                        DAT dat = db3.A09;
                        C0X0 c0x0 = db3.A02;
                        C26791Cjc c26791Cjc = db3.A08;
                        C18Q.A0J(1, fbUserSession, context, dat, c0x0);
                        CommunityCreationImageImplementation communityCreationImageImplementation = new CommunityCreationImageImplementation();
                        communityCreationImageImplementation.A02 = fbUserSession;
                        communityCreationImageImplementation.A00 = context;
                        communityCreationImageImplementation.A05 = dat;
                        communityCreationImageImplementation.A01 = c0x0;
                        communityCreationImageImplementation.A04 = c26791Cjc;
                        communityCreationImageImplementation.A03 = AbstractC22354AkF.A0U(context);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        db3.A0C = communityCreationImageImplementation;
                        db3.A0N = C1Y5.A02;
                    } else {
                        db3.A0N = C1Y5.A03;
                    }
                } catch (Exception e) {
                    db3.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0N != C1Y5.A03;
    }

    public static boolean A04(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = db3.A01;
                        C41681s6 c41681s6 = db3.A07;
                        DAT dat = db3.A09;
                        FbUserSession fbUserSession = db3.A04;
                        C18Q.A0J(1, context, c41681s6, dat, fbUserSession);
                        CommunityCreationNameInputImplementation communityCreationNameInputImplementation = new CommunityCreationNameInputImplementation();
                        communityCreationNameInputImplementation.A00 = context;
                        communityCreationNameInputImplementation.A03 = c41681s6;
                        communityCreationNameInputImplementation.A04 = dat;
                        communityCreationNameInputImplementation.A01 = fbUserSession;
                        communityCreationNameInputImplementation.A02 = AbstractC22354AkF.A0U(context);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        db3.A0D = communityCreationNameInputImplementation;
                        db3.A0O = C1Y5.A02;
                    } else {
                        db3.A0O = C1Y5.A03;
                    }
                } catch (Exception e) {
                    db3.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0083 A[Catch: Exception -> 0x0088, all -> 0x008e, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0044, B:20:0x0083, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        DAT dat = db3.A09;
                        C24750yX.A0G(dat, 0);
                        if (dat.A00.getValue() != null) {
                            Context context = db3.A01;
                            C41681s6 c41681s6 = db3.A07;
                            String str = db3.A0K;
                            FbUserSession fbUserSession = db3.A04;
                            AbstractC165637oT.A11(1, context, c41681s6, str);
                            C24750yX.A0G(fbUserSession, 5);
                            CommunityCreationRequestToJoinToggleImplementation communityCreationRequestToJoinToggleImplementation = new CommunityCreationRequestToJoinToggleImplementation();
                            communityCreationRequestToJoinToggleImplementation.A00 = context;
                            communityCreationRequestToJoinToggleImplementation.A04 = c41681s6;
                            communityCreationRequestToJoinToggleImplementation.A05 = dat;
                            communityCreationRequestToJoinToggleImplementation.A06 = str;
                            communityCreationRequestToJoinToggleImplementation.A01 = fbUserSession;
                            communityCreationRequestToJoinToggleImplementation.A02 = AbstractC22354AkF.A0U(context);
                            communityCreationRequestToJoinToggleImplementation.A03 = C273518x.A00(83060);
                            communityCreationRequestToJoinToggleImplementation.A07 = C29964E3f.A00(communityCreationRequestToJoinToggleImplementation, 26);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            db3.A0E = communityCreationRequestToJoinToggleImplementation;
                            db3.A0P = C1Y5.A02;
                        } else {
                            db3.A0P = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    db3.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0P != C1Y5.A03;
    }

    public static boolean A06(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationtitlebaraccessory.CommunityCreationTitleBarImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = db3.A04;
                        Context context = db3.A01;
                        DAT dat = db3.A09;
                        InterfaceC875145m interfaceC875145m = db3.A06;
                        LifecycleOwner lifecycleOwner = db3.A03;
                        String str = db3.A0K;
                        C4CP c4cp = db3.A0H;
                        Long l = db3.A0J;
                        C24750yX.A0G(fbUserSession, 1);
                        AbstractC22363AkO.A1V(context, dat, interfaceC875145m, lifecycleOwner, str);
                        CommunityCreationTitleBarImplementation communityCreationTitleBarImplementation = new CommunityCreationTitleBarImplementation();
                        communityCreationTitleBarImplementation.A02 = fbUserSession;
                        communityCreationTitleBarImplementation.A00 = context;
                        communityCreationTitleBarImplementation.A05 = dat;
                        communityCreationTitleBarImplementation.A03 = interfaceC875145m;
                        communityCreationTitleBarImplementation.A01 = lifecycleOwner;
                        communityCreationTitleBarImplementation.A08 = str;
                        communityCreationTitleBarImplementation.A06 = c4cp;
                        communityCreationTitleBarImplementation.A07 = l;
                        communityCreationTitleBarImplementation.A04 = AbstractC22354AkF.A0U(context);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        db3.A0F = communityCreationTitleBarImplementation;
                        db3.A0Q = C1Y5.A02;
                    } else {
                        db3.A0Q = C1Y5.A03;
                    }
                } catch (Exception e) {
                    db3.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074 A[Catch: Exception -> 0x0079, all -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0079, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0046, B:21:0x006d, B:22:0x0074, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(DB3 db3) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (db3.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = db3.A0I;
            c1ye.A02("messaging.communitymessaging.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation");
            try {
                try {
                    C4H2 c4h2 = db3.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.CommunitymessagingCommunitycreationaccessoryKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26679Chn.A00 != i || (bool = AbstractC26679Chn.A01) == null) ? AbstractC26679Chn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(db3.A0K, 0);
                        if (!r1.equals("group_chat_upgrades")) {
                            FbUserSession fbUserSession = db3.A04;
                            Context context = db3.A01;
                            C41681s6 c41681s6 = db3.A07;
                            C0X0 c0x0 = db3.A02;
                            C18Q.A0J(1, fbUserSession, context, c41681s6, c0x0);
                            CommunityCreationVisibilityImplementation communityCreationVisibilityImplementation = new CommunityCreationVisibilityImplementation();
                            communityCreationVisibilityImplementation.A02 = fbUserSession;
                            communityCreationVisibilityImplementation.A00 = context;
                            communityCreationVisibilityImplementation.A05 = c41681s6;
                            communityCreationVisibilityImplementation.A01 = c0x0;
                            communityCreationVisibilityImplementation.A04 = AbstractC22354AkF.A0U(context);
                            communityCreationVisibilityImplementation.A03 = AbstractC22354AkF.A0S();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            db3.A0G = communityCreationVisibilityImplementation;
                            db3.A0R = C1Y5.A02;
                        } else {
                            db3.A0R = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    db3.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return db3.A0R != C1Y5.A03;
    }
}
