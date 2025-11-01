package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dnb */
/* loaded from: classes6.dex */
public final class C29128Dnb extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1498$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29128Dnb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, int i) {
        super(0);
        this.f1498$t = i;
        this.A05 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A06 = str;
        this.A04 = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f1498$t != 0) {
            C168477uI.A00((View) this.A03, (FbUserSession) this.A00, (ThreadKey) this.A02, (C125125um) this.A01, ((C168487uJ) this.A05).A00, this.A06);
        } else {
            C78P c78p = (C78P) this.A05;
            Context context = (Context) this.A00;
            Fragment fragment = (Fragment) this.A01;
            C0X0 c0x0 = (C0X0) this.A02;
            String str = this.A06;
            AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) this.A04;
            PhD phD = aiBotGetInfoModel.A01;
            if (phD != null) {
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment);
                FbUserSession fbUserSession = c78p.A00;
                ThreadKey threadKey = c78p.A01;
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                String str2 = aiBotGetInfoModel.A06;
                String str3 = aiBotGetInfoModel.A04;
                Integer num = aiBotGetInfoModel.A02;
                String string = PiB.A0B.toString();
                String strName = phD.name();
                EnumC52252Pix enumC52252PixA00 = AbstractC53952Qjk.A00(aiBotGetInfoModel.A00);
                EnumC84823wx enumC84823wx = null;
                OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, num, str2, null, null, str3, null, string, null, null, null, null, null, null, null, strName, enumC52252PixA00 != null ? enumC52252PixA00.name() : null, null, null);
                Integer num2 = C0RG.A00;
                JZW jzw = new JZW(C0RG.A01, num2, C18N.A1X(C1CO.A08(), threadKey.A15() ? 36323766786216583L : 36323766786151046L), C18N.A1X(C1CO.A08(), 36323766786282120L), true, C18N.A1X(C1CO.A08(), 36323766786478731L));
                String strValueOf = String.valueOf(c78p.A02.A02(threadKey));
                String strA0e = C18O.A0e();
                J9H j9h = new J9H();
                j9h.A01 = strValueOf;
                j9h.A00 = strA0e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C18N.A1X(C1CO.A08(), 2342166776000238220L)) {
                    enumC84823wx = EnumC84823wx.A03;
                }
                AbstractC40551JIs.A00(context, c0x0, lifecycleScope, fbUserSession, threadKey, onThreadOpenSendMessageParamsMetadata, new C40953JZi(enumC84823wx, j9h, null, jzw, num2, str, strName, 24));
            }
        }
        return C0Es.A00;
    }
}
