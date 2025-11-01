package com.facebook.messaging.threadview.summary.mailbox;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.BR8;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18P;
import p000X.C23000AvB;
import p000X.C27262Cra;
import p000X.C273418w;
import p000X.C28288DTi;
import p000X.C2C2;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class MetaAiThreadSummaryMailbox {
    public C273418w A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00e5  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C23000AvB c23000AvB;
        Number number;
        String str;
        Number number2;
        String str2;
        if (C23000AvB.A01(4, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c23000AvB.A01;
        Object objA0t = C0AY.A02;
        int i3 = c23000AvB.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
            long j2 = threadKey.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28288DTi(mailboxFeatureA0Z, mailboxFutureImplA04, i, 0, j2, j), false);
            c23000AvB.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c23000AvB);
            if (objA00 != objA0t) {
            }
            return objA0t;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        C27262Cra c27262Cra = (C27262Cra) objA00;
        if (c27262Cra != null) {
            List list = c27262Cra.A00;
            if (list == null) {
                list = C17700kr.A00;
            }
            List list2 = c27262Cra.A01;
            if (list2 == null) {
                list2 = C17700kr.A00;
            }
            List list3 = c27262Cra.A03;
            if (list3 == null) {
                list3 = C17700kr.A00;
            }
            List list4 = c27262Cra.A02;
            if (list4 == null) {
                list4 = C17700kr.A00;
            }
            if (list.size() == list2.size() && list2.size() == list3.size() && list3.size() == list4.size()) {
                C066307b c066307bA1J = AbstractC16250gj.A1J(list);
                objA0t = AnonymousClass001.A0t();
                Iterator it = c066307bA1J.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    Object obj = list.get(iA03);
                    if ((obj instanceof Long) && (number = (Number) obj) != null) {
                        long jLongValue = number.longValue();
                        Object obj2 = list2.get(iA03);
                        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                            Object obj3 = list3.get(iA03);
                            if ((obj3 instanceof Long) && (number2 = (Number) obj3) != null) {
                                long jLongValue2 = number2.longValue();
                                Object obj4 = list4.get(iA03);
                                if ((obj4 instanceof String) && (str2 = (String) obj4) != null) {
                                    objA0t.add(new BR8(jLongValue, str, jLongValue2, str2));
                                }
                            }
                        }
                    }
                }
                return objA0t;
            }
        }
        return C17700kr.A00;
    }
}
