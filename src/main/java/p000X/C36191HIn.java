package p000X;

import com.facebook.msys.mci.PrivacyContext;
import java.util.Map;

/* renamed from: X.HIn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36191HIn extends C0L1 implements InterfaceC068108b {
    public static final C36191HIn A00 = new C36191HIn();

    public C36191HIn() {
        super(14, GPL.class, "log", "log(Lcom/facebook/msys/mci/PrivacyContext;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", 0);
    }

    @Override // p000X.InterfaceC068108b
    public /* bridge */ /* synthetic */ Object BUe(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        PrivacyContext privacyContext = (PrivacyContext) obj;
        String str = (String) obj7;
        Long l = (Long) obj14;
        C18O.A1O(privacyContext, 0, str);
        GPL.A00(privacyContext, (Long) obj2, (Long) obj4, (Long) obj6, (Long) obj8, (Long) obj10, (Long) obj11, l, (String) obj3, (String) obj5, str, (String) obj12, (String) obj13, (Map) obj9);
        return C0Es.A00;
    }
}
