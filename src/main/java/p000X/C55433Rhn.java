package p000X;

import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Rhn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55433Rhn extends C2WO {
    public final C0K4 A00;
    public final AbstractC52807Ptj A01;

    public C55433Rhn(final String str, final int i) {
        super(str, null, i);
        this.A01 = C55418RhY.A00;
        this.A00 = AnonymousClass016.A01(new Function0() { // from class: X.RYo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                String str2 = str;
                C55433Rhn c55433Rhn = this;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    serialDescriptorArr[i3] = AbstractC51136Okk.A01(AbstractC10760Rg.A0b(str2, c55433Rhn.A08[i3], '.'), new C51134Oki(31), C161057gV.A00);
                }
                return serialDescriptorArr;
            }
        });
    }

    @Override // p000X.C2WO, kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return ((SerialDescriptor[]) this.A00.getValue())[i];
    }

    @Override // p000X.C2WO, kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return this.A01;
    }

    @Override // p000X.C2WO
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof SerialDescriptor)) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (serialDescriptor.AvE() != C55418RhY.A00 || !C24750yX.areEqual(this.A03, serialDescriptor.BD6()) || !C24750yX.areEqual(AbstractC51140Oko.A00(this), AbstractC51140Oko.A00(serialDescriptor))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C2WO
    public int hashCode() {
        int iHashCode = this.A03.hashCode();
        RXU rxu = new RXU(this);
        int iA06 = 1;
        while (rxu.hasNext()) {
            iA06 = (iA06 * 31) + C18P.A06((String) rxu.next());
        }
        return (iHashCode * 31) + iA06;
    }

    @Override // p000X.C2WO
    public String toString() {
        return AbstractC12100Xa.A0b(", ", AbstractC10760Rg.A0M(this.A03, '('), ")", new RKV(this), null, -1);
    }
}
