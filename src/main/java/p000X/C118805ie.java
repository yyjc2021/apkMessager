package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5ie */
/* loaded from: classes4.dex */
public final class C118805ie implements C4LW {
    public final InterfaceC89604Fx A01;
    public final C4LW A02;
    public final Set A03;
    public final Executor A06;
    public C44884LAb A00 = null;
    public final String A05 = AbstractC066106z.A00().toString();
    public final AtomicReference A04 = new AtomicReference(null);

    public C118805ie(InterfaceC89604Fx interfaceC89604Fx, InterfaceC50458OTo interfaceC50458OTo, C4LW c4lw, Executor executor) {
        this.A01 = interfaceC89604Fx;
        this.A06 = executor;
        this.A02 = c4lw;
        HashSet hashSet = new HashSet();
        this.A03 = hashSet;
        if (interfaceC50458OTo != null) {
            hashSet.add(interfaceC50458OTo);
        }
    }

    @NeverInline
    public void A00() {
        GraphQLService.Token token = (GraphQLService.Token) this.A04.getAndSet(null);
        if (token != null) {
            token.cancel();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj || obj == null || getClass() != obj.getClass()) {
            return true;
        }
        return Objects.equal(this.A05, ((C118805ie) obj).A05);
    }

    public void finalize() {
        int iA03 = C0DX.A03(-244040907);
        A00();
        C0DX.A09(-323222363, iA03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05});
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A06.execute(new RunnableC28691DfE(this, th));
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        this.A06.execute(new RunnableC28690DfD(this, obj));
    }
}
