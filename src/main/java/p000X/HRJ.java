package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public interface HRJ {
    void A5R(InterfaceC36291HMr interfaceC36291HMr);

    boolean BXM();

    void D9m(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str, String str2, String str3);

    void D9n(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str);

    void D9o(C0X0 c0x0, ThreadKey threadKey, Long l);

    void D9p(C0X0 c0x0, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, MigColorScheme migColorScheme, UserKey userKey, EnumC113315Th enumC113315Th, String str);

    void D9q(C0X0 c0x0, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, ThreadKey threadKey, String str, String str2, String str3);

    void D9r(C0X0 c0x0, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, UserKey userKey, EnumC113315Th enumC113315Th, String str);

    void D9s(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC113315Th enumC113315Th);

    void D9t(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, EnumC113315Th enumC113315Th);

    void D9u(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str);

    void D9v(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str);

    void D9w(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str);

    void D9x(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, String str);

    void D9y(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, String str);

    void D9z(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary);

    void DA0(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th);

    void DA1(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, Message message, ThreadSummary threadSummary, EnumC113315Th enumC113315Th);
}
