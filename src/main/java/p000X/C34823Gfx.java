package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Gfx */
/* loaded from: classes7.dex */
public final class C34823Gfx implements C4G0 {
    public C32763Fb9 A00;
    public C2NI A01;
    public InterfaceC12750aj A02;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws ExecutionException, InterruptedException {
        SettableFuture settableFutureA0f;
        String str = c1nl.A06;
        FbUserSession fbUserSession = c1nl.A01;
        if (fbUserSession == null) {
            throw AbstractC10760Rg.A04("User Session cannot be null ", str);
        }
        try {
            if (C18M.A00(2057).equals(str)) {
                Bundle bundle = c1nl.A00;
                PhoneNumberParam phoneNumberParam = (PhoneNumberParam) bundle.getParcelable("phoneNumber");
                String string = bundle.getString("confirmationCode");
                C32763Fb9 c32763Fb9 = this.A00;
                C30652EZn c30652EZn = new C30652EZn();
                AnonymousClass497 anonymousClass497 = c32763Fb9.A00;
                C0CO.A02(anonymousClass497.Awz());
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, anonymousClass497.Awz().A17, "account_id");
                C06T.A00(c06tA0Q, c32763Fb9.A01.A03(), "device_id");
                C06T.A00(c06tA0Q, phoneNumberParam.A02, "phone_number");
                C06T.A00(c06tA0Q, string, "code");
                GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30652EZn).A00, "input");
                C99824lL c99824lL = new C99824lL(c30652EZn);
                c32763Fb9.A02.get();
                ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), c99824lL, 252356926025912L);
                settableFutureA0f = C18N.A0f();
                C1E6.A0E(new EGA(27, fbUserSession, settableFutureA0f, c32763Fb9), listenableFutureA0p, c32763Fb9.A04);
            } else {
                if (!C18M.A00(554).equals(str)) {
                    throw AbstractC10760Rg.A04("Invalid operation type ", str);
                }
                Bundle bundle2 = c1nl.A00;
                PhoneNumberParam phoneNumberParam2 = (PhoneNumberParam) bundle2.getParcelable("phoneNumber");
                String string2 = bundle2.getString("confirmationCode");
                C32763Fb9 c32763Fb92 = this.A00;
                C30651EZm c30651EZm = new C30651EZm();
                AnonymousClass497 anonymousClass4972 = c32763Fb92.A00;
                C0CO.A02(anonymousClass4972.Awz());
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, anonymousClass4972.Awz().A17, "account_id");
                C06T.A00(c06tA0Q2, c32763Fb92.A01.A03(), "device_id");
                C06T.A00(c06tA0Q2, phoneNumberParam2.A02, "phone_number");
                C06T.A00(c06tA0Q2, string2, "code");
                GraphQlQueryParamSet.A00(c06tA0Q2, ((C84783ws) c30651EZm).A00, "input");
                C99824lL c99824lL2 = new C99824lL(c30651EZm);
                c32763Fb92.A02.get();
                ListenableFuture listenableFutureA0p2 = ECI.A0p(C1O9.A02(fbUserSession), c99824lL2, 252356926025912L);
                settableFutureA0f = C18N.A0f();
                C1E6.A0E(new EGA(28, fbUserSession, settableFutureA0f, c32763Fb92), listenableFutureA0p2, c32763Fb92.A04);
            }
            settableFutureA0f.get();
            User user = (User) this.A02.get();
            if (user != null) {
                this.A01.A00(user.A0n);
            }
            return OperationResult.A00;
        } catch (ExecutionException e) {
            return new OperationResult(e.getCause());
        }
    }
}
