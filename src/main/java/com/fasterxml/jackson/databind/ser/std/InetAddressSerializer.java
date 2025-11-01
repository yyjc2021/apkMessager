package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.net.InetAddress;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC38811m2;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class InetAddressSerializer extends StdScalarSerializer implements InterfaceC55745Rnp {
    public boolean _asNumeric;

    public InetAddressSerializer() {
        super(InetAddress.class);
        this._asNumeric = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private void A00(C4MK c4mk, InetAddress inetAddress) {
        String strTrim;
        if (this._asNumeric) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        c4mk.A1A(strTrim);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        C4UL c4ulA03 = abstractC111145Jc.A03(EnumC39391nP.A0C, inetAddress);
        c4ulA03.A01 = InetAddress.class;
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, c4ulA03);
        A00(c4mk, inetAddress);
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        A00(c4mk, (InetAddress) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        boolean z;
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 != null) {
            EnumC38811m2 enumC38811m2 = c38801m1A02._shape;
            z = enumC38811m2.A00() || enumC38811m2 == EnumC38811m2.ARRAY;
        }
        if (z == this._asNumeric) {
            return this;
        }
        InetAddressSerializer inetAddressSerializer = new InetAddressSerializer(InetAddress.class);
        inetAddressSerializer._asNumeric = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inetAddressSerializer;
    }
}
