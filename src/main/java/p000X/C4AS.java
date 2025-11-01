package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.4AS, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4AS implements SerialDescriptor {
    public final SerialDescriptor A00;

    public C4AS(SerialDescriptor serialDescriptor) {
        this.A00 = serialDescriptor;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        if (i >= 0) {
            return C17700kr.A00;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", BD6(), " expects only non-negative indices"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        if (i >= 0) {
            return this.A00;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", BD6(), " expects only non-negative indices"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        Integer numA0e = AbstractC18180ln.A0e(str);
        if (numA0e != null) {
            return numA0e.intValue();
        }
        throw AbstractC10760Rg.A04(str, " is not a valid list index");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return String.valueOf(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return 1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return C5IN.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        if (i >= 0) {
            return false;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", BD6(), " expects only non-negative indices"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4AS) {
                C4AS c4as = (C4AS) obj;
                if (!C24750yX.areEqual(this.A00, c4as.A00) || !C24750yX.areEqual(BD6(), c4as.BD6())) {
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
        return (this.A00.hashCode() * 31) + BD6().hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(BD6());
        sbA0k.append('(');
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
