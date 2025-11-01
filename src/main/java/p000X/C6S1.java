package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6S1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6S1 implements InterfaceC118405he {
    public final ImmutableList A00;

    public C6S1(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6S1) && C24750yX.areEqual(this.A00, ((C6S1) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextMentionRangesMetadata{textRanges=");
        sbA0k.append(this.A00);
        return C18O.A0n(sbA0k);
    }
}
