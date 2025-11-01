package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableEntry;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62842ss extends AbstractC90804Lq {

    /* renamed from: $t */
    public final int f204$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62842ss(Object obj, Iterator it, int i) {
        super(it);
        this.f204$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC90804Lq
    public Object A00(Object from) {
        if (this.f204$t == 0) {
            return ((Function) this.A00).apply(from);
        }
        final Map.Entry entry = (Map.Entry) from;
        return new AbstractC883649t(this) { // from class: X.27K
            public final /* synthetic */ C62842ss A00;

            {
                this.A00 = this;
            }

            @Override // p000X.C4IG
            public /* bridge */ /* synthetic */ Object A01() {
                return entry;
            }

            @Override // p000X.AbstractC883649t
            public Map.Entry A02() {
                return entry;
            }

            @Override // p000X.AbstractC883649t, java.util.Map.Entry
            public Object setValue(Object newValue) {
                Preconditions.checkArgument(((AnonymousClass279) ((C27H) this.A00.A00).A00).A00.apply(new ImmutableEntry(getKey(), newValue)));
                return super.setValue(newValue);
            }
        };
    }
}
