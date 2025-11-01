package p000X;

import java.util.List;

/* renamed from: X.EtI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31782EtI extends C0JW implements E92 {
    public String A00;
    public List A01;

    @Override // p000X.E92
    public String BF6() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31782EtI) && C24750yX.areEqual(this.A01, ((C31782EtI) obj).A01));
    }

    public int hashCode() {
        return C18N.A06(this.A01);
    }
}
