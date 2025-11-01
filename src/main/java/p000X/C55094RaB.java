package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.RaB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55094RaB implements SerialDescriptor {
    public String A00;
    public /* synthetic */ SerialDescriptor A01;

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        return this.A01.AlK(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return this.A01.AlL(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.AlM(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return this.A01.AlO(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return this.A01.AlP();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return this.A01.AvE();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return this.A01.BWg(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return this.A01.BZd();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return this.A01.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return this.A01.isInline();
    }
}
