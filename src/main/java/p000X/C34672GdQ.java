package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.messages.Message;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.GdQ */
/* loaded from: classes7.dex */
public final class C34672GdQ implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A06(C34672GdQ.class);
    public static final String __redex_internal_original_name = "MsysAdvancedCryptoStickerForwardHelper";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ExecutorService A05;

    /* JADX WARN: Removed duplicated region for block: B:49:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, InterfaceC113135Si interfaceC113135Si, Message message, C34672GdQ c34672GdQ, Long l, String str, String str2, List list) {
        int i;
        int i2;
        int i3;
        int i4;
        C24750yX.A0G(message, 0);
        if (list == null || list.isEmpty()) {
            return;
        }
        String str3 = message.A1w;
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -1162952775:
                    i2 = 229;
                    if (str3.equals(AbstractC93724aA.A00(i2))) {
                        i4 = 2;
                        C5QF c5qfA0k = ECF.A0k(message);
                        C5QF.A00(c5qfA0k, "\u1f44d");
                        ((C30276EGe) AbstractC93754aD.A0m(c34672GdQ.A00, fbUserSession, 100916)).A02(interfaceC113135Si, AbstractC93734aB.A0g(c5qfA0k), str, list, i4, false);
                        break;
                    }
                    break;
                case -445981795:
                    i = 556;
                    if (str3.equals(AbstractC93724aA.A00(i))) {
                        i4 = 3;
                        C5QF c5qfA0k2 = ECF.A0k(message);
                        C5QF.A00(c5qfA0k2, "\u1f44d");
                        ((C30276EGe) AbstractC93754aD.A0m(c34672GdQ.A00, fbUserSession, 100916)).A02(interfaceC113135Si, AbstractC93734aB.A0g(c5qfA0k2), str, list, i4, false);
                        break;
                    }
                    break;
                case -164844909:
                    i3 = 19;
                    if (str3.equals(AbstractC93724aA.A00(i3))) {
                        i4 = 1;
                        C5QF c5qfA0k22 = ECF.A0k(message);
                        C5QF.A00(c5qfA0k22, "\u1f44d");
                        ((C30276EGe) AbstractC93754aD.A0m(c34672GdQ.A00, fbUserSession, 100916)).A02(interfaceC113135Si, AbstractC93734aB.A0g(c5qfA0k22), str, list, i4, false);
                        break;
                    }
                    break;
                case 174603616:
                    i3 = 558;
                    if (str3.equals(AbstractC93724aA.A00(i3))) {
                    }
                    break;
                case 1496578780:
                    i2 = 557;
                    if (str3.equals(AbstractC93724aA.A00(i2))) {
                    }
                    break;
                case 1513321265:
                    i = 230;
                    if (str3.equals(AbstractC93724aA.A00(i))) {
                    }
                    break;
            }
            return;
        }
        c34672GdQ.A05.execute(new HFK(fbUserSession, interfaceC113135Si, message, c34672GdQ, l, str2, str));
    }
}
