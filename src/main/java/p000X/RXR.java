package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RXR implements Iterator {

    /* renamed from: $t */
    public final int f3210$t;
    public Object A00;
    public final Object A01;

    public RXR(final C55218Rci this$0) {
        this.f3210$t = 3;
        this.A01 = this$0;
        this.A00 = this$0.A00.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Object obj;
        switch (this.f3210$t) {
            case 0:
            case 1:
            case 2:
                obj = this.A01;
                break;
            default:
                obj = this.A00;
                break;
        }
        return ((Iterator) obj).hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f3210$t) {
            case 0:
                return AbstractC50864Ofz.A0x((Iterator) this.A01);
            case 1:
                return C18P.A0g((Iterator) this.A01);
            case 2:
                final C39333InE c39333InE = (C39333InE) this.A00;
                final Map.Entry entryA13 = AnonymousClass001.A13((Iterator) this.A01);
                return new AbstractC883649t() { // from class: X.37c
                    @Override // p000X.C4IG
                    public /* bridge */ /* synthetic */ Object A01() {
                        return entryA13;
                    }

                    @Override // p000X.AbstractC883649t
                    public Map.Entry A02() {
                        return entryA13;
                    }

                    @Override // p000X.AbstractC883649t, java.util.Map.Entry
                    public boolean equals(Object object) {
                        if (!(object instanceof Map.Entry)) {
                            return false;
                        }
                        Map.Entry entry = (Map.Entry) object;
                        return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
                    }

                    @Override // p000X.AbstractC883649t, java.util.Map.Entry
                    public Object setValue(Object value) {
                        Preconditions.checkNotNull(value);
                        return super.setValue(value);
                    }
                };
            default:
                return ((Iterator) this.A00).next();
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.f3210$t) {
            case 0:
                throw AnonymousClass001.A0p();
            case 1:
                throw AnonymousClass001.A0p();
            case 2:
                ((Iterator) this.A01).remove();
                ((C39333InE) this.A00).A02();
                return;
            case 3:
                throw AnonymousClass001.A0p();
            case 4:
                throw AnonymousClass001.A0p();
            default:
                throw AnonymousClass001.A0p();
        }
    }

    public RXR(Object obj, Object obj2, int i) {
        this.f3210$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public RXR(final C55220Rck this$0) {
        this.f3210$t = 4;
        this.A01 = this$0;
        this.A00 = this$0.A00.iterator();
    }

    public RXR(final C55221Rcl this$0) {
        this.f3210$t = 5;
        this.A01 = this$0;
        this.A00 = this$0.A00.iterator();
    }
}
