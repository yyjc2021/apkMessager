package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.google.common.base.Function;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class AO4 implements Function {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.6fd] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.facebook.stickers.model.Sticker] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        List<??> list = (List) obj;
        if (list == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (?? r6 : list) {
            if (r6.A0A == EnumC143496nE.CUSTOM && ((C139276fd) C273418w.A0D(this.A03)).A09(r6) == null) {
                SettableFuture settableFutureA0f = C18N.A0f();
                C200459eT c200459eT = (C200459eT) C273418w.A0D(this.A02);
                String str = r6.A0D;
                C9sO c9sO = new C9sO(r6, settableFutureA0f);
                C24750yX.A0G(str, 0);
                C4AO c4ao = c200459eT.A03;
                if (c4ao != null) {
                    c4ao.cancel();
                }
                c200459eT.A03 = null;
                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c200459eT.A01);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                int iA02 = AbstractC62092re.A02(c1070751e, "loadTamClientQueryCustomStickerAttachmentURL");
                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C35648Gwx(mailboxFeature, c1070751e, str, iA02, 6), false), iA02);
                c200459eT.A03 = (C4AO) c1070751e.addResultCallback(new C187678sK(c9sO, c200459eT, 27));
                r6 = settableFutureA0f.get();
                if (r6 != 0) {
                }
            }
            arrayListA0t.add(r6);
        }
        return arrayListA0t;
    }
}
