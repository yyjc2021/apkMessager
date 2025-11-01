package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gjd */
/* loaded from: classes7.dex */
public final class C35046Gjd implements InterfaceC36339HOo {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C33738Fun A05;
    public final /* synthetic */ String A06;

    public C35046Gjd(Context context, Uri uri, View view, FbUserSession fbUserSession, C273418w c273418w, C33738Fun c33738Fun, String str) {
        this.A05 = c33738Fun;
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A01 = uri;
        this.A06 = str;
        this.A02 = view;
        this.A04 = c273418w;
    }

    @Override // p000X.InterfaceC36339HOo
    public void CCQ() {
        this.A05.A00.DDQ();
        ((Fh7) C273418w.A0D(this.A04)).A01(this.A00, this.A02);
    }

    @Override // p000X.InterfaceC36339HOo
    public void CCp(ThreadSummary threadSummary) {
        this.A05.A00.DDQ();
        Context context = this.A00;
        Uri uri = this.A01;
        String str = this.A06;
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        if (str != null) {
            intentA0D.putExtra(AbstractC76793hO.A00(224), str);
        }
        intentA0D.putExtra("skip_channel_list_when_opening_channel", true);
        AbstractC10200Or.A09(context, intentA0D);
    }
}
