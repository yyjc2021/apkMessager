package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.AJb */
/* loaded from: classes5.dex */
public final class C21371AJb implements InterfaceC30138E9y {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC30138E9y
    public void Cy3(Context context, Emoji emoji, Long l) {
        C877146l c877146l = (C877146l) AbstractC29061Hl.A04(context, this.A00, 65701);
        C273418w c273418wA01 = C273318u.A01(context, 99412);
        String strA01 = ((C112785Qg) C273418w.A0D(this.A01)).A01(this.A02);
        String strA00 = emoji.A00();
        if (strA00 == null) {
            strA00 = "";
        }
        c877146l.A09(l, strA01, strA00).addResultCallback(new C190858yi(6, context, c273418wA01, this));
    }

    @Override // p000X.InterfaceC30138E9y
    public void Cy4(Context context, Emoji emoji) {
        String strA00;
        C877146l c877146l = (C877146l) AbstractC29061Hl.A04(context, this.A00, 65701);
        C273418w c273418wA01 = C273318u.A01(context, 99412);
        String strA01 = ((C112785Qg) C273418w.A0D(this.A01)).A01(this.A02);
        if (emoji == null || (strA00 = emoji.A00()) == null) {
            strA00 = "";
        }
        c877146l.A09(null, strA01, strA00).addResultCallback(new C190858yi(7, context, c273418wA01, this));
    }
}
