package p000X;

import android.text.TextUtils;
import android.widget.Filter;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Hmg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37294Hmg extends Filter {
    public final /* synthetic */ C37274HmF A00;

    public C37294Hmg(C37274HmF c37274HmF) {
        this.A00 = c37274HmF;
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        ArrayList arrayListA0t;
        String lowerCaseLocaleSafe = StringLocaleUtil.toLowerCaseLocaleSafe(charSequence.toString().trim());
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (TextUtils.isEmpty(lowerCaseLocaleSafe)) {
            arrayListA0t = this.A00.A00.A04;
            if (arrayListA0t != null) {
            }
            return filterResults;
        }
        arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayList = this.A00.A00.A04;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SendPaymentBankDetails sendPaymentBankDetails = (SendPaymentBankDetails) it.next();
                if (StringLocaleUtil.toLowerCaseLocaleSafe(sendPaymentBankDetails.A05).startsWith(lowerCaseLocaleSafe)) {
                    arrayListA0t.add(sendPaymentBankDetails);
                }
            }
        }
        filterResults.count = arrayListA0t.size();
        filterResults.values = arrayListA0t;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        C37274HmF c37274HmF = this.A00;
        c37274HmF.clear();
        Object obj = filterResults.values;
        if (obj != null) {
            c37274HmF.A00.A05 = AnonymousClass001.A0v((ArrayList) obj);
            c37274HmF.addAll((ArrayList) filterResults.values);
        }
    }
}
