package p000X;

/* renamed from: X.MgN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47335MgN {
    public static Integer A00(String str) {
        if (str.equals(C18M.A00(124))) {
            return C0RG.A00;
        }
        if (str.equals("EVERYONE")) {
            return C0RG.A01;
        }
        if (str.equals("FRIENDS")) {
            return C0RG.A0C;
        }
        if (str.equals("FRIENDS_EXCEPT")) {
            return C0RG.A0N;
        }
        if (str.equals("FRIENDS_EXCEPT_ACQUAINTANCES")) {
            return C0RG.A0Y;
        }
        if (str.equals("FRIENDS_OF_FRIENDS")) {
            return C0RG.A0j;
        }
        if (str.equals("SPECIFIC_FRIENDS")) {
            return C0RG.A0u;
        }
        if (str.equals("TRASHED")) {
            return C0RG.A15;
        }
        if (str.equals("FACEBOOK")) {
            return C0RG.A1G;
        }
        if (str.equals("ONLY_ME")) {
            return C0RG.A1O;
        }
        if (str.equals("CUSTOM")) {
            return C0RG.A02;
        }
        if (str.equals("CLOSE_FRIENDS")) {
            return C0RG.A03;
        }
        if (str.equals("CLOSE_FRIENDS_V2")) {
            return C0RG.A04;
        }
        if (str.equals("ACQUAINTANCES")) {
            return C0RG.A05;
        }
        if (str.equals("GENERIC_LIST")) {
            return C0RG.A06;
        }
        if (str.equals("WORK_COMMUNITY")) {
            return C0RG.A07;
        }
        if (str.equals("GROUP")) {
            return C0RG.A08;
        }
        if (str.equals("EVENT")) {
            return C0RG.A09;
        }
        if (str.equals("WORK_MULTI_COMPANY")) {
            return C0RG.A0A;
        }
        if (str.equals("NEIGHBORHOOD")) {
            return C0RG.A0B;
        }
        if (str.equals("SUPPORTER_EXCLUSIVE")) {
            return C0RG.A0D;
        }
        if (str.equals("TOP_FAN_EXCLUSIVE")) {
            return C0RG.A0E;
        }
        if (str.equals("FOLLOWERS")) {
            return C0RG.A0F;
        }
        if (str.equals("BROADCAST_CHANNEL_MEMBERS")) {
            return C0RG.A0G;
        }
        throw AnonymousClass001.A0L(str);
    }
}
