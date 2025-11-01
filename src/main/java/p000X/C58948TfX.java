package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* renamed from: X.TfX */
/* loaded from: classes11.dex */
public final class C58948TfX implements U87 {
    public DialogInterface.OnCancelListener A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C57211Sit A03;
    public final /* synthetic */ C34447GSv A04;

    public C58948TfX(Context context, FbUserSession fbUserSession, C57211Sit c57211Sit, C34447GSv c34447GSv) {
        this.A03 = c57211Sit;
        this.A01 = context;
        this.A04 = c34447GSv;
        this.A02 = fbUserSession;
    }

    @Override // p000X.U87
    public /* bridge */ /* synthetic */ void ABb(InterfaceC60071U6g interfaceC60071U6g, U9S u9s) {
        C58951Tfa c58951Tfa = (C58951Tfa) u9s;
        Context context = this.A01;
        String string = context.getString(2132025086);
        C24750yX.A0G(string, 0);
        c58951Tfa.A01.A02.setText(string);
        TfT tfT = (TfT) interfaceC60071U6g;
        ThreadKey threadKey = tfT.A00;
        User user = tfT.A01;
        c58951Tfa.A00(context.getString(((C40321pS) this.A03.A05.get()).A02(threadKey).A02() ? 2132034250 : 2132034249));
        c58951Tfa.A01.A00.setOnClickListener(new ViewOnClickListenerC34483GaG(1, this, c58951Tfa, user, threadKey));
    }
}
