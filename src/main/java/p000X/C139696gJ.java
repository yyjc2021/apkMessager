package p000X;

import android.net.Uri;
import java.util.Map;

/* renamed from: X.6gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139696gJ implements InterfaceC165157nS {
    public final InterfaceC165177nU A00;

    public C139696gJ(InterfaceC165177nU interfaceC165177nU) {
        this.A00 = interfaceC165177nU;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A00.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC165177nU
    public Map BAo() {
        Map mapBAo = this.A00.BAo();
        C24750yX.A0C(mapBAo);
        return mapBAo;
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A00.BME();
    }

    @Override // p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        C24750yX.A0G(c6ob, 0);
        return this.A00.Cf9(c6ob);
    }

    @Override // p000X.InterfaceC165167nT
    public void D68() {
        InterfaceC165167nT interfaceC165167nT;
        InterfaceC165177nU interfaceC165177nU = this.A00;
        if (!(interfaceC165177nU instanceof InterfaceC165157nS) || (interfaceC165167nT = (InterfaceC165167nT) interfaceC165177nU) == null) {
            return;
        }
        interfaceC165167nT.D68();
    }

    @Override // p000X.InterfaceC165167nT
    public void D69() {
        InterfaceC165167nT interfaceC165167nT;
        InterfaceC165177nU interfaceC165177nU = this.A00;
        if (!(interfaceC165177nU instanceof InterfaceC165157nS) || (interfaceC165167nT = (InterfaceC165167nT) interfaceC165177nU) == null) {
            return;
        }
        interfaceC165167nT.D69();
    }

    @Override // p000X.InterfaceC165167nT
    public void cancel() {
        InterfaceC165167nT interfaceC165167nT;
        InterfaceC165177nU interfaceC165177nU = this.A00;
        if (!(interfaceC165177nU instanceof InterfaceC165157nS) || (interfaceC165167nT = (InterfaceC165167nT) interfaceC165177nU) == null) {
            return;
        }
        interfaceC165167nT.cancel();
    }

    @Override // p000X.InterfaceC165177nU
    public void close() {
        this.A00.close();
    }

    @Override // p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        return this.A00.read(bArr, i, i2);
    }
}
