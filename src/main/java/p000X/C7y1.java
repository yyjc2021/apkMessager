package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7y1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7y1 implements InterfaceC118405he {
    public final ImmutableList A00;

    public C7y1(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7y1) && C24750yX.areEqual(this.A00, ((C7y1) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessageMatchRangeMetadata{textRanges=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
