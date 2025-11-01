package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* loaded from: classes7.dex */
public final /* synthetic */ class HIo extends C0L1 implements InterfaceC068108b {
    public static final HIo A00 = new HIo();

    public HIo() {
        super(14, GHC.class, "log", "log(Lcom/facebook/msys/mci/PrivacyContext;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", 0);
    }

    @Override // p000X.InterfaceC068108b
    public /* bridge */ /* synthetic */ Object BUe(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        PrivacyContext privacyContext = (PrivacyContext) obj;
        C18O.A1O(privacyContext, 0, obj7);
        Object[] objArr = new Object[52];
        Integer numA0m = ECG.A0m();
        Long lA0Z = C18O.A0Z();
        Integer numA11 = AbstractC165607oQ.A11();
        System.arraycopy(new Object[]{numA0m, lA0Z, (byte) 0, obj2, numA11, lA0Z, (byte) 0, obj3, numA0m, lA0Z, (byte) 0, obj4, numA11, lA0Z, (byte) 0, obj5, numA0m, lA0Z, (byte) 0, obj6, numA11, lA0Z, (byte) 1, obj7, numA0m, lA0Z, (byte) 0}, 0, objArr, 0, 27);
        ECH.A1Y(new Object[]{obj8, 21, lA0Z, (byte) 0, obj9, numA0m, lA0Z, (byte) 0, obj10, numA0m, lA0Z, (byte) 0, obj11, numA11, lA0Z, (byte) 0, obj12, numA11, lA0Z, (byte) 0, obj13, numA0m, lA0Z, (byte) 0, obj14}, 0, objArr);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 13, objArr, GHC.A00);
        return C0Es.A00;
    }
}
