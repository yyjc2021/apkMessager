package p000X;

import com.google.common.base.Predicate;

/* loaded from: classes8.dex */
public final class KJ9 implements Predicate {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C39068Ife A01;

    public KJ9(C39068Ife c39068Ife, int i) {
        this.A01 = c39068Ife;
        this.A00 = i;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return ((JS4) obj).A00 == this.A00;
    }
}
