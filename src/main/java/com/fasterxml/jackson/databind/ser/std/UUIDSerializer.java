package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import java.util.UUID;
import p000X.AbstractC57752iI;
import p000X.AbstractC90784Lo;
import p000X.C38291lC;
import p000X.C38801m1;
import p000X.C39121mv;
import p000X.C4MK;
import p000X.EnumC38811m2;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes2.dex */
public class UUIDSerializer extends StdScalarSerializer implements InterfaceC55745Rnp {
    public static final char[] A00 = "0123456789abcdef".toCharArray();
    public final Boolean _asBinary;

    public UUIDSerializer(Boolean bool) {
        super(UUID.class);
        this._asBinary = bool;
    }

    public static final void A00(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >> 24);
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >> 16);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >> 8);
        bArr[i4 + 1] = (byte) i;
    }

    public static void A01(char[] cArr, int i, int i2) {
        char[] cArr2 = A00;
        cArr[i2] = cArr2[(i >> 12) & 15];
        int i3 = i2 + 1;
        cArr[i3] = cArr2[(i >> 8) & 15];
        int i4 = i3 + 1;
        cArr[i4] = cArr2[(i >> 4) & 15];
        cArr[i4 + 1] = cArr2[i & 15];
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        boolean zA1J;
        UUID uuid = (UUID) obj;
        Boolean bool = this._asBinary;
        if (bool == null) {
            if (!(c4mk instanceof C39121mv)) {
                zA1J = c4mk.A1J();
            }
            char[] cArr = new char[36];
            long mostSignificantBits = uuid.getMostSignificantBits();
            int i = (int) (mostSignificantBits >> 32);
            A01(cArr, i >> 16, 0);
            A01(cArr, i, 4);
            cArr[8] = '-';
            int i2 = (int) mostSignificantBits;
            A01(cArr, i2 >>> 16, 9);
            cArr[13] = '-';
            A01(cArr, i2, 14);
            cArr[18] = '-';
            long leastSignificantBits = uuid.getLeastSignificantBits();
            A01(cArr, (int) (leastSignificantBits >>> 48), 19);
            cArr[23] = '-';
            A01(cArr, (int) (leastSignificantBits >>> 32), 24);
            int i3 = (int) leastSignificantBits;
            A01(cArr, i3 >> 16, 28);
            A01(cArr, i3, 32);
            c4mk.A1F(cArr, 0, 36);
        }
        zA1J = bool.booleanValue();
        if (zA1J) {
            byte[] bArr = new byte[16];
            long mostSignificantBits2 = uuid.getMostSignificantBits();
            long leastSignificantBits2 = uuid.getLeastSignificantBits();
            A00((int) (mostSignificantBits2 >> 32), bArr, 0);
            A00((int) mostSignificantBits2, bArr, 4);
            A00((int) (leastSignificantBits2 >> 32), bArr, 8);
            A00((int) leastSignificantBits2, bArr, 12);
            c4mk.A0w(C38291lC.A01, bArr, 0, 16);
            return;
        }
        char[] cArr2 = new char[36];
        long mostSignificantBits3 = uuid.getMostSignificantBits();
        int i4 = (int) (mostSignificantBits3 >> 32);
        A01(cArr2, i4 >> 16, 0);
        A01(cArr2, i4, 4);
        cArr2[8] = '-';
        int i22 = (int) mostSignificantBits3;
        A01(cArr2, i22 >>> 16, 9);
        cArr2[13] = '-';
        A01(cArr2, i22, 14);
        cArr2[18] = '-';
        long leastSignificantBits3 = uuid.getLeastSignificantBits();
        A01(cArr2, (int) (leastSignificantBits3 >>> 48), 19);
        cArr2[23] = '-';
        A01(cArr2, (int) (leastSignificantBits3 >>> 32), 24);
        int i32 = (int) leastSignificantBits3;
        A01(cArr2, i32 >> 16, 28);
        A01(cArr2, i32, 32);
        c4mk.A1F(cArr2, 0, 36);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        UUID uuid = (UUID) obj;
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        Boolean boolValueOf;
        boolean z;
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 == null) {
            boolValueOf = null;
        } else {
            EnumC38811m2 enumC38811m2 = c38801m1A02._shape;
            if (enumC38811m2 != EnumC38811m2.BINARY) {
                z = enumC38811m2 != EnumC38811m2.STRING;
                boolValueOf = null;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return !AbstractC57752iI.A00(boolValueOf, this._asBinary) ? new UUIDSerializer(boolValueOf) : this;
    }

    public UUIDSerializer() {
        this(null);
    }
}
