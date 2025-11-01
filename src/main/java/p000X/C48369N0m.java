package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.N0m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48369N0m {
    public C30841Pv A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public C48620NCs A06;

    public static final C48369N0m A00(C45U c45u) {
        C48369N0m c48369N0m = new C48369N0m();
        c48369N0m.A03 = ECG.A0F(66026);
        c48369N0m.A01 = AbstractC44811L6q.A0D();
        c48369N0m.A04 = AbstractC44811L6q.A0F();
        c48369N0m.A00 = AbstractC44812L6r.A0O();
        c48369N0m.A02 = C271818c.A00(131236);
        c48369N0m.A06 = (C48620NCs) C272118f.A01(115453);
        c48369N0m.A05 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48369N0m;
    }

    public void A01(FbUserSession fbUserSession, String str) {
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C0M4 c0m4 = this.A04;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, AbstractC44812L6r.A12(c0m4), "device_id");
        String strA04 = this.A00.A04(C1QL.A0a);
        if (strA04 != null) {
            C06T.A00(c06tA0Q, strA04, "family_device_id");
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "location_permission_state");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        graphQlQueryParamSetA0E.A06("device_id", AbstractC44812L6r.A12(c0m4));
        graphQlQueryParamSetA0E.A05(AbstractC76793hO.A00(369), Integer.valueOf(Build.VERSION.SDK_INT));
        C0M4 c0m42 = this.A02;
        graphQlQueryParamSetA0E.A06("location_permission_state_os", AbstractC47175Mdf.A00(((C99214kJ) c0m42.get()).A02(C0RG.A0C, false)));
        Integer numA03 = ((C99214kJ) c0m42.get()).A03();
        String str2 = "UNSET";
        int iIntValue = numA03.intValue();
        if (iIntValue == 0) {
            str2 = "DISABLED";
        } else if (iIntValue == 2) {
            str2 = "WHILE_IN_USE";
        } else if (iIntValue == 3 || iIntValue == 1) {
            str2 = "ALWAYS";
        }
        graphQlQueryParamSetA0E.A06("app_location_permission_value", str2);
        graphQlQueryParamSetA0E.A06(Property.SYMBOL_Z_ORDER_SOURCE, "APP_PERMISSION_MUTATION");
        graphQlQueryParamSetA0E.A06("app_id", Long.toString(350685531728L));
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45874Lle.class, "LocationAppPermissionMutation", null, "input", "fbandroid", 907415546, 384, 1302953188L, 1302953188L, false, true));
        this.A03.get();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lLA02, 562956621032230L);
        C2AA.A02(new O4J(fbUserSession, this, str, 1), c1obA02.A04(c99824lLA02), C18N.A14(this.A01));
    }
}
