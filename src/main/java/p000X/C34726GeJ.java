package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.AiCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.aicreationfolder.folderitem.AiCreationFolderItem;
import com.facebook.messaging.navigation.plugins.aihomefolder.folderitem.AiHomeFolderItem;
import com.facebook.messaging.navigation.plugins.friendrequestsfolder.folderitem.FriendRequestsFolderItem;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeJ */
/* loaded from: classes7.dex */
public final class C34726GeJ implements InterfaceC36368HPt {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public HNK A05;
    public C1YE A06;
    public AiCreationFolderItem A07;
    public AiHomeFolderItem A08;
    public FriendRequestsFolderItem A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    /* JADX WARN: Removed duplicated region for block: B:76:0x0052 A[Catch: Exception -> 0x009e, all -> 0x00a4, TryCatch #0 {Exception -> 0x009e, blocks: (B:57:0x0012, B:59:0x0016, B:61:0x001c, B:77:0x0055, B:79:0x0071, B:81:0x007b, B:82:0x0094, B:76:0x0052, B:62:0x0021, B:64:0x0027, B:66:0x002b, B:67:0x0030, B:73:0x0049, B:70:0x0036, B:72:0x0046, B:86:0x009a, B:87:0x009d), top: B:99:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.aicreationfolder.folderitem.AiCreationFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.aicreationfolder.NavigationAicreationfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32604FRc.A00;
                        if (i2 != i || (bool = AbstractC32604FRc.A01) == null) {
                            if (AbstractC32604FRc.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.navigation.aicreationfolder.NavigationAicreationfolderKillSwitch");
                                try {
                                    try {
                                        AbstractC32604FRc.A01 = true;
                                        AbstractC32604FRc.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32604FRc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        C34781ei.A02(AbstractC22359AkK.A0U());
                        if (!C18N.A1X(C1CO.A03(), 72340890081892468L) || AbstractC30428EMr.A00().A01() == null) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            CKX ckx = this.A04;
                            C24750yX.A0J(context, ckx);
                            AiCreationFolderItem aiCreationFolderItem = new AiCreationFolderItem();
                            aiCreationFolderItem.A01 = fbUserSession;
                            aiCreationFolderItem.A00 = context;
                            aiCreationFolderItem.A02 = ckx;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = aiCreationFolderItem;
                            obj = C1Y5.A02;
                        }
                        this.A0A = obj;
                    }
                } catch (Exception e2) {
                    this.A0A = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0052 A[Catch: Exception -> 0x0092, all -> 0x0098, TryCatch #3 {Exception -> 0x0092, blocks: (B:57:0x0012, B:59:0x0016, B:61:0x001c, B:77:0x0055, B:79:0x0065, B:81:0x006f, B:82:0x0088, B:76:0x0052, B:62:0x0021, B:64:0x0027, B:66:0x002b, B:67:0x0030, B:73:0x0049, B:70:0x0036, B:72:0x0046, B:86:0x008e, B:87:0x0091), top: B:101:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.aihomefolder.folderitem.AiHomeFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.aihomefolder.NavigationAihomefolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32605FRd.A00;
                        if (i2 != i || (bool = AbstractC32605FRd.A01) == null) {
                            if (AbstractC32605FRd.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.navigation.aihomefolder.NavigationAihomefolderKillSwitch");
                                try {
                                    try {
                                        AbstractC32605FRd.A01 = true;
                                        AbstractC32605FRd.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32605FRd.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        if (!AbstractC22359AkK.A0U().A16(fbUserSession) || AbstractC30428EMr.A00().A01() == null) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            CKX ckx = this.A04;
                            C24750yX.A0J(context, ckx);
                            AiHomeFolderItem aiHomeFolderItem = new AiHomeFolderItem();
                            aiHomeFolderItem.A01 = fbUserSession;
                            aiHomeFolderItem.A00 = context;
                            aiHomeFolderItem.A02 = ckx;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = aiHomeFolderItem;
                            obj = C1Y5.A02;
                        }
                        this.A0B = obj;
                    }
                } catch (Exception e2) {
                    this.A0B = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.friendrequestsfolder.folderitem.FriendRequestsFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.friendrequestsfolder.NavigationFriendrequestsfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32607FRf.A00;
                        if (i2 != i || (bool = AbstractC32607FRf.A01) == null) {
                            if (AbstractC32607FRf.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.navigation.friendrequestsfolder.NavigationFriendrequestsfolderKillSwitch");
                                try {
                                    try {
                                        AbstractC32607FRf.A01 = true;
                                        AbstractC32607FRf.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32607FRf.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A02;
                        Context context = this.A01;
                        CKX ckx = this.A04;
                        AbstractC93764aE.A0j(1, context, fbUserSession, ckx);
                        FriendRequestsFolderItem friendRequestsFolderItem = new FriendRequestsFolderItem();
                        friendRequestsFolderItem.A00 = context;
                        friendRequestsFolderItem.A01 = fbUserSession;
                        friendRequestsFolderItem.A03 = ckx;
                        friendRequestsFolderItem.A02 = AbstractC29061Hl.A02(fbUserSession, 82499);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = friendRequestsFolderItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0C = obj;
                } catch (Exception e2) {
                    this.A0C = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v46, types: [boolean, int] */
    @Override // p000X.InterfaceC36368HPt
    public ArrayList ApF(C0Kf c0Kf) {
        Integer num;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "getFolder");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A00()) {
                    i4 = i3 + 1;
                }
                this.A00 = i4;
                i2 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.friendrequestsfolder.folderitem.FriendRequestsFolderItem", "getFolder");
                    try {
                        FriendRequestsFolderItem friendRequestsFolderItem = this.A09;
                        C477828k c477828k = (C477828k) C273418w.A0D(friendRequestsFolderItem.A02);
                        Context context = friendRequestsFolderItem.A00;
                        c477828k.A04(context);
                        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0J);
                        C52 c52A0Y = ECG.A0Y(EnumC34131dQ.A3e);
                        String strA0t = C18N.A0t(context, 2132030341);
                        FbUserSession fbUserSession = friendRequestsFolderItem.A01;
                        C186328po c186328po = ((C477828k) C273418w.A0D(friendRequestsFolderItem.A02)).A00;
                        ECI.A1E(c0Kf, new BRJ(context, friendRequestsFolderItem.A03, c52A0Y, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, new C478428q().A00(), (c186328po == null || (num = (Integer) c186328po.A02) == null) ? 0 : num.intValue()), null, strA0t, null), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.aihomefolder.folderitem.AiHomeFolderItem", "getFolder");
                    AiHomeFolderItem aiHomeFolderItem = this.A08;
                    C272118f.A01(66034);
                    FbUserSession fbUserSession2 = aiHomeFolderItem.A01;
                    if (C18N.A1X(C1CO.A05(fbUserSession2), 72340211478827510L)) {
                        AbstractC30195ECn.A00().A01(aiHomeFolderItem.A00, C2ON.A0N, fbUserSession2);
                    }
                    if (AbstractC30428EMr.A00().A01() == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ECI.A1E(c0Kf, new BRJ(null, aiHomeFolderItem.A02, ECG.A0Y(EnumC34131dQ.A2D), new AiHomeDrawerFolderKey(EnumC28011By.A08), ECF.A12(), null, C18N.A0t(aiHomeFolderItem.A00, 2132018434), null), arrayListA0u);
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.aicreationfolder.folderitem.AiCreationFolderItem", "getFolder");
                    AiCreationFolderItem aiCreationFolderItem = this.A07;
                    FbUserSession fbUserSession3 = aiCreationFolderItem.A01;
                    int i5 = AbstractC30428EMr.A00().A01() != null ? 2132018352 : 0;
                    ((DA3) AbstractC272018e.A05(82350)).A03(C2ON.A0A);
                    C273418w.A0G(AbstractC22354AkF.A0G());
                    int i6 = !C34781ei.A0c(fbUserSession3) ? 0 : ((C4C0) AbstractC29061Hl.A06(fbUserSession3, 82860)).A00.A00;
                    AiCreationDrawerFolderKey aiCreationDrawerFolderKey = new AiCreationDrawerFolderKey(EnumC28011By.A07);
                    C52 c52A0Y2 = ECG.A0Y(EnumC34131dQ.A0G);
                    Context context2 = aiCreationFolderItem.A00;
                    String strA0t2 = C18N.A0t(context2, i5);
                    C33901cz c33901cz = C33901cz.A01;
                    C24750yX.A0D(c33901cz);
                    ECI.A1E(c0Kf, new BRJ(null, aiCreationFolderItem.A02, c52A0Y2, aiCreationDrawerFolderKey, AbstractC26466Ce0.A00(context2, fbUserSession3, c33901cz, i6), null, strA0t2, null), arrayListA0u);
                    C18P.A18(c1ye);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36368HPt
    public void DDt() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "subscribe");
        try {
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.friendrequestsfolder.folderitem.FriendRequestsFolderItem", "subscribe");
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36368HPt
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "unsubscribe");
        try {
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.friendrequestsfolder.folderitem.FriendRequestsFolderItem", "unsubscribe");
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
