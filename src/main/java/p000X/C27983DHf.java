package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.ApiCacheNotInitializedException;
import com.facebook.auth.credentials.FacebookAccountCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHf */
/* loaded from: classes6.dex */
public final class C27983DHf implements C48Y {

    /* renamed from: $t */
    public final int f1217$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C27983DHf(int i, Object obj, Object obj2, Object obj3) {
        this.f1217$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        CP8 cp8A00;
        C22I c22i;
        String str;
        String message;
        switch (this.f1217$t) {
            case 0:
                if (obj instanceof C93844aN) {
                    C22E c22e = (C22E) this.A02;
                    if (c22e.A00.A08) {
                        C22E.A03((EnumC25992CMm) this.A01, c22e, (C22I) this.A00);
                        return;
                    }
                }
                C22I.A01((C22I) this.A00, new ApiCacheNotInitializedException());
                return;
            case 1:
                cp8A00 = (CP8) obj;
                ((C23226AzK) this.A00).A06(cp8A00, (CLS) this.A02);
                c22i = (C22I) this.A01;
                if (cp8A00 == null) {
                    cp8A00 = C23227AzL.A00(new AddDeviceException());
                    break;
                }
                break;
            case 2:
                cp8A00 = (CP8) obj;
                ((C23226AzK) this.A00).A06(cp8A00, (CLS) this.A02);
                c22i = (C22I) this.A01;
                if (cp8A00 == null) {
                    cp8A00 = C23227AzL.A00(new AddDeviceException());
                    break;
                }
                break;
            case 3:
                CP8 cp8 = (CP8) obj;
                C3K0 c3k0 = (C3K0) this.A01;
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c3k0.A02;
                int i = c3k0.A01;
                lightweightQuickPerformanceLogger.markerPoint(1021652377, i, "validate_recovery_code_end");
                if ((cp8 instanceof C93844aN) && (str = ((CZ2) ((C93844aN) cp8).A00).A02) != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(1021652377, i, "virtual_device_id", str);
                    lightweightQuickPerformanceLogger.markerPoint(1021652377, i, "update_virtual_device_timestamp_begin");
                    C22E c22e2 = ((C22A) this.A02).A01;
                    C22I c22iA00 = C22I.A00();
                    String strA0i = C18P.A0i();
                    c3k0.A02(strA0i);
                    AnonymousClass229 anonymousClass229 = c22e2.A03;
                    L9C l9c = new L9C(c22iA00, 23);
                    L9C l9c2 = new L9C(c22iA00, 24);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("virtual_device_id", str);
                    graphQlQueryParamSetA0U.A06("request_uuid", strA0i);
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B74.class, "MSGEBUpdateVirtualDeviceTimestampMutation", null, null, "fbandroid", -796305926, 0, 1296556472L, 1296556472L, false, true));
                    c99824lLA02.A08(false);
                    ((AbstractC91064Mx) c99824lLA02).A02 = anonymousClass229.A00;
                    c99824lLA02.A04(anonymousClass229.A01);
                    ((AbstractC91064Mx) c99824lLA02).A01 = 2;
                    anonymousClass229.A02.ASc(new C28014DIl((Function1) l9c2, 3), new C28018DIp(l9c, 2), c99824lLA02, anonymousClass229.A06);
                    C27992DHo.A00(c22iA00, this.A00, c3k0, 5);
                    return;
                }
                cp8A00 = new C93844aN(EnumC25935CKh.A03);
                c3k0.A00();
                c22i = (C22I) this.A00;
                break;
            case 4:
                C0V2 c0v2 = (C0V2) obj;
                if (c0v2 != null) {
                    if (c0v2 instanceof C11260To) {
                        C37971kW.A00((C37971kW) this.A02).A09((L8C) this.A01, C0RG.A0k);
                        return;
                    }
                    if (!(c0v2 instanceof C0UP)) {
                        throw C18N.A16();
                    }
                    C37971kW c37971kW = (C37971kW) this.A02;
                    Exception exc = ((C0UP) c0v2).A00;
                    if (exc == null || (message = exc.getMessage()) == null) {
                        message = "backup_failure";
                    }
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("error", message);
                    L8B l8bA00 = C37971kW.A00(c37971kW);
                    Integer num = C0RG.A0l;
                    C24750yX.A0G(num, 0);
                    Integer num2 = C0RG.A01;
                    L8B.A01(L8C.A0A, l8bA00, num, num2, C0RG.A0N, num2, null, null, mapA0w);
                    return;
                }
                return;
            default:
                AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
                if (!(abstractC11950Wl instanceof C0V9)) {
                    AbstractC19000nL.A04("MaaBlockStoreHelper", abstractC11950Wl instanceof C11700Vi ? "No accounts found in block store during cache operation" : "Unexpected restore result type during cache operation", null);
                    return;
                }
                String str2 = new String(((C0V9) abstractC11950Wl).A00, AnonymousClass062.A05);
                if (str2.length() != 0) {
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g(C18O.A0w(str2, "||", 0));
                    C37971kW c37971kW2 = (C37971kW) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = arrayListA0g.iterator();
                    while (it.hasNext()) {
                        List listA0N = AbstractC18130li.A0N(AnonymousClass001.A0h(it), new String[]{"|"}, 2);
                        String strA0w = C18N.A0w(listA0N, 0);
                        String strA0w2 = C18N.A0w(listA0N, 1);
                        C28051Cd c28051CdA0K = C18O.A0K(C1YC.A0R, strA0w);
                        C48c c48cA0A = C273418w.A0A(c37971kW2.A01);
                        c48cA0A.CkF(c28051CdA0K, strA0w2);
                        c48cA0A.commit();
                        String strA00 = C18M.A00(1275);
                        FacebookAccountCredentials facebookAccountCredentials = new FacebookAccountCredentials();
                        facebookAccountCredentials.A02 = strA0w;
                        facebookAccountCredentials.A00 = strA0w2;
                        facebookAccountCredentials.A01 = strA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(facebookAccountCredentials);
                    }
                    if (arrayListA0t.isEmpty()) {
                        return;
                    }
                    LFk lFk = new LFk(c37971kW2, 15);
                    NjD njD = (NjD) AbstractC272018e.A05(131648);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelableArrayList(AbstractC44809L6o.A00(544), arrayListA0t);
                    bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, "logged_in_switcher");
                    C1E6.A0C(njD.A01, lFk, C1ER.A00(C1EO.A01(bundleA0G, fbUserSession, NjD.A02, (BlueServiceOperationFactory) njD.A00.get(), C18M.A00(182), 0, 1653780763), true));
                    return;
                }
                return;
        }
        c22i.A05(cp8A00);
    }
}
