package p000X;

import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.RaF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55098RaF implements SerialDescriptor, C4B6 {
    public String A00;
    public Set A01;
    public SerialDescriptor A02;

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        return this.A02.AlK(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return this.A02.AlL(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        return this.A02.AlM(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return this.A02.AlO(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return this.A02.AlP();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return this.A02.AvE();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A00;
    }

    @Override // p000X.C4B6
    public Set BD7() {
        return this.A01;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return this.A02.BWg(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return true;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C55098RaF) && C24750yX.areEqual(this.A02, ((C55098RaF) obj).A02));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return this.A02.getAnnotations();
    }

    public int hashCode() {
        return C18N.A06(this.A02);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return this.A02.isInline();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        return AnonymousClass001.A0g(sbA0k, '?');
    }
}
