package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HLb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36251HLb extends C0RQ implements C08T {

    /* renamed from: $t */
    public final int f2098$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36251HLb(Object obj, int i) {
        super(7);
        this.f2098$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C08T
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i;
        PrivacyContext privacyContextNewPrivacyContextNative;
        Long lA01;
        Long lA02;
        Object[] objArr;
        C113785Vk[] c113785VkArr;
        Long lA012;
        Long lA022;
        Long lA013;
        Long lA023;
        Long lA014;
        Long lA024;
        switch (this.f2098$t) {
            case 0:
                String str = (String) obj;
                Map map = (Map) obj2;
                String str2 = (String) obj3;
                Map map2 = (Map) obj4;
                byte[] bArr = (byte[]) obj5;
                int iA01 = AnonymousClass001.A01(obj6);
                C24750yX.A0G(str, 0);
                AbstractC22363AkO.A1U(map, str2, map2, bArr);
                C22I c22i = (C22I) this.A00;
                CZG czg = new CZG();
                czg.A01 = str;
                czg.A03 = map;
                czg.A02 = str2;
                czg.A05 = map2;
                czg.A06 = bArr;
                czg.A00 = iA01;
                czg.A04 = (Map) obj7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22i.A05(new C93844aN(czg));
                break;
            case 1:
                ThreadKey threadKey = (ThreadKey) obj2;
                long jA07 = AnonymousClass001.A07(obj3);
                FOX fox = (FOX) obj4;
                FOI foi = (FOI) obj5;
                EnumC32520FNw enumC32520FNw = (EnumC32520FNw) obj6;
                EnumC681438q enumC681438q = (EnumC681438q) obj7;
                i = 0;
                C24750yX.A0G(obj, 0);
                C18O.A1O(fox, 3, enumC681438q);
                C34408GPy c34408GPy = (C34408GPy) this.A00;
                GSU gsu = (GSU) C273418w.A0D(c34408GPy.A05);
                FbUserSession fbUserSession = c34408GPy.A03;
                C24750yX.A0G(fbUserSession, 0);
                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "529121621636450");
                long j = fox.mValue;
                if (foi == null || (lA01 = Long.valueOf(foi.mValue)) == null) {
                    lA01 = GSU.A01(fbUserSession, threadKey, gsu);
                }
                C24750yX.A0F(lA01);
                long jLongValue = lA01.longValue();
                if (enumC32520FNw == null || (lA02 = Long.valueOf(enumC32520FNw.mValue)) == null) {
                    lA02 = GR6.A02(threadKey, gsu);
                }
                String strA03 = GSU.A03(threadKey);
                Long lValueOf = Long.valueOf(enumC681438q.value);
                objArr = new Object[32];
                Long lValueOf2 = Long.valueOf(j);
                Long lValueOf3 = Long.valueOf(jA07);
                Long lValueOf4 = Long.valueOf(jLongValue);
                Integer numA0m = ECG.A0m();
                System.arraycopy(new Object[]{0, 0L, (byte) 1, lValueOf2, 0, 0L, (byte) 1, lValueOf3, 3, 0L, (byte) 0, obj, 0, 0L, (byte) 1, lValueOf4, 0, 0L, (byte) 1, 0L, numA0m, 0L, (byte) 0, lA02, 3, 0L, (byte) 1}, 0, objArr, 0, 27);
                ECH.A1X(new Object[]{strA03, numA0m, 0L, (byte) 0, lValueOf}, 0, objArr);
                c113785VkArr = AbstractC33551FrV.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, i, i, 8, objArr, c113785VkArr);
                break;
            case 2:
                ThreadKey threadKey2 = (ThreadKey) obj2;
                long jA072 = AnonymousClass001.A07(obj3);
                FOX fox2 = (FOX) obj4;
                FOI foi2 = (FOI) obj5;
                EnumC32520FNw enumC32520FNw2 = (EnumC32520FNw) obj6;
                EnumC681438q enumC681438q2 = (EnumC681438q) obj7;
                i = 0;
                C24750yX.A0G(obj, 0);
                C18O.A1O(fox2, 3, enumC681438q2);
                C34408GPy c34408GPy2 = (C34408GPy) this.A00;
                GSU gsu2 = (GSU) C273418w.A0D(c34408GPy2.A05);
                FbUserSession fbUserSession2 = c34408GPy2.A03;
                C24750yX.A0G(fbUserSession2, 0);
                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "529121621636450");
                long j2 = fox2.mValue;
                if (foi2 == null || (lA012 = Long.valueOf(foi2.mValue)) == null) {
                    lA012 = GSU.A01(fbUserSession2, threadKey2, gsu2);
                }
                C24750yX.A0F(lA012);
                long jLongValue2 = lA012.longValue();
                if (enumC32520FNw2 == null || (lA022 = Long.valueOf(enumC32520FNw2.mValue)) == null) {
                    lA022 = GR6.A02(threadKey2, gsu2);
                }
                String strA032 = GSU.A03(threadKey2);
                Long lValueOf5 = Long.valueOf(enumC681438q2.value);
                objArr = new Object[32];
                Long lValueOf6 = Long.valueOf(j2);
                Long lValueOf7 = Long.valueOf(jA072);
                Long lValueOf8 = Long.valueOf(jLongValue2);
                Integer numA0m2 = ECG.A0m();
                System.arraycopy(new Object[]{0, 0L, (byte) 1, lValueOf6, 0, 0L, (byte) 1, lValueOf7, 3, 0L, (byte) 0, obj, 0, 0L, (byte) 1, lValueOf8, 0, 0L, (byte) 1, 0L, numA0m2, 0L, (byte) 0, lA022, 3, 0L, (byte) 1}, 0, objArr, 0, 27);
                ECH.A1X(new Object[]{strA032, numA0m2, 0L, (byte) 0, lValueOf5}, 0, objArr);
                c113785VkArr = AbstractC33553FrX.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, i, i, 8, objArr, c113785VkArr);
                break;
            case 3:
                ThreadKey threadKey3 = (ThreadKey) obj2;
                long jA073 = AnonymousClass001.A07(obj3);
                FOX fox3 = (FOX) obj4;
                FOI foi3 = (FOI) obj5;
                EnumC32520FNw enumC32520FNw3 = (EnumC32520FNw) obj6;
                EnumC681438q enumC681438q3 = (EnumC681438q) obj7;
                i = 0;
                C24750yX.A0G(obj, 0);
                C18O.A1O(fox3, 3, enumC681438q3);
                C34408GPy c34408GPy3 = (C34408GPy) this.A00;
                GSU gsu3 = (GSU) C273418w.A0D(c34408GPy3.A05);
                FbUserSession fbUserSession3 = c34408GPy3.A03;
                C24750yX.A0G(fbUserSession3, 0);
                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "529121621636450");
                long j3 = fox3.mValue;
                if (foi3 == null || (lA013 = Long.valueOf(foi3.mValue)) == null) {
                    lA013 = GSU.A01(fbUserSession3, threadKey3, gsu3);
                }
                C24750yX.A0F(lA013);
                long jLongValue3 = lA013.longValue();
                if (enumC32520FNw3 == null || (lA023 = Long.valueOf(enumC32520FNw3.mValue)) == null) {
                    lA023 = GR6.A02(threadKey3, gsu3);
                }
                String strA033 = GSU.A03(threadKey3);
                Long lValueOf9 = Long.valueOf(enumC681438q3.value);
                objArr = new Object[32];
                Long lValueOf10 = Long.valueOf(j3);
                Long lValueOf11 = Long.valueOf(jA073);
                Long lValueOf12 = Long.valueOf(jLongValue3);
                Integer numA0m3 = ECG.A0m();
                System.arraycopy(new Object[]{0, 0L, (byte) 1, lValueOf10, 0, 0L, (byte) 1, lValueOf11, 3, 0L, (byte) 0, obj, 0, 0L, (byte) 1, lValueOf12, 0, 0L, (byte) 1, 0L, numA0m3, 0L, (byte) 0, lA023, 3, 0L, (byte) 1}, 0, objArr, 0, 27);
                ECH.A1X(new Object[]{strA033, numA0m3, 0L, (byte) 0, lValueOf9}, 0, objArr);
                c113785VkArr = AbstractC33552FrW.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, i, i, 8, objArr, c113785VkArr);
                break;
            default:
                ThreadKey threadKey4 = (ThreadKey) obj2;
                long jA074 = AnonymousClass001.A07(obj3);
                FOX fox4 = (FOX) obj4;
                FOI foi4 = (FOI) obj5;
                EnumC32520FNw enumC32520FNw4 = (EnumC32520FNw) obj6;
                EnumC681438q enumC681438q4 = (EnumC681438q) obj7;
                i = 0;
                C24750yX.A0G(obj, 0);
                C18O.A1O(fox4, 3, enumC681438q4);
                C34408GPy c34408GPy4 = (C34408GPy) this.A00;
                GSU gsu4 = (GSU) C273418w.A0D(c34408GPy4.A05);
                FbUserSession fbUserSession4 = c34408GPy4.A03;
                C24750yX.A0G(fbUserSession4, 0);
                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "529121621636450");
                long j4 = fox4.mValue;
                if (foi4 == null || (lA014 = Long.valueOf(foi4.mValue)) == null) {
                    lA014 = GSU.A01(fbUserSession4, threadKey4, gsu4);
                }
                C24750yX.A0F(lA014);
                long jLongValue4 = lA014.longValue();
                if (enumC32520FNw4 == null || (lA024 = Long.valueOf(enumC32520FNw4.mValue)) == null) {
                    lA024 = GR6.A02(threadKey4, gsu4);
                }
                String strA034 = GSU.A03(threadKey4);
                Long lValueOf13 = Long.valueOf(enumC681438q4.value);
                objArr = new Object[32];
                Long lValueOf14 = Long.valueOf(j4);
                Long lValueOf15 = Long.valueOf(jA074);
                Long lValueOf16 = Long.valueOf(jLongValue4);
                Integer numA0m4 = ECG.A0m();
                System.arraycopy(new Object[]{0, 0L, (byte) 1, lValueOf14, 0, 0L, (byte) 1, lValueOf15, 3, 0L, (byte) 0, obj, 0, 0L, (byte) 1, lValueOf16, 0, 0L, (byte) 1, 0L, numA0m4, 0L, (byte) 0, lA024, 3, 0L, (byte) 1}, 0, objArr, 0, 27);
                ECH.A1X(new Object[]{strA034, numA0m4, 0L, (byte) 0, lValueOf13}, 0, objArr);
                c113785VkArr = AbstractC33549FrT.A00;
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, i, i, 8, objArr, c113785VkArr);
                break;
        }
        return C0Es.A00;
    }
}
