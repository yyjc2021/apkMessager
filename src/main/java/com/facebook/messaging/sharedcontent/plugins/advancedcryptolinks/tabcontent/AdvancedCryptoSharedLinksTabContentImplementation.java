package com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import p000X.AbstractC89334Eq;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1C7;
import p000X.C22388Ako;
import p000X.C22475AmF;
import p000X.C22605AoO;
import p000X.C22732Aqe;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27465CvZ;
import p000X.C27859DAp;
import p000X.C28534DcO;
import p000X.C29975E3q;
import p000X.C41681s6;
import p000X.C52082Sn;
import p000X.C5Q4;
import p000X.CZT;
import p000X.DQN;
import p000X.EnumC25958CLe;

/* loaded from: classes6.dex */
public final class AdvancedCryptoSharedLinksTabContentImplementation {
    public static final EnumC25958CLe A0L = EnumC25958CLe.A03;
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C41681s6 A07;
    public C52082Sn A08;
    public C27859DAp A09;
    public ThreadKey A0A;
    public C27465CvZ A0B;
    public CZT A0C;
    public DQN A0D;
    public User A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public static final void A00(AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation) {
        if (advancedCryptoSharedLinksTabContentImplementation.A0F) {
            A01(advancedCryptoSharedLinksTabContentImplementation);
            return;
        }
        advancedCryptoSharedLinksTabContentImplementation.A0C.A0A(A0L, C0RG.A0C);
        C27859DAp c27859DAp = advancedCryptoSharedLinksTabContentImplementation.A09;
        C29975E3q c29975E3qA01 = C29975E3q.A01(advancedCryptoSharedLinksTabContentImplementation, 2);
        c27859DAp.A0C(C18N.A0g(), null, C22605AoO.A01(advancedCryptoSharedLinksTabContentImplementation, 26), c29975E3qA01, 9, 10, 2);
    }

    public static final void A01(AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation) {
        if (!advancedCryptoSharedLinksTabContentImplementation.A0J || advancedCryptoSharedLinksTabContentImplementation.A0H) {
            CZT czt = advancedCryptoSharedLinksTabContentImplementation.A0C;
            EnumC25958CLe enumC25958CLe = A0L;
            czt.A08(enumC25958CLe);
            advancedCryptoSharedLinksTabContentImplementation.A0K = false;
            advancedCryptoSharedLinksTabContentImplementation.A0B.A00(enumC25958CLe);
            return;
        }
        advancedCryptoSharedLinksTabContentImplementation.A0C.A0A(A0L, C0RG.A00);
        C27859DAp c27859DAp = advancedCryptoSharedLinksTabContentImplementation.A09;
        C22388Ako c22388AkoA00 = C22388Ako.A00(advancedCryptoSharedLinksTabContentImplementation, 128);
        c27859DAp.A0E(new C22475AmF(c22388AkoA00, 47), new C22732Aqe(42, C29975E3q.A01(advancedCryptoSharedLinksTabContentImplementation, 3), c27859DAp, c22388AkoA00));
    }

    public final void A02() {
        this.A0C.A06(this.A01, EnumC25958CLe.A03);
        if (this.A0G) {
            A00(this);
            return;
        }
        C27859DAp c27859DAp = this.A09;
        C29975E3q c29975E3qA01 = C29975E3q.A01(this, 1);
        C22388Ako c22388AkoA00 = C22388Ako.A00(this, StringTreeSet.OFFSET_BASE_ENCODING);
        C273418w.A0G(c27859DAp.A0B);
        FbUserSession fbUserSession = c27859DAp.A09;
        long j = c27859DAp.A0G.A01;
        C24750yX.A0G(fbUserSession, 0);
        C27859DAp.A04(c27859DAp, C28534DcO.A00(c29975E3qA01, 28), C5Q4.A03((C5Q4) C1C7.A05(fbUserSession, 68027), c22388AkoA00, 2, j));
    }
}
