package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NCD {
    public final MQH A00;

    public NCD(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MQH mqh = new MQH();
        mqh.A00 = C1Y9.A02;
        mqh.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mqh;
    }

    public static C1YE A00() {
        NCD ncd = (NCD) C1Y5.A00("com_facebook_messaging_accountlogin_plugins_interfaces_accesstoken_AccessTokenRetrieverSpec", "All", new Object[0]);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MQH mqh = ncd.A00;
        C1Y5.A04.getAndIncrement();
        return mqh.A01;
    }
}
