package com.facebook.messaging.inbox.jewel.data.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C2C2;
import p000X.C56253Rz5;
import p000X.C59118TiV;
import p000X.C59119TiW;
import p000X.C5qI;
import p000X.EAC;
import p000X.ECS;
import p000X.EnumC122785qF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class JewelClientNotificationDataSource implements EAC {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, int i) throws NumberFormatException {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(27, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i2 = c29006DkwA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        Object objA0u = C0AY.A02;
        int i3 = c29006DkwA00.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 82744);
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59119TiW(i, 2, j, mailboxFeature, mailboxFutureImplA04), false);
            c29006DkwA00.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006DkwA00);
            if (objA00 != objA0u) {
            }
            return objA0u;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        ECS ecsA0e = AbstractC22352AkD.A0e(objA00);
        if (ecsA0e == null) {
            return C17700kr.A00;
        }
        int iA04 = C18N.A04(ecsA0e);
        objA0u = AnonymousClass001.A0u(iA04);
        for (int i4 = 0; i4 < iA04; i4++) {
            String strA0s = AbstractC22356AkH.A0s(ecsA0e.mResultSet, i4, 0);
            EnumC122785qF enumC122785qF = EnumC122785qF.A03;
            String strA0o = AbstractC22357AkI.A0o(ecsA0e, i4);
            C24750yX.A0C(strA0o);
            String strA0p = AbstractC22357AkI.A0p(ecsA0e, i4);
            C24750yX.A0C(strA0p);
            Integer num = C0RG.A00;
            long j2 = ecsA0e.mResultSet.getLong(i4, 4);
            long jLongValue = 0;
            long jA0A = AbstractC93754aD.A0A(ecsA0e.mResultSet.getNullableLong(i4, 5));
            Long nullableLong = ecsA0e.mResultSet.getNullableLong(i4, 6);
            if (nullableLong != null) {
                jLongValue = nullableLong.longValue();
            }
            objA0u.add(new C5qI(enumC122785qF, num, strA0s, "", AbstractC93724aA.A00(121), strA0o, strA0p, "", "", null, null, "{}", j2, jA0A, jLongValue));
        }
        return objA0u;
    }

    @Override // p000X.EAC
    public void BiI(Context context, FbUserSession fbUserSession, C5qI c5qI) throws NumberFormatException {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82744);
        long j = Long.parseLong(c5qI.A0A);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59118TiV(8, j, mailboxFeatureA0Z, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // p000X.EAC
    public void BiJ(Context context, FbUserSession fbUserSession, C5qI c5qI) throws NumberFormatException {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82744);
        long j = Long.parseLong(c5qI.A0A);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59118TiV(9, j, mailboxFeatureA0Z, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // p000X.EAC
    public void BiK(Context context, FbUserSession fbUserSession, List list) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82744);
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1S, Long.parseLong(((C5qI) it.next()).A0A));
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C56253Rz5(10, mailboxFeatureA0Z, mailboxFutureImplA04, arrayListA1S))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
