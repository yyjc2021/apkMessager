package p000X;

/* renamed from: X.AtB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22879AtB {
    public static final U9Q A00(HTZ htz) {
        if (htz.A05 != 13729) {
            throw C18N.A0k();
        }
        String string = htz.getString(35);
        if (string != null) {
            return A01(string);
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final U9Q A01(String str) {
        U9Q c2o6;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -2082740671:
                if (str.equals("text.primary")) {
                    c2o6 = C29V.A09;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -2053961381:
                str2 = "threadTint.emerald";
                if (str.equals(str2)) {
                    throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1986813969:
                if (str.equals("text.alwaysBlack")) {
                    c2o6 = C29V.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1968636112:
                if (str.equals("alwaysBlack")) {
                    c2o6 = EnumC84673wg.A02;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1967530983:
                if (str.equals("text.alwaysWhite")) {
                    c2o6 = C29V.A0G;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1949353126:
                if (str.equals("alwaysWhite")) {
                    c2o6 = EnumC84673wg.A0C;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1789403867:
                if (str.equals("brand.FBPay")) {
                    c2o6 = new C2O6(-16773575, -13088923);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1723417679:
                str3 = "badge.active";
                if (str.equals(str3)) {
                    c2o6 = C3l4.A03;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1646247579:
                if (str.equals("icon.alwaysWhite")) {
                    c2o6 = EnumC45781zm.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1557670945:
                if (str.equals("icon.accent")) {
                    c2o6 = EnumC45781zm.A02;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1526891635:
                if (str.equals("icon.destructive")) {
                    c2o6 = EnumC45781zm.A0F;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1512311994:
                if (str.equals("button.primary")) {
                    c2o6 = EnumC44601xd.A06;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204368:
                if (str.equals("base10")) {
                    c2o6 = new C2O6(-1, -16777216);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204337:
                if (str.equals("base20")) {
                    c2o6 = EnumC50162Iu.A02;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204306:
                if (str.equals("base30")) {
                    c2o6 = EnumC50162Iu.A03;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204275:
                if (str.equals("base40")) {
                    c2o6 = EnumC50162Iu.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204244:
                if (str.equals("base50")) {
                    c2o6 = EnumC50162Iu.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204213:
                if (str.equals("base60")) {
                    c2o6 = EnumC50162Iu.A06;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204182:
                if (str.equals("base70")) {
                    c2o6 = EnumC50162Iu.A07;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1396204151:
                str4 = "base80";
                if (str.equals(str4)) {
                    c2o6 = new C2O6(-16777216, -1);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393342040:
                if (str.equals("flatBase20")) {
                    c2o6 = new C2O6(-657931, -15856114);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393342009:
                if (str.equals("flatBase30")) {
                    c2o6 = EnumC50162Iu.A08;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393341978:
                if (str.equals("flatBase40")) {
                    c2o6 = EnumC50162Iu.A09;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393341947:
                if (str.equals("flatBase50")) {
                    c2o6 = EnumC50162Iu.A0A;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393341916:
                if (str.equals("flatBase60")) {
                    c2o6 = EnumC50162Iu.A0B;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1393341885:
                if (str.equals("flatBase70")) {
                    c2o6 = EnumC50162Iu.A0C;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1384414373:
                if (str.equals("background.selected")) {
                    c2o6 = EnumC41021qm.A0G;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1301367257:
                if (str.equals("icon.tertiary")) {
                    c2o6 = EnumC45781zm.A0N;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -1140740006:
                if (str.equals("badge.unread")) {
                    c2o6 = C3l4.A02;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -976943172:
                if (str.equals("purple")) {
                    c2o6 = EnumC84673wg.A07;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -883795316:
                str2 = "threadTint.orchid";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -802523143:
                str3 = "badge.recentlyActive";
                if (str.equals(str3)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -781271712:
                str2 = "threadTint.secure";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -748812689:
                if (str.equals("brand.calibra")) {
                    c2o6 = new C2O6(-11123211, -11123211);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -739054436:
                if (str.equals("icon.nux")) {
                    c2o6 = EnumC45781zm.A0I;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -722611277:
                if (str.equals("alwaysWhite70")) {
                    c2o6 = EnumC84673wg.A0D;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -608234056:
                if (str.equals("button.secondary")) {
                    c2o6 = EnumC44601xd.A09;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -497277261:
                if (str.equals("background.messageBubble")) {
                    c2o6 = EnumC41021qm.A0B;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -446333377:
                if (str.equals("icon.secondary")) {
                    c2o6 = EnumC45781zm.A0K;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -380025164:
                if (str.equals("blueGrey50")) {
                    c2o6 = new C2O6(2139524761, 2140905640);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -380025097:
                if (str.equals("blueGrey75")) {
                    c2o6 = new C2O6(-1081700711, -1080319832);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -256592824:
                if (str.equals("button.mediaToggled")) {
                    c2o6 = EnumC44601xd.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -239674669:
                str2 = "background.tableView";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -180301427:
                if (str.equals("icon.primary")) {
                    c2o6 = EnumC45781zm.A0J;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -147441677:
                str5 = "text.tertiary";
                if (str.equals(str5)) {
                    c2o6 = C29V.A0B;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case -101905856:
                if (str.equals("icon.inactive")) {
                    c2o6 = EnumC45781zm.A0H;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 112785:
                if (str.equals("red")) {
                    c2o6 = EnumC84673wg.A08;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 3027034:
                if (str.equals("blue")) {
                    c2o6 = EnumC84673wg.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 3321850:
                if (str.equals("link")) {
                    c2o6 = C29V.A07;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 94746189:
                str6 = "clear";
                if (str.equals(str6)) {
                    c2o6 = EnumC84673wg.A0B;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 98619139:
                if (str.equals("green")) {
                    c2o6 = EnumC84673wg.A06;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 291452882:
                str6 = "nilColor";
                if (str.equals(str6)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 409023456:
                str2 = "threadTint.magenta";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 501655554:
                if (str.equals("alwaysBlackTransparent")) {
                    c2o6 = EnumC84673wg.A03;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 580068914:
                if (str.equals("text.placeholder")) {
                    c2o6 = C29V.A08;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 636105843:
                if (str.equals("button.secondarySelected")) {
                    c2o6 = EnumC44601xd.A0C;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 648376326:
                str2 = "background.scrim";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 754823204:
                if (str.equals("badge.darkMode")) {
                    c2o6 = new C2O6(-16777216, 822083583);
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 778743303:
                if (str.equals("text.error")) {
                    c2o6 = C29V.A06;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 834618349:
                if (str.equals("background.surface")) {
                    c2o6 = EnumC41021qm.A0H;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 902425258:
                str2 = "threadTint.bubblegum";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 965621235:
                str5 = "text.secondary";
                if (str.equals(str5)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1065001072:
                str4 = "icon.selected";
                if (str.equals(str4)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1097833412:
                if (str.equals("text.primaryOnMedia")) {
                    c2o6 = C29V.A0A;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1239350466:
                str2 = "background.blurTint";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1267362768:
                if (str.equals("background.card")) {
                    c2o6 = EnumC41021qm.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1267459651:
                if (str.equals("background.fill")) {
                    c2o6 = EnumC41021qm.A07;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1267638452:
                if (str.equals("background.line")) {
                    c2o6 = EnumC41021qm.A0A;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1267958623:
                str2 = "background.wash";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1298295325:
                if (str.equals("text.disabled")) {
                    c2o6 = C29V.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1438139359:
                str2 = "threadTint.navy";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1491180337:
                str2 = "threadTint.scarlet";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1622901032:
                str2 = "threadTint.coral";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1627514930:
                if (str.equals("threadTint.honey")) {
                    c2o6 = C39L.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1634592616:
                str2 = "threadTint.peach";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1637813954:
                str2 = "threadTint.steel";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1663847349:
                if (str.equals("text.secondaryEmphasized")) {
                    c2o6 = C29V.A0C;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1744418205:
                if (str.equals("background.elevation")) {
                    c2o6 = EnumC41021qm.A06;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1801715128:
                if (str.equals("button.disabled")) {
                    c2o6 = EnumC44601xd.A03;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1847512024:
                str2 = "threadTint.sky";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1879068146:
                if (str.equals("badge.deliveryState")) {
                    c2o6 = C3l4.A04;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 1989921596:
                if (str.equals("background.disabled")) {
                    c2o6 = EnumC41021qm.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            case 2111615942:
                if (str.equals("badge.red")) {
                    c2o6 = C3l4.A05;
                    return c2o6;
                }
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
            default:
                throw AbstractC10760Rg.A04("No MDS color found for name: ", str);
        }
    }
}
