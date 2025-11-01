package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.K4g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42352K4g implements InterfaceC90384Js {
    public final /* synthetic */ InterfaceC44505Kxn A00;
    public final /* synthetic */ EnumC49242Fa A01;
    public final /* synthetic */ C2CD A02;
    public final /* synthetic */ C0M4 A03;
    public final /* synthetic */ Object A04;

    public C42352K4g(InterfaceC44505Kxn interfaceC44505Kxn, EnumC49242Fa enumC49242Fa, C2CD c2cd, C0M4 c0m4, Object obj) {
        this.A03 = c0m4;
        this.A02 = c2cd;
        this.A04 = obj;
        this.A01 = enumC49242Fa;
        this.A00 = interfaceC44505Kxn;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        C2DT c2dt = (C2DT) this.A03.get();
        C2CD c2cd = this.A02;
        Object obj = this.A04;
        EnumC49242Fa enumC49242Fa = this.A01;
        InterfaceC44505Kxn interfaceC44505Kxn = this.A00;
        return c2dt.A07(AbstractC40382JBz.A00(interfaceC44505Kxn), enumC49242Fa, c2cd, obj, interfaceC44505Kxn instanceof AbstractC37853Hys ? ((K5N) interfaceC44505Kxn).A08 : null);
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, this.A02.A05, TraceFieldType.Uri);
        return c82733sbA00.toString();
    }
}
