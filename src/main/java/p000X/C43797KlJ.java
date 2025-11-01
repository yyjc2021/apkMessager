package p000X;

import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KlJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43797KlJ extends C0RQ implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ C57162hE $cvvTextInputHandle;
    public final /* synthetic */ int $expectedPanLength;
    public final /* synthetic */ C57162hE $expiryMonthYearInputHandle;
    public final /* synthetic */ String $expiryMonthYearInputText;
    public final /* synthetic */ boolean $hasEnteredCompleteExpiryMonthYear;
    public final /* synthetic */ boolean $hasEnteredCompletePan;
    public final /* synthetic */ boolean $hasEnteredIncorrectCvv;
    public final /* synthetic */ boolean $hasEnteredIncorrectPan;
    public final /* synthetic */ boolean $hasEnteredValidCvv;
    public final /* synthetic */ C2JG $hasEnteredValidExpiryMonthYear;
    public final /* synthetic */ C2JG $hasEnteredValidPan;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isSelectedCardExpired;
    public final /* synthetic */ boolean $isSelectedCardUnbound;
    public final /* synthetic */ C2JG $isShowingPaymentEntryDropdown;
    public final /* synthetic */ int $maxInputLength;
    public final /* synthetic */ String $panInputText;
    public final /* synthetic */ int $panInputTextLength;
    public final /* synthetic */ C57162hE $panTextInputHandle;
    public final /* synthetic */ int $selectedPaymentEntryIndex;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setExpiryMonthYearInputText;
    public final /* synthetic */ Function1 $setIsShowingPaymentEntryDropdown;
    public final /* synthetic */ Function1 $setPanInputText;
    public final /* synthetic */ Function1 $setSelectedPaymentEntryIndex;
    public final /* synthetic */ boolean $shouldShowInPlaceAddNew;
    public final /* synthetic */ C46143Lrx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43797KlJ(C46143Lrx c46143Lrx, C57162hE c57162hE, C57162hE c57162hE2, C57162hE c57162hE3, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, String str, String str2, String str3, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        super(1);
        this.this$0 = c46143Lrx;
        this.$selectedPaymentEntryIndex = i;
        this.$setSelectedPaymentEntryIndex = function1;
        this.$isShowingPaymentEntryDropdown = c2jg;
        this.$setIsShowingPaymentEntryDropdown = function12;
        this.$isSelectedCardUnbound = z;
        this.$hasEnteredCompletePan = z2;
        this.$hasEnteredValidPan = c2jg2;
        this.$panInputTextLength = i2;
        this.$hasEnteredIncorrectPan = z3;
        this.$isLoading = z4;
        this.$panInputText = str;
        this.$expectedPanLength = i3;
        this.$setPanInputText = function13;
        this.$panTextInputHandle = c57162hE;
        this.$shouldShowInPlaceAddNew = z5;
        this.$isSelectedCardExpired = z6;
        this.$hasEnteredCompleteExpiryMonthYear = z7;
        this.$hasEnteredValidExpiryMonthYear = c2jg3;
        this.$expiryMonthYearInputText = str2;
        this.$maxInputLength = i4;
        this.$setExpiryMonthYearInputText = function14;
        this.$expiryMonthYearInputHandle = c57162hE2;
        this.$cvvInputText = str3;
        this.$setCvvInputText = function15;
        this.$hasEnteredIncorrectCvv = z8;
        this.$cvvTextInputHandle = c57162hE3;
        this.$hasEnteredValidCvv = z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0175  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C46143Lrx c46143Lrx = this.this$0;
        NG9 ng9 = c46143Lrx.A08;
        List list = c46143Lrx.A09;
        int i = this.$selectedPaymentEntryIndex;
        Function1 function1 = this.$setSelectedPaymentEntryIndex;
        boolean zA1Y = AbstractC165627oS.A1Y(this.$isShowingPaymentEntryDropdown);
        Function1 function12 = this.$setIsShowingPaymentEntryDropdown;
        AbstractC165637oT.A1P(ng9, list, function1);
        C24750yX.A0G(function12, 6);
        ING ing = new ING();
        ing.A01 = ng9;
        ing.A03 = list;
        ing.A00 = i;
        ing.A05 = function1;
        ing.A06 = zA1Y;
        ing.A04 = function12;
        ing.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(ing);
        if (this.$isSelectedCardUnbound) {
            NG9 ng92 = this.this$0.A08;
            C41681s6 c41681s6 = c2h4.A00;
            String strA0P = c41681s6.A0P(R.string._name_removed__res_0x7f14009e);
            String strA0P2 = c41681s6.A0P(R.string._name_removed__res_0x7f1400e2);
            boolean z2 = (this.$hasEnteredCompletePan && !AbstractC165627oS.A1Y(this.$hasEnteredValidPan)) || (this.$panInputTextLength == 0 && this.$hasEnteredIncorrectPan);
            c2h4.A00(new C38560IQb(new C42128Jy9(), new C42140JyL(), ng92, this.$panTextInputHandle, strA0P, this.$panInputText, strA0P2, C43417Kf8.A00, this.$setPanInputText, null, this.$expectedPanLength, 4, z2, true, !this.$isLoading));
        }
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC22357AkI.A06());
        boolean z3 = this.$isSelectedCardExpired;
        C46143Lrx c46143Lrx2 = this.this$0;
        boolean z4 = this.$hasEnteredCompleteExpiryMonthYear;
        C2JG c2jg = this.$hasEnteredValidExpiryMonthYear;
        boolean z5 = this.$isSelectedCardUnbound;
        boolean z6 = this.$isLoading;
        String str = this.$expiryMonthYearInputText;
        int i2 = this.$maxInputLength;
        Function1 function13 = this.$setExpiryMonthYearInputText;
        C57162hE c57162hE = this.$expiryMonthYearInputHandle;
        String str2 = this.$cvvInputText;
        Function1 function14 = this.$setCvvInputText;
        boolean z7 = this.$hasEnteredIncorrectCvv;
        C57162hE c57162hE2 = this.$cvvTextInputHandle;
        C2JG c2jg2 = this.$hasEnteredValidPan;
        boolean z8 = this.$hasEnteredValidCvv;
        C57162hE c57162hE3 = this.$panTextInputHandle;
        C41681s6 c41681s62 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (z3) {
            C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0T(null, AbstractC22355AkG.A0d(C0RG.A01), 1), C0RG.A00, 1, AbstractC165617oR.A04());
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            NG9 ng93 = c46143Lrx2.A08;
            String strA08 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f140085);
            String strA082 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f1400e1);
            if (z4) {
                boolean z9 = AbstractC165627oS.A1Y(c2jg) ? false : true;
                AbstractC165627oS.A1I(new C38560IQb(new C42127Jy8(), new C42142JyN(), ng93, c57162hE, strA08, str, strA082, C43417Kf8.A00, function13, null, i2, 4, z9, !z5, !z6), c41681s63, c2h4A0V2, c2h4A0V, c29xA002);
            }
        }
        C29X c29xA003 = C61682qx.A00(AbstractC22362AkN.A0T(null, AbstractC22355AkG.A0d(C0RG.A01), 1), C0RG.A00, 1, AbstractC165617oR.A04());
        C41681s6 c41681s64 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        NG9 ng94 = c46143Lrx2.A08;
        String strA083 = AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f140092);
        String strA084 = AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f1400c6);
        if (!z5) {
            z = z3 ? false : true;
        }
        AbstractC165627oS.A1I(new C38560IQb(null, null, ng94, c57162hE2, strA083, str2, strA084, new C187498rt(c2jg, c2h4A0V3, c57162hE, c2jg2, c46143Lrx2, c57162hE3, 0, z8, z5, z3), function14, null, i2, 4, z7, z, !z6), c41681s64, c2h4A0V3, c2h4A0V, c29xA003);
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V, c2h4, c29xA00);
        if (this.$shouldShowInPlaceAddNew && !this.$isLoading) {
            C29X c29xA004 = C61682qx.A00(null, C0RG.A03, 0, AbstractC165627oS.A0G());
            C46143Lrx c46143Lrx3 = this.this$0;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            NG9 ng95 = c46143Lrx3.A08;
            Function0 function0 = c46143Lrx3.A0A;
            C18O.A1L(ng95, 1, function0);
            ILH ilh = new ILH();
            ilh.A01 = ng95;
            ilh.A00 = R.string._name_removed__res_0x7f140003;
            ilh.A02 = function0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(ilh, c41681s62, c2h4A0V4, c2h4, c29xA004);
        }
        if (NMV.A03(this.this$0.A08)) {
            AbstractC36440HSv.A11(this.this$0.A08, c2h4, C29W.A08, null, R.string._name_removed__res_0x7f14003a);
        }
        if (NMV.A00(this.this$0.A08)) {
            c2h4.A00(new C24874Bmp(this.this$0.A08));
        }
        return C0Es.A00;
    }
}
