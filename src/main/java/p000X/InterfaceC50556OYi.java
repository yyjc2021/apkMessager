package p000X;

import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* renamed from: X.OYi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC50556OYi {
    void ADz();

    String BJz();

    TitleBarButtonSpec BK3();

    void BTB(ViewStub viewStub, FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, SimpleScreenExtraData simpleScreenExtraData);

    void Bo6(int i, int i2);

    void CaG(FbUserSession fbUserSession);

    void D2e(AbstractC48678NGv abstractC48678NGv);
}
