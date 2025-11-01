package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinviteentrypoint.CommunityInviteEntrypointImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.bulkhidemenuitem.C0131x225285dd;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.navbarmenuitem.CommunitiesChatsDrawerFolderSectionMenuItemImplementation;
import com.facebook.messaging.marketplace.plugins.folder.navbarmenuitem.NavBarMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkdeletemenuitem.BulkDeleteMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkreadmenuitem.BulkReadMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkunreadmenuitem.BulkUnreadMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.multiselectmenuitem.MultiSelectMenuItemImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ENC implements InterfaceC76303ev {
    public ChannelCreationProminentMenuItemImplementation A01;
    public CommunityInfoEntrypointImplementation A02;
    public CommunityInviteEntrypointImplementation A03;
    public C0131x225285dd A04;
    public CommunitiesChatsDrawerFolderSectionMenuItemImplementation A05;
    public NavBarMenuItemImplementation A06;
    public BulkDeleteMenuItemImplementation A07;
    public BulkReadMenuItemImplementation A08;
    public BulkUnreadMenuItemImplementation A09;
    public MultiSelectMenuItemImplementation A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public final Context A0L;
    public final AbstractC10740Re A0M;
    public final C0X0 A0N;
    public final FbUserSession A0O;
    public final InterfaceC875145m A0Q;
    public final C3HG A0R;
    public final EnumC28011By A0S;
    public final ThreadKey A0T;
    public final MultiSelectBroadcastReceiver$BulkActionsConfig A0V;
    public final ParcelableSecondaryData A0W;
    public final C33901cz A0X;
    public final C4H2 A0P = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0U = C1YE.A01;

    public ENC(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C3HG c3hg, EnumC28011By enumC28011By, ThreadKey threadKey, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, ParcelableSecondaryData parcelableSecondaryData, C33901cz c33901cz) {
        this.A0L = context;
        this.A0W = parcelableSecondaryData;
        this.A0X = c33901cz;
        this.A0S = enumC28011By;
        this.A0Q = interfaceC875145m;
        this.A0N = c0x0;
        this.A0O = fbUserSession;
        this.A0T = threadKey;
        this.A0M = abstractC10740Re;
        this.A0R = c3hg;
        this.A0V = multiSelectBroadcastReceiver$BulkActionsConfig;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A06()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0B()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0C()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A0A()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A09()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0D()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A05()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A08()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A07()) {
                i11 = i10 + 1;
            }
            this.A00 = i11;
            i2 = i11;
        }
        return i2;
    }

    public static CommunityInviteEntrypointImplementation A01(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData) {
        C18P.A1J(context, interfaceC875145m);
        CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation = new CommunityInviteEntrypointImplementation();
        communityInviteEntrypointImplementation.A00 = context;
        communityInviteEntrypointImplementation.A05 = parcelableSecondaryData;
        communityInviteEntrypointImplementation.A02 = interfaceC875145m;
        communityInviteEntrypointImplementation.A04 = threadKey;
        communityInviteEntrypointImplementation.A01 = fbUserSession;
        communityInviteEntrypointImplementation.A03 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityInviteEntrypointImplementation;
    }

    public static CommunitiesChatsDrawerFolderSectionMenuItemImplementation A02(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m) {
        C18P.A1J(context, interfaceC875145m);
        CommunitiesChatsDrawerFolderSectionMenuItemImplementation communitiesChatsDrawerFolderSectionMenuItemImplementation = new CommunitiesChatsDrawerFolderSectionMenuItemImplementation();
        communitiesChatsDrawerFolderSectionMenuItemImplementation.A00 = context;
        communitiesChatsDrawerFolderSectionMenuItemImplementation.A01 = fbUserSession;
        communitiesChatsDrawerFolderSectionMenuItemImplementation.A02 = interfaceC875145m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communitiesChatsDrawerFolderSectionMenuItemImplementation;
    }

    public static MultiSelectMenuItemImplementation A03(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By) {
        C24750yX.A0G(context, 1);
        MultiSelectMenuItemImplementation multiSelectMenuItemImplementation = new MultiSelectMenuItemImplementation();
        multiSelectMenuItemImplementation.A00 = context;
        multiSelectMenuItemImplementation.A02 = enumC28011By;
        multiSelectMenuItemImplementation.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return multiSelectMenuItemImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0056 A[Catch: Exception -> 0x00a9, all -> 0x00af, TryCatch #0 {Exception -> 0x00a9, blocks: (B:60:0x0010, B:62:0x0018, B:64:0x0034, B:66:0x003e, B:68:0x0042, B:70:0x004c, B:75:0x005c, B:77:0x0060, B:79:0x006a, B:81:0x0070, B:83:0x0076, B:85:0x0080, B:86:0x0082, B:88:0x008e, B:90:0x0096, B:94:0x009d, B:73:0x0058, B:72:0x0056), top: B:106:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Long lValueOf;
        ENH enh;
        String str;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.communitymessaging.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0P, c1ye, atomicIntegerA15)) {
                        EnumC28011By enumC28011By = this.A0S;
                        ParcelableSecondaryData parcelableSecondaryData = this.A0W;
                        Context context = this.A0L;
                        C33901cz c33901cz = this.A0X;
                        FbUserSession fbUserSession = this.A0O;
                        C24750yX.A0G(enumC28011By, 0);
                        C18Q.A0J(1, parcelableSecondaryData, context, c33901cz, fbUserSession);
                        CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData != null) {
                            long j = communityExtraData.A00;
                            CommunityExtraData communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                            if (communityExtraData2 == null || (str = communityExtraData2.A07) == null) {
                                lValueOf = null;
                            } else {
                                long j2 = Long.parseLong(str);
                                lValueOf = Long.valueOf(j2);
                                if (lValueOf != null && C1289065j.A01(Long.valueOf(j), j2)) {
                                    obj = C1Y5.A03;
                                    this.A0B = obj;
                                }
                            }
                            if (enumC28011By == EnumC28011By.A0E) {
                                Long lValueOf2 = Long.valueOf(j);
                                if (AbstractC27817D5s.A00(fbUserSession, lValueOf2) || AbstractC27817D5s.A01(fbUserSession, lValueOf2) || AbstractC27817D5s.A02(fbUserSession, lValueOf2, lValueOf)) {
                                    ENH enh2 = (ENH) c33901cz.A02(null, ENH.class);
                                    if (AbstractC22719AqN.A00(Integer.valueOf(enh2 != null ? enh2.A00 : 0)) != C0RG.A01 && ((enh = (ENH) c33901cz.A02(null, ENH.class)) == null || !enh.A04)) {
                                        this.A01 = new ChannelCreationProminentMenuItemImplementation(context, fbUserSession, this.A0Q, parcelableSecondaryData);
                                        obj = C1Y5.A02;
                                    }
                                    this.A0B = obj;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0059 A[Catch: Exception -> 0x005c, all -> 0x0062, TRY_LEAVE, TryCatch #1 {Exception -> 0x005c, blocks: (B:35:0x0010, B:37:0x0018, B:39:0x002e, B:41:0x003b, B:43:0x0049, B:44:0x0056, B:45:0x0059), top: B:57:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.communitymessaging.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0P, c1ye, atomicIntegerA15)) {
                        Context context = this.A0L;
                        ParcelableSecondaryData parcelableSecondaryData = this.A0W;
                        EnumC28011By enumC28011By = this.A0S;
                        FbUserSession fbUserSession = this.A0O;
                        AbstractC93764aE.A0j(1, parcelableSecondaryData, enumC28011By, fbUserSession);
                        CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData != null) {
                            long j = communityExtraData.A00;
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            if (enumC28011By == EnumC28011By.A0E && ((C52712Wn) c29931LmA0L.get()).A00(53, j)) {
                                this.A02 = new CommunityInfoEntrypointImplementation(context, this.A0M, fbUserSession, parcelableSecondaryData, this.A0X);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0C = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0046 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:38:0x0010, B:40:0x0018, B:42:0x002e, B:47:0x0049, B:49:0x0059, B:50:0x0063, B:46:0x0046), top: B:62:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.communitymessaging.channellist.communityinviteentrypoint.CommunityInviteEntrypointImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0P, c1ye, atomicIntegerA15)) {
                        Context context = this.A0L;
                        ParcelableSecondaryData parcelableSecondaryData = this.A0W;
                        ThreadKey threadKey = this.A0T;
                        FbUserSession fbUserSession = this.A0O;
                        C18O.A1L(parcelableSecondaryData, 1, fbUserSession);
                        CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData != null) {
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            if (C1289065j.A00.A03(Long.parseLong(communityExtraData.A07)) && threadKey != null && ((C52712Wn) c29931LmA0L.get()).A00(27, communityExtraData.A00)) {
                                this.A03 = A01(context, fbUserSession, this.A0Q, threadKey, parcelableSecondaryData);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0D = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0035 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:43:0x0012, B:45:0x001a, B:55:0x0038, B:57:0x0043, B:59:0x0047, B:60:0x0054, B:54:0x0035, B:46:0x001f, B:48:0x0025, B:50:0x0029, B:51:0x002e), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.bulkhidemenuitem.CommunitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.CommunitymessagingCommunitieschatsdrawerfoldersectionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        AbstractC93754aD.A1N(enumC28011By, multiSelectBroadcastReceiver$BulkActionsConfig, 1);
                        if (multiSelectBroadcastReceiver$BulkActionsConfig.A06 && enumC28011By == EnumC28011By.A0F) {
                            this.A04 = new C0131x225285dd(this.A0O, this.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0E = obj;
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0062 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:44:0x0012, B:46:0x001a, B:54:0x0034, B:56:0x0045, B:58:0x0051, B:60:0x0055, B:62:0x0064, B:61:0x0062, B:47:0x001f, B:49:0x0025, B:51:0x0029, B:52:0x002e), top: B:74:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.navbarmenuitem.CommunitiesChatsDrawerFolderSectionMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.CommunitymessagingCommunitieschatsdrawerfoldersectionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        FbUserSession fbUserSession = this.A0O;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        C24750yX.A0G(enumC28011By, 0);
                        C24750yX.A0H(fbUserSession, 1, multiSelectBroadcastReceiver$BulkActionsConfig);
                        if (!multiSelectBroadcastReceiver$BulkActionsConfig.A06) {
                            C272118f.A01(99777);
                            if (C124205t1.A00() && enumC28011By == EnumC28011By.A0F) {
                                this.A05 = A02(this.A0L, fbUserSession, this.A0Q);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0F = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0035 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:43:0x0012, B:45:0x001a, B:55:0x0038, B:57:0x0043, B:59:0x0047, B:60:0x0054, B:54:0x0035, B:46:0x001f, B:48:0x0025, B:50:0x0029, B:51:0x002e), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.marketplace.folder.navbarmenuitem.NavBarMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.marketplace.plugins.folder.MarketplaceFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC78503kn.A00 != i || (bool = AbstractC78503kn.A01) == null) ? AbstractC78503kn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        AbstractC93754aD.A1N(enumC28011By, multiSelectBroadcastReceiver$BulkActionsConfig, 1);
                        if (multiSelectBroadcastReceiver$BulkActionsConfig.A06 || enumC28011By != EnumC28011By.A0O) {
                            obj = C1Y5.A03;
                        } else {
                            this.A06 = new NavBarMenuItemImplementation(this.A0O, this.A0L);
                            obj = C1Y5.A02;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0035 A[Catch: Exception -> 0x005f, all -> 0x0065, TryCatch #0 {Exception -> 0x005f, blocks: (B:47:0x0012, B:49:0x001a, B:59:0x0038, B:61:0x0043, B:63:0x0047, B:65:0x004b, B:67:0x004f, B:68:0x005c, B:58:0x0035, B:50:0x001f, B:52:0x0025, B:54:0x0029, B:55:0x002e), top: B:80:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.threadlist.multiselect.folder.bulkdeletemenuitem.BulkDeleteMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.threadlist.multiselect.plugins.folder.ThreadlistMultiselectFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33612FsW.A00 != i || (bool = AbstractC33612FsW.A01) == null) ? AbstractC33612FsW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        AbstractC93754aD.A1N(enumC28011By, multiSelectBroadcastReceiver$BulkActionsConfig, 1);
                        if (multiSelectBroadcastReceiver$BulkActionsConfig.A06 && !multiSelectBroadcastReceiver$BulkActionsConfig.A01 && (enumC28011By == EnumC28011By.A0O || enumC28011By == EnumC28011By.A09)) {
                            this.A07 = new BulkDeleteMenuItemImplementation(this.A0O, this.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0035 A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:48:0x0012, B:50:0x001a, B:60:0x0038, B:62:0x0043, B:64:0x0047, B:66:0x004b, B:68:0x004f, B:70:0x0053, B:71:0x0060, B:59:0x0035, B:51:0x001f, B:53:0x0025, B:55:0x0029, B:56:0x002e), top: B:83:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.threadlist.multiselect.folder.bulkreadmenuitem.BulkReadMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.threadlist.multiselect.plugins.folder.ThreadlistMultiselectFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33612FsW.A00 != i || (bool = AbstractC33612FsW.A01) == null) ? AbstractC33612FsW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        AbstractC93754aD.A1N(enumC28011By, multiSelectBroadcastReceiver$BulkActionsConfig, 1);
                        if ((enumC28011By == EnumC28011By.A0O || enumC28011By == EnumC28011By.A09) && multiSelectBroadcastReceiver$BulkActionsConfig.A06 && (multiSelectBroadcastReceiver$BulkActionsConfig.A00 == 0 || multiSelectBroadcastReceiver$BulkActionsConfig.A05)) {
                            this.A08 = new BulkReadMenuItemImplementation(this.A0O, this.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0035 A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:48:0x0012, B:50:0x001a, B:60:0x0038, B:62:0x0043, B:64:0x0047, B:66:0x004b, B:68:0x004f, B:70:0x0053, B:71:0x0060, B:59:0x0035, B:51:0x001f, B:53:0x0025, B:55:0x0029, B:56:0x002e), top: B:83:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.threadlist.multiselect.folder.bulkunreadmenuitem.BulkUnreadMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.threadlist.multiselect.plugins.folder.ThreadlistMultiselectFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33612FsW.A00 != i || (bool = AbstractC33612FsW.A01) == null) ? AbstractC33612FsW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        AbstractC93754aD.A1N(enumC28011By, multiSelectBroadcastReceiver$BulkActionsConfig, 1);
                        if ((enumC28011By == EnumC28011By.A0O || enumC28011By == EnumC28011By.A09) && multiSelectBroadcastReceiver$BulkActionsConfig.A06 && multiSelectBroadcastReceiver$BulkActionsConfig.A00 != 0 && !multiSelectBroadcastReceiver$BulkActionsConfig.A05) {
                            this.A09 = new BulkUnreadMenuItemImplementation(this.A0O, this.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0060 A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #1 {Exception -> 0x0075, blocks: (B:47:0x0012, B:49:0x001a, B:57:0x0034, B:61:0x0056, B:67:0x0063, B:68:0x0072, B:65:0x005f, B:66:0x0060, B:50:0x001f, B:52:0x0025, B:54:0x0029, B:55:0x002e), top: B:80:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0U;
            c1ye.A02("messaging.threadlist.multiselect.folder.multiselectmenuitem.MultiSelectMenuItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0P.BZU("com.facebook.messaging.threadlist.multiselect.plugins.folder.ThreadlistMultiselectFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33612FsW.A00 != i || (bool = AbstractC33612FsW.A01) == null) ? AbstractC33612FsW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0O;
                        EnumC28011By enumC28011By = this.A0S;
                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(enumC28011By, 1);
                        C24750yX.A0G(multiSelectBroadcastReceiver$BulkActionsConfig, 2);
                        AbstractC33392Fol abstractC33392Fol = AbstractC33392Fol.$redex_init_class;
                        int iOrdinal = enumC28011By.ordinal();
                        if ((iOrdinal == 14 || iOrdinal == 4) && !multiSelectBroadcastReceiver$BulkActionsConfig.A06) {
                            C272118f.A01(67967);
                            C30440ENe.A00.A04(enumC28011By);
                            this.A0A = A03(this.A0L, fbUserSession, enumC28011By);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0064  */
    @Override // p000X.InterfaceC76303ev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList Ayz() {
        IFG ifg;
        long j;
        Long lValueOf;
        String str;
        int i;
        int i2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0U;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "getMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation", "getMenuItem");
                    try {
                        ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation = this.A01;
                        C26313CbM c26313CbM = (C26313CbM) AbstractC272018e.A05(82810);
                        ParcelableSecondaryData parcelableSecondaryData = channelCreationProminentMenuItemImplementation.A04;
                        CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData == null || (lValueOf = Long.valueOf((j = communityExtraData.A00))) == null) {
                            throw AnonymousClass001.A0P("community shouldn't be null");
                        }
                        CommunityExtraData communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData2 == null || (str = communityExtraData2.A07) == null) {
                            throw AnonymousClass001.A0P(C18M.A00(27));
                        }
                        FbUserSession fbUserSession = channelCreationProminentMenuItemImplementation.A01;
                        Long lA0c = C18O.A0c(str);
                        if (!AbstractC27817D5s.A00(fbUserSession, lValueOf)) {
                            boolean z = AbstractC27817D5s.A01(fbUserSession, lValueOf);
                            int iIntValue = (AbstractC27817D5s.A02(fbUserSession, lValueOf, lA0c) ? C0RG.A00 : z ? C0RG.A0C : C0RG.A01).intValue();
                            if (iIntValue != 0) {
                                i = 2132017876;
                                if (iIntValue != 1) {
                                    i = 2132017882;
                                }
                            } else {
                                i = 2132017880;
                            }
                            if (iIntValue != 0) {
                                i2 = 2132017875;
                                if (iIntValue != 1) {
                                    i2 = 2132017881;
                                }
                            } else {
                                i2 = 2132017879;
                            }
                            arrayListA0u.add(new C22805Ary(null, new C28223DQv(fbUserSession, c26313CbM, channelCreationProminentMenuItemImplementation, str, j), 9, i, AbstractC93754aD.A0O().A04(EnumC34131dQ.A5n), i2, false));
                            C18P.A18(c1ye);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.communityinviteentrypoint.CommunityInviteEntrypointImplementation", "getMenuItem");
                    CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation = this.A03;
                    arrayListA0u.add(new C22805Ary(null, new C35529Gts(C273318u.A00(82871), communityInviteEntrypointImplementation, C18P.A0i()), 14, 0, AbstractC165617oR.A0D(communityInviteEntrypointImplementation.A03).A04(EnumC34131dQ.A3i), 2132021665, false));
                    C18P.A18(c1ye);
                }
                if (A0B()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.multiselect.folder.bulkreadmenuitem.BulkReadMenuItemImplementation", "getMenuItem");
                    BulkReadMenuItemImplementation bulkReadMenuItemImplementation = this.A08;
                    MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = this.A0V;
                    arrayListA0u.add(new C22805Ary(null, new C35530Gtt(multiSelectBroadcastReceiver$BulkActionsConfig, bulkReadMenuItemImplementation, 2), 17, 2132019508, AbstractC22360AkL.A0K(multiSelectBroadcastReceiver$BulkActionsConfig, 0).A04(EnumC34131dQ.A2v), 2132019508, false));
                    C18P.A18(c1ye);
                }
                if (A0C()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.multiselect.folder.bulkunreadmenuitem.BulkUnreadMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(new C22805Ary(null, new C35528Gtr(this.A09, 5), 18, 2132019509, AbstractC93754aD.A0O().A04(EnumC34131dQ.A2t), 2132019509, false));
                    C18P.A18(c1ye);
                }
                if (A0A()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.multiselect.folder.bulkdeletemenuitem.BulkDeleteMenuItemImplementation", "getMenuItem");
                    BulkDeleteMenuItemImplementation bulkDeleteMenuItemImplementation = this.A07;
                    MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0V;
                    arrayListA0u.add(new C22805Ary(null, new C35530Gtt(multiSelectBroadcastReceiver$BulkActionsConfig2, bulkDeleteMenuItemImplementation, 1), 19, 2132019504, AbstractC22360AkL.A0K(multiSelectBroadcastReceiver$BulkActionsConfig2, 0).A01(), 2132019504, false));
                    C18P.A18(c1ye);
                }
                if (A09()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.marketplace.folder.navbarmenuitem.NavBarMenuItemImplementation", "getMenuItem");
                    NavBarMenuItemImplementation navBarMenuItemImplementation = this.A06;
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    C273418w c273418wA00 = C27791Ba.A00(navBarMenuItemImplementation.A00, 99756);
                    C03G c03g = new C03G();
                    c03g.element = EnumC34131dQ.A0J;
                    if (C18N.A1X(C1CO.A08(), 36320545557463567L)) {
                        c03g.element = EnumC34131dQ.A4v;
                    }
                    arrayListA0u.add(new C22805Ary(null, new C28222DQu(2, navBarMenuItemImplementation, c03g, c273418wA00), 8, 2132022461, c45761zkA0O.A04((EnumC34131dQ) c03g.element), 2132022461, false));
                    C18P.A18(c1ye);
                }
                if (A0D()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.multiselect.folder.multiselectmenuitem.MultiSelectMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(new C22805Ary(null, new C35528Gtr(this.A0A, 6), 16, 2132028771, AbstractC93754aD.A0O().A04(EnumC34131dQ.A2o), 2132028771, false));
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation", "getMenuItem");
                    CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation = this.A02;
                    CommunityExtraData communityExtraDataA0a = AbstractC22358AkJ.A0a(communityInfoEntrypointImplementation.A04);
                    if (communityExtraDataA0a != null) {
                        long j2 = communityExtraDataA0a.A00;
                        if (Long.valueOf(j2) != null) {
                            C42271tO c42271tO = null;
                            int iA04 = AbstractC93754aD.A0O().A04(((C52712Wn) AbstractC29061Hl.A06(communityInfoEntrypointImplementation.A02, 67855)).A00(77, j2) ? EnumC34131dQ.A6q : EnumC34131dQ.A4U);
                            ENE ene = new ENE(communityInfoEntrypointImplementation, j2);
                            ENH enh = (ENH) communityInfoEntrypointImplementation.A05.A02(null, ENH.class);
                            if (enh != null && (ifg = enh.A02) != null && ifg.A00 > 0) {
                                c42271tO = new C42271tO(1, AbstractC165597oP.A00(69));
                            }
                            arrayListA0u.add(new C22805Ary(c42271tO, ene, 13, 0, iA04, 2132020395, false));
                            C18P.A18(c1ye);
                        }
                    }
                    throw AnonymousClass001.A0O();
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.navbarmenuitem.CommunitiesChatsDrawerFolderSectionMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(new C22805Ary(null, new C35528Gtr(this.A05, 2), 20, 2132021128, AbstractC93754aD.A0O().A04(EnumC34131dQ.A5n), 2132021128, false));
                    C18P.A18(c1ye);
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.bulkhidemenuitem.CommunitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(new C22805Ary(null, new C35528Gtr(this.A04, 1), 21, 2132020344, 0, 2132020343, true));
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC76303ev
    public void DDt() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0U;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "subscribe");
        try {
            if (A05()) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation", "subscribe");
                    try {
                        CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation = this.A02;
                        Parcelable parcelableA01 = ParcelableSecondaryData.A01(communityInfoEntrypointImplementation.A04, CommunityExtraData.class, null);
                        if (parcelableA01 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        CommunityExtraData communityExtraData = (CommunityExtraData) parcelableA01;
                        long j = communityExtraData.A00;
                        Long.parseLong(communityExtraData.A07);
                        FbUserSession fbUserSession = communityInfoEntrypointImplementation.A02;
                        if (((C52712Wn) AbstractC29061Hl.A06(fbUserSession, 67855)).A00(93, j)) {
                            ((C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699)).A0A(null, j);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC76303ev
    public void DHE() {
        C18N.A19();
        C1YE c1ye = this.A0U;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "unsubscribe");
        c1ye.A00();
    }
}
