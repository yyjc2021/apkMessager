package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;

/* renamed from: X.Fq0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33461Fq0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C183288jr A00(C31464En3 c31464En3) {
        Integer num;
        C24750yX.A0G(c31464En3, 0);
        if (c31464En3.A0v(GraphQLStringDefUtil.A00(), "GraphQLTimespanCategory", -1137899203) == null) {
            return null;
        }
        String strA10 = ECG.A10(c31464En3, "GraphQLTimespanCategory", -1137899203);
        if (strA10 != null) {
            switch (strA10.hashCode()) {
                case -1479258354:
                    if (!strA10.equals("INSTANTLY")) {
                        num = C0RG.A00;
                        break;
                    } else {
                        num = C0RG.A01;
                        break;
                    }
                case -1064265416:
                    if (strA10.equals("WITHIN_HOUR")) {
                        num = C0RG.A0N;
                        break;
                    }
                    break;
                case -617017196:
                    if (strA10.equals("WITHIN_FEW_HOURS")) {
                        num = C0RG.A0Y;
                        break;
                    }
                    break;
                case -117945109:
                    if (strA10.equals("WITHIN_MINUTES")) {
                        num = C0RG.A0C;
                        break;
                    }
                    break;
                case 1361505706:
                    if (strA10.equals("WITHIN_A_DAY")) {
                        num = C0RG.A0j;
                        break;
                    }
                    break;
            }
        }
        boolean booleanValue = c31464En3.getBooleanValue(2081700067);
        c31464En3.getBooleanValue(1304306519);
        return new C183288jr(booleanValue, num);
    }
}
