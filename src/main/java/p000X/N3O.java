package p000X;

import com.facebook.graphql.model.GraphQLTextWithEntities;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N3O {
    public static volatile String A0G;
    public final GraphQLTextWithEntities A00;
    public final C48215Mw4 A01;
    public final Boolean A02;
    public final Boolean A03;
    public final Boolean A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final Set A0F;

    public N3O(GraphQLTextWithEntities graphQLTextWithEntities, C48215Mw4 c48215Mw4, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Set set) {
        this.A05 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A08 = str4;
        this.A01 = c48215Mw4;
        this.A09 = str5;
        this.A0A = str6;
        this.A00 = graphQLTextWithEntities;
        this.A0D = str7;
        this.A0B = str8;
        this.A0C = str9;
        this.A0E = str10;
        this.A02 = bool;
        this.A03 = bool2;
        this.A04 = bool3;
        this.A0F = Collections.unmodifiableSet(set);
    }

    public String A00() {
        if (this.A0F.contains("responseCode")) {
            return this.A0D;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A0G;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3O) {
                N3O n3o = (N3O) obj;
                if (!C24750yX.areEqual(this.A05, n3o.A05) || !C24750yX.areEqual(this.A06, n3o.A06) || !C24750yX.areEqual(this.A07, n3o.A07) || !C24750yX.areEqual(this.A08, n3o.A08) || !C24750yX.areEqual(this.A01, n3o.A01) || !C24750yX.areEqual(this.A09, n3o.A09) || !C24750yX.areEqual(this.A0A, n3o.A0A) || !C24750yX.areEqual(this.A00, n3o.A00) || !C24750yX.areEqual(A00(), n3o.A00()) || !C24750yX.areEqual(this.A0B, n3o.A0B) || !C24750yX.areEqual(this.A0C, n3o.A0C) || !C24750yX.areEqual(this.A0E, n3o.A0E) || !C24750yX.areEqual(this.A02, n3o.A02) || !C24750yX.areEqual(this.A03, n3o.A03) || !C24750yX.areEqual(this.A04, n3o.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A0E, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(A00(), C2N6.A04(this.A00, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A03(this.A05)))))))))))))));
    }
}
