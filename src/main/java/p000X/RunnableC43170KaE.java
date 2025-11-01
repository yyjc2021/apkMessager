package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.meta.metaai.imagine.model.ImagineSource;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KaE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43170KaE implements Runnable {
    public static final String __redex_internal_original_name = "AiBotLauncherImpl$launchImagineCreateBottomSheet$launchImagine$1$1$onSuccess$3";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MediaResource A01;
    public final /* synthetic */ C148386vv A02;
    public final /* synthetic */ C40969JZy A03;
    public final /* synthetic */ ImagineSource A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Function1 A07;
    public final /* synthetic */ boolean A08;

    public RunnableC43170KaE(Context context, MediaResource mediaResource, C148386vv c148386vv, C40969JZy c40969JZy, ImagineSource imagineSource, String str, String str2, Function1 function1, boolean z) {
        this.A02 = c148386vv;
        this.A00 = context;
        this.A01 = mediaResource;
        this.A07 = function1;
        this.A08 = z;
        this.A05 = str;
        this.A03 = c40969JZy;
        this.A04 = imagineSource;
        this.A06 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = new C148406vx(this.A00).A01(this.A01).A0G;
        Function1 function1 = this.A07;
        C5VS c5vs = new C5VS();
        c5vs.A03(uri);
        c5vs.A0R = this.A08 ? C5VO.A0I : C5VO.A0G;
        AbstractC36440HSv.A18(c5vs);
        c5vs.A0u = this.A05;
        C40969JZy c40969JZy = this.A03;
        c5vs.A0i = c40969JZy.A08;
        InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA00 = JDN.A00(this.A04);
        c5vs.A0t = msgrGenAiImagineIntentFeatureA00 != null ? msgrGenAiImagineIntentFeatureA00.value : null;
        c5vs.A00 = c40969JZy.A00;
        c5vs.A04 = c40969JZy.A01;
        c5vs.A0x = this.A06;
        function1.invoke(AbstractC93734aB.A0p(c5vs));
    }
}
