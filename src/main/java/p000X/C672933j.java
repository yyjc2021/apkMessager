package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import java.util.Set;

/* renamed from: X.33j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672933j extends AbstractC71723Rh {
    public static final Set A08 = C18N.A0y(AbstractC16250gj.A1H(EnumC28011By.A09, EnumC28011By.A0E, EnumC28011By.A0N, EnumC28011By.A0W));
    public Context A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C273418w A03;
    public C273418w A04;
    public EnumC28011By A05;
    public C4CP A06;
    public C1289265n A07;

    @Override // p000X.InterfaceC88804Cb
    public void Cg9(C29B c29b, ThreadViewParams threadViewParams) throws ClassNotFoundException {
        C189508wH c189508wH;
        InboxTrackableItem inboxTrackableItemAxD;
        C24750yX.A0G(threadViewParams, 0);
        if (!threadViewParams.A0k) {
            int i = (c29b == null || (inboxTrackableItemAxD = c29b.AxD()) == null) ? -1 : inboxTrackableItemAxD.A01;
            FbUserSession fbUserSession = this.A01;
            C21O c21o = (C21O) AbstractC29061Hl.A06(fbUserSession, 66002);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(this.A04);
            ThreadKey threadKey = threadViewParams.A08;
            c21o.A00(threadKey);
            EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
            String strName = enumC28021Bz.name();
            messagingPerformanceLogger.A0U(fbUserSession, threadKey, strName, c29b != null ? c29b.A03() : null, i);
            if (!threadKey.A15() && !enumC28021Bz.equals(EnumC28021Bz.A1o)) {
                if (!((C41201r9) C272118f.A01(100097)).A07(threadKey)) {
                    Context context = this.A00;
                    C25W.A00(fbUserSession, context);
                    C80113nm c80113nmA00 = AbstractC79973nY.A00();
                    ShowThread showThread = new ShowThread(threadViewParams, null, null, null, C18O.A03(threadKey), (c80113nmA00 == null || (c189508wH = (C189508wH) ((C80023nd) c80113nmA00.getState()).A00(C189508wH.class)) == null) ? false : c189508wH.A02);
                    C140056gy c140056gyA00 = AbstractC141026ih.A00();
                    c140056gyA00.A00 = context;
                    c140056gyA00.A0C = threadKey.A06.toString();
                    c140056gyA00.A09 = strName;
                    c140056gyA00.A0B = c29b != null ? c29b.A03() : null;
                    c140056gyA00.A05 = Integer.valueOf(i);
                    c140056gyA00.A06 = Long.valueOf(threadViewParams.A04);
                    C25W.A01(c140056gyA00, showThread);
                }
            }
        }
        C4CP c4cp = this.A06;
        if (c4cp != null && A08.contains(this.A05)) {
            c4cp.Cg8(threadViewParams);
            return;
        }
        EnumC28011By enumC28011By = this.A05;
        if (enumC28011By == EnumC28011By.A0V || enumC28011By == EnumC28011By.A0T) {
            ((C27540Cww) C273418w.A0D(this.A03)).A00(this.A01, this.A02, enumC28011By, threadViewParams.A08, c29b != null ? c29b.A01 : null);
            return;
        }
        C1289265n c1289265n = this.A07;
        ThreadKey threadKey2 = threadViewParams.A08;
        String strName2 = enumC28011By.name();
        C24750yX.A0G(threadKey2, 0);
        C24750yX.A0G(strName2, 1);
        C1289265n.A03(threadKey2, null, null, c1289265n, strName2, true);
    }
}
