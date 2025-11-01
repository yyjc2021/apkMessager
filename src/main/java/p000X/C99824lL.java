package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.4lL */
/* loaded from: classes4.dex */
public final class C99824lL extends AbstractC62142rk implements C4FP, InterfaceC76663fk {
    public ViewerContext A00;
    public C84803wu A01;

    public C99824lL(C84803wu c84803wu) {
        super(c84803wu);
        ((AbstractC62142rk) this).A04 = new ArrayList();
        this.A01 = c84803wu;
    }

    @NeverInline
    public static C99824lL A02(GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        return new C99824lL(c84803wu);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0007  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(InterfaceC39441nf interfaceC39441nf) {
        boolean z;
        if (interfaceC39441nf != null) {
            z = ((AbstractC62142rk) this).A02 == null;
        }
        if (z) {
            ((AbstractC62142rk) this).A00 = interfaceC39441nf;
        } else {
            Preconditions.checkArgument(z, "Local Fields model has already been set for this mutation request, cannot use both types of mutations!");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0007  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(InterfaceC39441nf interfaceC39441nf) {
        boolean z;
        if (interfaceC39441nf != null) {
            z = ((AbstractC62142rk) this).A03 == null;
        }
        if (z) {
            ((AbstractC62142rk) this).A01 = interfaceC39441nf;
        } else {
            Preconditions.checkArgument(z, "Optimistic builder has already been set for this mutation request, cannot use both types of mutations!");
            throw C0RU.createAndThrow();
        }
    }

    public void A0B(InterfaceC161427h6 interfaceC161427h6) {
        boolean z = ((AbstractC62142rk) this).A01 == null;
        if (z) {
            ((AbstractC62142rk) this).A03 = interfaceC161427h6;
        } else {
            Preconditions.checkArgument(z, "Optimistic model has already been set for this mutation request, cannot use both types of mutations!");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C4FP
    public ViewerContext BO7() {
        return this.A00;
    }
}
