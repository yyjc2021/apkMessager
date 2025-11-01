package p000X;

/* renamed from: X.Fo7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33352Fo7 {
    public static final FOT A00(InterfaceC36423HSd interfaceC36423HSd) {
        EL0 el0;
        if (interfaceC36423HSd != null) {
            if (interfaceC36423HSd instanceof ELV) {
                String str = ((ELV) interfaceC36423HSd).A00;
                if (str == null) {
                    str = "";
                }
                if (AbstractC18130li.A0V(str, "dsq1_contact_and_group", false)) {
                    return FOT.A0B;
                }
                if (AbstractC18130li.A0V(str, "dsq1_ig_following", false)) {
                    return FOT.A0C;
                }
                if (AbstractC18130li.A0V(str, "dsq1_ig_non_following_linked", false)) {
                    return FOT.A0D;
                }
                if (AbstractC18130li.A0V(str, "dsq1_ig_non_following_unlinked", false)) {
                    return FOT.A0E;
                }
                if (AbstractC18130li.A0V(str, "dsq1_page_and_game", false)) {
                    return FOT.A0G;
                }
                if (AbstractC18130li.A0V(str, "dsq1_non_contact", false)) {
                    return FOT.A0F;
                }
                if (AbstractC18130li.A0V(str, "dsq2_contact_and_group", false)) {
                    return FOT.A0H;
                }
                if (AbstractC18130li.A0V(str, "dsq2_ig_following", false)) {
                    return FOT.A0I;
                }
                if (AbstractC18130li.A0V(str, "dsq2_ig_non_following_linked", false)) {
                    return FOT.A0J;
                }
                if (AbstractC18130li.A0V(str, "dsq2_ig_non_following_unlinked", false)) {
                    return FOT.A0K;
                }
                if (AbstractC18130li.A0V(str, "dsq2_page_and_game", false)) {
                    return FOT.A0M;
                }
                if (AbstractC18130li.A0V(str, "dsq2_non_contact", false)) {
                    return FOT.A0L;
                }
            } else if ((interfaceC36423HSd instanceof EL0) && (el0 = (EL0) interfaceC36423HSd) != null) {
                AbstractC33351Fo6 abstractC33351Fo6 = AbstractC33351Fo6.$redex_init_class;
                switch (el0.ordinal()) {
                    case 21:
                        return FOT.A04;
                    case 22:
                        return FOT.A05;
                    case 23:
                        return FOT.A06;
                    case 24:
                        return FOT.A07;
                    case 25:
                        return FOT.A08;
                    case 26:
                        return FOT.A03;
                    case 27:
                        return FOT.A09;
                }
            }
        }
        return FOT.A0N;
    }
}
