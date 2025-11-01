package p000X;

import android.app.job.JobParameters;
import androidx.media3.common.Timeline;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.models.ModelAssetMetadata;
import com.facebook.models.ModelMetadata;
import com.facebook.papaya.client.PapayaJNI;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaExecutionJobService;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REE implements C4LW {

    /* renamed from: $t */
    public final int f3188$t;
    public final Object A00;
    public final Object A01;

    public REE(Object obj, Object obj2, int i) {
        this.f3188$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3188$t) {
            case 0:
                QWQ qwq = (QWQ) this.A01;
                QWQ.A00(qwq.A00, qwq, (EffectItem) this.A00, false);
                break;
            case 1:
            case 2:
                MessengerPapayaExecutionJobService.A01((JobParameters) this.A01, (MessengerPapayaExecutionJobService) this.A00, th);
                break;
            case 3:
            case 4:
                InterfaceC55810Rq4 interfaceC55810Rq4 = (InterfaceC55810Rq4) this.A01;
                if (interfaceC55810Rq4 != null) {
                    interfaceC55810Rq4.C4v();
                    break;
                }
                break;
            case 5:
                C24750yX.A0G(th, 0);
                FbVoltronAndNmlModulesDownloader.A01((FbVoltronAndNmlModulesDownloader) this.A01, (InterfaceC55811Rq6) this.A00, th);
                break;
            default:
                ((AbstractC62992t9) this.A01).setException(th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ModelAssetMetadata assetMetadata;
        AbstractC62992t9 abstractC62992t9;
        Object objValueOf;
        switch (this.f3188$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                QWQ qwq = (QWQ) this.A01;
                FbUserSession fbUserSession = qwq.A00;
                EffectItem effectItem = (EffectItem) this.A00;
                if (bool == null) {
                    throw AnonymousClass001.A0O();
                }
                QWQ.A00(fbUserSession, qwq, effectItem, bool.booleanValue());
                return;
            case 1:
                final C118685iS c118685iS = (C118685iS) obj;
                MessengerPapayaExecutionJobService messengerPapayaExecutionJobService = (MessengerPapayaExecutionJobService) this.A00;
                if (c118685iS == null) {
                    MessengerPapayaExecutionJobService.A01((JobParameters) this.A01, messengerPapayaExecutionJobService, AnonymousClass001.A0P("papaya is null"));
                    return;
                }
                JobParameters jobParameters = (JobParameters) this.A01;
                synchronized (messengerPapayaExecutionJobService) {
                    int jobId = jobParameters.getJobId();
                    if (771751936 != (jobId & 771751936)) {
                        throw AnonymousClass001.A0L(String.format(Locale.ENGLISH, "0x%4x doesn't have a valid base mask!", Integer.valueOf(jobId)));
                    }
                    SeS seS = new SeS();
                    seS.A00 = jobId;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C118195hD c118195hD = new C118195hD();
                    c118195hD.A01(EnumC118205hE.A02, 1 == (jobId & 1) ? 1L : 0L);
                    c118195hD.A01(EnumC118205hE.A03, 2 == (seS.A00 & 2) ? 1L : 0L);
                    c118195hD.A01(EnumC118205hE.A0A, 4 != (seS.A00 & 4) ? 0L : 1L);
                    final PapayaRestrictions papayaRestrictionsA00 = c118195hD.A00();
                    messengerPapayaExecutionJobService.A01 = c118685iS;
                    final SettableFuture settableFuture = new SettableFuture();
                    c118685iS.A03.execute(new Runnable() { // from class: X.RTb
                        public static final String __redex_internal_original_name = "Papaya$$ExternalSyntheticLambda2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C118685iS c118685iS2 = c118685iS;
                            PapayaRestrictions papayaRestrictions = papayaRestrictionsA00;
                            SettableFuture settableFuture2 = settableFuture;
                            c118685iS2.A00.A00();
                            PapayaJNI.run(papayaRestrictions);
                            settableFuture2.set(null);
                        }
                    });
                    C1E6.A0D(new REE(jobParameters, messengerPapayaExecutionJobService, 2), settableFuture);
                }
                return;
            case 2:
                MessengerPapayaExecutionJobService.A01((JobParameters) this.A01, (MessengerPapayaExecutionJobService) this.A00, null);
                return;
            case 3:
            case 4:
            default:
                InterfaceC55810Rq4 interfaceC55810Rq4 = (InterfaceC55810Rq4) this.A01;
                if (interfaceC55810Rq4 != null) {
                    interfaceC55810Rq4.onSuccess();
                    return;
                }
                return;
            case 5:
                ModelMetadata modelMetadata = (ModelMetadata) obj;
                if (modelMetadata == null || (assetMetadata = modelMetadata.getAssetMetadata("model")) == null) {
                    FbVoltronAndNmlModulesDownloader.A01((FbVoltronAndNmlModulesDownloader) this.A01, (InterfaceC55811Rq6) this.A00, null);
                    return;
                } else {
                    ((InterfaceC55811Rq6) this.A00).C1m(assetMetadata.path);
                    return;
                }
            case 6:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                objValueOf = ((PoM) obj).A01;
                break;
            case 7:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                objValueOf = ((PoM) obj).A00;
                break;
            case 8:
                Timeline timeline = (Timeline) obj;
                boolean zA0D = timeline.A0D();
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                objValueOf = Long.valueOf(zA0D ? -9223372036854775807L : AbstractC93744aC.A0B(new C6LW(), timeline, 0).A03);
                break;
        }
        abstractC62992t9.set(objValueOf);
    }
}
