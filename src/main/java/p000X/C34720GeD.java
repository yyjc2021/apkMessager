package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationmenu.ChannelCreationFoldersMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.deletecategoryitem.DeleteCategoryItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.renamecategoryitem.RenameCategoryItemImplementation;
import com.facebook.messaging.inboxfolders.plugins.interfaces.menu.model.FolderMenuParentSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeD */
/* loaded from: classes7.dex */
public final class C34720GeD implements InterfaceC76303ev {
    public ChannelCreationFoldersMenuItemImplementation A01;
    public DeleteCategoryItemImplementation A02;
    public RenameCategoryItemImplementation A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Context A07;
    public final AbstractC10740Re A08;
    public final C0X0 A09;
    public final FbUserSession A0A;
    public final InterfaceC875145m A0C;
    public final C3HG A0D;
    public final EnumC28011By A0E;
    public final ThreadKey A0F;
    public final MultiSelectBroadcastReceiver$BulkActionsConfig A0H;
    public final ParcelableSecondaryData A0I;
    public final C33901cz A0J;
    public final Long A0K;
    public final C4H2 A0B = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0G = C1YE.A01;

    public C34720GeD(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C3HG c3hg, EnumC28011By enumC28011By, ThreadKey threadKey, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, ParcelableSecondaryData parcelableSecondaryData, C33901cz c33901cz, Long l) {
        this.A07 = context;
        this.A0I = parcelableSecondaryData;
        this.A0J = c33901cz;
        this.A0E = enumC28011By;
        this.A0C = interfaceC875145m;
        this.A09 = c0x0;
        this.A0A = fbUserSession;
        this.A0F = threadKey;
        this.A0K = l;
        this.A08 = abstractC10740Re;
        this.A0D = c3hg;
        this.A0H = multiSelectBroadcastReceiver$BulkActionsConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x004c A[Catch: Exception -> 0x004f, all -> 0x0055, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:32:0x0010, B:34:0x0018, B:36:0x0022, B:37:0x0049, B:38:0x004c), top: B:50:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        if (this.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0G;
            c1ye.A02("messaging.communitymessaging.channellist.channelcreationmenu.ChannelCreationFoldersMenuItemImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0B, c1ye, atomicIntegerA15)) {
                        EnumC28011By enumC28011By = this.A0E;
                        C24750yX.A0G(enumC28011By, 0);
                        if (enumC28011By == EnumC28011By.A0D) {
                            ParcelableSecondaryData parcelableSecondaryData = this.A0I;
                            InterfaceC875145m interfaceC875145m = this.A0C;
                            Long l = this.A0K;
                            Context context = this.A07;
                            FbUserSession fbUserSession = this.A0A;
                            C24750yX.A0G(parcelableSecondaryData, 1);
                            AbstractC22361AkM.A0y(2, interfaceC875145m, context, fbUserSession);
                            ChannelCreationFoldersMenuItemImplementation channelCreationFoldersMenuItemImplementation = new ChannelCreationFoldersMenuItemImplementation();
                            channelCreationFoldersMenuItemImplementation.A03 = parcelableSecondaryData;
                            channelCreationFoldersMenuItemImplementation.A02 = interfaceC875145m;
                            channelCreationFoldersMenuItemImplementation.A04 = l;
                            channelCreationFoldersMenuItemImplementation.A00 = context;
                            channelCreationFoldersMenuItemImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A01 = channelCreationFoldersMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A04 = obj;
                    }
                } catch (Exception e) {
                    this.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0075 A[Catch: Exception -> 0x007a, all -> 0x0080, TryCatch #1 {Exception -> 0x007a, blocks: (B:46:0x0012, B:48:0x001a, B:56:0x0034, B:58:0x0043, B:61:0x0049, B:63:0x0053, B:65:0x0057, B:67:0x0077, B:66:0x0075, B:49:0x001f, B:51:0x0025, B:53:0x0029, B:54:0x002e), top: B:79:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ENH enh;
        if (this.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0G;
            c1ye.A02("messaging.communitymessaging.channelorganization.managecategorymenuitems.deletecategoryitem.DeleteCategoryItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.CommunitymessagingChannelorganizationManagecategorymenuitemsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33570Fro.A00 != i || (bool = AbstractC33570Fro.A01) == null) ? AbstractC33570Fro.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0E;
                        ThreadKey threadKey = this.A0F;
                        Long l = this.A0K;
                        C33901cz c33901cz = this.A0J;
                        int iA0A = AbstractC165627oS.A0A(enumC28011By, c33901cz, 0);
                        if (threadKey == null || enumC28011By != EnumC28011By.A0D || l == null || (enh = (ENH) c33901cz.A01(ENH.class)) == null || enh.A03 == null) {
                            obj = C1Y5.A03;
                        } else {
                            C0X0 c0x0 = this.A09;
                            ParcelableSecondaryData parcelableSecondaryData = this.A0I;
                            C18O.A1M(c0x0, iA0A, parcelableSecondaryData);
                            DeleteCategoryItemImplementation deleteCategoryItemImplementation = new DeleteCategoryItemImplementation();
                            deleteCategoryItemImplementation.A04 = l;
                            deleteCategoryItemImplementation.A01 = threadKey;
                            deleteCategoryItemImplementation.A00 = c0x0;
                            deleteCategoryItemImplementation.A02 = parcelableSecondaryData;
                            deleteCategoryItemImplementation.A03 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = deleteCategoryItemImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A05 = obj;
                    }
                } catch (Exception e) {
                    this.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:47:0x0012, B:49:0x001a, B:57:0x0034, B:59:0x0041, B:62:0x0047, B:64:0x0051, B:66:0x0055, B:68:0x0075, B:67:0x0073, B:50:0x001f, B:52:0x0025, B:54:0x0029, B:55:0x002e), top: B:80:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ENH enh;
        if (this.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0G;
            c1ye.A02("messaging.communitymessaging.channelorganization.managecategorymenuitems.renamecategoryitem.RenameCategoryItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.CommunitymessagingChannelorganizationManagecategorymenuitemsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33570Fro.A00 != i || (bool = AbstractC33570Fro.A01) == null) ? AbstractC33570Fro.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC28011By enumC28011By = this.A0E;
                        ThreadKey threadKey = this.A0F;
                        Long l = this.A0K;
                        C33901cz c33901cz = this.A0J;
                        AbstractC93754aD.A1L(enumC28011By, c33901cz);
                        if (threadKey == null || enumC28011By != EnumC28011By.A0D || l == null || (enh = (ENH) c33901cz.A01(ENH.class)) == null || enh.A03 == null) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A0A;
                            C0X0 c0x0 = this.A09;
                            C24750yX.A0H(fbUserSession, 1, c0x0);
                            RenameCategoryItemImplementation renameCategoryItemImplementation = new RenameCategoryItemImplementation();
                            renameCategoryItemImplementation.A01 = fbUserSession;
                            renameCategoryItemImplementation.A00 = c0x0;
                            renameCategoryItemImplementation.A02 = threadKey;
                            renameCategoryItemImplementation.A04 = l;
                            renameCategoryItemImplementation.A03 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = renameCategoryItemImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A06 = obj;
                    }
                } catch (Exception e) {
                    this.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A06 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r5v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    @Override // p000X.InterfaceC76303ev
    public ArrayList Ayz() {
        String str;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0G;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "getMenuItem");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                int i3 = A1N;
                if (A00()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A01()) {
                    i4 = i3 + 1;
                }
                this.A00 = i4;
                i2 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channelorganization.managecategorymenuitems.renamecategoryitem.RenameCategoryItemImplementation", "getMenuItem");
                    try {
                        RenameCategoryItemImplementation renameCategoryItemImplementation = this.A03;
                        ParcelableSecondaryData parcelableSecondaryData = this.A0I;
                        C24750yX.A0G(parcelableSecondaryData, 0);
                        arrayListA0u.add(new C22805Ary(null, new C35530Gtt(AbstractC22358AkJ.A0a(parcelableSecondaryData), renameCategoryItemImplementation, 0), 7, 2132019814, 0, 2132019813, false));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channelcreationmenu.ChannelCreationFoldersMenuItemImplementation", "getMenuItem");
                    ChannelCreationFoldersMenuItemImplementation channelCreationFoldersMenuItemImplementation = this.A01;
                    FolderMenuParentSurface folderMenuParentSurface = (FolderMenuParentSurface) ParcelableSecondaryData.A01(channelCreationFoldersMenuItemImplementation.A03, FolderMenuParentSurface.class, null);
                    if (folderMenuParentSurface == null || (str = folderMenuParentSurface.A00) == null) {
                        str = "channel_list_menu";
                    }
                    arrayListA0u.add(new C22805Ary(null, new C35531Gtu(str, channelCreationFoldersMenuItemImplementation, 0), 0, 2132017878, 0, 2132017877, false));
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channelorganization.managecategorymenuitems.deletecategoryitem.DeleteCategoryItemImplementation", "getMenuItem");
                    DeleteCategoryItemImplementation deleteCategoryItemImplementation = this.A02;
                    CommunityExtraData communityExtraDataA0a = AbstractC22358AkJ.A0a(deleteCategoryItemImplementation.A02);
                    arrayListA0u.add(new C22805Ary(null, new C35531Gtu(communityExtraDataA0a != null ? communityExtraDataA0a.A07 : null, deleteCategoryItemImplementation, 1), 6, 2132019812, 0, 2132019811, false));
                }
                while (true) {
                    int size = arrayListA0u.size();
                    int i5 = this.A00;
                    int i6 = i5;
                    if (i5 == -1) {
                        ?? A1N2 = AnonymousClass001.A1N(A02() ? 1 : 0);
                        int i7 = A1N2;
                        if (A00()) {
                            i7 = A1N2 + 1;
                        }
                        int i8 = i7;
                        if (A01()) {
                            i8 = i7 + 1;
                        }
                        this.A00 = i8;
                        i6 = i8;
                    }
                    if (size >= i6) {
                        return arrayListA0u;
                    }
                    arrayListA0u.add(null);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC76303ev
    public void DDt() {
        C18N.A19();
        C1YE c1ye = this.A0G;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "subscribe");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC76303ev
    public void DHE() {
        C18N.A19();
        C1YE c1ye = this.A0G;
        c1ye.A05("messaging.inboxfolders.menu.FoldersMenuItemInterfaceSpec", "unsubscribe");
        c1ye.A00();
    }
}
