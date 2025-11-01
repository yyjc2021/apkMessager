package p000X;

import java.util.Map;

/* renamed from: X.53w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1076953w implements InterfaceC162197iL {
    public final InterfaceC162197iL A00;
    public final InterfaceC162197iL A01;
    public final Map A02;

    public C1076953w(InterfaceC162197iL interfaceC162197iL, InterfaceC162197iL interfaceC162197iL2, Map map) {
        C24750yX.A0G(interfaceC162197iL, 1);
        C24750yX.A0G(interfaceC162197iL2, 2);
        this.A01 = interfaceC162197iL;
        this.A00 = interfaceC162197iL2;
        this.A02 = map;
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "IncreasingQualityImageSource";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.IncreasingQualityImageSource");
                throw C0RU.createAndThrow();
            }
            C1076953w c1076953w = (C1076953w) obj;
            if (C24750yX.areEqual(this.A01, c1076953w.A01) && C24750yX.areEqual(this.A00, c1076953w.A00) && C24750yX.areEqual(this.A02, c1076953w.A02)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.A01.hashCode() * 31) + this.A00.hashCode()) * 31;
        Map map = this.A02;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IncreasingQualityImageSource(lowResSource=");
        sbA0k.append(this.A01);
        sbA0k.append(", highResSource=");
        sbA0k.append(this.A00);
        sbA0k.append(", extras=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
