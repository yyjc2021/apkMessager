package p000X;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1iC */
/* loaded from: classes2.dex */
public final class C36701iC implements C4AK {
    public final ImmutableList A00;

    public C36701iC(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    @Override // p000X.C4AK
    public String BF5() {
        ImmutableList immutableList = this.A00;
        if (immutableList == null || immutableList.isEmpty()) {
            throw AnonymousClass001.A0q("Columns for primary key must be specified");
        }
        return AbstractC10760Rg.A0k("PRIMARY KEY (", new Joiner(", ").join(new C36721iF(C275219w.A03, immutableList)), ")");
    }
}
