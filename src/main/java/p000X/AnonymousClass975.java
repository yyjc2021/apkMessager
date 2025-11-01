package p000X;

import android.content.res.Resources;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R;

/* renamed from: X.975 */
/* loaded from: classes5.dex */
public final class AnonymousClass975 {
    public final C273418w A00 = C273518x.A00(32874);
    public final C273418w A01 = AbstractC165607oQ.A0N();

    public final String A00(C181488gO c181488gO) throws Resources.NotFoundException {
        String strA0l;
        Message message = c181488gO.A03;
        if (!c181488gO.A0a) {
            String str = c181488gO.A0Q;
            if (str == null) {
                str = "";
            }
            if (message.A09 != null) {
                strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(this.A01), str, 2132035529);
            } else {
                C0M4 c0m4 = this.A00.A00;
                if (((C82893st) c0m4.get()).A03(message)) {
                    strA0l = AbstractC93744aC.A06(this.A01).getQuantityString(R.plurals._name_removed__res_0x7f120153, message.A10.size(), str);
                } else {
                    boolean zA04 = ((C82893st) c0m4.get()).A04(message);
                    Resources resourcesA06 = AbstractC93744aC.A06(this.A01);
                    strA0l = zA04 ? AbstractC93744aC.A0l(resourcesA06, str, 2132035531) : AbstractC93744aC.A0l(resourcesA06, str, 2132035530);
                }
            }
        } else if (message.A09 != null) {
            strA0l = AbstractC93744aC.A06(this.A01).getString(2132035525);
        } else {
            C0M4 c0m42 = this.A00.A00;
            if (((C82893st) c0m42.get()).A03(message)) {
                strA0l = AbstractC93744aC.A06(this.A01).getQuantityString(R.plurals._name_removed__res_0x7f120152, message.A10.size());
            } else {
                boolean zA042 = ((C82893st) c0m42.get()).A04(message);
                Resources resourcesA062 = AbstractC93744aC.A06(this.A01);
                strA0l = zA042 ? resourcesA062.getString(2132035527) : resourcesA062.getString(2132035526);
            }
        }
        C24750yX.A0C(strA0l);
        return strA0l;
    }
}
