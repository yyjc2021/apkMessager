package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class HLZ extends C0RQ implements C08S {

    /* renamed from: $t */
    public final int f2096$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HLZ(C34408GPy c34408GPy, int i) {
        super(6);
        this.f2096$t = i;
        this.A00 = c34408GPy;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0178  */
    @Override // p000X.C08S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String str;
        ThreadKey threadKey;
        long jA07;
        FOX fox;
        FOI foiA00;
        EnumC32520FNw enumC32520FNwA00;
        GSU gsu;
        FbUserSession fbUserSession;
        C56332fO c56332fOA0I;
        AbstractC09640Lv c30572ESz;
        String strA02;
        AbstractC09640Lv c30571ESy;
        String str2;
        ThreadKey threadKey2;
        long jA072;
        FOX fox2;
        FOI foiA002;
        EnumC32520FNw enumC32520FNwA002;
        GSU gsu2;
        FbUserSession fbUserSession2;
        int i;
        C62112rg c62112rgA0A;
        int i2;
        switch (this.f2096$t) {
            case 0:
                str = (String) obj;
                threadKey = (ThreadKey) obj2;
                jA07 = AnonymousClass001.A07(obj3);
                fox = (FOX) obj4;
                foiA00 = (FOI) obj5;
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                C34408GPy c34408GPy = (C34408GPy) this.A00;
                gsu = (GSU) C273418w.A0D(c34408GPy.A05);
                fbUserSession = c34408GPy.A03;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1768)), 128);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30572ESz = new C30572ESz();
                    strA02 = GSU.A02(c30572ESz, threadKey);
                    c30571ESy = new C30571ESy();
                    ECG.A1E(c30571ESy, strA02, jA07);
                    if (foiA00 == null) {
                        foiA00 = GSU.A00(gsu).A00(fbUserSession, threadKey);
                    }
                    if (enumC32520FNwA00 == null) {
                        GSU.A04(gsu);
                        enumC32520FNwA00 = GR6.A00(threadKey);
                    }
                    c56332fOA0I.A09(((C34135G8m) C273418w.A0D(gsu.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), "data");
                    c56332fOA0I.A09(c30572ESz, "thread");
                    c56332fOA0I.A09(c30571ESy, "other_user");
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            case 1:
                str = (String) obj;
                threadKey = (ThreadKey) obj2;
                jA07 = AnonymousClass001.A07(obj3);
                fox = (FOX) obj4;
                foiA00 = (FOI) obj5;
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                C34408GPy c34408GPy2 = (C34408GPy) this.A00;
                gsu = (GSU) C273418w.A0D(c34408GPy2.A05);
                fbUserSession = c34408GPy2.A03;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1772)), 134);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30572ESz = new ETB();
                    strA02 = GSU.A02(c30572ESz, threadKey);
                    c30571ESy = new ETA();
                    ECG.A1E(c30571ESy, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    c56332fOA0I.A09(((C34135G8m) C273418w.A0D(gsu.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), "data");
                    c56332fOA0I.A09(c30572ESz, "thread");
                    c56332fOA0I.A09(c30571ESy, "other_user");
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            case 2:
                str2 = (String) obj;
                threadKey2 = (ThreadKey) obj2;
                jA072 = AnonymousClass001.A07(obj3);
                fox2 = (FOX) obj4;
                foiA002 = (FOI) obj5;
                enumC32520FNwA002 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str2, fox2);
                C34408GPy c34408GPy3 = (C34408GPy) this.A00;
                gsu2 = (GSU) C273418w.A0D(c34408GPy3.A05);
                fbUserSession2 = c34408GPy3.A03;
                i = 0;
                C24750yX.A0G(fbUserSession2, 0);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1764));
                i2 = 124;
                c56332fOA0I = ECF.A0I(c62112rgA0A, i2);
                if (C0JZ.A00(c56332fOA0I)) {
                    if (foiA002 == null) {
                        foiA002 = GSU.A00(gsu2).A00(fbUserSession2, threadKey2);
                    }
                    c56332fOA0I.A08(foiA002, Property.SYMBOL_Z_ORDER_SOURCE);
                    c56332fOA0I.A08(fox2, "entry_point");
                    c56332fOA0I.A00.A69("source_owner", Integer.valueOf(i));
                    c56332fOA0I.A0C("thread_id", GSU.A03(threadKey2));
                    ECH.A1E(c56332fOA0I, jA072);
                    c56332fOA0I.A0C(TraceFieldType.RequestID, str2);
                    if (enumC32520FNwA002 == null) {
                        GSU.A04(gsu2);
                        enumC32520FNwA002 = GR6.A00(threadKey2);
                    }
                    c56332fOA0I.A08(enumC32520FNwA002, "source_type");
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            case 3:
                str2 = (String) obj;
                threadKey2 = (ThreadKey) obj2;
                jA072 = AnonymousClass001.A07(obj3);
                fox2 = (FOX) obj4;
                foiA002 = (FOI) obj5;
                enumC32520FNwA002 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str2, fox2);
                C34408GPy c34408GPy4 = (C34408GPy) this.A00;
                gsu2 = (GSU) C273418w.A0D(c34408GPy4.A05);
                fbUserSession2 = c34408GPy4.A03;
                i = 0;
                C24750yX.A0G(fbUserSession2, 0);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1765));
                i2 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                c56332fOA0I = ECF.A0I(c62112rgA0A, i2);
                if (C0JZ.A00(c56332fOA0I)) {
                }
                break;
            case 4:
                str2 = (String) obj;
                threadKey2 = (ThreadKey) obj2;
                jA072 = AnonymousClass001.A07(obj3);
                fox2 = (FOX) obj4;
                foiA002 = (FOI) obj5;
                enumC32520FNwA002 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str2, fox2);
                C34408GPy c34408GPy5 = (C34408GPy) this.A00;
                gsu2 = (GSU) C273418w.A0D(c34408GPy5.A05);
                fbUserSession2 = c34408GPy5.A03;
                i = 0;
                C24750yX.A0G(fbUserSession2, 0);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1766));
                i2 = 126;
                c56332fOA0I = ECF.A0I(c62112rgA0A, i2);
                if (C0JZ.A00(c56332fOA0I)) {
                }
                break;
            case 5:
                str = (String) obj;
                threadKey = (ThreadKey) obj2;
                jA07 = AnonymousClass001.A07(obj3);
                fox = (FOX) obj4;
                foiA00 = (FOI) obj5;
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                C34408GPy c34408GPy6 = (C34408GPy) this.A00;
                gsu = (GSU) C273418w.A0D(c34408GPy6.A05);
                fbUserSession = c34408GPy6.A03;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1770)), 131);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30572ESz = new ET5();
                    strA02 = GSU.A02(c30572ESz, threadKey);
                    c30571ESy = new ET4();
                    ECG.A1E(c30571ESy, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    c56332fOA0I.A09(((C34135G8m) C273418w.A0D(gsu.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), "data");
                    c56332fOA0I.A09(c30572ESz, "thread");
                    c56332fOA0I.A09(c30571ESy, "other_user");
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            default:
                str = (String) obj;
                threadKey = (ThreadKey) obj2;
                jA07 = AnonymousClass001.A07(obj3);
                fox = (FOX) obj4;
                foiA00 = (FOI) obj5;
                enumC32520FNwA00 = (EnumC32520FNw) obj6;
                AbstractC93754aD.A1L(str, fox);
                C34408GPy c34408GPy7 = (C34408GPy) this.A00;
                gsu = (GSU) C273418w.A0D(c34408GPy7.A05);
                fbUserSession = c34408GPy7.A03;
                c56332fOA0I = ECF.A0I(C18O.A0A(ECK.A0F(fbUserSession), C18M.A00(1774)), 137);
                if (C0JZ.A00(c56332fOA0I)) {
                    c30572ESz = new ETH();
                    strA02 = GSU.A02(c30572ESz, threadKey);
                    c30571ESy = new ETG();
                    ECG.A1E(c30571ESy, strA02, jA07);
                    if (foiA00 == null) {
                    }
                    if (enumC32520FNwA00 == null) {
                    }
                    c56332fOA0I.A09(((C34135G8m) C273418w.A0D(gsu.A00)).A00(fox, foiA00, enumC32520FNwA00, fbUserSession, threadKey, str), "data");
                    c56332fOA0I.A09(c30572ESz, "thread");
                    c56332fOA0I.A09(c30571ESy, "other_user");
                    c56332fOA0I.Beo();
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
