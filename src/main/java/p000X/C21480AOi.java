package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* renamed from: X.AOi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21480AOi implements InterfaceC44492KxZ {
    public final /* synthetic */ C45401z8 A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ C6ZJ A02;
    public final /* synthetic */ boolean A03;

    public C21480AOi(C45401z8 c45401z8, Message message, C6ZJ c6zj, boolean z) {
        this.A00 = c45401z8;
        this.A02 = c6zj;
        this.A01 = message;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C45401z8 c45401z8 = this.A00;
        C6ZJ c6zj = this.A02;
        c45401z8.A0H(true);
        BotResponseMetadata botResponseMetadata = this.A01.A0o;
        String str = botResponseMetadata != null ? botResponseMetadata.A0G : null;
        if (c6zj.A02 == null || str == null) {
            return;
        }
        if (C18N.A1X(C1CO.A08(), this.A03 ? 36324071726273706L : 36324071725946022L)) {
            C6ZK c6zk = c6zj.A02;
            C24750yX.A0F(c6zk);
            C6SR c6sr = c6zk.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C03R c03rA01 = A2a.A01(c6sr.requireContext(), str);
            c6sr.A0a.A1m(C2ON.A0Q, (List) c03rA01.second);
            c6sr.A0a.A1x((CharSequence) c03rA01.first);
            c6sr.A1c();
            c6sr.A0a.A1h();
        }
    }
}
