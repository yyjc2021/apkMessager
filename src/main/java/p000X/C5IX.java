package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5IX */
/* loaded from: classes4.dex */
public final class C5IX implements SerialDescriptor {
    public final String A00;
    public final AbstractC55417RhX A01;

    public C5IX(String str, AbstractC55417RhX abstractC55417RhX) {
        this.A00 = str;
        this.A01 = abstractC55417RhX;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        throw AnonymousClass001.A0P("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        throw AnonymousClass001.A0P("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        throw AnonymousClass001.A0P("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        throw AnonymousClass001.A0P("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return 0;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ AbstractC52807Ptj AvE() {
        return this.A01;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        throw AnonymousClass001.A0P("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5IX) {
                C5IX c5ix = (C5IX) obj;
                if (!C24750yX.areEqual(this.A00, c5ix.A00) || !C24750yX.areEqual(this.A01, c5ix.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return C17700kr.A00;
    }

    public int hashCode() {
        return this.A00.hashCode() + C18N.A06(this.A01);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }

    public String toString() {
        return AbstractC93764aE.A0b("PrimitiveDescriptor(", this.A00);
    }
}
