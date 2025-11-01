package p000X;

import java.util.Arrays;

/* renamed from: X.541 */
/* loaded from: classes4.dex */
public final class AnonymousClass541 implements InterfaceC162197iL {
    public final InterfaceC162197iL[] A00;

    public AnonymousClass541(InterfaceC162197iL[] interfaceC162197iLArr) {
        this.A00 = interfaceC162197iLArr;
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "FirstAvailableImageSource";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        InterfaceC162197iL[] interfaceC162197iLArr = this.A00;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.FirstAvailableImageSource");
        return Arrays.equals(interfaceC162197iLArr, ((AnonymousClass541) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    public String toString() {
        return AbstractC93764aE.A0b("FirstAvailableImageSource(imageSources=", Arrays.toString(this.A00));
    }
}
