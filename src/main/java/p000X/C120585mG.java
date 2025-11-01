package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5mG */
/* loaded from: classes4.dex */
public final class C120585mG {
    public FbUserSession A00;
    public C273418w A01;
    public C41G A02;

    /* JADX WARN: Removed duplicated region for block: B:74:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A00(EnumC35341fo enumC35341fo) {
        FbUserSession fbUserSession;
        char c;
        char c2;
        EnumC28201Db[] enumC28201DbArr;
        EnumC28201Db enumC28201Db;
        EnumC28201Db enumC28201Db2;
        EnumC28201Db enumC28201Db3;
        List listA0m;
        if (enumC35341fo == null || enumC35341fo != EnumC35341fo.A0C) {
            this.A01.A00.get();
            fbUserSession = this.A00;
            char c3 = 0;
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L)) {
                enumC28201DbArr = new EnumC28201Db[3];
                enumC28201DbArr[0] = EnumC28201Db.A02;
                enumC28201DbArr[1] = EnumC28201Db.A0P;
                c = 2;
                enumC28201Db3 = EnumC28201Db.A0C;
            } else {
                boolean zA1X = C18N.A1X(C273418w.A09(this.A01), 36320257796096144L);
                boolean zA1X2 = C18N.A1X(C1CO.A08(), 36322070270855716L);
                if (zA1X) {
                    c = 1;
                    c2 = 2;
                    if (zA1X2) {
                        enumC28201DbArr = new EnumC28201Db[3];
                        enumC28201Db2 = EnumC28201Db.A02;
                        enumC28201DbArr[c3] = enumC28201Db2;
                        enumC28201DbArr[c] = EnumC28201Db.A07;
                        enumC28201DbArr[c2] = EnumC28201Db.A0D;
                        listA0m = AbstractC16250gj.A1H(enumC28201DbArr);
                    } else {
                        enumC28201DbArr = new EnumC28201Db[2];
                        enumC28201Db = EnumC28201Db.A02;
                        enumC28201DbArr[c3] = enumC28201Db;
                        enumC28201Db3 = EnumC28201Db.A07;
                    }
                } else {
                    c = 2;
                    c3 = 1;
                    c2 = 3;
                    if (zA1X2) {
                        enumC28201DbArr = new EnumC28201Db[4];
                        enumC28201DbArr[0] = EnumC28201Db.A02;
                        enumC28201Db2 = EnumC28201Db.A0A;
                        enumC28201DbArr[c3] = enumC28201Db2;
                        enumC28201DbArr[c] = EnumC28201Db.A07;
                        enumC28201DbArr[c2] = EnumC28201Db.A0D;
                        listA0m = AbstractC16250gj.A1H(enumC28201DbArr);
                    } else {
                        enumC28201DbArr = new EnumC28201Db[3];
                        enumC28201DbArr[0] = EnumC28201Db.A02;
                        enumC28201Db = EnumC28201Db.A0A;
                        enumC28201DbArr[c3] = enumC28201Db;
                        enumC28201Db3 = EnumC28201Db.A07;
                    }
                }
            }
            enumC28201DbArr[c] = enumC28201Db3;
            listA0m = AbstractC16250gj.A1H(enumC28201DbArr);
        } else {
            C273418w.A0G(this.A01);
            fbUserSession = this.A00;
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36319136812907515L)) {
                String strBGU = ((MobileConfigUnsafeContext) C273418w.A09(this.A01)).BGU(C1DO.A0A, 36882086766380348L);
                C24750yX.A0C(strBGU);
                c = 2;
                if (strBGU.equals("reply_filter")) {
                    enumC28201DbArr = new EnumC28201Db[3];
                    enumC28201DbArr[0] = EnumC28201Db.A02;
                    enumC28201DbArr[1] = EnumC28201Db.A0G;
                    enumC28201Db3 = EnumC28201Db.A0F;
                } else if (strBGU.equals("reputational_filter")) {
                    enumC28201DbArr = new EnumC28201Db[3];
                    enumC28201DbArr[0] = EnumC28201Db.A02;
                    enumC28201DbArr[1] = EnumC28201Db.A0E;
                    enumC28201Db3 = EnumC28201Db.A0H;
                } else {
                    listA0m = C17700kr.A00;
                }
            }
            enumC28201DbArr[c] = enumC28201Db3;
            listA0m = AbstractC16250gj.A1H(enumC28201DbArr);
        }
        C41G c41g = this.A02;
        if (c41g.A01(fbUserSession)) {
            EnumC28201Db enumC28201Db4 = EnumC28201Db.A05;
            ArrayList arrayListA0v = AnonymousClass001.A0v(listA0m);
            if (arrayListA0v.size() >= 1) {
                arrayListA0v.add(1, enumC28201Db4);
            }
            listA0m = AbstractC12100Xa.A0m(arrayListA0v);
        }
        if (!c41g.A00(fbUserSession)) {
            return listA0m;
        }
        EnumC28201Db enumC28201Db5 = EnumC28201Db.A0B;
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(listA0m);
        if (arrayListA0v2.size() >= 1) {
            arrayListA0v2.add(1, enumC28201Db5);
        }
        return AbstractC12100Xa.A0m(arrayListA0v2);
    }
}
