package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.HLl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36260HLl extends C5IJ {
    public static final C36260HLl A01 = new C36260HLl();
    public static final C0K4 A00 = AnonymousClass016.A00(C0RG.A01, HK0.A00);

    @Override // p000X.C5IJ
    public InterfaceC09800Mt A00() {
        return new C08O(AbstractC36254HLe.class);
    }

    @Override // p000X.C5IJ
    public C4DL A01(String str, InterfaceC56098Rvo interfaceC56098Rvo) {
        return ((C5IJ) A00.getValue()).A01(str, interfaceC56098Rvo);
    }

    @Override // p000X.C5IJ
    public /* bridge */ /* synthetic */ InterfaceC874545e A02(Object obj, Encoder encoder) {
        C24750yX.A0G(obj, 1);
        return ((C5IJ) A00.getValue()).A02(obj, encoder);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return ECJ.A0o(((C36259HLk) A00.getValue()).A02);
    }
}
