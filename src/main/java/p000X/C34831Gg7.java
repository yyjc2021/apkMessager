package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import java.util.ArrayList;

/* renamed from: X.Gg7 */
/* loaded from: classes7.dex */
public final class C34831Gg7 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "QuickInviteServiceHandler";
    public Context A00;
    public C5RA A01;
    public C34914GhT A02;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        try {
            if (C18M.A00(2043).equals(str)) {
                this.A01.A01(this.A02, c1nl.A00.getParcelable("sendInviteMethodParams"));
            } else {
                if (!C18M.A00(2042).equals(str)) {
                    throw AbstractC10760Rg.A04("Unknown operation type ", str);
                }
                ArrayList parcelableArrayList = c1nl.A00.getParcelableArrayList("sendBatchInviteParams");
                C43O c43o = new C43O(this.A01.A00);
                for (int i = 0; i < parcelableArrayList.size(); i++) {
                    c43o.A02(new C43S(TriState.UNSET, this.A02, parcelableArrayList.get(i), null, AbstractC10760Rg.A0V("batch-invite-", i)));
                }
                c43o.A01(AbstractC93744aC.A0C(this), "batchInvite");
                for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                    Throwable th = (Throwable) c43o.A05.get(AbstractC10760Rg.A0V("batch-invite-", i2));
                    if (th != null) {
                        return new OperationResult(th);
                    }
                }
            }
            return OperationResult.A00;
        } catch (Exception e) {
            return new OperationResult(e);
        }
    }
}
