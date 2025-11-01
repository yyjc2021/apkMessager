package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2rk */
/* loaded from: classes2.dex */
public abstract class AbstractC62142rk extends AbstractC91064Mx implements InterfaceC76663fk {
    public InterfaceC39441nf A00;
    public InterfaceC39441nf A01;
    public InterfaceC161427h6 A02;
    public InterfaceC161427h6 A03;
    public ArrayList A04;

    public static C99824lL A00(GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        return new C99824lL((C84803wu) new C99824lL(c84803wu).A0N);
    }

    @Override // p000X.InterfaceC76663fk
    public List getQueriesToClearFromCache() {
        return Collections.unmodifiableList(this.A04);
    }

    @Override // p000X.AbstractC91064Mx, p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC93174Yd getQuery() {
        return this.A0N;
    }
}
