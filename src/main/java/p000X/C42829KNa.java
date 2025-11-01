package p000X;

import java.util.List;

/* renamed from: X.KNa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42829KNa implements InterfaceC44177KsL {
    public final List A00;

    public C42829KNa(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42829KNa) && C24750yX.areEqual(this.A00, ((C42829KNa) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PhotoPreview(profilePhotos=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C42829KNa() {
        this(C17700kr.A00);
    }
}
