package com.fasterxml.jackson.databind.ser.std;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import p000X.AbstractC10760Rg;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;

/* loaded from: classes10.dex */
public class InetSocketAddressSerializer extends StdScalarSerializer {
    public InetSocketAddressSerializer() {
        super(InetSocketAddress.class);
    }

    public static void A00(C4MK c4mk, InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        String hostName = address == null ? inetSocketAddress.getHostName() : address.toString().trim();
        int iIndexOf = hostName.indexOf(47);
        if (iIndexOf >= 0) {
            hostName = iIndexOf == 0 ? address instanceof Inet6Address ? AbstractC10760Rg.A0k("[", hostName.substring(1), "]") : hostName.substring(1) : hostName.substring(0, iIndexOf);
        }
        c4mk.A1A(AbstractC10760Rg.A0h(hostName, ":", inetSocketAddress.getPort()));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
        C4UL c4ulA03 = abstractC111145Jc.A03(EnumC39391nP.A0C, inetSocketAddress);
        c4ulA03.A01 = InetSocketAddress.class;
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, c4ulA03);
        A00(c4mk, inetSocketAddress);
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        A00(c4mk, (InetSocketAddress) obj);
    }
}
