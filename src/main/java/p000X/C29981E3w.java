package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function2;

/* renamed from: X.E3w */
/* loaded from: classes6.dex */
public final class C29981E3w extends C0RQ implements Function2 {
    public final /* synthetic */ C25237Bso this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29981E3w(C25237Bso c25237Bso) {
        super(2);
        this.this$0 = c25237Bso;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        this.this$0.A0Y.invoke(obj);
        C27063CoE c27063CoE = (C27063CoE) AbstractC93744aC.A0a(83285);
        ThreadKey threadKey = this.this$0.A09;
        C24750yX.A0G(threadKey, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27063CoE.A00), C18M.A00(1842));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("creation_session_id", "");
            c62112rgA0A.A5q(CO5.A0M, "send_source");
            c62112rgA0A.A7f("item_id", "");
            c62112rgA0A.A5q(EnumC198459Zb.MUSIC, "sticker_type");
            AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
            c62112rgA0A.Beo();
        }
        return C0Es.A00;
    }
}
