package com.facebook.graphql.query;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C06T;
import p000X.C0n4;
import p000X.C18O;
import p000X.C58472je;
import p000X.InterfaceC93164Yc;

@JsonDeserialize(using = GraphQlQueryParamSetDeserializer.class)
@JsonSerialize(using = GraphQlQueryParamSetSerializer.class)
/* loaded from: classes2.dex */
public final class GraphQlQueryParamSet implements InterfaceC93164Yc {
    public C58472je A00;

    public GraphQlQueryParamSet(Map map) {
        this();
        C58472je c58472je = this.A00;
        c58472je.A05(c58472je.A03(), map);
    }

    @NeverInline
    public static void A00(C0n4 c0n4, GraphQlQueryParamSet graphQlQueryParamSet, String str) {
        graphQlQueryParamSet.A00.A03().A0I(c0n4, str);
    }

    public void A01(GraphQlCallInput graphQlCallInput, String str) {
        if (graphQlCallInput != null) {
            this.A00.A06(graphQlCallInput, str);
        }
    }

    @Deprecated
    public void A02(Object obj, String str) {
        if (obj != null) {
            C58472je c58472je = this.A00;
            if (obj instanceof String) {
                c58472je.A0A(str, (String) obj);
                return;
            }
            if (obj instanceof Number) {
                C06T.A00(c58472je.A03(), obj, str);
                return;
            }
            if (obj instanceof Boolean) {
                c58472je.A07(str, (Boolean) obj);
                return;
            }
            if (obj instanceof Enum) {
                C06T.A00(c58472je.A03(), obj.toString(), str);
                return;
            }
            if (obj instanceof List) {
                c58472je.A0B(str, (List) obj);
            } else if (obj instanceof GraphQlCallInput) {
                c58472je.A06((GraphQlCallInput) obj, str);
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(obj, "Value is not type that can be added. Actual value type: ", sbA0k);
                throw C18O.A0R(sbA0k);
            }
        }
    }

    public final void A03(String str) {
        A04(str, Boolean.TRUE);
    }

    @NeverInline
    public void A04(String str, Boolean bool) {
        if (bool != null) {
            this.A00.A07(str, bool);
        }
    }

    public void A05(String str, Number number) {
        if (number != null) {
            C06T.A00(this.A00.A03(), number, str);
        }
    }

    public void A06(String str, String str2) {
        if (str2 != null) {
            this.A00.A0A(str, str2);
        }
    }

    public void A07(String str, List list) {
        if (list != null) {
            this.A00.A0B(str, list);
        }
    }

    public GraphQlQueryParamSet() {
        this.A00 = new C58472je(169);
    }
}
