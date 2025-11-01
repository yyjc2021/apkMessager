package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HLa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36250HLa extends C0RQ implements C08S {

    /* renamed from: $t */
    public final int f2097$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36250HLa(FbUserSession fbUserSession, GLE gle, int i) {
        super(6);
        this.f2097$t = i;
        this.A01 = gle;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0058 A[PHI: r3 r4 r5 r6 r10 r11
      0x0058: PHI (r3v10 X.2fO) = (r3v2 X.2fO), (r3v11 X.2fO) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r4v4 X.GSU) = (r4v0 X.GSU), (r4v5 X.GSU) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r5v4 X.0Lv) = (r5v0 X.0Lv), (r5v5 X.0Lv) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r6v4 X.0Lv) = (r6v0 X.0Lv), (r6v5 X.0Lv) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r10v7 X.FNw) = (r10v1 X.FNw), (r10v8 X.FNw) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r11v7 com.facebook.auth.usersession.FbUserSession) = (r11v1 com.facebook.auth.usersession.FbUserSession), (r11v8 com.facebook.auth.usersession.FbUserSession) binds: [B:24:0x0124, B:8:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C08S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        EnumC32520FNw enumC32520FNwA00;
        GSU gsuA03;
        FbUserSession fbUserSession;
        C56332fO c56332fOA0I;
        AbstractC09640Lv et7;
        AbstractC09640Lv et6;
        String strA02;
        int i = this.f2097$t;
        String str = (String) obj;
        ThreadKey threadKey = (ThreadKey) obj2;
        long jA07 = AnonymousClass001.A07(obj3);
        FOX fox = (FOX) obj4;
        FOI foiA00 = (FOI) obj5;
        switch (i) {
            case 0:
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                gsuA03 = ((GLE) this.A01).A03();
                fbUserSession = (FbUserSession) this.A00;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), "messenger_wellbeing_message_block_failed"), 132);
                if (C0JZ.A00(c56332fOA0I)) {
                    et7 = new ET7();
                    String strA022 = GSU.A02(et7, threadKey);
                    et6 = new ET6();
                    ECG.A1E(et6, strA022, jA07);
                    if (foiA00 == null) {
                        foiA00 = GSU.A00(gsuA03).A00(fbUserSession, threadKey);
                    }
                    if (enumC32520FNwA00 == null) {
                        GSU.A04(gsuA03);
                        enumC32520FNwA00 = GR6.A00(threadKey);
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsuA03.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et7, et6);
                    break;
                }
                break;
            case 1:
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                gsuA03 = ((GLE) this.A01).A03();
                fbUserSession = (FbUserSession) this.A00;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), "messenger_wellbeing_message_unblock_failed"), 135);
                if (C0JZ.A00(c56332fOA0I)) {
                    et7 = new ETD();
                    strA02 = GSU.A02(et7, threadKey);
                    et6 = new ETC();
                    ECG.A1E(et6, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsuA03.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et7, et6);
                    break;
                }
                break;
            case 2:
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                gsuA03 = ((GLE) this.A01).A03();
                fbUserSession = (FbUserSession) this.A00;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1771)), 133);
                if (C0JZ.A00(c56332fOA0I)) {
                    et7 = new ET9();
                    strA02 = GSU.A02(et7, threadKey);
                    et6 = new ET8();
                    ECG.A1E(et6, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsuA03.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et7, et6);
                    break;
                }
                break;
            default:
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                gsuA03 = ((GLE) this.A01).A03();
                fbUserSession = (FbUserSession) this.A00;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1773)), 136);
                if (C0JZ.A00(c56332fOA0I)) {
                    et7 = new ETF();
                    strA02 = GSU.A02(et7, threadKey);
                    et6 = new ETE();
                    ECG.A1E(et6, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    ECJ.A0u(c56332fOA0I, ((C34135G8m) C273418w.A0D(gsuA03.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), et7, et6);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
