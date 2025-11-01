package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.emojipong.event.ShowGamesListEvent;

/* renamed from: X.AKl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21385AKl implements InterfaceC22237AiH {
    public Context A00;
    public C4H5 A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ int B2p(Context context, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC188538ue.A00(context, this, interfaceC22182AhB, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22237AiH
    public CharSequence B2u(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) throws Resources.NotFoundException {
        String string = this.A00.getResources().getString(this.A02 ? 2132022058 : 2132022060);
        C24750yX.A0F(string);
        return string;
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return true;
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BZD() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22237AiH
    public void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        this.A01.ARf(new ShowGamesListEvent());
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C187078r9.A00(c187078r9);
    }
}
