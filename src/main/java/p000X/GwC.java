package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class GwC implements S2B {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ GIY A04;
    public final /* synthetic */ C35465Gsm A05;
    public final /* synthetic */ MigColorScheme A06;

    public GwC(Context context, View view, FbUserSession fbUserSession, ThreadKey threadKey, GIY giy, C35465Gsm c35465Gsm, MigColorScheme migColorScheme) {
        this.A04 = giy;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A06 = migColorScheme;
        this.A05 = c35465Gsm;
        this.A03 = threadKey;
        this.A01 = view;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        GIY giy = this.A04;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        String strA0t = C18N.A0t(context, 2132031884);
        MigColorScheme migColorScheme = this.A06;
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context, migColorScheme.Ajy());
        giy.A00 = dialogC37896Hzm;
        dialogC37896Hzm.A04(strA0t);
        C5ET.A00(dialogC37896Hzm);
        dialogC37896Hzm.show();
        C35465Gsm c35465Gsm = this.A05;
        ListenableFuture listenableFutureA00 = c35465Gsm.A00(ImmutableList.m411of((Object) this.A03));
        Executor executorA0E = C273418w.A0E(giy.A02);
        View view2 = this.A01;
        C1E6.A0E(new C35950H8o(context, context, view2, view2, fbUserSession, fbUserSession, giy, c35465Gsm, migColorScheme, migColorScheme), listenableFutureA00, executorA0E);
    }
}
