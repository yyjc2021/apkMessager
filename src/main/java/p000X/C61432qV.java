package p000X;

import com.facebook.analytics.NetworkDataCategorizer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.net.URI;
import java.util.AbstractList;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2qV */
/* loaded from: classes2.dex */
public final class C61432qV {
    public static final ImmutableList A06 = ImmutableList.m411of((Object) C02P.A0Q);
    public final C0M4 A04 = new C271818c(32910);
    public final C0M4 A05 = new C271818c(32911);
    public final C0M4 A00 = new C271818c(65725);
    public final C0M4 A03 = new C271918d(32908);
    public final C0M4 A01 = new C271818c(131140);
    public final C0M4 A02 = new C271818c(16814);

    public void A00(C61462qZ c61462qZ, URI uri, HttpResponse httpResponse, HttpContext httpContext) {
        Object[] objArr;
        Object[] objArr2;
        int iIndexOf;
        int iIndexOf2;
        String str = C61582qn.A00(httpContext).A00.A04;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        String strA0Z = str.equals("audio_upload") ? "audio_upload_sent" : AbstractC10760Rg.A0Z(((NetworkDataCategorizer) this.A03.get()).A00(uri), "_sent");
        C0M4 c0m4 = this.A00;
        if (((C1GO) c0m4.get()).A0I()) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "_bg");
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        CallerContext callerContext = C61582qn.A00(httpContext).A00;
        C0M4 c0m42 = this.A03;
        String strA00 = ((NetworkDataCategorizer) c0m42.get()).A00(uri);
        String str2 = ((C1GO) c0m4.get()).A0I() ? "BACKGROUND" : "ACTIVE";
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938582811546L);
        Joiner joiner = new Joiner(":");
        Joiner.C03991 c03991 = new Joiner.C03991(joiner, joiner, XplatRemoteAsset.UNKNOWN);
        ImmutableList immutableList = A06;
        C0M4 c0m43 = this.A01;
        String strA0G = immutableList.contains(((C02S) c0m43.get()).A02) ? null : callerContext.A0G();
        if (zAc4) {
            String str3 = callerContext.A04;
            if (str3 == null) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
            objArr = new Object[]{strA00, str2, str3, ((C55842eX) this.A02.get()).A00()};
        } else {
            String str4 = callerContext.A04;
            if (str4 == null) {
                str4 = XplatRemoteAsset.UNKNOWN;
            }
            objArr = new Object[]{strA00, str2, str4};
        }
        String strJoin = c03991.join(new AbstractList<Object>() { // from class: com.google.common.base.Joiner.3
            public final /* synthetic */ Object val$first;
            public final /* synthetic */ Object[] val$rest;
            public final /* synthetic */ Object val$second;

            public C04013(Object[] objArr3, Object strA0G2, final Object val$second) {
                val$rest = objArr3;
                val$first = strA0G2;
                val$second = val$second;
            }

            @Override // java.util.AbstractList, java.util.List
            public Object get(int index) {
                return index != 0 ? index != 1 ? val$rest[index - 2] : val$second : val$first;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return val$rest.length + 2;
            }
        });
        long j = c61462qZ.requestHeaderBytes.A00 + c61462qZ.requestBodyBytes.A00;
        C0M4 c0m44 = this.A04;
        ((AbstractC63452u2) c0m44.get()).A06(strA0Z, j);
        C0M4 c0m45 = this.A05;
        ((AbstractC63452u2) c0m45.get()).A06(strJoin, j);
        if (httpResponse != null) {
            String strA01 = C60222oI.A01(httpResponse);
            String strA0k = AbstractC10760Rg.A0k(((NetworkDataCategorizer) c0m42.get()).A00(uri), (strA01 == null || (iIndexOf2 = strA01.indexOf("/")) <= 0) ? "" : AbstractC10760Rg.A0Z("_", strA01.substring(0, iIndexOf2)), "_received");
            if (((C1GO) c0m4.get()).A0I()) {
                strA0k = AbstractC10760Rg.A0Z(strA0k, "_bg");
            }
            CallerContext callerContext2 = C61582qn.A00(httpContext).A00;
            String strA0Z2 = AbstractC10760Rg.A0Z(((NetworkDataCategorizer) c0m42.get()).A00(uri), (strA01 == null || (iIndexOf = strA01.indexOf("/")) <= 0) ? "" : AbstractC10760Rg.A0Z("_", strA01.substring(0, iIndexOf)));
            String str5 = ((C1GO) c0m4.get()).A0I() ? "BACKGROUND" : "ACTIVE";
            boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938582811546L);
            Joiner joiner2 = new Joiner(":");
            Joiner.C03991 c039912 = new Joiner.C03991(joiner2, joiner2, XplatRemoteAsset.UNKNOWN);
            String strA0G2 = immutableList.contains(((C02S) c0m43.get()).A02) ? null : callerContext2.A0G();
            if (zAc42) {
                String str6 = callerContext2.A04;
                if (str6 == null) {
                    str6 = XplatRemoteAsset.UNKNOWN;
                }
                objArr2 = new Object[]{strA0Z2, str5, str6, ((C55842eX) this.A02.get()).A00()};
            } else {
                String str7 = callerContext2.A04;
                if (str7 == null) {
                    str7 = XplatRemoteAsset.UNKNOWN;
                }
                objArr2 = new Object[]{strA0Z2, str5, str7};
            }
            String strJoin2 = c039912.join(new AbstractList<Object>() { // from class: com.google.common.base.Joiner.3
                public final /* synthetic */ Object val$first;
                public final /* synthetic */ Object[] val$rest;
                public final /* synthetic */ Object val$second;

                public C04013(Object[] objArr22, Object strA0G22, final Object val$second) {
                    val$rest = objArr22;
                    val$first = strA0G22;
                    val$second = val$second;
                }

                @Override // java.util.AbstractList, java.util.List
                public Object get(int index) {
                    return index != 0 ? index != 1 ? val$rest[index - 2] : val$second : val$first;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return val$rest.length + 2;
                }
            });
            long j2 = c61462qZ.responseHeaderBytes.A00;
            long j3 = c61462qZ.responseBodyBytes.A00;
            if (j3 >= 0) {
                j2 += j3;
            }
            ((AbstractC63452u2) c0m44.get()).A06(strA0k, j2);
            ((AbstractC63452u2) c0m45.get()).A06(strJoin2, j2);
        }
    }
}
