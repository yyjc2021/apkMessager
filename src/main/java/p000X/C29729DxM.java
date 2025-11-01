package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebookpay.logging.LoggingContext;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxM */
/* loaded from: classes6.dex */
public final class C29729DxM extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1539$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29729DxM(Object obj, Object obj2, String str, int i, long j) {
        super(1);
        this.f1539$t = i;
        this.A02 = obj;
        this.A00 = j;
        this.A03 = str;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C56332fO c56332fO;
        B2H b2h;
        String str;
        String strA00;
        Map map;
        switch (this.f1539$t) {
            case 0:
                long jA07 = AnonymousClass001.A07(obj);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(((C26182CWq) this.A02).A01);
                long j = this.A00;
                String str2 = this.A03;
                C22388Ako c22388Ako = new C22388Ako((Function1) this.A01, 119);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388Ako);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new DTE(mailboxFeatureA0Z, mailboxFutureImplA06, str2, 4, jA07, j), false);
                return C0Es.A00;
            case 1:
                List listA0x = AbstractC22355AkG.A0x(obj);
                C27359CtN.A00((C27359CtN) this.A02, this.A03, listA0x, (Function0) this.A01, this.A00, 0L);
                return C0Es.A00;
            case 2:
                c56332fO = (C56332fO) obj;
                b2h = new B2H();
                b2h.A06("product_id", Long.valueOf(((LoggingContext) this.A02).A00));
                b2h.A06("paypal_billing_agreement_id", Long.valueOf(this.A00));
                str = this.A03;
                strA00 = AbstractC44809L6o.A00(11);
                b2h.A07(strA00, str);
                c56332fO.A09(b2h, "event_payload");
                map = (Map) this.A01;
                if (map != null) {
                    c56332fO.A0G(map);
                }
                return c56332fO;
            default:
                c56332fO = (C56332fO) obj;
                b2h = new B2H();
                b2h.A06("product_id", Long.valueOf(((LoggingContext) this.A02).A00));
                b2h.A06("paypal_billing_agreement_id", Long.valueOf(this.A00));
                str = this.A03;
                strA00 = "view_name";
                b2h.A07(strA00, str);
                c56332fO.A09(b2h, "event_payload");
                map = (Map) this.A01;
                if (map != null) {
                }
                return c56332fO;
        }
    }
}
