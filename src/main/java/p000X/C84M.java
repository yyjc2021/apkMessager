package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84M implements InterfaceC22350AkB {
    public static final Set A02;
    public final FbUserSession A00;
    public final ThreadKey A01;

    static {
        Set setSingleton = Collections.singleton("MARKETPLACE_XMA_CALL_FUNCTION");
        C24750yX.A0C(setSingleton);
        A02 = setSingleton;
    }

    @NeverInline
    public C84M(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Long l;
        int iA08;
        C24750yX.A0G(c130906Du, 2);
        if (A02.contains(c130906Du.A06) && (l = c130906Du.A05) != null) {
            long jLongValue = l.longValue();
            Uri uri = c130906Du.A00;
            if (uri != null) {
                try {
                    String path = uri.getPath();
                    if (path != null) {
                        if (C24750yX.A0W("/", 1, path)) {
                            path = AbstractC93734aB.A18(path, 1);
                        }
                        if (AbstractC18130li.A0V(path, "cta_type=", false) && (iA08 = AbstractC18130li.A08(path, "cta_type=", 0, false)) != -1) {
                            String strA18 = AbstractC93734aB.A18(path, iA08 + 9);
                            int iA082 = AbstractC18130li.A08(strA18, "&", 0, false);
                            if (iA082 != -1) {
                                strA18 = C24750yX.A05(strA18, 0, iA082);
                            }
                            if (strA18.length() > 0) {
                                C9Sz c9Sz = new C9Sz((C4GJ) AbstractC29061Hl.A06(this.A00, 16585));
                                long jA0w = this.A01.A0w();
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9Sz, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59005Tgc(c9Sz, mailboxFutureImplA04, strA18, jA0w, jLongValue), false);
                                return true;
                            }
                        }
                    }
                } catch (URISyntaxException unused) {
                }
            }
        }
        return false;
    }
}
