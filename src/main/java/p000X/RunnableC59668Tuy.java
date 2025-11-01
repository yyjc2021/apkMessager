package p000X;

import android.app.job.JobParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaExecutionJobService;

/* renamed from: X.Tuy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59668Tuy implements Runnable {
    public static final String __redex_internal_original_name = "PapayaJobService$1";
    public final /* synthetic */ JobParameters A00;
    public final /* synthetic */ MessengerPapayaExecutionJobService A01;

    public RunnableC59668Tuy(JobParameters jobParameters, MessengerPapayaExecutionJobService messengerPapayaExecutionJobService) {
        this.A01 = messengerPapayaExecutionJobService;
        this.A00 = jobParameters;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessengerPapayaExecutionJobService messengerPapayaExecutionJobService = this.A01;
        JobParameters jobParameters = this.A00;
        synchronized (messengerPapayaExecutionJobService) {
            InterfaceC60147UAr interfaceC60147UAr = messengerPapayaExecutionJobService.A02;
            if (interfaceC60147UAr != null) {
                interfaceC60147UAr.onStart();
            }
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(messengerPapayaExecutionJobService);
            Object objA04 = C1C7.A04(fbUserSessionA0N, 49718);
            ((C118115h4) C1C7.A04(fbUserSessionA0N, 49717)).A01();
            C1E6.A0D(new REE(jobParameters, messengerPapayaExecutionJobService, 1), C1E6.A09(objA04));
        }
    }
}
