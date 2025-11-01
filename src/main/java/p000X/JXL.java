package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;

/* loaded from: classes8.dex */
public final class JXL {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ LifecycleCoroutineScope A02;
    public final /* synthetic */ Pio A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ C113225St A06;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata A07;
    public final /* synthetic */ C40953JZi A08;
    public final /* synthetic */ C40933JYn A09;
    public final /* synthetic */ String A0A;

    public JXL(Context context, C0X0 c0x0, LifecycleCoroutineScope lifecycleCoroutineScope, Pio pio, FbUserSession fbUserSession, ThreadKey threadKey, C113225St c113225St, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, C40953JZi c40953JZi, C40933JYn c40933JYn, String str) {
        this.A00 = context;
        this.A04 = fbUserSession;
        this.A01 = c0x0;
        this.A05 = threadKey;
        this.A0A = str;
        this.A06 = c113225St;
        this.A08 = c40953JZi;
        this.A02 = lifecycleCoroutineScope;
        this.A07 = onThreadOpenSendMessageParamsMetadata;
        this.A03 = pio;
        this.A09 = c40933JYn;
    }

    public final void A00(J0o j0o) {
        if (!(j0o instanceof C39438Ip2)) {
            if (j0o instanceof C39437Ip1) {
                C113225St c113225St = this.A06;
                ThreadKey threadKey = this.A05;
                C113225St.A00(EnumC52252Pix.RESPONSE_CARD, this.A03, null, EnumC40070Izk.A0B, EnumC26019CNt.BOTTOM_SHEET, null, threadKey, c113225St, null);
                return;
            }
            return;
        }
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        ThreadKey threadKey2 = this.A05;
        C40953JZi c40953JZi = this.A08;
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = this.A07;
        this.A06.A03(EnumC52252Pix.RESPONSE_CARD, AbstractC53952Qjk.A03(c40953JZi.A07), EnumC26019CNt.MESSAGE, threadKey2);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A0E(context, c0x0, onThreadOpenSendMessageParamsMetadata, EnumC28021Bz.A2R.toString(), true);
        }
    }
}
