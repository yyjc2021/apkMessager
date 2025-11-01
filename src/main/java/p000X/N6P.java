package p000X;

/* loaded from: classes9.dex */
public abstract class N6P {
    public static Integer A00(String str) {
        if (str.equals("COWORKERS")) {
            return C0RG.A00;
        }
        if (str.equals("OPEN_GROUP_MEMBERS")) {
            return C0RG.A01;
        }
        if (str.equals("PUBLIC_GROUP_MEMBERS")) {
            return C0RG.A0C;
        }
        if (str.equals("CLOSE_GROUP_MEMBERS")) {
            return C0RG.A0N;
        }
        if (str.equals("PRIVATE_GROUP_MEMBERS")) {
            return C0RG.A0Y;
        }
        if (str.equals("SECRET_GROUP_MEMBERS")) {
            return C0RG.A0j;
        }
        if (str.equals("FRIENDS")) {
            return C0RG.A0u;
        }
        if (str.equals("COMMENT_AUTHORS")) {
            return C0RG.A15;
        }
        if (str.equals("NOT_NOTIFIED_OTHERS")) {
            return C0RG.A1G;
        }
        if (str.equals("NOT_NOTIFIED_AND_UNSEEN_OTHERS")) {
            return C0RG.A1O;
        }
        if (str.equals("OTHERS")) {
            return C0RG.A02;
        }
        if (str.equals("GROUPS")) {
            return C0RG.A03;
        }
        if (str.equals("TEXT")) {
            return C0RG.A04;
        }
        if (str.equals("MULTI_COMPANY_GROUP_MEMBERS")) {
            return C0RG.A05;
        }
        if (str.equals("PRODUCTS")) {
            return C0RG.A06;
        }
        if (str.equals("PAGE_LIKERS")) {
            return C0RG.A07;
        }
        if (str.equals("OTHER_PAGES")) {
            return C0RG.A08;
        }
        if (str.equals("EMOJI")) {
            return C0RG.A09;
        }
        if (str.equals("BOTS")) {
            return C0RG.A0A;
        }
        if (str.equals("UNIFIED")) {
            return C0RG.A0B;
        }
        if (str.equals("HASHTAGS")) {
            return C0RG.A0D;
        }
        if (str.equals("PAGE_WHATSAPP_NUMBER")) {
            return C0RG.A0E;
        }
        if (str.equals("SLASH_COMMANDS")) {
            return C0RG.A0F;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "COWORKERS";
            case 1:
                return "OPEN_GROUP_MEMBERS";
            case 2:
                return "PUBLIC_GROUP_MEMBERS";
            case 3:
                return "CLOSE_GROUP_MEMBERS";
            case 4:
                return "PRIVATE_GROUP_MEMBERS";
            case 5:
                return "SECRET_GROUP_MEMBERS";
            case 6:
                return "FRIENDS";
            case 7:
                return "COMMENT_AUTHORS";
            case 8:
                return "NOT_NOTIFIED_OTHERS";
            case 9:
                return "NOT_NOTIFIED_AND_UNSEEN_OTHERS";
            case 10:
                return "OTHERS";
            case 11:
                return "GROUPS";
            case 12:
                return "TEXT";
            case 13:
                return "MULTI_COMPANY_GROUP_MEMBERS";
            case 14:
                return "PRODUCTS";
            case 15:
                return "PAGE_LIKERS";
            case 16:
                return "OTHER_PAGES";
            case 17:
                return "EMOJI";
            case 18:
                return "BOTS";
            case 19:
                return "UNIFIED";
            case 20:
                return "HASHTAGS";
            case 21:
                return "PAGE_WHATSAPP_NUMBER";
            default:
                return "SLASH_COMMANDS";
        }
    }
}
