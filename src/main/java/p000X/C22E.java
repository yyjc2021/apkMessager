package p000X;

import com.encryptedbackups.statemanager.model.TPIDException;
import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.22E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22E {
    public AnonymousClass224 A00;
    public AnonymousClass225 A01;
    public AnonymousClass228 A02;
    public AnonymousClass229 A03;
    public AnonymousClass226 A04;
    public C22C A05;
    public InterfaceC76223ei A06;
    public LightweightQuickPerformanceLogger A07;
    public boolean A08;

    public static final C22I A00(EnumC25992CMm enumC25992CMm, C22E c22e, String str) {
        C22I c22iA00 = C22I.A00();
        if (!c22e.A04.A00()) {
            C22I.A01(c22iA00, new UserNotAllowedException());
            return c22iA00;
        }
        if (c22e.A00.A08) {
            A03(enumC25992CMm, c22e, c22iA00);
            return c22iA00;
        }
        A01(c22e, str, false, false, false, true, true).A04(new C27983DHf(0, c22iA00, enumC25992CMm, c22e));
        return c22iA00;
    }

    public static final C22I A01(C22E c22e, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int i;
        C84793wt c84793wtA0F;
        C4JT c4jt;
        C28015DIm c28015DIm;
        InterfaceC50456OTm c49366Nmq;
        if (str.equals("OMNISTORE")) {
            i = 231352282;
        } else {
            i = 231356437;
            if (str.equals(AbstractC93724aA.A00(273))) {
                i = 231355600;
            }
        }
        int[] iArr = {1021652813, i};
        C22I c22iA00 = C22I.A00();
        if (!c22e.A04.A00()) {
            C22I.A01(c22iA00, new UserNotAllowedException());
            return c22iA00;
        }
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            if (i3 != 1021652813 || z4) {
                c22e.A07.markerStartWithCancelPolicy(i3, false, 0, -1L, TimeUnit.NANOSECONDS);
            }
            c22e.A07.markerAnnotate(i3, Property.SYMBOL_Z_ORDER_SOURCE, str);
            i2++;
        } while (i2 < 2);
        A05(c22e, "transport", "GRAPHQL", iArr);
        A06(c22e, "FETCH_BACKUP_STATUS_GRAPHQL_REQUEST_START", iArr);
        String strA0i = C18P.A0i();
        A05(c22e, "request_uuid", strA0i, iArr);
        AnonymousClass229 anonymousClass229 = c22e.A03;
        C29731DxO c29731DxO = new C29731DxO(c22e, c22iA00, iArr, z4, z, z2);
        DxQ dxQ = new DxQ(0, c22e, iArr, c22iA00, z5, z4);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        String strA01 = C30851Pw.A01(C273418w.A0D(anonymousClass229.A04));
        if (z3) {
            graphQlQueryParamSet.A06("family_device_id", strA01);
            c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C31W.class, null, "EncryptedBackupsFetchBackupOmnistoreQuery", null, "fbandroid", null, -99657842, 0, 387390989L, 387390989L, false, true));
            c84793wtA0F.A04 = 0L;
            c84793wtA0F.A0F(false);
            ((AbstractC91064Mx) c84793wtA0F).A02 = 1;
            c84793wtA0F.A0A(15);
            ((AbstractC91064Mx) c84793wtA0F).A01 = 2;
            c4jt = anonymousClass229.A02;
            c28015DIm = new C28015DIm(c29731DxO, 1);
            c49366Nmq = new C63942v2(dxQ, 0);
        } else {
            graphQlQueryParamSet.A06("family_device_id", strA01);
            graphQlQueryParamSet.A06("request_uuid", strA0i);
            c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C31X.class, null, "EncryptedBackupsFetchBackupQuery", null, "fbandroid", null, 1201220306, 0, 2169836120L, 2169836120L, false, true));
            c84793wtA0F.A04 = 0L;
            c84793wtA0F.A0F(false);
            ((AbstractC91064Mx) c84793wtA0F).A02 = anonymousClass229.A00;
            c84793wtA0F.A0A(30);
            ((AbstractC91064Mx) c84793wtA0F).A01 = 2;
            c4jt = anonymousClass229.A02;
            c28015DIm = new C28015DIm(c29731DxO, 0);
            c49366Nmq = new C49366Nmq(anonymousClass229, dxQ, 0);
        }
        c4jt.ASc(c49366Nmq, c28015DIm, c84793wtA0F, anonymousClass229.A06);
        return c22iA00;
    }

    public static final ArrayList A02(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Integer num = C0RG.A0N;
            CMQ cmq = (CMQ) EnumHelper.A00(C18O.A0m(AbstractC26222CZe.A00(num), map), CMQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            C24750yX.A0C(cmq);
            CLS clsA00 = AbstractC26221CZd.A00(cmq);
            CMP cmp = (CMP) EnumHelper.A00(C18O.A0m(AbstractC26222CZe.A00(C0RG.A0u), map), CMP.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            C24750yX.A0C(cmp);
            int iOrdinal = cmp.ordinal();
            if (iOrdinal == 2) {
                num = C0RG.A0C;
            } else if (iOrdinal == 1) {
                num = C0RG.A01;
            } else if (iOrdinal != 3) {
                num = iOrdinal != 4 ? C0RG.A00 : C0RG.A0Y;
            }
            if (clsA00 != null) {
                Object obj = map.get(AbstractC26222CZe.A00(C0RG.A00));
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Long lA0c = C18O.A0c((String) obj);
                Object obj2 = map.get(AbstractC26222CZe.A00(C0RG.A01));
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String string = obj2.toString();
                String strA0m = C18O.A0m(AbstractC26222CZe.A00(C0RG.A0C), map);
                String str = (String) map.get(AbstractC26222CZe.A00(C0RG.A0Y));
                String str2 = (String) map.get(AbstractC26222CZe.A00(C0RG.A1O));
                C18O.A1O(string, 2, num);
                CZH czh = new CZH();
                czh.A02 = lA0c;
                czh.A05 = string;
                czh.A04 = strA0m;
                czh.A00 = clsA00;
                czh.A03 = str;
                czh.A01 = num;
                czh.A06 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(czh);
            }
        }
        return arrayListA0t;
    }

    public static final void A03(EnumC25992CMm enumC25992CMm, C22E c22e, C22I c22i) {
        Map map = c22e.A00.A07;
        if (map == null) {
            C24750yX.A0O("tpidMap");
            throw C0RU.createAndThrow();
        }
        Object obj = map.get(enumC25992CMm.toString());
        c22i.A05(obj != null ? new C93844aN(obj) : new C23227AzL(new TPIDException()));
    }

    public static final void A04(C22E c22e, C22I c22i, Long l, List list, int[] iArr, boolean z) {
        C21n c21n;
        if (l != null) {
            if (z) {
                AnonymousClass228 anonymousClass228 = c22e.A02;
                C21n c21nA01 = anonymousClass228 != null ? anonymousClass228.A00.A01() : null;
                c21n = C21n.A03;
                if (c21nA01 == c21n) {
                    A06(c22e, "FETCH_BACKUP_STATUS_SKIP_CLIENT_STATE_READ", iArr);
                }
            }
            A06(c22e, "FETCH_BACKUP_STATUS_READ_CLIENT_STATE_START", iArr);
            C22C c22c = c22e.A05;
            C22492AmW c22492AmW = new C22492AmW(2, c22e, iArr, c22i);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22492AmW);
            if (interfaceExecutorC879147rA0P.CtE(new C56235Ryj(6, c22c, list, mailboxFutureImplA06))) {
                return;
            }
            mailboxFutureImplA06.A08();
            return;
        }
        c21n = C21n.A06;
        A05(c22e, "backup_state", c21n.name(), iArr);
        c22e.A00.A08 = true;
        c22i.A05(c21n);
    }

    public static final void A05(C22E c22e, String str, String str2, int[] iArr) {
        for (int i : iArr) {
            c22e.A07.markerAnnotate(i, str, str2);
        }
    }

    public static final void A06(C22E c22e, String str, int[] iArr) {
        for (int i : iArr) {
            c22e.A07.markerPoint(i, str);
        }
    }

    public static final void A07(C22E c22e, String str, int[] iArr, boolean z) {
        for (int i : iArr) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c22e.A07;
            lightweightQuickPerformanceLogger.markerAnnotate(i, TraceFieldType.ErrorCode, str);
            if (i != 1021652813 || z) {
                lightweightQuickPerformanceLogger.markerEnd(i, (short) 3);
            }
        }
    }
}
