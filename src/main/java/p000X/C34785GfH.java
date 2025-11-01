package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfH */
/* loaded from: classes7.dex */
public final class C34785GfH implements InterfaceC162087iA {
    public final ZeroCmsUtil A00 = (ZeroCmsUtil) C272118f.A01(49602);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        String str;
        String str2;
        Boolean boolA0g = C18N.A0g();
        FbUserSession fbUserSessionA00 = c51k.A00();
        try {
            if (c51k.A01()) {
                C1FZ.A00(this.A00.A02(fbUserSessionA00, true));
                boolA0g = true;
            }
        } catch (CancellationException e) {
            e = e;
            str = "ZeroCmsConditionalWorker";
            str2 = "CancellationException";
            C18960nH.A0H(str, str2, e);
            return boolA0g.booleanValue();
        } catch (ExecutionException e2) {
            e = e2;
            str = "ZeroCmsConditionalWorker";
            str2 = "ExecutionException";
            C18960nH.A0H(str, str2, e);
            return boolA0g.booleanValue();
        } catch (Exception e3) {
            e = e3;
            str = "ZeroCmsConditionalWorker";
            str2 = "Error";
            C18960nH.A0H(str, str2, e);
            return boolA0g.booleanValue();
        }
        return boolA0g.booleanValue();
    }
}
