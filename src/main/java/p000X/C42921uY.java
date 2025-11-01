package p000X;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.1uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42921uY extends AbstractC878247c {
    public final /* synthetic */ AtomicReferenceArray A00;

    public C42921uY(C42921uY c42921uY, int i, long j) {
        super(c42921uY, i, j);
        this.A00 = new AtomicReferenceArray(AbstractC42931uZ.A01);
    }

    @Override // p000X.AbstractC878247c
    public int A04() {
        return AbstractC42931uZ.A01;
    }

    @Override // p000X.AbstractC878247c
    public void A06(int i) {
        this.A00.set(i, AbstractC42931uZ.A03);
        A05();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SemaphoreSegment[id=");
        sbA0k.append(super.A00);
        sbA0k.append(", hashCode=");
        sbA0k.append(hashCode());
        return C18P.A0p(sbA0k);
    }
}
