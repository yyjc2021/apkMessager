package p000X;

@Deprecated
/* loaded from: classes6.dex */
public abstract class DJK implements InterfaceC44261Kti {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53582a8 A00() {
        long j;
        if (this instanceof C25642Bzu) {
            j = 267451864570511L;
        } else if (this instanceof C25640Bzs) {
            j = 1567251216773138L;
        } else if (2 - ((C25641Bzt) this).f1128$t != 0) {
            j = 2429843100654746L;
        }
        return new C53582a8(j);
    }

    public C84783ws A01() {
        C64352vo c64352vo;
        int iValueOf;
        String str;
        if (this instanceof C25642Bzu) {
            C25642Bzu c25642Bzu = (C25642Bzu) this;
            c64352vo = new C64352vo(76);
            c64352vo.A0A(c25642Bzu.A02, "userID");
            C5R1 c5r1 = c25642Bzu.A01;
            C24750yX.A0G(c25642Bzu.A00, 0);
            iValueOf = Integer.valueOf(C5R1.A00(c5r1));
            str = "full_screen_width";
        } else {
            if (!(this instanceof C25640Bzs)) {
                C25641Bzt c25641Bzt = (C25641Bzt) this;
                switch (c25641Bzt.f1128$t) {
                    case 0:
                        C64352vo c64352vo2 = new C64352vo(25);
                        c64352vo2.A08("page_id", c25641Bzt.A00);
                        c64352vo2.A09("profile_image_height", AbstractC81593qX.A02(100.0f));
                        c64352vo2.A09("profile_image_width", AbstractC81593qX.A02(100.0f));
                        return c64352vo2;
                    case 1:
                        C64352vo c64352vo3 = new C64352vo(26);
                        c64352vo3.A08("page_id", c25641Bzt.A00);
                        return c64352vo3;
                    default:
                        C64352vo c64352vo4 = new C64352vo(77);
                        c64352vo4.A05(c25641Bzt.A00, "userID");
                        return c64352vo4;
                }
            }
            c64352vo = new C64352vo(57);
            iValueOf = 12;
            str = "archived_montage_messages_pagination_first";
        }
        c64352vo.A07(str, iValueOf);
        return c64352vo;
    }

    @Override // p000X.InterfaceC44261Kti
    public C84793wt AqW() {
        C84793wt c84793wtA00 = C84793wt.A00(A01());
        c84793wtA00.A07 = A00();
        return c84793wtA00;
    }
}
