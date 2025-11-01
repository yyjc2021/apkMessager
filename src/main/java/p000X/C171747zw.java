package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.threadview.initparams.metadataprovider.metaaithreadsummary.model.MetaAiThreadSummaryMetadata;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171747zw implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC90084Ig A02;

    @NeverInline
    public C171747zw(Context context, FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(interfaceC90084Ig, 3);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        MetaAiThreadSummaryMetadata metaAiThreadSummaryMetadata;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        C0X0 c0x0BjJ = this.A02.BjJ();
        if (c0x0BjJ == null || (metaAiThreadSummaryMetadata = (MetaAiThreadSummaryMetadata) onThreadOpened.A02.A02(null, MetaAiThreadSummaryMetadata.class)) == null) {
            return;
        }
        new C170487xg().D9Q(this.A00, c0x0BjJ, this.A01, onThreadOpened.A01, EnumC170457xd.A02, metaAiThreadSummaryMetadata.A00, metaAiThreadSummaryMetadata.A01);
    }
}
