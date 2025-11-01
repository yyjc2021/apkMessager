package p000X;

import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.payments.p2p.model.PaymentCard;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nac, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48767Nac implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ PaymentMethodsMessengerPayPreferences A00;
    public final /* synthetic */ PaymentCard A01;
    public final /* synthetic */ boolean A02;

    public C48767Nac(PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences, PaymentCard paymentCard, boolean z) {
        this.A00 = paymentMethodsMessengerPayPreferences;
        this.A02 = z;
        this.A01 = paymentCard;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = this.A00;
        C44993LIe c44993LIe = (C44993LIe) preference;
        boolean z = this.A02;
        PaymentCard paymentCard = this.A01;
        ImmutableList immutableList = paymentMethodsMessengerPayPreferences.A09;
        paymentMethodsMessengerPayPreferences.A06.A00(c44993LIe);
        C49734Nvs c49734Nvs = new C49734Nvs(paymentMethodsMessengerPayPreferences, c44993LIe.A00(), z);
        ImmutableList.m410of();
        MH2 mh2 = MH2.VERIFY;
        LBG lbg = LBG.A0P;
        C180158da c180158da = paymentMethodsMessengerPayPreferences.A05;
        AnonymousClass066.A00(c180158da);
        C48184MvV c48184MvV = new C48184MvV(null, c180158da.A00(), lbg, paymentCard, mh2, immutableList, null, false);
        C48388N2b c48388N2b = paymentMethodsMessengerPayPreferences.A07;
        FbUserSession fbUserSession = paymentMethodsMessengerPayPreferences.A01;
        AnonymousClass066.A00(fbUserSession);
        c48388N2b.A02(fbUserSession, c49734Nvs, c48184MvV);
        return true;
    }
}
