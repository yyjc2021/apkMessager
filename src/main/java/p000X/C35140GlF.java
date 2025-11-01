package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GlF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35140GlF implements InterfaceC36348HOz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadSummary A04;

    public C35140GlF(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A03 = threadKey;
        this.A04 = threadSummary;
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPV() {
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        ThreadKey threadKey = this.A03;
        ThreadSummary threadSummary = this.A04;
        EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
        C272118f.A01(67424);
        ((C32958Fg0) C273318u.A05(context, 100072)).A01(ECL.A03(c0x0, c0x0), fbUserSession, threadKey, threadSummary, enumC113315Th);
    }

    @Override // p000X.InterfaceC36348HOz
    public void CPW() {
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        ThreadKey threadKey = this.A03;
        ThreadSummary threadSummary = this.A04;
        EnumC113315Th enumC113315Th = EnumC113315Th.A0A;
        C272118f.A01(67424);
        ((C32958Fg0) C273318u.A05(context, 100072)).A01(ECL.A03(c0x0, c0x0), fbUserSession, threadKey, threadSummary, enumC113315Th);
    }
}
