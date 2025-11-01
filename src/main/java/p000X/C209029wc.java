package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wc */
/* loaded from: classes5.dex */
public final class C209029wc {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC22035AeX A02;

    public static final int A00(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C142566lf A01(InterfaceC161547hI interfaceC161547hI, int i) {
        boolean z;
        C74D c74d = new C74D();
        c74d.A07 = this.A02;
        ECS ecs = (ECS) interfaceC161547hI;
        c74d.A0B = ecs.mResultSet.getString(i, 11);
        c74d.A08 = new AIL(interfaceC161547hI, this, i);
        c74d.A06 = ecs.mResultSet.getInteger(i, 3);
        c74d.A02(ecs.mResultSet.getString(i, 7));
        int integer = ecs.mResultSet.getInteger(0, 1);
        Long nullableLong = ecs.mResultSet.getNullableLong(i, 41);
        if (integer != 8 ? nullableLong == null || nullableLong.longValue() <= 0 : nullableLong == null) {
            String string = ecs.mResultSet.getString(i, 42);
            z = (string == null || string.length() == 0) ? false : true;
        }
        c74d.A0Y = z;
        String string2 = ecs.mResultSet.getString(i, 13);
        String string3 = ecs.mResultSet.getString(i, 14);
        c74d.A09 = (string2 == null || string3 == null) ? null : new C9IE(C7VE.A00(string3), string2);
        c74d.A0S = ecs.mResultSet.getString(i, 6);
        int i2 = 0;
        switch (ecs.mResultSet.getInteger(0, 1)) {
            case 1:
                i2 = 1;
                break;
            case 3:
                i2 = 3;
                break;
            case 4:
                i2 = 4;
                if (C18N.A1X(C1CO.A03(), 72341521440971764L)) {
                    i2 = 10015;
                    break;
                }
                break;
            case 5:
                i2 = 5;
                break;
            case 6:
                i2 = 6;
                break;
            case 7:
                i2 = 7;
                break;
            case 8:
                i2 = 8;
                break;
            case 9:
                i2 = 9;
                break;
            case 10:
                i2 = 10;
                break;
            case 11:
                i2 = 11;
                break;
            case 15:
                i2 = 15;
                break;
            case 16:
                i2 = 16;
                break;
            case 18:
                i2 = 18;
                break;
            case 20:
                i2 = 20;
                break;
            case 21:
                i2 = 21;
                break;
        }
        c74d.A01 = i2;
        c74d.A0E = ecs.mResultSet.getNullableLong(i, 29);
        String string4 = ecs.mResultSet.getString(i, 30);
        if (string4 == null) {
            string4 = "";
        }
        c74d.A03(string4);
        c74d.A02 = A00(ecs.mResultSet.getInteger(i, 32));
        String string5 = ecs.mResultSet.getString(i, 31);
        if (string5 == null) {
            string5 = "";
        }
        c74d.A04(string5);
        c74d.A0F = ecs.mResultSet.getNullableLong(i, 33);
        String string6 = ecs.mResultSet.getString(i, 34);
        if (string6 == null) {
            string6 = "";
        }
        c74d.A05(string6);
        c74d.A03 = A00(ecs.mResultSet.getInteger(i, 36));
        String string7 = ecs.mResultSet.getString(i, 35);
        if (string7 == null) {
            string7 = "";
        }
        c74d.A06(string7);
        c74d.A0G = ecs.mResultSet.getNullableLong(i, 37);
        String string8 = ecs.mResultSet.getString(i, 38);
        if (string8 == null) {
            string8 = "";
        }
        c74d.A0M = string8;
        C2N6.A07(string8, "cta3Title");
        c74d.A04 = A00(ecs.mResultSet.getInteger(i, 40));
        String string9 = ecs.mResultSet.getString(i, 39);
        c74d.A0N = string9 != null ? string9 : "";
        c74d.A0O = ecs.mResultSet.getString(i, 19);
        c74d.A0P = ecs.mResultSet.getString(i, 21);
        c74d.A0Q = ecs.mResultSet.getString(i, 22);
        c74d.A0R = ecs.mResultSet.getString(i, 24);
        c74d.A0T = ecs.mResultSet.getString(i, 47);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        AnonymousClass289 anonymousClass289 = C9I9.A02;
        long j = ecs.mResultSet.getLong(i, 0);
        Long nullableLong2 = ecs.mResultSet.getNullableLong(i, 41);
        C9I9 c9i9 = new C9I9();
        c9i9.A00 = j;
        c9i9.A01 = nullableLong2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(anonymousClass289, 0);
        C35821gg c35821ggA00 = C35811gf.A00();
        c35821ggA00.A01(anonymousClass289, c9i9);
        c74d.A01(c35821ggA00.A00());
        int integer2 = ecs.mResultSet.getInteger(i, 2);
        int i3 = 0;
        if (integer2 != 0) {
            if (integer2 == 1) {
                i3 = 1;
            } else if (integer2 == 2) {
                i3 = 2;
            } else if (integer2 == 3) {
                i3 = 3;
            }
        }
        c74d.A00 = i3;
        c74d.A0U = ecs.mResultSet.getString(i, 49);
        return new C142566lf(c74d);
    }
}
