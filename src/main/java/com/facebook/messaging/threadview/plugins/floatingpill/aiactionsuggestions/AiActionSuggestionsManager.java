package com.facebook.messaging.threadview.plugins.floatingpill.aiactionsuggestions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import p000X.AbstractC12960b4;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.BQ5;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0G6;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C22378Ake;
import p000X.C23000AvB;
import p000X.C26090CRj;
import p000X.C26104CRx;
import p000X.C273418w;
import p000X.C29000Dkq;
import p000X.C29050DmC;
import p000X.C59069Thi;
import p000X.CSZ;
import p000X.D9k;
import p000X.GRN;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class AiActionSuggestionsManager {
    public int A00;
    public C273418w A01;
    public BQ5 A02;
    public BQ5 A03;
    public D9k A04;
    public C26090CRj A05;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AiActionSuggestionsManager aiActionSuggestionsManager, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(2, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(aiActionSuggestionsManager, interfaceC09350Kg, 2);
            }
        }
        Object obj = c23000AvB.A01;
        int i2 = c23000AvB.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return ((C0AW) obj).value;
        }
        C0AX.A01(obj);
        C26104CRx c26104CRx = aiActionSuggestionsManager.A05.A00.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c26104CRx.A01;
        c1ye.A05("xapp.messaging.tee.intf.TeePluginSpec", "getTee");
        c1ye.A00();
        return C0AX.A00(AnonymousClass001.A0T("Tee is null"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0103, code lost:
    
        if (r4 == r6) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C29000Dkq c29000Dkq;
        D9k d9k;
        boolean zA02;
        boolean zA022;
        AiActionSuggestionsManager aiActionSuggestionsManager;
        Object obj = context;
        AnonymousClass473 anonymousClass473 = fbUserSession;
        ThreadKey threadKey2 = threadKey;
        if (C29000Dkq.A00(4, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c29000Dkq.A06;
        Object obj2 = C0AY.A02;
        int i2 = c29000Dkq.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            d9k = new D9k(this.A02, ((FbUserSessionImpl) anonymousClass473).A02, AnonymousClass001.A0Z(threadKey2, "ai_action_suggestions_", AnonymousClass001.A0k()));
            D9k d9k2 = this.A04;
            synchronized (d9k2.A02) {
                zA02 = D9k.A02(d9k2);
            }
            if (zA02) {
                synchronized (d9k.A02) {
                    zA022 = D9k.A02(d9k);
                }
                if (zA022) {
                    CSZ csz = (CSZ) C1C7.A02(null, anonymousClass473, 69217);
                    long j = threadKey2.A04;
                    Long lA0l = AbstractC22352AkD.A0l(System.currentTimeMillis());
                    Long lA0l2 = AbstractC22352AkD.A0l(31536000000L);
                    int i3 = this.A00;
                    Integer numA0k = AbstractC22352AkD.A0k(i3);
                    c29000Dkq.A01 = this;
                    c29000Dkq.A02 = obj;
                    c29000Dkq.A03 = anonymousClass473;
                    c29000Dkq.A04 = threadKey2;
                    c29000Dkq.A05 = d9k;
                    c29000Dkq.A00 = 1;
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(csz.A01);
                    Integer numA0k2 = AbstractC22352AkD.A0k(i3);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59069Thi(0, j, mailboxFeatureA0Z, mailboxFutureImplA04, lA0l, lA0l2, numA0k, numA0k2), false);
                    objA00 = C0G6.A00(C22378Ake.A0I(mailboxFutureImplA04, csz, null, 16));
                    if (objA00 != obj2) {
                        aiActionSuggestionsManager = this;
                    }
                }
            }
            return C0AX.A00(AnonymousClass001.A0T("Rate limit exceeded"));
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return ((C0AW) objA00).value;
                }
                d9k = (D9k) c29000Dkq.A04;
                aiActionSuggestionsManager = (AiActionSuggestionsManager) c29000Dkq.A01;
                C0AX.A01(objA00);
                if (d9k.A03() || !aiActionSuggestionsManager.A04.A03()) {
                    return C0AX.A00(AnonymousClass001.A0T("Failed to commit rate limit"));
                }
                c29000Dkq.A01 = null;
                c29000Dkq.A02 = null;
                c29000Dkq.A03 = null;
                c29000Dkq.A04 = null;
                c29000Dkq.A05 = null;
                c29000Dkq.A00 = 4;
                Object objA002 = A00(aiActionSuggestionsManager, c29000Dkq);
                return objA002 != obj2 ? objA002 : obj2;
            }
            d9k = (D9k) c29000Dkq.A05;
            threadKey2 = (ThreadKey) c29000Dkq.A04;
            anonymousClass473 = (AnonymousClass473) c29000Dkq.A03;
            obj = c29000Dkq.A02;
            aiActionSuggestionsManager = (AiActionSuggestionsManager) c29000Dkq.A01;
            C0AX.A01(objA00);
            List list = (List) objA00;
            if (list.isEmpty()) {
                return C0AX.A00(AnonymousClass001.A0T("No messages found"));
            }
            GRN grn = (GRN) AbstractC29061Hl.A06(anonymousClass473, 100431);
            String strA0g = C18O.A0g(threadKey2);
            c29000Dkq.A01 = aiActionSuggestionsManager;
            c29000Dkq.A02 = obj;
            c29000Dkq.A03 = anonymousClass473;
            c29000Dkq.A04 = d9k;
            c29000Dkq.A05 = list;
            c29000Dkq.A00 = 3;
            if (AbstractC42681u7.A00(c29000Dkq, AbstractC22353AkE.A14(), new C29050DmC(grn, strA0g, (InterfaceC09350Kg) null, 13)) == obj2) {
                return obj2;
            }
            if (d9k.A03()) {
            }
            return C0AX.A00(AnonymousClass001.A0T("Failed to commit rate limit"));
        }
        d9k = (D9k) c29000Dkq.A05;
        threadKey2 = (ThreadKey) c29000Dkq.A04;
        anonymousClass473 = (AnonymousClass473) c29000Dkq.A03;
        obj = c29000Dkq.A02;
        aiActionSuggestionsManager = (AiActionSuggestionsManager) c29000Dkq.A01;
        C0AX.A01(objA00);
        c29000Dkq.A01 = aiActionSuggestionsManager;
        c29000Dkq.A02 = obj;
        c29000Dkq.A03 = anonymousClass473;
        c29000Dkq.A04 = threadKey2;
        c29000Dkq.A05 = d9k;
        c29000Dkq.A00 = 2;
        objA00 = AbstractC12960b4.A02(c29000Dkq, (InterfaceC17500kW) objA00);
    }
}
