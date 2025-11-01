package com.facebook.messaging.marketplace.plugins.marketplacefolder.folderitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33143Fkg;
import p000X.AbstractC62092re;
import p000X.AbstractC93744aC;
import p000X.BRJ;
import p000X.C124205t1;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2BR;
import p000X.C2S9;
import p000X.C4AO;
import p000X.C4E6;
import p000X.CB2;
import p000X.CKX;
import p000X.ECr;
import p000X.EDK;
import p000X.EDM;
import p000X.HNK;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class MarketplaceFolderItem {
    public C4AO A00;
    public C4E6 A01;
    public AtomicBoolean A02;
    public boolean A03;
    public final C273418w A04;
    public final HNK A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C2S9 A08;
    public final CKX A09;
    public final C124205t1 A0A;
    public final CB2 A0B;

    public MarketplaceFolderItem(Context context, FbUserSession fbUserSession, CKX ckx, HNK hnk) {
        AbstractC22363AkO.A1U(context, fbUserSession, hnk, ckx);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A05 = hnk;
        this.A09 = ckx;
        this.A04 = AbstractC165607oQ.A0K();
        C2S9 c2s9 = (C2S9) C1C7.A05(fbUserSession, 65705);
        this.A08 = c2s9;
        this.A0B = new CB2(c2s9.mMailboxApiHandleMetaProvider);
        this.A02 = AbstractC93744aC.A10();
        this.A0A = (C124205t1) C272118f.A01(99777);
    }

    public final BRJ A00() {
        if (!this.A02.get() && C124205t1.A00() && C18N.A1X(C1CO.A03(), 2378185823441069233L)) {
            return null;
        }
        return AbstractC33143Fkg.A00(this.A06, this.A07, this.A09, this.A03);
    }

    public final void A01() {
        C271918d c271918dA00 = C271918d.A00(66265);
        User user = (User) c271918dA00.get();
        if (user == null || user.A17 == null) {
            return;
        }
        UserKey userKeyA0a = C18N.A0a(((User) c271918dA00.get()).A17);
        Context context = this.A06;
        C4E6 c4e6A03 = C4E6.A03(((C2BR) C273318u.A05(context, 66826)).A00(context, this.A07, userKeyA0a).A00());
        C24750yX.A0C(c4e6A03);
        C273418w.A0J(this.A04, EDM.A00(this, 33), c4e6A03);
        CB2 cb2 = this.A0B;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(cb2, mailboxFutureImplA04, 59), false);
        this.A00 = mailboxFutureImplA04;
        ECr.A01(mailboxFutureImplA04, this, 40);
        this.A01 = c4e6A03;
    }
}
