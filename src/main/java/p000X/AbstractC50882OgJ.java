package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.OgJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50882OgJ implements SerialDescriptor {
    public final String A00;
    public final SerialDescriptor A01;
    public final SerialDescriptor A02;

    public AbstractC50882OgJ(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.A00 = str;
        this.A01 = serialDescriptor;
        this.A02 = serialDescriptor2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        if (i >= 0) {
            return C17700kr.A00;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", this.A00, AbstractC76793hO.A00(47)));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        if (i < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", this.A00, AbstractC76793hO.A00(47)));
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.A01;
        }
        if (i2 == 1) {
            return this.A02;
        }
        throw AnonymousClass001.A0P("Unreached");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        Integer numA0e = AbstractC18180ln.A0e(str);
        if (numA0e != null) {
            return numA0e.intValue();
        }
        throw AbstractC10760Rg.A04(str, " is not a valid map index");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return String.valueOf(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return 2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return C5IO.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        if (i >= 0) {
            return false;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Illegal index ", ", ", this.A00, AbstractC76793hO.A00(47)));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AbstractC50882OgJ) {
                AbstractC50882OgJ abstractC50882OgJ = (AbstractC50882OgJ) obj;
                if (!C24750yX.areEqual(this.A00, abstractC50882OgJ.A00) || !C24750yX.areEqual(this.A01, abstractC50882OgJ.A01) || !C24750yX.areEqual(this.A02, abstractC50882OgJ.A02)) {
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
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        sbA0k.append('(');
        AbstractC50864Ofz.A1T(sbA0k, this.A01);
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
