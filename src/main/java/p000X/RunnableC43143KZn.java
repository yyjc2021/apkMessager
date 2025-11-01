package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KZn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43143KZn implements Runnable {
    public static final String __redex_internal_original_name = "AiBotLauncherImpl$launchImagineEditCanvas$resultListener$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MediaResource A01;
    public final /* synthetic */ CKZ A02;
    public final /* synthetic */ C148386vv A03;
    public final /* synthetic */ C40353JAw A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Function2 A06;

    public RunnableC43143KZn(Context context, MediaResource mediaResource, CKZ ckz, C148386vv c148386vv, C40353JAw c40353JAw, String str, Function2 function2) {
        this.A03 = c148386vv;
        this.A00 = context;
        this.A01 = mediaResource;
        this.A04 = c40353JAw;
        this.A02 = ckz;
        this.A06 = function2;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = new C148406vx(this.A00).A01(this.A01).A0G;
        C5VS c5vs = new C5VS();
        c5vs.A03(uri);
        c5vs.A02();
        C40353JAw c40353JAw = this.A04;
        c5vs.A0i = c40353JAw.A07;
        c5vs.A0j = c40353JAw.A04;
        AbstractC36440HSv.A18(c5vs);
        InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA00 = JDN.A00(AbstractC40477JFw.A00(this.A02));
        c5vs.A0t = msgrGenAiImagineIntentFeatureA00 != null ? msgrGenAiImagineIntentFeatureA00.value : null;
        this.A06.invoke(AbstractC93734aB.A0p(c5vs), this.A05);
    }
}
