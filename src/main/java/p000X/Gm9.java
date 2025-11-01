package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class Gm9 implements InterfaceC36295HMw {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ C31755Es2 A03;
    public final /* synthetic */ C30229EEa A04;
    public final /* synthetic */ EnumC28021Bz A05;

    public Gm9(Context context, C273418w c273418w, ThreadSummary threadSummary, C31755Es2 c31755Es2, C30229EEa c30229EEa, EnumC28021Bz enumC28021Bz) {
        this.A00 = context;
        this.A04 = c30229EEa;
        this.A01 = c273418w;
        this.A03 = c31755Es2;
        this.A02 = threadSummary;
        this.A05 = enumC28021Bz;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        C140996id c140996id = (C140996id) C273418w.A0D(this.A01);
        Context context = this.A00;
        C30229EEa c30229EEa = this.A04;
        FbUserSession fbUserSession = c30229EEa.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c140996id.A03(context, fbUserSession, threadKey, new C22687Apn(6, this.A02, c30229EEa, this.A03, this.A05), HJS.A00);
    }
}
