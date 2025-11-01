package p000X;

/* loaded from: classes9.dex */
public final class NKm {
    public final InterfaceC12540aG A00;
    public final C48131MuJ A01;
    public final String A02;

    public NKm(InterfaceC12540aG interfaceC12540aG, C48131MuJ c48131MuJ) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
        this.A01 = c48131MuJ;
        String str = c48131MuJ.A04;
        this.A02 = str == null ? AbstractC104534v3.A01() : str;
    }

    public static final LOW A00(NKm nKm, String str) {
        LOW low = new LOW();
        AbstractC44815L6u.A1A(low);
        AbstractC44810L6p.A1B(low, "mfa");
        C48131MuJ c48131MuJ = nKm.A01;
        String str2 = c48131MuJ.A01;
        if (str2 == null) {
            str2 = "";
        }
        low.A07("iab_session_id", str2);
        if (str == null && (str = c48131MuJ.A02) == null) {
            str = "";
        }
        low.A07("security_origin", str);
        String str3 = c48131MuJ.A03;
        if (str3 == null) {
            str3 = "";
        }
        low.A07("tracking_token", str3);
        low.A07("auth_type", "");
        Long l = c48131MuJ.A00;
        if (l != null) {
            low.A06("ad_id", l);
        }
        return low;
    }

    public static LOY A01(NKm nKm, String str, String str2, String str3) {
        LOY loy = new LOY();
        AbstractC44815L6u.A1A(loy);
        AbstractC44810L6p.A1B(loy, "mfa");
        loy.A07("type", str3);
        C48131MuJ c48131MuJ = nKm.A01;
        String str4 = c48131MuJ.A01;
        if (str4 == null) {
            str4 = "";
        }
        loy.A07("iab_session_id", str4);
        if (str == null && (str = c48131MuJ.A02) == null) {
            str = "";
        }
        loy.A07("security_origin", str);
        String str5 = c48131MuJ.A03;
        if (str5 == null) {
            str5 = "";
        }
        loy.A07("tracking_token", str5);
        loy.A07("test_variant", str2 != null ? str2 : "");
        Long l = c48131MuJ.A00;
        if (l != null) {
            loy.A06("ad_id", l);
        }
        return loy;
    }
}
