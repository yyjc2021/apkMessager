package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;

/* loaded from: classes9.dex */
public final class NsR implements MailboxCallback {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C48521N8o A02;
    public final /* synthetic */ MY7 A03;
    public final /* synthetic */ C199489bn A04;
    public final /* synthetic */ C179048bI A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public NsR(Context context, FbUserSession fbUserSession, C48521N8o c48521N8o, MY7 my7, C199489bn c199489bn, C179048bI c179048bI, String str, String str2) {
        this.A05 = c179048bI;
        this.A06 = str;
        this.A07 = str2;
        this.A03 = my7;
        this.A02 = c48521N8o;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = c199489bn;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MY7 my7;
        if (AnonymousClass001.A1U(obj)) {
            C179048bI c179048bI = this.A05;
            String str = this.A06;
            String strA02 = c179048bI.A02(str);
            String str2 = this.A07;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals(strA02)) {
                c179048bI.A04(str);
            } else {
                c179048bI.A03(str);
            }
            C18N.A0G().putString("message_reaction_type", str2);
            my7 = this.A03;
        } else {
            my7 = this.A03;
            C273418w.A0E(my7.A07).execute(new RunnableC50152OEm(this.A00, my7, "Reaction send ERROR", " Cannot send reactions via MSYS"));
            C179048bI c179048bI2 = this.A05;
            C199489bn c199489bn = this.A04;
            String str3 = this.A06;
            c179048bI2.A05(c199489bn, str3);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("message_id", str3);
            bundleA0G.putSerializable("exception", "MSYS was not able to send reaction");
        }
        C273418w.A0G(my7.A06);
    }
}
