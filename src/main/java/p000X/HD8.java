package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class HD8 implements Runnable {
    public static final String __redex_internal_original_name = "MessagesSyncConnectionHandler$1";
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C5RR A01;

    public HD8(CallerContext callerContext, C5RR c5rr) {
        this.A01 = c5rr;
        this.A00 = callerContext;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            C34680GdY c34680GdY = (C34680GdY) this.A01.A09.get();
            CallerContext callerContext = this.A00;
            ((C1XE) c34680GdY.A09.get()).A04(C28Q.A08, "fetchThreadList - Message Requests");
            EnumC28201Db enumC28201Db = EnumC28201Db.A02;
            int iA08 = C18N.A08(C1CO.A08(), 36595213011192474L);
            FetchThreadListResult fetchThreadListResultA08 = ((C34443GSd) c34680GdY.A0D.get()).A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0V, enumC28201Db, null, null, C0RG.A00, null, iA08, 0));
            H97 h97Ben = ((InterfaceC36387HQm) c34680GdY.A0F.get()).Ben(callerContext);
            try {
                ECJ.A0H(c34680GdY.A08).A0T(fetchThreadListResultA08);
                ECF.A0g(c34680GdY.A03).A08(fetchThreadListResultA08);
                h97Ben.close();
            } finally {
            }
        } catch (Exception e) {
            C18960nH.A0I("MessagesSyncConnectionHandler", "doInitialPendingMessageRequestsFetch", e);
            this.A01.A03.DBI("messages_sync_message_requests_fetch_error", "Message requests fetch failed");
        }
    }
}
