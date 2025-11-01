package p000X;

import com.facebook.payments.contactinfo.model.EmailContactInfo;
import com.facebook.payments.contactinfo.model.PhoneNumberContactInfo;
import com.facebook.payments.contactinfo.protocol.model.GetEmailContactInfoResult;
import com.facebook.payments.contactinfo.protocol.model.GetPhoneNumberContactInfoResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LxD extends AbstractC864840v {
    public static final String __redex_internal_original_name = "NoParamPaymentsNetworkOperation";

    public abstract C864740u A02();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        return A02();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        GetEmailContactInfoResult getEmailContactInfoResult;
        if (this instanceof Lx5) {
            AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(AbstractC93734aB.A0u(ECG.A0h(c867842a), "viewer"), "pay_account");
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = C0FA.A0G(abstractC38141kxA0u, "phones").iterator();
            while (it.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
                String strA0J = C0FA.A0J(abstractC38141kxA0V.A0G("id"), null);
                boolean zA1X = AbstractC44812L6r.A1X(abstractC38141kxA0V, "is_default");
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0V, "intl_number_with_plus", null);
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0V, "formatted_intl_number_with_plus", null);
                PhoneNumberContactInfo phoneNumberContactInfo = new PhoneNumberContactInfo();
                Preconditions.checkNotNull(strA0J);
                phoneNumberContactInfo.A01 = strA0J;
                phoneNumberContactInfo.A02 = strA0q;
                phoneNumberContactInfo.A00 = strA0q2;
                phoneNumberContactInfo.A03 = zA1X;
                builder.add((Object) phoneNumberContactInfo);
            }
            ImmutableList immutableListBuild = builder.build();
            GetPhoneNumberContactInfoResult getPhoneNumberContactInfoResult = new GetPhoneNumberContactInfoResult();
            getPhoneNumberContactInfoResult.A00 = immutableListBuild;
            getEmailContactInfoResult = getPhoneNumberContactInfoResult;
        } else {
            AbstractC38141kx abstractC38141kxA0u2 = AbstractC93734aB.A0u(AbstractC93734aB.A0u(c867842a.A01(), "viewer"), "pay_account");
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator it2 = C0FA.A0G(abstractC38141kxA0u2, "emails").iterator();
            while (it2.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V2 = AbstractC44810L6p.A0V(it2);
                String strA0J2 = C0FA.A0J(abstractC38141kxA0V2.A0G("id"), null);
                boolean zA1X2 = AbstractC44812L6r.A1X(abstractC38141kxA0V2, "is_default");
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0V2, "normalized_email_address", null);
                EmailContactInfo emailContactInfo = new EmailContactInfo();
                Preconditions.checkNotNull(strA0J2);
                emailContactInfo.A01 = strA0J2;
                emailContactInfo.A00 = strA0q3;
                emailContactInfo.A02 = zA1X2;
                builder2.add((Object) emailContactInfo);
            }
            ImmutableList immutableListBuild2 = builder2.build();
            GetEmailContactInfoResult getEmailContactInfoResult2 = new GetEmailContactInfoResult();
            getEmailContactInfoResult2.A00 = immutableListBuild2;
            getEmailContactInfoResult = getEmailContactInfoResult2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return getEmailContactInfoResult;
    }
}
