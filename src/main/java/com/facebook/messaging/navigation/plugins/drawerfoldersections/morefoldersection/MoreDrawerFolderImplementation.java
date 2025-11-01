package com.facebook.messaging.navigation.plugins.drawerfoldersections.morefoldersection;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.AdsCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26466Ce0;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC30195ECn;
import p000X.AbstractC30428EMr;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.BRJ;
import p000X.BRK;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C124205t1;
import p000X.C186328po;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Y5;
import p000X.C1tQ;
import p000X.C22598AoH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2ON;
import p000X.C2TA;
import p000X.C32640FSv;
import p000X.C32706FZi;
import p000X.C33658FtM;
import p000X.C33844Fwm;
import p000X.C33901cz;
import p000X.C34369GKf;
import p000X.C34781ei;
import p000X.C34831en;
import p000X.C35235Gnu;
import p000X.C37601jo;
import p000X.C3LW;
import p000X.C477828k;
import p000X.C478428q;
import p000X.C48707NLu;
import p000X.C4C0;
import p000X.C52;
import p000X.C52742Wq;
import p000X.C53222Yx;
import p000X.CKX;
import p000X.CLQ;
import p000X.DA3;
import p000X.ECF;
import p000X.ECG;
import p000X.ECr;
import p000X.EDK;
import p000X.EnumC25945CKr;
import p000X.EnumC25969CLp;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.HNK;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MoreDrawerFolderImplementation {
    public boolean A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final CKX A07;
    public final HNK A08;
    public final C32640FSv A09;
    public final C22598AoH A0A;
    public final C33844Fwm A0B;

    public MoreDrawerFolderImplementation(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH) {
        C32640FSv c32640FSv;
        AbstractC22363AkO.A1U(context, fbUserSession, c22598AoH, ckx);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0A = c22598AoH;
        this.A07 = ckx;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 131338);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 101393);
        this.A0B = new C33844Fwm(this);
        this.A08 = new C35235Gnu(this, 2);
        this.A05 = C273518x.A00(99777);
        C273418w c273418wA00 = C273518x.A00(68049);
        this.A06 = c273418wA00;
        C273418w.A0G(c273418wA00);
        CKX ckx2 = C34831en.A00() ? CKX.A0G : CKX.A0D;
        C273418w.A0G(this.A05);
        FbUserSession fbUserSession2 = this.A02;
        if (C124205t1.A00()) {
            C33658FtM c33658FtM = (C33658FtM) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_folderitem_HomeDrawerFolderItemInterfaceSpec", "MoreMenuRedesign", new Object[]{this.A01, this.A08, fbUserSession2, ckx2});
            c32640FSv = new C32640FSv();
            c32640FSv.A00 = c33658FtM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c32640FSv = null;
        }
        this.A09 = c32640FSv;
    }

    public static final int A00() {
        C273418w c273418wA0G = AbstractC22354AkF.A0G();
        if (AbstractC30428EMr.A00().A01() != null) {
            return C18N.A1X(AbstractC165617oR.A0Q(c273418wA0G), 72340211478041069L) ? 2132018434 : 2132018433;
        }
        return 0;
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!((C37601jo) C272118f.A01(66943)).A03(fbUserSession) && !C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990786509638L)) {
            AbstractC272018e.A05(67996);
            if (!C18N.A1X(C1CO.A08(), 36322525537455143L) && !((C34781ei) C272118f.A01(67762)).A16(fbUserSession) && !C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787492691L)) {
                C34781ei.A02((C34781ei) C272118f.A01(67762));
                if (!C18N.A1X(C1CO.A03(), 72340890081892468L)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BRK A02() {
        boolean z;
        ArrayList arrayListA0t;
        Number number;
        C32640FSv c32640FSv;
        C0M4 c0m4 = this.A05.A00;
        c0m4.get();
        FbUserSession fbUserSession = this.A02;
        if (C124205t1.A00()) {
            C273418w.A0G(this.A06);
            z = C34831en.A00();
        }
        Integer num = C0RG.A0j;
        String string = z ? null : this.A01.getString(2132027026);
        c0m4.get();
        if (!C124205t1.A00() || (c32640FSv = this.A09) == null) {
            arrayListA0t = AnonymousClass001.A0t();
            if (((C1tQ) AbstractC272018e.A05(67912)).A01(fbUserSession, true)) {
                AbstractC272018e.A05(147762);
                C34369GKf c34369GKf = (C34369GKf) AbstractC272018e.A05(99869);
                CLQ clq = CLQ.A0E;
                c34369GKf.A02(clq);
                EnumC28011By enumC28011By = EnumC28011By.A05;
                C24750yX.A0B(enumC28011By.dbName);
                AdsCreationDrawerFolderKey adsCreationDrawerFolderKey = new AdsCreationDrawerFolderKey();
                adsCreationDrawerFolderKey.A00 = enumC28011By;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C52 c52A0Y = ECG.A0Y(EnumC34131dQ.A4w);
                Context context = this.A01;
                arrayListA0t.add(new BRJ(null, this.A07, c52A0Y, adsCreationDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, new C478428q().A00(), ((C3LW) AbstractC272018e.A05(67245)).A03(fbUserSession, EnumC25969CLp.A06) ? 1 : 0), null, C18N.A0t(context, 2132025978), null));
                C24750yX.A0G(fbUserSession, 0);
                if (C18N.A1X(C1CO.A08(), 36325355921234229L)) {
                    ((C48707NLu) AbstractC29061Hl.A06(fbUserSession, 132479)).A05(context, clq);
                }
            }
            if (((C37601jo) C272118f.A01(66943)).A03(fbUserSession)) {
                C477828k c477828k = (C477828k) AbstractC29061Hl.A06(fbUserSession, 82499);
                Context context2 = this.A01;
                c477828k.A04(context2);
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0J);
                C52 c52A0Y2 = ECG.A0Y(EnumC34131dQ.A3e);
                String strA0t = C18N.A0t(context2, 2132030341);
                C186328po c186328po = c477828k.A00;
                arrayListA0t.add(new BRJ(context2, this.A07, c52A0Y2, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context2, fbUserSession, new C478428q().A00(), (c186328po == null || (number = (Number) c186328po.A02) == null) ? 0 : number.intValue()), null, strA0t, null));
            }
            if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990786509638L)) {
                arrayListA0t.add(new BRJ(null, this.A07, ECG.A0Y(EnumC34131dQ.A1J), new DiscoverPublicChannelsDrawerFolderKey(C18M.A00(245)), ECF.A12(), null, C18N.A0t(this.A01, 2132033684), null));
            }
            if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787492691L) && this.A00) {
                String strA00 = C18M.A00(549);
                PublicChannelsInvitesDrawerFolderKey publicChannelsInvitesDrawerFolderKey = new PublicChannelsInvitesDrawerFolderKey();
                publicChannelsInvitesDrawerFolderKey.A00 = strA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C52 c52A0Y3 = ECG.A0Y(EnumC34131dQ.A1J);
                Context context3 = this.A01;
                arrayListA0t.add(new BRJ(null, this.A07, c52A0Y3, publicChannelsInvitesDrawerFolderKey, AbstractC26466Ce0.A00(context3, fbUserSession, new C478428q().A00(), ((C4C0) C273418w.A0D(this.A04)).A00.A00), null, C18N.A0t(context3, 2132031186), null));
            }
            AbstractC272018e.A05(67996);
            if (C18N.A1X(C1CO.A08(), 36322525537455143L)) {
                arrayListA0t.add(new BRJ(null, this.A07, new C52(EnumC34131dQ.A4y, EnumC25945CKr.A03.iconColor), new FolderNameDrawerFolderKey(EnumC28011By.A0P), ECF.A12(), null, C18N.A0t(this.A01, 2132025517), null));
            }
            if (((C34781ei) C272118f.A01(67762)).A16(fbUserSession)) {
                if (C18N.A1X(ECF.A0w(66034), 72340211478827510L)) {
                    AbstractC30195ECn.A00().A01(this.A01, C2ON.A0N, fbUserSession);
                }
                if (A00() != 0) {
                    arrayListA0t.add(new BRJ(null, this.A07, ECG.A0Y(EnumC34131dQ.A2D), new AiHomeDrawerFolderKey(EnumC28011By.A08), ECF.A12(), null, C18N.A0t(this.A01, A00()), null));
                }
            }
            C34781ei.A02((C34781ei) C272118f.A01(67762));
            if (C18N.A1X(C1CO.A03(), 72340890081892468L) && AbstractC30428EMr.A00().A01() != null) {
                ((DA3) AbstractC272018e.A05(82350)).A03(C2ON.A0A);
                C273418w.A0G(C273518x.A00(67762));
                int i = !C34781ei.A0c(fbUserSession) ? 0 : ((C4C0) AbstractC29061Hl.A06(fbUserSession, 82860)).A00.A00;
                AiCreationDrawerFolderKey aiCreationDrawerFolderKey = new AiCreationDrawerFolderKey(EnumC28011By.A07);
                C52 c52A0Y4 = ECG.A0Y(EnumC34131dQ.A5n);
                Context context4 = this.A01;
                String strA0t2 = C18N.A0t(context4, 2132018352);
                C33901cz c33901cz = C33901cz.A01;
                C24750yX.A0D(c33901cz);
                arrayListA0t.add(new BRJ(null, this.A07, c52A0Y4, aiCreationDrawerFolderKey, AbstractC26466Ce0.A00(context4, fbUserSession, c33901cz, i), null, strA0t2, null));
            }
        } else {
            arrayListA0t = c32640FSv.A00.A00.ApF(C2TA.A01);
            C24750yX.A0C(arrayListA0t);
        }
        return new BRK(null, num, C0RG.A01, string, null, null, arrayListA0t, z);
    }

    public final void A03() {
        C32640FSv c32640FSv = this.A09;
        if (c32640FSv != null) {
            c32640FSv.A00.A00.DDt();
            return;
        }
        if (C18N.A1X(AbstractC165637oT.A0d(), 36318990787492691L)) {
            C0M4 c0m4 = this.A03.A00;
            C32706FZi c32706FZi = (C32706FZi) c0m4.get();
            c32706FZi.A01 = (C52742Wq) AbstractC29061Hl.A04(this.A01, c32706FZi.A00, 65699);
            C32706FZi c32706FZi2 = (C32706FZi) c0m4.get();
            C33844Fwm c33844Fwm = this.A0B;
            C24750yX.A0G(c33844Fwm, 0);
            c32706FZi2.A03.add(c33844Fwm);
            C52742Wq c52742Wq = c32706FZi2.A01;
            if (c52742Wq == null) {
                C24750yX.A0O("mailboxCommunity");
                throw C0RU.createAndThrow();
            }
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, EDK.A01(c52742Wq, mailboxFutureImplA04, 2), false);
            mailboxFutureImplA04.addResultCallback(C273418w.A0E(c32706FZi2.A02), ECr.A00(c32706FZi2, 83));
        }
    }

    public final void A04() {
        C32640FSv c32640FSv = this.A09;
        if (c32640FSv != null) {
            c32640FSv.A00.A00.DHE();
        } else if (C18N.A1X(AbstractC165637oT.A0d(), 36318990787492691L)) {
            C32706FZi c32706FZi = (C32706FZi) C273418w.A0D(this.A03);
            C33844Fwm c33844Fwm = this.A0B;
            C24750yX.A0G(c33844Fwm, 0);
            c32706FZi.A03.remove(c33844Fwm);
        }
    }
}
