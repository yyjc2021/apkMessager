package kotlinx.serialization;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C36152HGq;
import p000X.C5IJ;
import p000X.ECJ;
import p000X.InterfaceC09800Mt;

/* loaded from: classes7.dex */
public final class PolymorphicSerializer extends C5IJ {
    public final InterfaceC09800Mt A01;
    public List A00 = C17700kr.A00;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A01, new C36152HGq(this, 4));

    public PolymorphicSerializer(InterfaceC09800Mt interfaceC09800Mt) {
        this.A01 = interfaceC09800Mt;
    }

    @Override // p000X.C5IJ
    public InterfaceC09800Mt A00() {
        return this.A01;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return ECJ.A0o(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("kotlinx.serialization.PolymorphicSerializer(baseClass: ");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
