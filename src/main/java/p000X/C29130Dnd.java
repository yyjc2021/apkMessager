package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dnd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29130Dnd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1499$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29130Dnd(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, String str, int i) {
        super(0);
        this.f1499$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A07 = str;
        this.A03 = obj4;
        this.A06 = obj5;
        this.A05 = obj6;
        this.A04 = obj7;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f1499$t != 0) {
            C28436DaV c28436DaV = (C28436DaV) this.A06;
            Context context = (Context) this.A00;
            LifecycleCoroutineScope lifecycleCoroutineScope = (LifecycleCoroutineScope) this.A02;
            C0X0 c0x0 = (C0X0) this.A01;
            ThreadKey threadKey = (ThreadKey) this.A05;
            String str = this.A07;
            AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) this.A04;
            PhD phD = aiBotGetInfoModel.A01;
            if (phD != null) {
                FbUserSession fbUserSession = c28436DaV.A03;
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                String str2 = aiBotGetInfoModel.A06;
                String str3 = aiBotGetInfoModel.A04;
                Integer num = aiBotGetInfoModel.A02;
                String string = PiB.A0B.toString();
                C40351JAu c40351JAu = null;
                String strName = phD.name();
                EnumC52252Pix enumC52252PixA00 = AbstractC53952Qjk.A00(aiBotGetInfoModel.A00);
                EnumC84823wx enumC84823wx = null;
                OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, num, str2, null, null, str3, null, string, null, null, null, null, null, null, null, strName, enumC52252PixA00 != null ? enumC52252PixA00.name() : null, null, null);
                Integer num2 = C0RG.A00;
                JZW jzw = new JZW(C0RG.A01, num2, C18N.A1X(C1CO.A08(), threadKey.A15() ? 36323766786216583L : 36323766786151046L), C18N.A1X(C1CO.A08(), 36323766786282120L), true, C18N.A1X(C1CO.A08(), 36323766786478731L));
                String strValueOf = String.valueOf(c28436DaV.A06.A02(threadKey));
                String strA0e = C18O.A0e();
                J9H j9h = new J9H();
                j9h.A01 = strValueOf;
                j9h.A00 = strA0e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C18N.A1X(C1CO.A08(), 2342166776000238220L)) {
                    enumC84823wx = EnumC84823wx.A03;
                }
                AbstractC40551JIs.A00(context, c0x0, lifecycleCoroutineScope, fbUserSession, threadKey, onThreadOpenSendMessageParamsMetadata, new C40953JZi(enumC84823wx, j9h, c40351JAu, jzw, num2, str, strName, 24));
            }
        } else {
            Context context2 = (Context) this.A00;
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
            ImagineSource imagineSourceA00 = AbstractC40477JFw.A00((CKZ) this.A01);
            String str4 = this.A07;
            if (str4 == null) {
                str4 = "";
            }
            EnumC77263iL enumC77263iL = (EnumC77263iL) this.A03;
            C22367AkT c22367AkT = (C22367AkT) this.A06;
            C22367AkT.A00(c22367AkT);
            boolean zA0R = C34781ei.A0R();
            ThreadKey threadKey2 = (ThreadKey) this.A05;
            String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
            C22367AkT.A00(c22367AkT);
            boolean zA0S = C34781ei.A0S();
            String strA0e2 = C18O.A0e();
            ImagineCanvasParams imagineCanvasParams = new ImagineCanvasParams(enumC77263iL, ImageAspectRatio.A03, imagineSourceA00, null, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iL, strA0e2, str4, null, null, null, null, null, null, null), null, null, null, strA0e2, str4, null, strA0g, null, null, null, null, null, zA0R, false, false, true, false, false, false, false, zA0S, false, false, false, false);
            C24750yX.A0G(anonymousClass473, 0);
            KO1 ko1 = new KO1(anonymousClass473);
            Object obj = this.A04;
            E3N e3n = E3N.A00;
            C18O.A1M(context2, 0, obj);
            C24750yX.A0G(e3n, 6);
            ImagineCanvasParams imagineCanvasParamsA00 = AbstractC42014Jtp.A00(imagineCanvasParams);
            C43991Kom c43991Kom = new C43991Kom(obj, 14);
            C43991Kom c43991Kom2 = new C43991Kom(null, 15);
            C43749KkX c43749KkX = new C43749KkX(e3n, 21);
            if (imagineCanvasParamsA00.A00 == EnumC77263iL.A01) {
                AbstractC41947JsH.A02(context2, anonymousClass473, imagineCanvasParamsA00, ko1, c43749KkX, c43991Kom, c43991Kom2);
            } else {
                AbstractC41947JsH.A03(context2, anonymousClass473, imagineCanvasParamsA00, new HVK(6, context2, anonymousClass473, imagineCanvasParamsA00, ko1, c43991Kom, c43991Kom2, c43749KkX));
            }
        }
        return C0Es.A00;
    }
}
