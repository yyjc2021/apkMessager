package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.archivedchats.plugins.archive.folderitem.ArchiveFolderItem;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.folderitem.MarketplaceFolderItem;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.folderitem.SpamFolderItemImplementation;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.inboxfolder.folderitem.InboxFolderItem;
import com.facebook.messaging.support.plugins.supportfolder.folderitem.SupportFolderItemImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.homedrawer.folderitem.MessageRequestsFolderItem;
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EM1 implements InterfaceC36368HPt {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public HNK A05;
    public C1YE A06;
    public ArchiveFolderItem A07;
    public MarketplaceFolderItem A08;
    public SpamFolderItemImplementation A09;
    public InboxFolderItem A0A;
    public SupportFolderItemImplementation A0B;
    public MessageRequestsFolderItem A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC165597oP.A00(31);
            c1ye.A02("messaging.archivedchats.archive.folderitem.ArchiveFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69383Fn.A00 != i || (bool = AbstractC69383Fn.A01) == null) ? AbstractC69383Fn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A02;
                        CKX ckx = this.A04;
                        AbstractC93764aE.A0j(1, context, fbUserSession, ckx);
                        ArchiveFolderItem archiveFolderItem = new ArchiveFolderItem();
                        archiveFolderItem.A00 = context;
                        archiveFolderItem.A01 = fbUserSession;
                        archiveFolderItem.A02 = ckx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A07 = archiveFolderItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0D = obj;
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

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC165597oP.A00(33);
            c1ye.A02("messaging.marketplace.marketplacefolder.folderitem.MarketplaceFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182798ix.A00 != i || (bool = AbstractC182798ix.A01) == null) ? AbstractC182798ix.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A08 = new MarketplaceFolderItem(this.A01, this.A02, this.A04, this.A05);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0E = obj;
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

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC93724aA.A00(72);
            c1ye.A02("messaging.nativepagereply.spam.spamfolder.folderitem.SpamFolderItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140116h4.A00 != i || (bool = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A02;
                        CKX ckx = this.A04;
                        AbstractC93764aE.A0j(1, context, fbUserSession, ckx);
                        SpamFolderItemImplementation spamFolderItemImplementation = new SpamFolderItemImplementation();
                        spamFolderItemImplementation.A00 = context;
                        spamFolderItemImplementation.A01 = fbUserSession;
                        spamFolderItemImplementation.A02 = ckx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = spamFolderItemImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0F = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x0056 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0042, B:59:0x0051, B:61:0x0058, B:60:0x0056, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.inboxfolder.folderitem.InboxFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.inboxfolder.NavigationInboxfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33599FsH.A00 != i || (bool = AbstractC33599FsH.A01) == null) ? AbstractC33599FsH.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        Context context = this.A01;
                        if (!AbstractC22358AkJ.A1Y()) {
                            C24750yX.A0H(context, 1, fbUserSession);
                            InboxFolderItem inboxFolderItem = new InboxFolderItem();
                            inboxFolderItem.A00 = context;
                            inboxFolderItem.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0A = inboxFolderItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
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

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC165597oP.A00(92);
            c1ye.A02("messaging.support.supportfolder.folderitem.SupportFolderItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33611FsV.A00 != i || (bool = AbstractC33611FsV.A01) == null) ? AbstractC33611FsV.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A0B = new SupportFolderItemImplementation(this.A01, this.A02, this.A04, this.A05);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0H = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:54:0x003a, B:56:0x0042, B:58:0x0054, B:57:0x0052, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC165597oP.A00(94);
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.folderitem.MessageRequestsFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33620Fsf.A00 != i || (bool = AbstractC33620Fsf.A01) == null) ? AbstractC33620Fsf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        if (AbstractC33449Fpo.A00(fbUserSession)) {
                            this.A0C = new MessageRequestsFolderItem(this.A01, fbUserSession, this.A04, this.A05);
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

    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    @Override // p000X.InterfaceC36368HPt
    public ArrayList ApF(C0Kf c0Kf) {
        char c;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "getFolder");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A04()) {
                    i4 = i3 + 1;
                }
                int i5 = i4;
                if (A05()) {
                    i5 = i4 + 1;
                }
                int i6 = i5;
                if (A00()) {
                    i6 = i5 + 1;
                }
                int i7 = i6;
                if (A02()) {
                    i7 = i6 + 1;
                }
                this.A00 = i7;
                i2 = i7;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.inboxfolder.folderitem.InboxFolderItem", "getFolder");
                    try {
                        InboxFolderItem inboxFolderItem = this.A0A;
                        ECI.A1E(c0Kf, AbstractC26426CdH.A00(inboxFolderItem.A00, inboxFolderItem.A01), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.marketplace.marketplacefolder.folderitem.MarketplaceFolderItem", "getFolder");
                    ECI.A1E(c0Kf, this.A08.A00(), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.support.supportfolder.folderitem.SupportFolderItemImplementation", "getFolder");
                    SupportFolderItemImplementation supportFolderItemImplementation = this.A0B;
                    ECI.A1E(c0Kf, supportFolderItemImplementation.A05.get() ? AbstractC33388Foh.A00(supportFolderItemImplementation.A00, supportFolderItemImplementation.A01, supportFolderItemImplementation.A03) : null, arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.folderitem.MessageRequestsFolderItem", "getFolder");
                    MessageRequestsFolderItem messageRequestsFolderItem = this.A0C;
                    ECI.A1E(c0Kf, AbstractC33448Fpn.A00(messageRequestsFolderItem.A00, messageRequestsFolderItem.A01, messageRequestsFolderItem.A04), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.archivedchats.archive.folderitem.ArchiveFolderItem", "getFolder");
                    ECI.A1E(c0Kf, this.A07.A00(), arrayListA0u);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.spam.spamfolder.folderitem.SpamFolderItemImplementation", "getFolder");
                    c = 6;
                    SpamFolderItemImplementation spamFolderItemImplementation = this.A09;
                    Context context = spamFolderItemImplementation.A00;
                    CKX ckx = spamFolderItemImplementation.A02;
                    C24750yX.A0I(context, ckx);
                    U9Q u9q = EnumC25945CKr.A03.iconColor;
                    ECI.A1E(c0Kf, new BRJ(null, ckx, new C52(EnumC34131dQ.A6z, u9q), new FolderNameDrawerFolderKey(EnumC28011By.A0T), ECF.A12(), null, C18N.A0t(context, 2132033307), null), arrayListA0u);
                    C18P.A18(c1ye);
                } else {
                    c = 6;
                }
                while (c < 7) {
                    ECI.A1E(c0Kf, null, arrayListA0u);
                    c = 7;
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
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.marketplace.marketplacefolder.folderitem.MarketplaceFolderItem", "subscribe");
                try {
                    try {
                        this.A08.A01();
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.support.supportfolder.folderitem.SupportFolderItemImplementation", "subscribe");
                this.A0B.A00();
                C18P.A18(c1ye);
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.folderitem.MessageRequestsFolderItem", "subscribe");
                MessageRequestsFolderItem messageRequestsFolderItem = this.A0C;
                ((C124095sq) C273418w.A0D(messageRequestsFolderItem.A02)).A04(messageRequestsFolderItem.A01, messageRequestsFolderItem.A03);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.spam.spamfolder.folderitem.SpamFolderItemImplementation", "subscribe");
                SpamFolderItemImplementation spamFolderItemImplementation = this.A09;
                C272118f.A01(147907);
                String str = ((FbUserSessionImpl) spamFolderItemImplementation.A01).A02;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1638));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, C18M.A00(1039));
                    c62112rgA0A.A7h(new C30524ERd(), "event_data");
                    AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(str));
                    c62112rgA0A.Beo();
                }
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
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.marketplace.marketplacefolder.folderitem.MarketplaceFolderItem", "unsubscribe");
                try {
                    try {
                        MarketplaceFolderItem marketplaceFolderItem = this.A08;
                        C4E6 c4e6 = marketplaceFolderItem.A01;
                        if (c4e6 != null) {
                            c4e6.cancel(false);
                        }
                        marketplaceFolderItem.A01 = null;
                        C4AO c4ao = marketplaceFolderItem.A00;
                        if (c4ao != null) {
                            c4ao.cancel();
                        }
                        marketplaceFolderItem.A00 = null;
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.support.supportfolder.folderitem.SupportFolderItemImplementation", "unsubscribe");
                Future future = (Future) this.A0B.A06.getAndSet(null);
                if (future != null) {
                    future.cancel(true);
                }
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.folderitem.MessageRequestsFolderItem", "unsubscribe");
                MessageRequestsFolderItem messageRequestsFolderItem = this.A0C;
                ((C124095sq) C273418w.A0D(messageRequestsFolderItem.A02)).A03(messageRequestsFolderItem.A01, messageRequestsFolderItem.A03);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
