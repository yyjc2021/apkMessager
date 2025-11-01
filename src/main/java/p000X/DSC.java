package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;

/* loaded from: classes6.dex */
public final class DSC implements S2B {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C179318bq A04;
    public final /* synthetic */ C181488gO A05;
    public final /* synthetic */ String A06;

    public DSC(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, C179318bq c179318bq, C181488gO c181488gO, String str) {
        this.A03 = threadKey;
        this.A06 = str;
        this.A04 = c179318bq;
        this.A01 = fbUserSession;
        this.A05 = c181488gO;
        this.A02 = c41681s6;
        this.A00 = c0x0;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        String str;
        ThreadKey threadKey;
        ThreadKey threadKey2 = this.A03;
        if (threadKey2 == null || (str = this.A06) == null) {
            return;
        }
        C179318bq c179318bq = this.A04;
        C181488gO c181488gO = this.A05;
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
            C22470AmA.A01(EnumC26024CNy.MUSTACHE_NUX, EnumC26018CNs.MUSTACHE_NUX, threadKey, AbstractC22357AkI.A0Y(((A28) C273418w.A0D(c179318bq.A03)).A04), "click", "none");
        }
        C27647CzI c27647CzI = (C27647CzI) C273418w.A0D(c179318bq.A01);
        Context contextA00 = C41681s6.A00(this.A02);
        List list = c181488gO.A0R;
        C24750yX.A0B(list);
        ImageAttachmentDataList imageAttachmentDataList = new ImageAttachmentDataList(list);
        C0X0 c0x0 = this.A00;
        c27647CzI.A01(contextA00, imageAttachmentDataList, c0x0, threadKey2, "MUSTACHE_NUX", new C36193HIv(c181488gO, c0x0, threadKey2, c179318bq, str, 3), C29474DtD.A00);
    }
}
