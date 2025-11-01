package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3ws */
/* loaded from: classes3.dex */
public class C84783ws implements InterfaceC93174Yd {
    public final int A01;
    public final int A02;
    public final long A03;
    public final Class A04;
    public final Class A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;
    public volatile long A0C;
    public volatile C92254Sz A0D = null;
    public volatile C92234Sw A0E = null;
    public GraphQlQueryParamSet A00 = new GraphQlQueryParamSet();
    public volatile boolean A0G = true;
    public volatile boolean A0F = false;

    public C84783ws(Class cls, Class cls2, String str, String str2, String str3, Function1 function1, int i, int i2, long j, long j2, boolean z, boolean z2) {
        this.A01 = i2;
        this.A08 = str;
        this.A0B = z;
        this.A0A = z2;
        this.A0C = j2;
        this.A07 = str3;
        this.A05 = cls;
        this.A06 = str2;
        this.A02 = i;
        this.A03 = j;
        this.A04 = cls2;
        this.A09 = function1;
    }

    public String A01() {
        return C58482jf.A01(this.A07).createClientDocIdForQueryNameHash(this.A0C);
    }

    public void A02(GraphQlCallInput graphQlCallInput, String str) {
        this.A00.A01(graphQlCallInput, str);
    }

    @Deprecated
    public void A03(GraphQlQueryParamSet graphQlQueryParamSet) {
        if (graphQlQueryParamSet == null) {
            graphQlQueryParamSet = new GraphQlQueryParamSet();
        }
        this.A00 = graphQlQueryParamSet;
    }

    @Deprecated
    public void A04(Object obj, String str) {
        this.A00.A02(obj, str);
    }

    @Deprecated
    public void A05(Object obj, String str) {
        this.A00.A02(obj, str);
    }

    public void A06(String str, Boolean bool) {
        this.A00.A04(str, bool);
    }

    public void A07(String str, Number number) {
        this.A00.A05(str, number);
    }

    public void A08(String str, String str2) {
        this.A00.A06(str, str2);
    }
}
