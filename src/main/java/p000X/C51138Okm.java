package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Okm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51138Okm implements SerialDescriptor {
    public final C0K4 A00;

    public C51138Okm(Function0 function0) {
        this.A00 = AnonymousClass016.A01(function0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        return ((SerialDescriptor) this.A00.getValue()).AlK(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return ((SerialDescriptor) this.A00.getValue()).AlL(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        return ((SerialDescriptor) this.A00.getValue()).AlM(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return ((SerialDescriptor) this.A00.getValue()).AlO(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return ((SerialDescriptor) this.A00.getValue()).AlP();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return ((SerialDescriptor) this.A00.getValue()).AvE();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return ((SerialDescriptor) this.A00.getValue()).BD6();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return ((SerialDescriptor) this.A00.getValue()).BWg(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return C17700kr.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }
}
