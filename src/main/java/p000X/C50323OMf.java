package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OMf */
/* loaded from: classes9.dex */
public final class C50323OMf extends C0RQ implements Function0 {
    public final /* synthetic */ List $addressEntries;
    public final /* synthetic */ C2JG $addressLine1TextInputValue;
    public final /* synthetic */ C2JG $addressLine2TextInputValue;
    public final /* synthetic */ C57162hE $cardNumberInputHandle;
    public final /* synthetic */ C2JG $cardNumberInputValue;
    public final /* synthetic */ C2JG $cityTextInputValue;
    public final /* synthetic */ C57162hE $cvvInputHandle;
    public final /* synthetic */ C2JG $cvvInputValue;
    public final /* synthetic */ C57162hE $expiryMonthYearInputHandle;
    public final /* synthetic */ C2JG $expiryMonthYearInputValue;
    public final /* synthetic */ C2JG $nameTextInputValue;
    public final /* synthetic */ C2JG $selectedBillingEntryIndex;
    public final /* synthetic */ Function1 $setIsCardNumberInvalid;
    public final /* synthetic */ Function1 $setIsCvvInvalid;
    public final /* synthetic */ Function1 $setIsExpiryMonthYearInvalid;
    public final /* synthetic */ boolean $showBillingAddressForm;
    public final /* synthetic */ C2JG $stateTextInputValue;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C2JG $zipCodeTextInputValue;
    public final /* synthetic */ C46136Lrq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50323OMf(C46136Lrq c46136Lrq, C479229a c479229a, C57162hE c57162hE, C57162hE c57162hE2, C57162hE c57162hE3, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C2JG c2jg6, C2JG c2jg7, C2JG c2jg8, C2JG c2jg9, C2JG c2jg10, List list, Function1 function1, Function1 function12, Function1 function13, boolean z) {
        super(0);
        this.$showBillingAddressForm = z;
        this.$nameTextInputValue = c2jg;
        this.$addressLine1TextInputValue = c2jg2;
        this.$addressLine2TextInputValue = c2jg3;
        this.$cityTextInputValue = c2jg4;
        this.$stateTextInputValue = c2jg5;
        this.$zipCodeTextInputValue = c2jg6;
        this.$selectedBillingEntryIndex = c2jg7;
        this.$cardNumberInputValue = c2jg8;
        this.$cvvInputValue = c2jg9;
        this.$expiryMonthYearInputValue = c2jg10;
        this.$setIsCardNumberInvalid = function1;
        this.$setIsExpiryMonthYearInvalid = function12;
        this.$setIsCvvInvalid = function13;
        this.this$0 = c46136Lrq;
        this.$addressEntries = list;
        this.$this_render = c479229a;
        this.$cardNumberInputHandle = c57162hE;
        this.$expiryMonthYearInputHandle = c57162hE2;
        this.$cvvInputHandle = c57162hE3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ContactEntryModel contactEntryModel;
        ContactValuesModel contactValuesModel;
        boolean z = this.$showBillingAddressForm;
        C2JG c2jg = this.$nameTextInputValue;
        C2JG c2jg2 = this.$addressLine1TextInputValue;
        C2JG c2jg3 = this.$addressLine2TextInputValue;
        C2JG c2jg4 = this.$cityTextInputValue;
        C2JG c2jg5 = this.$stateTextInputValue;
        C2JG c2jg6 = this.$zipCodeTextInputValue;
        C2JG c2jg7 = this.$selectedBillingEntryIndex;
        C2JG c2jg8 = this.$cardNumberInputValue;
        C2JG c2jg9 = this.$cvvInputValue;
        C2JG c2jg10 = this.$expiryMonthYearInputValue;
        Function1 function1 = this.$setIsCardNumberInvalid;
        Function1 function12 = this.$setIsExpiryMonthYearInvalid;
        Function1 function13 = this.$setIsCvvInvalid;
        C46136Lrq c46136Lrq = this.this$0;
        List list = this.$addressEntries;
        C479229a c479229a = this.$this_render;
        C57162hE c57162hE = this.$cardNumberInputHandle;
        C57162hE c57162hE2 = this.$expiryMonthYearInputHandle;
        C57162hE c57162hE3 = this.$cvvInputHandle;
        ContactValuesModel contactValuesModel2 = null;
        Boolean boolA0K = AnonymousClass001.A0K();
        if (z) {
            ContactEntryModel contactEntryModelA01 = C100314mH.A01(C05A.A0D(C18N.A17("name", c2jg.A00()), C18N.A17("address-line1", c2jg2.A00()), C18N.A17("address-line2", c2jg3.A00()), C18N.A17("address-level2", c2jg4.A00()), C18N.A17("address-level1", c2jg5.A00()), C18N.A17("postal-code", c2jg6.A00())));
            contactValuesModel = contactEntryModelA01.A00;
            if (NPe.A06(contactEntryModelA01, c46136Lrq.A00)) {
                contactValuesModel2 = contactValuesModel;
            }
        } else {
            Number number = (Number) c2jg7.A00();
            if (number != null && (contactEntryModel = (ContactEntryModel) list.get(number.intValue())) != null) {
                contactValuesModel = contactEntryModel.A00;
                contactValuesModel2 = contactValuesModel;
            }
        }
        CardDetails cardDetailsA01 = NQ7.A01(contactValuesModel2, (String) c2jg8.A00(), (String) c2jg9.A00(), (String) c2jg10.A00(), null, null);
        if (!AbstractC44814L6t.A1U(c2jg8) && !NQ7.A06(cardDetailsA01)) {
            AnonymousClass001.A09().post(new OAW(c479229a, c57162hE));
            function1.invoke(boolA0K);
        } else if (!AbstractC44814L6t.A1U(c2jg10) && !NQ7.A09(cardDetailsA01)) {
            AnonymousClass001.A09().post(new OAX(c479229a, c57162hE2));
            function12.invoke(boolA0K);
        } else if (AbstractC44814L6t.A1U(c2jg9) || NQ7.A0B(cardDetailsA01, (String) c2jg9.A00())) {
            c46136Lrq.A02.invoke(cardDetailsA01, z ? MHM.A02 : c2jg7.A00() == null ? MHM.A04 : MHM.A03);
        } else {
            AnonymousClass001.A09().post(new OAY(c479229a, c57162hE3));
            function13.invoke(boolA0K);
        }
        return C0Es.A00;
    }
}
