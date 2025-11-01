package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.TfW */
/* loaded from: classes11.dex */
public final class C58947TfW implements U87 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C57211Sit A02;
    public final /* synthetic */ C34447GSv A03;

    public C58947TfW(Context context, FbUserSession fbUserSession, C57211Sit c57211Sit, C34447GSv c34447GSv) {
        this.A02 = c57211Sit;
        this.A00 = context;
        this.A03 = c34447GSv;
        this.A01 = fbUserSession;
    }

    @Override // p000X.U87
    public /* bridge */ /* synthetic */ void ABb(InterfaceC60071U6g interfaceC60071U6g, U9S u9s) {
        C58951Tfa c58951Tfa = (C58951Tfa) u9s;
        String string = this.A00.getString(2132025081);
        C24750yX.A0G(string, 0);
        c58951Tfa.A01.A02.setText(string);
        C58945TfU c58945TfU = (C58945TfU) interfaceC60071U6g;
        this.A02.A09 = c58945TfU.A01;
        User user = c58945TfU.A03;
        C0X0 c0x0 = c58945TfU.A00;
        FNA fna = c58945TfU.A02;
        if (c0x0 != null) {
            c58951Tfa.A01.A00.setOnClickListener(new ViewOnClickListenerC34483GaG(0, this, fna, user, c0x0));
        }
    }
}
