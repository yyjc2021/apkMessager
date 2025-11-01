package p000X;

/* loaded from: classes7.dex */
public final class EPG extends L80 {

    /* renamed from: $t */
    public final int f1705$t;
    public final Object A00;

    public EPG(Object obj, int i) {
        this.f1705$t = i;
        this.A00 = obj;
    }

    @Override // p000X.L80
    public String A00() {
        switch (this.f1705$t) {
            case 0:
                return "INSERT OR REPLACE INTO `contacts` (`uid`,`first_name`,`last_name`,`display_name`,`secondary_name`,`username`,`normalized_search_terms`,`profile_picture_url`,`profile_picture_fallback_url`,`profile_picture_url_expiration_timestamp_ms`,`profile_type`,`thread_type`,`is_bot`,`is_cutover`,`is_default_e2ee`,`is_verified`,`relationship_score`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `ranking_scores` (`contact_id`,`score`,`odml_score`,`contact_type`) VALUES (?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `threads` (`key`,`private_key`,`type`,`name`,`default_name`,`secondary_default_name`,`default_name_without_nickname`,`profile_picture_urls`,`last_activity_timestamp`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    @Override // p000X.L80
    public /* bridge */ /* synthetic */ void A03(InterfaceC44831L7o interfaceC44831L7o, Object obj) {
        int i;
        long j;
        switch (this.f1705$t) {
            case 0:
                C31756Es3 c31756Es3 = (C31756Es3) obj;
                interfaceC44831L7o.ABr(1, c31756Es3.A03);
                interfaceC44831L7o.ABy(2, c31756Es3.A05);
                interfaceC44831L7o.ABy(3, c31756Es3.A06);
                interfaceC44831L7o.ABy(4, c31756Es3.A04);
                interfaceC44831L7o.ABy(5, c31756Es3.A0B);
                interfaceC44831L7o.ABy(6, c31756Es3.A0C);
                interfaceC44831L7o.ABy(7, c31756Es3.A0A);
                interfaceC44831L7o.ABy(8, c31756Es3.A08);
                interfaceC44831L7o.ABy(9, c31756Es3.A07);
                interfaceC44831L7o.ABr(10, c31756Es3.A01);
                String str = c31756Es3.A09;
                if (str == null) {
                    interfaceC44831L7o.ABs(11);
                } else {
                    interfaceC44831L7o.ABy(11, str);
                }
                interfaceC44831L7o.ABr(12, c31756Es3.A00);
                interfaceC44831L7o.ABr(13, c31756Es3.A0D ? 1L : 0L);
                interfaceC44831L7o.ABr(14, c31756Es3.A0E ? 1L : 0L);
                interfaceC44831L7o.ABr(15, c31756Es3.A0F ? 1L : 0L);
                interfaceC44831L7o.ABr(16, c31756Es3.A0G ? 1L : 0L);
                i = 17;
                j = c31756Es3.A02;
                break;
            case 1:
                C31767EsJ c31767EsJ = (C31767EsJ) obj;
                interfaceC44831L7o.ABr(1, c31767EsJ.A03);
                interfaceC44831L7o.ABm(2, c31767EsJ.A01);
                interfaceC44831L7o.ABm(3, c31767EsJ.A00);
                interfaceC44831L7o.ABr(4, c31767EsJ.A02);
                return;
            default:
                C31754Es1 c31754Es1 = (C31754Es1) obj;
                interfaceC44831L7o.ABr(1, c31754Es1.A01);
                Long l = c31754Es1.A03;
                if (l == null) {
                    interfaceC44831L7o.ABs(2);
                } else {
                    interfaceC44831L7o.ABr(2, l.longValue());
                }
                interfaceC44831L7o.ABr(3, c31754Es1.A00);
                interfaceC44831L7o.ABy(4, c31754Es1.A06);
                String str2 = c31754Es1.A04;
                if (str2 == null) {
                    interfaceC44831L7o.ABs(5);
                } else {
                    interfaceC44831L7o.ABy(5, str2);
                }
                String str3 = c31754Es1.A07;
                if (str3 == null) {
                    interfaceC44831L7o.ABs(6);
                } else {
                    interfaceC44831L7o.ABy(6, str3);
                }
                String str4 = c31754Es1.A05;
                if (str4 == null) {
                    interfaceC44831L7o.ABs(7);
                } else {
                    interfaceC44831L7o.ABy(7, str4);
                }
                String strA08 = ((FY1) this.A00).A02.A00.A08(c31754Es1.A08);
                C24750yX.A0C(strA08);
                interfaceC44831L7o.ABy(8, strA08);
                i = 9;
                j = c31754Es1.A02;
                break;
        }
        interfaceC44831L7o.ABr(i, j);
    }
}
