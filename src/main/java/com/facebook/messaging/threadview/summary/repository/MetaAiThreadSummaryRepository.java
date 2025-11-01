package com.facebook.messaging.threadview.summary.repository;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.mailbox.MetaAiThreadSummaryMailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.xapp.messaging.tee.data.TEEMessageForRequest;
import java.util.List;
import p000X.AWo;
import p000X.AbstractC07300Ae;
import p000X.AbstractC12960b4;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22363AkO;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass177;
import p000X.AnonymousClass187;
import p000X.AnonymousClass189;
import p000X.BQD;
import p000X.BR8;
import p000X.C03G;
import p000X.C07400Ar;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0BN;
import p000X.C0G6;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C170447xc;
import p000X.C17700kr;
import p000X.C18A;
import p000X.C18N;
import p000X.C18P;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C22378Ake;
import p000X.C22440Alf;
import p000X.C22443Alj;
import p000X.C22479AmJ;
import p000X.C22556Anb;
import p000X.C22712AqD;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25876CHw;
import p000X.C26090CRj;
import p000X.C26104CRx;
import p000X.C26731Cie;
import p000X.C273418w;
import p000X.C29049DmB;
import p000X.C29057DmO;
import p000X.C39653Ish;
import p000X.CQD;
import p000X.CSZ;
import p000X.D8O;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC50553OYf;
import p000X.InterfaceExecutorC879147r;
import p000X.Th4;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAiThreadSummaryRepository {
    public final long A00;
    public final Application A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final C26090CRj A07;
    public final D8O A08;
    public final C0K4 A09;
    public final MetaAiThreadSummaryMailbox A0A;

    public MetaAiThreadSummaryRepository(Application application, FbUserSession fbUserSession, ThreadKey threadKey, D8O d8o, String str, long j) {
        AbstractC22363AkO.A1U(application, fbUserSession, d8o, threadKey);
        C24750yX.A0G(str, 6);
        this.A01 = application;
        this.A02 = fbUserSession;
        this.A08 = d8o;
        this.A06 = threadKey;
        this.A00 = j;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68535);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66310);
        C26731Cie c26731Cie = (C26731Cie) C1Y5.A00("com_facebook_xapp_messaging_tee_plugins_interfaces_intf_TeePluginSpec", "TeePluginImplementations", C18N.A1Z());
        C26090CRj c26090CRj = new C26090CRj();
        c26090CRj.A00 = c26731Cie;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c26090CRj;
        MetaAiThreadSummaryMailbox metaAiThreadSummaryMailbox = new MetaAiThreadSummaryMailbox();
        metaAiThreadSummaryMailbox.A00 = AbstractC29061Hl.A02(fbUserSession, 81994);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = metaAiThreadSummaryMailbox;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 69217);
        this.A09 = AnonymousClass016.A00(C0RG.A0C, new C22443Alj(this, 32));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0091, code lost:
    
        if (r2 == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[LOOP:0: B:13:0x0030->B:15:0x0036, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0AY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MetaAiThreadSummaryRepository metaAiThreadSummaryRepository, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(5, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(metaAiThreadSummaryRepository, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c23000AvB.A01;
        Object objA1R = C0AY.A02;
        int i3 = c23000AvB.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            CSZ csz = (CSZ) C273418w.A0D(metaAiThreadSummaryRepository.A04);
            long jA0x = metaAiThreadSummaryRepository.A06.A0x();
            Long lA0l = AbstractC22352AkD.A0l(j - 1);
            c23000AvB.A00 = 1;
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(csz.A01);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Th4(i, 6, jA0x, mailboxFeatureA0Z, lA0l, mailboxFutureImplA04), false);
            objA00 = C0G6.A00(C22378Ake.A0I(mailboxFutureImplA04, csz, null, 16));
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                List<BQD> list = (List) objA00;
                objA1R = AnonymousClass177.A1R(list);
                for (BQD bqd : list) {
                    objA1R.add(new TEEMessageForRequest(AbstractC93734aB.A07(bqd.A00), bqd.A04, 0, bqd.A03, null));
                }
                return objA1R;
            }
            C0AX.A01(objA00);
        }
        c23000AvB.A00 = 2;
        objA00 = AbstractC12960b4.A02(c23000AvB, (InterfaceC17500kW) objA00);
        if (objA00 == objA1R) {
            return objA1R;
        }
        List<BQD> list2 = (List) objA00;
        objA1R = AnonymousClass177.A1R(list2);
        while (r3.hasNext()) {
        }
        return objA1R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MetaAiThreadSummaryRepository metaAiThreadSummaryRepository, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(6, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(metaAiThreadSummaryRepository, interfaceC09350Kg, 6);
            }
        }
        Object objA00 = c23000AvB.A01;
        Object objA1R = C0AY.A02;
        int i3 = c23000AvB.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            c23000AvB.A00 = 1;
            objA00 = metaAiThreadSummaryRepository.A0A.A00(metaAiThreadSummaryRepository.A06, c23000AvB, i, j - 1);
            if (objA00 != objA1R) {
            }
            return objA1R;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        List<BR8> list = (List) objA00;
        objA1R = AnonymousClass177.A1R(list);
        for (BR8 br8 : list) {
            objA1R.add(new TEEMessageForRequest(AbstractC93734aB.A07(br8.A01), br8.A03, 0, br8.A02, null));
        }
        return objA1R;
    }

    public static final Throwable A02(CQD cqd) {
        if (cqd instanceof C39653Ish) {
            return new Throwable("GraphQL response is invalid");
        }
        if (cqd instanceof C25876CHw) {
            Throwable th = ((C25876CHw) cqd).A00;
            return th == null ? new Throwable("Unknown GraphQL error") : th;
        }
        if (cqd == null) {
            return new Throwable("GraphQL response is null");
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C22712AqD c22712AqD;
        InterfaceC50553OYf interfaceC50553OYf;
        String string;
        MetaAiThreadSummaryRepository metaAiThreadSummaryRepository;
        Object objAsH;
        InterfaceC17500kW c07400Ar;
        if (C22712AqD.A02(26, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i2 = c22712AqD.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 26);
            }
        }
        Object objA01 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c22712AqD.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            interfaceC50553OYf = C170447xc.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(((FbUserSessionImpl) this.A02).A02);
            sbA0k.append('-');
            sbA0k.append(AbstractC93744aC.A0n(this.A06));
            sbA0k.append('-');
            sbA0k.append(j);
            string = sbA0k.toString();
            if (interfaceC50553OYf != null && (objAsH = interfaceC50553OYf.AsH(string)) != null) {
                D8O.A01(this.A08, "is_cached", "true");
                return new AnonymousClass187(objAsH, 0);
            }
            if (j > 0) {
                C22712AqD.A00(this, interfaceC50553OYf, string, c22712AqD, 1);
                objA01 = A01(this, c22712AqD, i, j);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                objA01 = C17700kr.A00;
            }
            metaAiThreadSummaryRepository = this;
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            string = (String) c22712AqD.A03;
            interfaceC50553OYf = (InterfaceC50553OYf) c22712AqD.A02;
            metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) c22712AqD.A01;
            C0AX.A01(objA01);
        }
        if (C18N.A1X(AbstractC165617oR.A0Q(metaAiThreadSummaryRepository.A05), 72339764802095948L)) {
            C0BN c0bn = new C0BN();
            c07400Ar = new AnonymousClass189(new C29057DmO(metaAiThreadSummaryRepository, c0bn, null, 12), new C22479AmJ(AbstractC22355AkG.A0c(new C22556Anb(metaAiThreadSummaryRepository, null, 34), new C18A((InterfaceC17500kW) C22440Alf.A00(metaAiThreadSummaryRepository, AbstractC07300Ae.A01(new C29049DmB(objA01, (InterfaceC09350Kg) null, metaAiThreadSummaryRepository, c0bn, 18), new C07400Ar(new C22556Anb(metaAiThreadSummaryRepository, null, 33)), AbstractC07300Ae.A00), 35), 5)), 21), 0);
        } else {
            C24750yX.A0C(PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "210592065166328"));
            C26104CRx c26104CRx = metaAiThreadSummaryRepository.A07.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c26104CRx.A01;
            c1ye.A05("xapp.messaging.tee.intf.TeePluginSpec", "getTee");
            c1ye.A00();
            c07400Ar = new C07400Ar(new AWo(2, null));
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return new AnonymousClass189(new MetaAiThreadSummaryRepository$getE2eeThreadSummary$3(interfaceC50553OYf, string, null, c03gA0x), AbstractC22355AkG.A0c(new C22556Anb(c03gA0x, (InterfaceC09350Kg) null, 35, 42), c07400Ar), 0);
    }
}
