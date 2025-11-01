package com.facebook.messaging.inbox.jewel.data.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.inbox.jewel.data.fetch.MSGRJewelNotificationsGraphqlUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC119455kA;
import p000X.AbstractC122415pY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C123155qy;
import p000X.C153877Ha;
import p000X.C17700kr;
import p000X.C186448q1;
import p000X.C18N;
import p000X.C1D3;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28515Dc5;
import p000X.C2AH;
import p000X.C5qI;
import p000X.C7HY;
import p000X.C7HZ;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EAC;
import p000X.EnumC122785qF;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class JewelServerNotificationDataSource implements EAC {
    public final C273418w A00 = C273518x.A00(16469);
    public final C273418w A02 = C273518x.A00(16436);
    public final C273418w A01 = C273318u.A00(68713);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0142  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C186448q1 c186448q1;
        if (C186448q1.A00(6, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i2 = c186448q1.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 6);
            }
        }
        Object objA00 = c186448q1.A02;
        Object arrayList = C0AY.A02;
        int i3 = c186448q1.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            AbstractC122415pY.A01("jewel_server_fetch_started");
            C273418w.A0G(this.A01);
            MSGRJewelNotificationsGraphqlUtil mSGRJewelNotificationsGraphqlUtil = new MSGRJewelNotificationsGraphqlUtil(context);
            String strA03 = C24750yX.A03(((C1D3) C273418w.A0D(this.A00)).A04());
            c186448q1.A01 = fbUserSession;
            c186448q1.A00 = 1;
            objA00 = mSGRJewelNotificationsGraphqlUtil.A00(fbUserSession, strA03, str, c186448q1, i);
            if (objA00 != arrayList) {
            }
            return arrayList;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        if (objA00 instanceof C0AK) {
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) objA00;
        AbstractC122415pY.A01("jewel_server_fetch_ended");
        if (ht4 == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0c = ht4.A0c(1417062080, C123155qy.class, 1690687526);
        C24750yX.A0C(immutableListA0c);
        arrayList = new ArrayList(AnonymousClass177.A1Q(immutableListA0c, 10));
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht42 = (HT4) it.next();
            if (ht42 == null) {
                C24750yX.A0F(ht42);
            }
            C24750yX.A0G(ht42, 0);
            String strA0t = ht42.A0t(1681191174);
            if (strA0t == null) {
                strA0t = "";
            }
            String strA0t2 = ht42.A0t(701168536);
            if (strA0t2 == null) {
                strA0t2 = "";
            }
            String strA0t3 = ht42.A0t(-1399393429);
            if (strA0t3 == null) {
                strA0t3 = "";
            }
            EnumC122785qF enumC122785qF = EnumC122785qF.A05;
            String strA0t4 = ht42.A0t(110371416);
            if (strA0t4 == null) {
                strA0t4 = "";
            }
            String strA0t5 = ht42.A0t(3029410);
            if (strA0t5 == null) {
                strA0t5 = "";
            }
            String strA0t6 = ht42.A0t(1782139044);
            String str2 = strA0t6 != null ? strA0t6 : "";
            String strA0t7 = ht42.A0t(1855301593);
            Integer num = ht42.getIntValue(-1939537357) == 1 ? C0RG.A01 : C0RG.A00;
            String strA0t8 = ht42.A0t(-52026833);
            long j = strA0t8 != null ? Long.parseLong(strA0t8) : 0L;
            String strA0t9 = ht42.A0t(-645936693);
            long j2 = strA0t9 != null ? Long.parseLong(strA0t9) : 0L;
            String strA0t10 = ht42.A0t(-1191985434);
            arrayList.add(new C5qI(enumC122785qF, num, strA0t, strA0t2, strA0t3, strA0t4, strA0t5, str2, strA0t7, ht42.A0t(-147132913), ht42.A0t(-1650554971), ht42.A0t(-995427962), j, j2, strA0t10 != null ? Long.parseLong(strA0t10) : 0L));
        }
        return arrayList;
    }

    @Override // p000X.EAC
    public void BiI(Context context, FbUserSession fbUserSession, C5qI c5qI) {
        C24750yX.A0G(c5qI, 2);
        C273418w.A0G(this.A01);
        String str = c5qI.A0A;
        C24750yX.A0G(str, 1);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("notif_id", str);
        C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C7HY.class, "MSGRJewelNotificationsMarkAsInvalid", null, null, "fbandroid", -88695132, 0, 4221445328L, 4221445328L, false, true))));
        C273418w.A0J(this.A02, new C28515Dc5(0), c2ahA00);
    }

    @Override // p000X.EAC
    public void BiJ(Context context, FbUserSession fbUserSession, C5qI c5qI) {
        C24750yX.A0G(c5qI, 2);
        C273418w.A0G(this.A01);
        List listA07 = C24750yX.A07(c5qI.A0A);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("notif_ids", C18N.A0d(listA07));
        C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C7HZ.class, "MSGRJewelNotificationsMarkAsRead", null, null, "fbandroid", 467711674, 0, 160268587L, 160268587L, false, true))));
        C273418w.A0J(this.A02, new C28515Dc5(1), c2ahA00);
    }

    @Override // p000X.EAC
    public void BiK(Context context, FbUserSession fbUserSession, List list) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C5qI) it.next()).A0A);
        }
        C273418w.A0G(this.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("notif_ids", C18N.A0d(arrayListA1R));
        C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C153877Ha.class, "MSGRJewelNotificationsMarkAsSeen", null, null, "fbandroid", -740500194, 0, 4181551254L, 4181551254L, false, true))));
        C273418w.A0J(this.A02, new C28515Dc5(2), c2ahA00);
    }
}
