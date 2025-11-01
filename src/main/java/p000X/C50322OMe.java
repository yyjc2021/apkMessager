package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OMe */
/* loaded from: classes9.dex */
public final class C50322OMe extends C0RQ implements Function0 {
    public final /* synthetic */ C2JG $addressLine1TextInputValue;
    public final /* synthetic */ C2JG $addressLine2TextInputValue;
    public final /* synthetic */ C2JG $cityTextInputValue;
    public final /* synthetic */ ContactEntryModel $contactEntry;
    public final /* synthetic */ C2JG $countryTextInputValue;
    public final /* synthetic */ C57162hE $emailTextInputHandle;
    public final /* synthetic */ C2JG $emailTextInputValue;
    public final /* synthetic */ C57162hE $firstNameTextInputHandle;
    public final /* synthetic */ C2JG $firstNameTextInputValue;
    public final /* synthetic */ C2JG $lastNameTextInputValue;
    public final /* synthetic */ C57162hE $phoneNumberTextInputHandle;
    public final /* synthetic */ C2JG $phoneNumberTextInputValue;
    public final /* synthetic */ Function1 $setHasEnteredInvalidEmail;
    public final /* synthetic */ Function1 $setHasEnteredInvalidPhoneNumber;
    public final /* synthetic */ Function1 $setIsNameEmpty;
    public final /* synthetic */ C2JG $stateTextInputValue;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C2JG $zipCodeTextInputValue;
    public final /* synthetic */ C46145Lrz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50322OMe(ContactEntryModel contactEntryModel, C46145Lrz c46145Lrz, C479229a c479229a, C57162hE c57162hE, C57162hE c57162hE2, C57162hE c57162hE3, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C2JG c2jg6, C2JG c2jg7, C2JG c2jg8, C2JG c2jg9, C2JG c2jg10, Function1 function1, Function1 function12, Function1 function13) {
        super(0);
        this.$firstNameTextInputValue = c2jg;
        this.$lastNameTextInputValue = c2jg2;
        this.$addressLine1TextInputValue = c2jg3;
        this.$addressLine2TextInputValue = c2jg4;
        this.$cityTextInputValue = c2jg5;
        this.$stateTextInputValue = c2jg6;
        this.$zipCodeTextInputValue = c2jg7;
        this.$countryTextInputValue = c2jg8;
        this.$phoneNumberTextInputValue = c2jg9;
        this.$emailTextInputValue = c2jg10;
        this.$this_render = c479229a;
        this.$setHasEnteredInvalidPhoneNumber = function1;
        this.$setHasEnteredInvalidEmail = function12;
        this.$contactEntry = contactEntryModel;
        this.$setIsNameEmpty = function13;
        this.this$0 = c46145Lrz;
        this.$phoneNumberTextInputHandle = c57162hE;
        this.$emailTextInputHandle = c57162hE2;
        this.$firstNameTextInputHandle = c57162hE3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C2JG c2jg = this.$firstNameTextInputValue;
        C2JG c2jg2 = this.$lastNameTextInputValue;
        C2JG c2jg3 = this.$addressLine1TextInputValue;
        C2JG c2jg4 = this.$addressLine2TextInputValue;
        C2JG c2jg5 = this.$cityTextInputValue;
        C2JG c2jg6 = this.$stateTextInputValue;
        C2JG c2jg7 = this.$zipCodeTextInputValue;
        C2JG c2jg8 = this.$countryTextInputValue;
        C2JG c2jg9 = this.$phoneNumberTextInputValue;
        C2JG c2jg10 = this.$emailTextInputValue;
        C479229a c479229a = this.$this_render;
        Function1 function1 = this.$setHasEnteredInvalidPhoneNumber;
        Function1 function12 = this.$setHasEnteredInvalidEmail;
        ContactEntryModel contactEntryModel = this.$contactEntry;
        Function1 function13 = this.$setIsNameEmpty;
        C46145Lrz c46145Lrz = this.this$0;
        C57162hE c57162hE = this.$phoneNumberTextInputHandle;
        C57162hE c57162hE2 = this.$emailTextInputHandle;
        C57162hE c57162hE3 = this.$firstNameTextInputHandle;
        ContactValuesModel contactValuesModel = new ContactValuesModel((String) c2jg10.A00(), (String) c2jg.A00(), (String) c2jg2.A00(), null, (String) c2jg3.A00(), (String) c2jg4.A00(), null, (String) c2jg6.A00(), (String) c2jg5.A00(), null, null, (String) c2jg7.A00(), null, (String) c2jg9.A00(), null, null, null, null, null, null, (String) c2jg8.A00(), null);
        ContactValuesModel contactValuesModelA00 = AbstractC100254m8.A00(contactValuesModel);
        if (AbstractC100254m8.A09(contactValuesModelA00)) {
            NHD.A02(c46145Lrz.A01.A0N, "sanitized contact values are empty in contact edit bottomsheet");
        } else {
            contactValuesModel = contactValuesModelA00;
        }
        if (!AbstractC44814L6t.A1U(c2jg9) && contactValuesModel.A0F == null) {
            AnonymousClass001.A09().post(new OAP(c479229a, c57162hE));
            AbstractC165617oR.A1Z(function1, true);
        } else if (AbstractC44814L6t.A1U(c2jg10) || contactValuesModel.A0C != null) {
            String str = contactValuesModel.A01;
            if (str == null) {
                str = "";
            }
            C03R c03rA17 = C18N.A17("given-name", str);
            String str2 = contactValuesModel.A00;
            if (str2 == null) {
                str2 = "";
            }
            C03R c03rA172 = C18N.A17("family-name", str2);
            String str3 = contactValuesModel.A07;
            if (str3 == null) {
                str3 = "";
            }
            C03R c03rA173 = C18N.A17("address-line1", str3);
            String str4 = contactValuesModel.A08;
            if (str4 == null) {
                str4 = "";
            }
            C03R c03rA174 = C18N.A17("address-line2", str4);
            String str5 = contactValuesModel.A04;
            if (str5 == null) {
                str5 = "";
            }
            C03R c03rA175 = C18N.A17("address-level2", str5);
            String str6 = contactValuesModel.A03;
            if (str6 == null) {
                str6 = "";
            }
            C03R c03rA176 = C18N.A17("address-level1", str6);
            String str7 = contactValuesModel.A0D;
            if (str7 == null) {
                str7 = "";
            }
            C03R c03rA177 = C18N.A17("postal-code", str7);
            String str8 = contactValuesModel.A0A;
            if (str8 == null) {
                str8 = "";
            }
            C03R c03rA178 = C18N.A17("country", str8);
            String str9 = contactValuesModel.A0F;
            if (str9 == null) {
                str9 = "";
            }
            C03R c03rA179 = C18N.A17("tel", str9);
            String str10 = contactValuesModel.A0C;
            Map mapA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, C18N.A17("email", str10 != null ? str10 : ""));
            String str11 = contactEntryModel.A04;
            C03R c03rA1710 = str11 != null ? C18N.A17("ent_id", str11) : null;
            String str12 = contactEntryModel.A03;
            C03R c03rA1711 = str12 != null ? C18N.A17("email_ent_id", str12) : null;
            String str13 = contactEntryModel.A07;
            C03R c03rA1712 = str13 != null ? C18N.A17("phone_ent_id", str13) : null;
            String str14 = contactEntryModel.A06;
            C03R c03rA1713 = str14 != null ? C18N.A17("mailing_address_ent_id", str14) : null;
            String str15 = contactEntryModel.A05;
            C03R c03rA1714 = str15 != null ? C18N.A17("id", str15) : null;
            String str16 = contactEntryModel.A08;
            ContactEntryModel contactEntryModelA01 = C100314mH.A01(C05A.A05(mapA0D, C05A.A08(AbstractC16250gj.A1I(c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, str16 != null ? C18N.A17("usage_frequency", str16) : null))));
            if (AbstractC48420N4i.A00(contactEntryModelA01)) {
                c46145Lrz.A03.invoke(contactEntryModelA01);
            } else {
                AnonymousClass001.A09().post(new OAR(c479229a, c57162hE3));
                AbstractC165617oR.A1Z(function13, true);
            }
        } else {
            AnonymousClass001.A09().post(new OAQ(c479229a, c57162hE2));
            AbstractC165617oR.A1Z(function12, true);
        }
        return C0Es.A00;
    }
}
