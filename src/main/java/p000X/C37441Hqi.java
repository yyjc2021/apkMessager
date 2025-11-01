package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryActivity;

/* renamed from: X.Hqi */
/* loaded from: classes8.dex */
public final class C37441Hqi extends C0X6 {
    public final /* synthetic */ MessengerPayHistoryActivity A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37441Hqi(C0X0 c0x0, MessengerPayHistoryActivity messengerPayHistoryActivity) {
        super(c0x0);
        this.A00 = messengerPayHistoryActivity;
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        int i2;
        Resources resources = this.A00.getResources();
        switch (AbstractC22354AkF.A1b()[i].intValue()) {
            case 1:
                i2 = 2132029931;
                break;
            case 2:
                i2 = 2132023834;
                break;
            default:
                i2 = 2132018562;
                break;
        }
        return resources.getString(i2);
    }

    @Override // p000X.C0X5
    public int A0D() {
        return AbstractC22354AkF.A1b().length;
    }

    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        MJ0 mj0A1A = MessengerPayHistoryActivity.A1A(i);
        EnumC46559MFm enumC46559MFm = EnumC46559MFm.PAYMENT_TRANSACTIONS;
        C45148LTc c45148LTc = new C45148LTc();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("payment_transaction_query_type", mj0A1A);
        bundleA0G.putSerializable("messenger_pay_history_mode", enumC46559MFm);
        c45148LTc.setArguments(bundleA0G);
        return c45148LTc;
    }
}
