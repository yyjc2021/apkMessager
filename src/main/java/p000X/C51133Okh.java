package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElementSerializer;

/* renamed from: X.Okh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51133Okh implements SerialDescriptor {
    public static final C51133Okh A01 = new C51133Okh();
    public final /* synthetic */ SerialDescriptor A00;

    public C51133Okh() {
        C5IV c5iv = C5IV.A01;
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
        C24750yX.A0I(c5iv, jsonElementSerializer);
        this.A00 = new C111075It(c5iv, jsonElementSerializer).A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        return this.A00.AlK(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return this.A00.AlL(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        return this.A00.AlM(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return this.A00.AlO(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return this.A00.AlP();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return this.A00.AvE();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return "kotlinx.serialization.json.JsonObject";
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return this.A00.BWg(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return this.A00.BZd();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return this.A00.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return this.A00.isInline();
    }
}
