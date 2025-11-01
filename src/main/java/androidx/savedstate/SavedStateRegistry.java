package androidx.savedstate;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0RI;
import p000X.C24750yX;
import p000X.C32231Yq;
import p000X.C3NQ;

/* loaded from: classes.dex */
public final class SavedStateRegistry {
    public C3NQ A00;
    public final C32231Yq A01;

    public final Bundle A00(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.A00(str);
    }

    public final void A01(C0RI c0ri, String str) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c0ri, 1);
        this.A01.A05(c0ri, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.3NQ] */
    public final void A02(Class cls) throws NoSuchMethodException, SecurityException {
        if (!this.A01.A07()) {
            throw AnonymousClass001.A0P("Can not perform this action after onSaveInstanceState");
        }
        C3NQ c3nq = this.A00;
        C3NQ c3nq2 = c3nq;
        if (c3nq == null) {
            c3nq2 = new C0RI(this) { // from class: X.3NQ
                public final Set A00 = new LinkedHashSet();

                {
                    this.A01(this, "androidx.savedstate.Restarter");
                }

                public final void A00(String str) {
                    this.A00.add(str);
                }

                @Override // p000X.C0RI
                public Bundle saveState() {
                    Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                    C24750yX.A0G(bundleA00, 0);
                    List listA0m = AbstractC12100Xa.A0m(this.A00);
                    bundleA00.putStringArrayList("classes_to_restore", listA0m instanceof ArrayList ? (ArrayList) listA0m : AnonymousClass001.A0v(listA0m));
                    return bundleA00;
                }
            };
        }
        this.A00 = c3nq2;
        try {
            cls.getDeclaredConstructor(null);
            C3NQ c3nq3 = this.A00;
            if (c3nq3 != null) {
                String name = cls.getName();
                C24750yX.A0C(name);
                c3nq3.A00(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0k("Class ", cls.getSimpleName(), " must have default constructor in order to be automatically recreated"), e);
        }
    }

    public SavedStateRegistry(C32231Yq c32231Yq) {
        this.A01 = c32231Yq;
    }
}
