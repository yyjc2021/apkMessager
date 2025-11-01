package p000X;

import android.content.res.Resources;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: X.Kkz */
/* loaded from: classes8.dex */
public final class C43777Kkz extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2590$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43777Kkz(int i, Object obj, Object obj2, boolean z, boolean z2) {
        super(1);
        this.f2590$t = i;
        this.A01 = obj;
        this.A02 = z;
        this.A00 = obj2;
        this.A03 = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException, Resources.NotFoundException, IOException {
        InterfaceC881248q interfaceC881248q;
        C41681s6 c41681s6AgU;
        int i;
        switch (this.f2590$t) {
            case 0:
                throw AnonymousClass001.A0R("setName");
            case 1:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C46140Lru c46140Lru = (C46140Lru) this.A01;
                NG9 ng9 = c46140Lru.A02;
                CardDetails cardDetails = c46140Lru.A03;
                ContactEntryModel contactEntryModel = c46140Lru.A01;
                boolean z = this.A02;
                Function0 function0 = (Function0) this.A00;
                boolean z2 = this.A03;
                c2h4.A00(new C38553IPu(contactEntryModel, ng9, cardDetails, function0, z, true, z2));
                if (!z2) {
                    Class<?> cls = c2h4.getClass();
                    Map map = C08O.A03;
                    C24750yX.A0G(cls, 1);
                    AbstractC36440HSv.A11(ng9, c2h4, C29W.A08, AbstractC47058Mbc.A00(ng9, AbstractC069208n.A01(cls)), R.string._name_removed__res_0x7f140052);
                }
                if (NMV.A03(ng9)) {
                    AbstractC36440HSv.A11(ng9, c2h4, C29W.A08, null, R.string._name_removed__res_0x7f14003a);
                }
                c2h4.A00(new C24874Bmp(ng9));
                return C0Es.A00;
            case 2:
                if (this.A02) {
                    IRG irg = (IRG) this.A01;
                    long j = IRG.A06;
                    irg.A00.A00(this.A03);
                }
                interfaceC881248q = (InterfaceC881248q) this.A00;
                c41681s6AgU = interfaceC881248q.AgU();
                IRG irg2 = (IRG) this.A01;
                long j2 = IRG.A06;
                i = 2132026830;
                if (irg2.A03) {
                    i = 2132026831;
                    break;
                }
                break;
            default:
                if (this.A02) {
                    IRG irg3 = (IRG) this.A01;
                    long j3 = IRG.A06;
                    irg3.A00.A01(this.A03);
                }
                interfaceC881248q = (InterfaceC881248q) this.A00;
                c41681s6AgU = interfaceC881248q.AgU();
                i = 2132026802;
                if (this.A03) {
                    i = 2132026803;
                    break;
                }
                break;
        }
        IRG.A06(c41681s6AgU, AbstractC480029j.A08(interfaceC881248q, i));
        return C0Es.A00;
    }
}
