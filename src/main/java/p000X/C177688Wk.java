package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.contextualprofile.contextualprofileimplementation.ContextualProfileClickImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.plugins.defaults.usertileview.UserTileViewImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177688Wk extends AbstractC63432tz {
    public static final CallerContext A08 = CallerContext.A0B("SenderTileSpec");

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8YU A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadSummary A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21992Adp A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    public C177688Wk() {
        super("SenderTile");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0118 A[Catch: all -> 0x0203, TRY_LEAVE, TryCatch #2 {all -> 0x0203, blocks: (B:10:0x006c, B:12:0x0070, B:48:0x010f, B:45:0x0102, B:80:0x01ef, B:81:0x01f2, B:49:0x0112, B:51:0x0118, B:70:0x01d8, B:77:0x01e4, B:13:0x007c, B:15:0x0080, B:17:0x0086, B:31:0x00bb, B:33:0x00c1, B:35:0x00f1, B:34:0x00ef, B:18:0x008b, B:20:0x0091, B:22:0x0095, B:23:0x009a, B:29:0x00b3, B:26:0x00a0, B:28:0x00b0, B:39:0x00f7, B:40:0x00fa, B:42:0x00fc, B:43:0x0100, B:52:0x0120, B:54:0x0161, B:56:0x0167, B:58:0x016f, B:59:0x0173, B:61:0x01aa, B:63:0x01ae, B:67:0x01d2, B:68:0x01d6, B:64:0x01b1, B:75:0x01e2), top: B:93:0x006c, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f3 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(View view, C41681s6 c41681s6, C4AQ c4aq) {
        long j;
        int i;
        boolean z;
        String str;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        EnumC28011By enumC28011By;
        Boolean boolBZU;
        C177688Wk c177688Wk = (C177688Wk) c4aq;
        FbUserSession fbUserSession = c177688Wk.A01;
        Message message = c177688Wk.A03;
        InterfaceC21992Adp interfaceC21992Adp = c177688Wk.A06;
        C0X0 c0x0 = c177688Wk.A00;
        String str2 = c177688Wk.A07;
        C8YU c8yu = c177688Wk.A04;
        ThreadSummary threadSummary = c177688Wk.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0H(fbUserSession, 1, message);
        AbstractC165617oR.A1U(c8yu, 6, view);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        Context context = c41681s6.A0C;
        ParticipantInfo participantInfo = message.A0L;
        User userA00 = c48332Ba.A00(participantInfo != null ? participantInfo.A0G : null);
        if (str2 == null) {
            str2 = "";
        }
        C200729fi c200729fi = ((C205289oc) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_sendertile_click_SenderTileClickInterfaceSpec", "All", new Object[]{fbUserSession, context, userA00, EnumC28011By.A00(str2), c0x0, threadSummary, message, c8yu})).A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c200729fi.A09;
        c1ye.A05("messaging.threadview.message.sendertile.click.SenderTileClickInterfaceSpec", "onClick");
        try {
            if (c200729fi.A0B == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = c200729fi.A09;
                c1ye2.A02("messaging.communitymessaging.contextualprofile.contextualprofileimplementation.ContextualProfileClickImplementation");
                try {
                    try {
                        C4H2 c4h2 = c200729fi.A03;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.contextualprofile.CommunitymessagingContextualprofileKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC199079at.A00;
                            if (i3 != i2 || (bool = AbstractC199079at.A01) == null) {
                                if (AbstractC199079at.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A03("messaging.communitymessaging.contextualprofile.CommunitymessagingContextualprofileKillSwitch");
                                    try {
                                        try {
                                            AbstractC199079at.A01 = true;
                                            AbstractC199079at.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye2.A01();
                                    }
                                }
                                zBooleanValue = AbstractC199079at.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            zBooleanValue = boolBZU.booleanValue();
                        }
                        if (zBooleanValue && (enumC28011By = c200729fi.A05) == EnumC28011By.A0E) {
                            Context context2 = c200729fi.A00;
                            User user = c200729fi.A0A;
                            C0X0 c0x02 = c200729fi.A01;
                            ThreadSummary threadSummary2 = c200729fi.A08;
                            FbUserSession fbUserSession2 = c200729fi.A02;
                            C18O.A1O(context2, 1, fbUserSession2);
                            ContextualProfileClickImplementation contextualProfileClickImplementation = new ContextualProfileClickImplementation();
                            contextualProfileClickImplementation.A00 = context2;
                            contextualProfileClickImplementation.A06 = user;
                            contextualProfileClickImplementation.A04 = enumC28011By;
                            contextualProfileClickImplementation.A01 = c0x02;
                            contextualProfileClickImplementation.A05 = threadSummary2;
                            contextualProfileClickImplementation.A02 = fbUserSession2;
                            contextualProfileClickImplementation.A03 = C273318u.A00(83049);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c200729fi.A04 = contextualProfileClickImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c200729fi.A0B = obj;
                        C18P.A17(c1ye2);
                        if (c200729fi.A0B == C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.contextualprofile.contextualprofileimplementation.ContextualProfileClickImplementation", "onClick");
                            try {
                                try {
                                    ContextualProfileClickImplementation contextualProfileClickImplementation2 = c200729fi.A04;
                                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                                    ThreadKey threadKey = message.A0V;
                                    ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadKey, immutableMap, "community_channel_profile_picture", "user_tile", false);
                                    C27797D4s c27797D4s = new C27797D4s();
                                    c27797D4s.A02(new AdminActionsLoggingExtras("thread", AbstractC22351AkC.A00(80), null, C18O.A0x("entrypoint", "messenger:thread_view")));
                                    ParcelableSecondaryData parcelableSecondaryDataA01 = c27797D4s.A01();
                                    Context context3 = contextualProfileClickImplementation2.A00;
                                    C273418w c273418wA01 = C273318u.A01(context3, 65790);
                                    User user2 = contextualProfileClickImplementation2.A06;
                                    if (user2 != null) {
                                        FbUserSession fbUserSession3 = contextualProfileClickImplementation2.A02;
                                        ThreadSummary threadSummary3 = contextualProfileClickImplementation2.A05;
                                        if (threadSummary3 != null) {
                                            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                                            ThreadKey threadKey2 = threadSummary3.A0g;
                                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, threadKey2 != null ? C18O.A0g(threadKey2) : null, String.valueOf(threadSummary3.A06), C18O.A0g(threadSummary3.A0i), null, "user_profile", "thread_view", AbstractC22351AkC.A00(184), "messenger", null, null));
                                            Cxj cxj = (Cxj) C273418w.A0D(contextualProfileClickImplementation2.A03);
                                            User user3 = contextualProfileClickImplementation2.A06;
                                            if (user3 == null || (str = user3.A17) == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            cxj.A01(str);
                                        }
                                        ((C8VI) C273418w.A0D(c273418wA01)).A02(context3, contextualProfileClickImplementation2.A01, fbUserSession3, contextualProfileClickImplementation2.A04, threadKey, user2, parcelableSecondaryDataA01, contextualProfileLoggingData);
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    C18P.A18(c1ye);
                                    if (z) {
                                        return;
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        }
                        if (interfaceC21992Adp != null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC21992Adp.CTV(view, message, threadSummary);
                        return;
                    } catch (Exception e3) {
                        c200729fi.A0B = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else {
                if (c200729fi.A0B == C1Y5.A03) {
                }
                if (interfaceC21992Adp != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        UserKey userKey;
        UserKey userKey2;
        switch (c89744Gn.A01) {
            case -1932591986:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C177688Wk c177688Wk = (C177688Wk) c4aq;
                AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
                if (anonymousClass260A0I == null) {
                    anonymousClass260A0I = c41681s6.A0I();
                }
                C8XE c8xe = (C8XE) anonymousClass260A0I.A00();
                Message message = c177688Wk.A03;
                C8XG c8xg = c8xe.A00;
                C24750yX.A0G(message, 1);
                C24750yX.A0G(c8xg, 2);
                C273418w c273418wA00 = C273518x.A00(65608);
                ParticipantInfo participantInfo = message.A0L;
                if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                    ((C46M) c273418wA00.A00.get()).CpB(c8xg, userKey);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C177688Wk c177688Wk2 = (C177688Wk) c4aq2;
                AnonymousClass260 anonymousClass260A0I2 = c41681s62.A05;
                if (anonymousClass260A0I2 == null) {
                    anonymousClass260A0I2 = c41681s62.A0I();
                }
                C8XE c8xe2 = (C8XE) anonymousClass260A0I2.A00();
                Message message2 = c177688Wk2.A03;
                C8XG c8xg2 = c8xe2.A00;
                C24750yX.A0G(message2, 1);
                C24750yX.A0G(c8xg2, 2);
                C273418w c273418wA002 = C273518x.A00(65608);
                ParticipantInfo participantInfo2 = message2.A0L;
                if (participantInfo2 != null && (userKey2 = participantInfo2.A0G) != null) {
                    ((C46M) c273418wA002.A00.get()).A6w(c8xg2, userKey2);
                    return null;
                }
                return null;
            case 1824915686:
                C1GF c1gf3 = c89744Gn.A00;
                A05(((C4b5) obj).A00, c1gf3.A00, c1gf3.A01);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0260 A[Catch: all -> 0x02ee, TryCatch #7 {all -> 0x02ee, blocks: (B:6:0x004a, B:8:0x005c, B:10:0x0075, B:12:0x0079, B:14:0x007d, B:15:0x007f, B:17:0x0083, B:18:0x0085, B:20:0x008b, B:22:0x008f, B:23:0x0091, B:116:0x023f, B:117:0x0242, B:119:0x025a, B:122:0x0264, B:124:0x027b, B:125:0x0289, B:121:0x0260, B:115:0x023a, B:129:0x02ea, B:130:0x02ed, B:28:0x00c6, B:30:0x00ca, B:59:0x012a, B:61:0x0132, B:56:0x0120, B:113:0x0236, B:114:0x0239, B:62:0x0138, B:64:0x013e, B:104:0x0219, B:106:0x0221, B:110:0x022b, B:68:0x016f, B:70:0x0173, B:94:0x01db, B:96:0x01e3, B:91:0x01cf, B:97:0x01e9, B:99:0x01ed, B:101:0x0210, B:65:0x0146, B:66:0x015c, B:67:0x0160, B:108:0x0229, B:100:0x01f5, B:71:0x017d, B:73:0x0185, B:83:0x01a2, B:85:0x01a6, B:86:0x01c7, B:74:0x018a, B:76:0x0190, B:78:0x0194, B:79:0x0199, B:88:0x01cb, B:89:0x01cd, B:31:0x00d4, B:33:0x00dc, B:41:0x00f6, B:43:0x0101, B:45:0x0105, B:47:0x010b, B:49:0x0111, B:51:0x0116, B:50:0x0114, B:34:0x00e1, B:36:0x00e7, B:38:0x00eb, B:39:0x00f0, B:53:0x011a, B:54:0x011e), top: B:144:0x004a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027b A[Catch: all -> 0x02ee, TryCatch #7 {all -> 0x02ee, blocks: (B:6:0x004a, B:8:0x005c, B:10:0x0075, B:12:0x0079, B:14:0x007d, B:15:0x007f, B:17:0x0083, B:18:0x0085, B:20:0x008b, B:22:0x008f, B:23:0x0091, B:116:0x023f, B:117:0x0242, B:119:0x025a, B:122:0x0264, B:124:0x027b, B:125:0x0289, B:121:0x0260, B:115:0x023a, B:129:0x02ea, B:130:0x02ed, B:28:0x00c6, B:30:0x00ca, B:59:0x012a, B:61:0x0132, B:56:0x0120, B:113:0x0236, B:114:0x0239, B:62:0x0138, B:64:0x013e, B:104:0x0219, B:106:0x0221, B:110:0x022b, B:68:0x016f, B:70:0x0173, B:94:0x01db, B:96:0x01e3, B:91:0x01cf, B:97:0x01e9, B:99:0x01ed, B:101:0x0210, B:65:0x0146, B:66:0x015c, B:67:0x0160, B:108:0x0229, B:100:0x01f5, B:71:0x017d, B:73:0x0185, B:83:0x01a2, B:85:0x01a6, B:86:0x01c7, B:74:0x018a, B:76:0x0190, B:78:0x0194, B:79:0x0199, B:88:0x01cb, B:89:0x01cd, B:31:0x00d4, B:33:0x00dc, B:41:0x00f6, B:43:0x0101, B:45:0x0105, B:47:0x010b, B:49:0x0111, B:51:0x0116, B:50:0x0114, B:34:0x00e1, B:36:0x00e7, B:38:0x00eb, B:39:0x00f0, B:53:0x011a, B:54:0x011e), top: B:144:0x004a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114 A[Catch: Exception -> 0x0119, all -> 0x011f, TryCatch #2 {Exception -> 0x0119, blocks: (B:31:0x00d4, B:33:0x00dc, B:41:0x00f6, B:43:0x0101, B:45:0x0105, B:47:0x010b, B:49:0x0111, B:51:0x0116, B:50:0x0114, B:34:0x00e1, B:36:0x00e7, B:38:0x00eb, B:39:0x00f0), top: B:139:0x00d4, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e A[Catch: all -> 0x02e9, TRY_LEAVE, TryCatch #4 {all -> 0x02e9, blocks: (B:28:0x00c6, B:30:0x00ca, B:59:0x012a, B:61:0x0132, B:56:0x0120, B:113:0x0236, B:114:0x0239, B:62:0x0138, B:64:0x013e, B:104:0x0219, B:106:0x0221, B:110:0x022b, B:68:0x016f, B:70:0x0173, B:94:0x01db, B:96:0x01e3, B:91:0x01cf, B:97:0x01e9, B:99:0x01ed, B:101:0x0210, B:65:0x0146, B:66:0x015c, B:67:0x0160, B:108:0x0229, B:100:0x01f5, B:71:0x017d, B:73:0x0185, B:83:0x01a2, B:85:0x01a6, B:86:0x01c7, B:74:0x018a, B:76:0x0190, B:78:0x0194, B:79:0x0199, B:88:0x01cb, B:89:0x01cd, B:31:0x00d4, B:33:0x00dc, B:41:0x00f6, B:43:0x0101, B:45:0x0105, B:47:0x010b, B:49:0x0111, B:51:0x0116, B:50:0x0114, B:34:0x00e1, B:36:0x00e7, B:38:0x00eb, B:39:0x00f0, B:53:0x011a, B:54:0x011e), top: B:142:0x00c6, outer: #7, inners: #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016f A[Catch: all -> 0x02e9, TRY_ENTER, TryCatch #4 {all -> 0x02e9, blocks: (B:28:0x00c6, B:30:0x00ca, B:59:0x012a, B:61:0x0132, B:56:0x0120, B:113:0x0236, B:114:0x0239, B:62:0x0138, B:64:0x013e, B:104:0x0219, B:106:0x0221, B:110:0x022b, B:68:0x016f, B:70:0x0173, B:94:0x01db, B:96:0x01e3, B:91:0x01cf, B:97:0x01e9, B:99:0x01ed, B:101:0x0210, B:65:0x0146, B:66:0x015c, B:67:0x0160, B:108:0x0229, B:100:0x01f5, B:71:0x017d, B:73:0x0185, B:83:0x01a2, B:85:0x01a6, B:86:0x01c7, B:74:0x018a, B:76:0x0190, B:78:0x0194, B:79:0x0199, B:88:0x01cb, B:89:0x01cd, B:31:0x00d4, B:33:0x00dc, B:41:0x00f6, B:43:0x0101, B:45:0x0105, B:47:0x010b, B:49:0x0111, B:51:0x0116, B:50:0x0114, B:34:0x00e1, B:36:0x00e7, B:38:0x00eb, B:39:0x00f0, B:53:0x011a, B:54:0x011e), top: B:142:0x00c6, outer: #7, inners: #5, #6, #8 }] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        C53512a1 c53512a1A00;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        UserKey userKey;
        Object obj4;
        boolean zA002;
        Boolean bool2;
        Boolean bool3;
        SecretString secretString;
        ParticipantInfo participantInfo;
        SecretString secretString2;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C8XE c8xe = (C8XE) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A01;
        Message message = this.A03;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        InterfaceC21992Adp interfaceC21992Adp = this.A06;
        ThreadSummary threadSummary = this.A05;
        C8XG c8xg = c8xe.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(c8xg, 6);
        C273418w c273418wA00 = C273518x.A00(68032);
        C272118f.A01(67268);
        c8xg.A00.A00 = new WeakReference(c41681s6);
        try {
            ComponentsSystrace.A01("createSenderTileComponent");
            String strA00 = C8XI.A00(message);
            ThreadKey threadKey = message.A0V;
            String str = (!ThreadKey.A0a(threadKey) || !((MobileConfigUnsafeContext) C1OH.A00((C1OH) c273418wA00.A00.get())).Ac4(36317667929371399L) || (participantInfo = message.A0L) == null || (secretString2 = participantInfo.A0C) == null) ? null : secretString2.A00;
            ParticipantInfo participantInfo2 = message.A0L;
            UserKey userKey2 = participantInfo2 != null ? participantInfo2.A0G : null;
            Context context = c41681s6.A0C;
            C8XK c8xk = ((C8XJ) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_sendertile_tileviewparams_TileViewParamsInterfaceSpec", "All", new Object[]{context, message, userKey2, (participantInfo2 == null || (secretString = participantInfo2.A0A) == null) ? null : secretString.A00, threadKey, str, strA00, threadSummary, fbUserSession})).A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8xk.A09;
            c1ye.A05("messaging.threadview.message.sendertile.tileviewparams.TileViewParamsInterfaceSpec", "getUserTileViewParams");
            try {
                if (c8xk.A01 != null) {
                    obj = c8xk.A01;
                    obj2 = C1Y5.A03;
                    if (obj == obj2) {
                    }
                    C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, interfaceC187048r6.B0P().BMV());
                    StringBuilder sb = new StringBuilder();
                    sb.append("message_sender_user_tile_");
                    if (participantInfo2 != null) {
                        obj4 = 0;
                    }
                    sb.append(obj4);
                    c53482ZyA05.A2A(sb.toString());
                    c53482ZyA05.A2P(c53512a1A00);
                    int iBJE = interfaceC187048r6.BJE();
                    C53462Zw c53462Zw = c53482ZyA05.A01;
                    c53462Zw.A02 = iBJE;
                    c53482ZyA05.A1a(interfaceC21992Adp != null ? c41681s6.A06(C1GE.A03, C177688Wk.class, "SenderTile", null, 1824915686) : null);
                    c53482ZyA05.A1K(C01882._name_removed__res_0x7f190020);
                    c53482ZyA05.A1A(C01882._name_removed__res_0x7f190020);
                    c53482ZyA05.A1z(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19001b);
                    C1GE c1ge = C1GE.A03;
                    c53482ZyA05.A1l(c41681s6.A06(c1ge, C177688Wk.class, "SenderTile", null, 1803022739));
                    c53482ZyA05.A1f(c41681s6.A06(c1ge, C177688Wk.class, "SenderTile", null, -1932591986));
                    c53462Zw.A0D = EnumC53562a6.TWO_LETTER;
                    C2I4 c2i4 = C2I4.A02;
                    C24750yX.A0C(context);
                    c53462Zw.A08 = c2i4.A00(context);
                    c53462Zw.A06 = interfaceC187048r6.B0P().BCT();
                    c53462Zw.A04 = interfaceC187048r6.Af5().A01;
                    c53462Zw.A0A = A08;
                    C53462Zw c53462ZwA2N = c53482ZyA05.A2N();
                    C24750yX.A0F(c53462ZwA2N);
                    return c53462ZwA2N;
                }
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.communitymessaging.takedowns.anonymoussendertileview.AnonymousSenderTileViewImplementation");
                try {
                    try {
                        Boolean boolBZU = c8xk.A05.BZU("com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                        if (boolBZU != null) {
                            zA002 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA002 = (C2TE.A00 != i2 || (bool2 = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicInteger, i2) : bool2.booleanValue();
                        }
                        if (zA002) {
                            UserKey userKey3 = c8xk.A0A;
                            Message message2 = c8xk.A06;
                            ThreadSummary threadSummary2 = c8xk.A08;
                            C24750yX.A0G(message2, 1);
                            Object obj5 = (userKey3 == null || !((bool3 = message2.A1F) == null || !bool3.booleanValue() || C2TH.A07(threadSummary2))) ? C1Y5.A02 : C1Y5.A03;
                            c8xk.A01 = obj5;
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, -1763805368);
                            }
                            obj = c8xk.A01;
                            obj2 = C1Y5.A03;
                            try {
                                try {
                                    if (obj == obj2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.takedowns.anonymoussendertileview.AnonymousSenderTileViewImplementation", "getUserTileViewParams");
                                        Uri uriA04 = null;
                                        try {
                                            uriA04 = C0C4.A04(AbstractC93734aB.A0H(AbstractC10760Rg.A0V(C18M.A00(562), C01892.round_profile_placeholder_gray)).toString());
                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                        }
                                        Preconditions.checkNotNull(uriA04, C18M.A00(1982));
                                        c53512a1A00 = C53512a1.A00(uriA04);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        if (c8xk.A02 == null) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A02("messaging.threadview.defaults.usertileview.UserTileViewImplementation");
                                            try {
                                                try {
                                                    Boolean boolBZU2 = c8xk.A05.BZU("com.facebook.messaging.threadview.plugins.defaults.ThreadviewDefaultsKillSwitch");
                                                    if (boolBZU2 != null) {
                                                        zA00 = boolBZU2.booleanValue();
                                                    } else {
                                                        int i3 = C1Y5.A00;
                                                        zA00 = (C8ZS.A00 != i3 || (bool = C8ZS.A01) == null) ? C8ZS.A00(c1ye, atomicInteger, i3) : bool.booleanValue();
                                                    }
                                                    if (!zA00 || (userKey = c8xk.A0A) == null) {
                                                        obj3 = obj2;
                                                    } else {
                                                        c8xk.A00 = new UserTileViewImplementation(c8xk.A03, c8xk.A04, c8xk.A07, userKey, c8xk.A0C, c8xk.A0B);
                                                        obj3 = C1Y5.A02;
                                                    }
                                                    c8xk.A02 = obj3;
                                                    long j4 = c1ye.A00;
                                                    if (Systrace.A0F(j4)) {
                                                        C0CT.A00(j4, -1763805368);
                                                    }
                                                } finally {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e) {
                                                c8xk.A02 = obj2;
                                                throw e;
                                            }
                                        }
                                        if (c8xk.A02 != obj2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadview.defaults.usertileview.UserTileViewImplementation", "getUserTileViewParams");
                                            UserTileViewImplementation userTileViewImplementation = c8xk.A00;
                                            c53512a1A00 = C51282Os.A00(userTileViewImplementation.A02, (C51282Os) userTileViewImplementation.A01.A00.get(), userTileViewImplementation.A03, userTileViewImplementation.A05, userTileViewImplementation.A04);
                                            C24750yX.A0C(c53512a1A00);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            c1ye.A00();
                                            c53512a1A00 = null;
                                        }
                                    }
                                    C53482Zy c53482ZyA052 = C53462Zw.A05(c41681s6, interfaceC187048r6.B0P().BMV());
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("message_sender_user_tile_");
                                    if (participantInfo2 != null || (obj4 = participantInfo2.A0G.f3830id) == null) {
                                        obj4 = 0;
                                    }
                                    sb2.append(obj4);
                                    c53482ZyA052.A2A(sb2.toString());
                                    c53482ZyA052.A2P(c53512a1A00);
                                    int iBJE2 = interfaceC187048r6.BJE();
                                    C53462Zw c53462Zw2 = c53482ZyA052.A01;
                                    c53462Zw2.A02 = iBJE2;
                                    c53482ZyA052.A1a(interfaceC21992Adp != null ? c41681s6.A06(C1GE.A03, C177688Wk.class, "SenderTile", null, 1824915686) : null);
                                    c53482ZyA052.A1K(C01882._name_removed__res_0x7f190020);
                                    c53482ZyA052.A1A(C01882._name_removed__res_0x7f190020);
                                    c53482ZyA052.A1z(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19001b);
                                    C1GE c1ge2 = C1GE.A03;
                                    c53482ZyA052.A1l(c41681s6.A06(c1ge2, C177688Wk.class, "SenderTile", null, 1803022739));
                                    c53482ZyA052.A1f(c41681s6.A06(c1ge2, C177688Wk.class, "SenderTile", null, -1932591986));
                                    c53462Zw2.A0D = EnumC53562a6.TWO_LETTER;
                                    C2I4 c2i42 = C2I4.A02;
                                    C24750yX.A0C(context);
                                    c53462Zw2.A08 = c2i42.A00(context);
                                    c53462Zw2.A06 = interfaceC187048r6.B0P().BCT();
                                    c53462Zw2.A04 = interfaceC187048r6.Af5().A01;
                                    c53462Zw2.A0A = A08;
                                    C53462Zw c53462ZwA2N2 = c53482ZyA052.A2N();
                                    C24750yX.A0F(c53462ZwA2N2);
                                    return c53462ZwA2N2;
                                } catch (Throwable th) {
                                    th = th;
                                    if (!zA0F) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } catch (Exception e3) {
                    c8xk.A01 = C1Y5.A03;
                    throw e3;
                }
                C0CT.A00(j, i);
                throw th;
            } finally {
                c1ye.A00();
            }
        } finally {
            ComponentsSystrace.A00();
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C8XE();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC272018e.A05(68330);
        ((C8XE) abstractC64162vT).A00 = new C8XG(c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A07, this.A00, this.A06, this.A03, this.A04, this.A02, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
