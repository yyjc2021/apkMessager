package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.5ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124545ti implements InterfaceC161437h7 {
    public final ImmutableMap A00;

    public boolean equals(Object obj) {
        return (obj instanceof C124545ti) && C24750yX.areEqual(this.A00, ((C124545ti) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        ImmutableMap immutableMap = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(itemsUnreadCounts=");
        return AnonymousClass001.A0a(immutableMap, sbA0k);
    }
}
