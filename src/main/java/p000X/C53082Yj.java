package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.2Yj */
/* loaded from: classes2.dex */
public final class C53082Yj extends C44W implements Iterable {
    public ImmutableList A00 = null;
    public final ImmutableList A01;

    public C53082Yj(ImmutableList immutableList) {
        this.A01 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A01.equals(((C53082Yj) obj).A01);
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ImmutableList immutableListBuild = this.A00;
        if (immutableListBuild == null) {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            C4GG it = this.A01.iterator();
            while (it.hasNext()) {
                builder.add((Object) C53072Yi.A00(AnonymousClass001.A0h(it)));
            }
            immutableListBuild = builder.build();
            this.A00 = immutableListBuild;
        }
        return immutableListBuild.iterator();
    }

    public String toString() {
        return AbstractC10760Rg.A0i("[**REDACTED", "**,...]", hashCode());
    }
}
