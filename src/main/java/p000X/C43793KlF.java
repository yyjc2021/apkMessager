package p000X;

import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KlF */
/* loaded from: classes8.dex */
public final class C43793KlF extends C0RQ implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ int $cvvMaxInputLength;
    public final /* synthetic */ C57162hE $cvvTextInputHandle;
    public final /* synthetic */ String $expiryDateInputText;
    public final /* synthetic */ C57162hE $expiryDateTextInputHandle;
    public final /* synthetic */ boolean $hasEnteredIncorrectCvv;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setExpiryDateInputText;
    public final /* synthetic */ C38487INg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43793KlF(C38487INg c38487INg, C57162hE c57162hE, C57162hE c57162hE2, String str, String str2, Function1 function1, Function1 function12, int i, boolean z) {
        super(1);
        this.this$0 = c38487INg;
        this.$expiryDateInputText = str;
        this.$setExpiryDateInputText = function1;
        this.$expiryDateTextInputHandle = c57162hE;
        this.$cvvInputText = str2;
        this.$cvvMaxInputLength = i;
        this.$setCvvInputText = function12;
        this.$hasEnteredIncorrectCvv = z;
        this.$cvvTextInputHandle = c57162hE2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C38487INg c38487INg = this.this$0;
        c2h4.A00(new C38553IPu(null, c38487INg.A04, c38487INg.A05, C43416Kf7.A00, false, true, false));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165617oR.A05());
        C38487INg c38487INg2 = this.this$0;
        String str = this.$expiryDateInputText;
        Function1 function1 = this.$setExpiryDateInputText;
        C57162hE c57162hE = this.$expiryDateTextInputHandle;
        String str2 = this.$cvvInputText;
        int i = this.$cvvMaxInputLength;
        Function1 function12 = this.$setCvvInputText;
        boolean z = this.$hasEnteredIncorrectCvv;
        C57162hE c57162hE2 = this.$cvvTextInputHandle;
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = c38487INg2.A06;
        if (num == C0RG.A01 || num == C0RG.A0C) {
            c2h4A0V.A00(new C38560IQb(null, null, c38487INg2.A04, c57162hE, c2h4A0V.A00.A0P(R.string._name_removed__res_0x7f140085), str, null, C43417Kf8.A00, function1, null, 5, 2, false, true, true));
        }
        Integer num2 = C0RG.A00;
        if (num == num2 || num == C0RG.A0C) {
            NG9 ng9 = c38487INg2.A04;
            C41681s6 c41681s62 = c2h4A0V.A00;
            c2h4A0V.A00(new C38560IQb(null, null, ng9, c57162hE2, c41681s62.A0P(R.string._name_removed__res_0x7f140092), str2, c41681s62.A0P(R.string._name_removed__res_0x7f1400c6), C43417Kf8.A00, function12, null, i, 2, z, C18O.A1W(num, num2), true));
        }
        AbstractC22353AkE.A1J(c41681s6, c2h4A0V, c2h4, c29xA00);
        return C0Es.A00;
    }
}
