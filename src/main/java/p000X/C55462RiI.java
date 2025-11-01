package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.RiI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C55462RiI extends AbstractC55432Rhm {
    public boolean A00;
    public int A01;
    public final JsonObject A02;
    public final SerialDescriptor A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55462RiI(String str, SerialDescriptor serialDescriptor, C5I4 c5i4, JsonObject jsonObject) {
        super(str, c5i4, jsonObject);
        C24750yX.A0G(jsonObject, 2);
        this.A02 = jsonObject;
        this.A03 = serialDescriptor;
    }

    @Override // p000X.AbstractC55432Rhm, kotlinx.serialization.encoding.Decoder
    public InterfaceC56098Rvo ABN(SerialDescriptor serialDescriptor) {
        C24750yX.A0G(serialDescriptor, 0);
        SerialDescriptor serialDescriptor2 = this.A03;
        if (serialDescriptor != serialDescriptor2) {
            return super.ABN(serialDescriptor);
        }
        C5I4 c5i4 = ((AbstractC55432Rhm) this).A01;
        JsonElement jsonElementA0K = A0K();
        String strBD6 = serialDescriptor2.BD6();
        if (jsonElementA0K instanceof JsonObject) {
            return new C55462RiI(((AbstractC55432Rhm) this).A00, serialDescriptor2, c5i4, (JsonObject) jsonElementA0K);
        }
        throw AbstractC53957Qjq.A01(jsonElementA0K.toString(), AbstractC55099RaG.A01(jsonElementA0K, strBD6, this), -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0018 A[SYNTHETIC] */
    @Override // p000X.InterfaceC56098Rvo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AMp(SerialDescriptor serialDescriptor) {
        JsonPrimitive jsonPrimitive;
        String strA04;
        boolean z;
        if (this instanceof C55461RiH) {
            C55461RiH c55461RiH = (C55461RiH) this;
            int i = c55461RiH.A00;
            if (i >= c55461RiH.A01 - 1) {
                return -1;
            }
            int i2 = i + 1;
            c55461RiH.A00 = i2;
            return i2;
        }
        C24750yX.A0G(serialDescriptor, 0);
        while (this.A01 < serialDescriptor.AlP()) {
            int i3 = this.A01;
            this.A01 = i3 + 1;
            String strA0I = A0I(serialDescriptor, i3);
            C24750yX.A0G(strA0I, 0);
            AbstractC12100Xa.A0X(((AbstractC55099RaG) this).A01);
            int i4 = this.A01 - 1;
            this.A00 = false;
            if (!this.A02.containsKey(strA0I)) {
                if (((AbstractC55432Rhm) this).A01.A00.A0A || serialDescriptor.BWg(i4)) {
                    z = false;
                    this.A00 = z;
                    if (z) {
                        continue;
                    }
                } else {
                    z = true;
                    if (!serialDescriptor.AlL(i4).BZd()) {
                    }
                    this.A00 = z;
                    if (z) {
                    }
                }
            }
            if (!super.A02.A07) {
                return i4;
            }
            C5I4 c5i4 = ((AbstractC55432Rhm) this).A01;
            boolean zBWg = serialDescriptor.BWg(i4);
            SerialDescriptor serialDescriptorAlL = serialDescriptor.AlL(i4);
            if (!zBWg || serialDescriptorAlL.BZd() || !(A0L(strA0I) instanceof JsonNull)) {
                if (!C24750yX.areEqual(serialDescriptorAlL.AvE(), C55418RhY.A00)) {
                    return i4;
                }
                boolean zBZd = serialDescriptorAlL.BZd();
                if (zBZd && (A0L(strA0I) instanceof JsonNull)) {
                    return i4;
                }
                JsonElement jsonElementA0L = A0L(strA0I);
                if (!(jsonElementA0L instanceof JsonPrimitive) || (jsonPrimitive = (JsonPrimitive) jsonElementA0L) == null || (strA04 = AbstractC51127Okb.A04(jsonPrimitive)) == null) {
                    return i4;
                }
                int iA01 = C5IR.A01(strA04, serialDescriptorAlL, c5i4);
                if (!c5i4.A00.A0A) {
                    boolean z2 = zBZd;
                    if (iA01 != -3) {
                        return i4;
                    }
                    if (!zBWg && !z2) {
                        return i4;
                    }
                }
            }
        }
        return -1;
    }
}
