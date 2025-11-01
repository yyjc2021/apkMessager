package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OP3 extends C0RQ implements Function1 {
    public final /* synthetic */ List $catalogIdsList;
    public final /* synthetic */ OUE $dcpProductDetailsQueryListener;
    public final /* synthetic */ boolean $isBackgroundCall = false;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ C104654vH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP3(C104654vH c104654vH, OUE oue, List list, long j) {
        super(1);
        this.this$0 = c104654vH;
        this.$catalogIdsList = list;
        this.$startTime = j;
        this.$dcpProductDetailsQueryListener = oue;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        NDJ ndj = (NDJ) obj;
        C24750yX.A0G(ndj, 0);
        List list = ndj.A00;
        if ((list == null || list.isEmpty()) && ndj.A01.isEmpty() && ndj.A02.isEmpty()) {
            C104654vH c104654vH = this.this$0;
            List list2 = this.$catalogIdsList;
            String strA05 = c104654vH.A05();
            long j = this.$startTime;
            C104654vH.A00(c104654vH, this.$dcpProductDetailsQueryListener, strA05, ECF.A1I("Failed to fetch DCP catalog details due to empty params or graphql query timeout"), list2, j);
        } else {
            NGU nguA03 = this.this$0.A03();
            if (nguA03 != null) {
                nguA03.A02(ndj, new C43998Kot(1, this.$startTime, this.this$0, this.$dcpProductDetailsQueryListener), this.$isBackgroundCall);
            }
        }
        return C0Es.A00;
    }
}
