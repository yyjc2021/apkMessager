package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class ABZ implements InterfaceC162337iZ {

    /* renamed from: $t */
    public final int f758$t;
    public final Object A00;
    public final Object A01;

    public ABZ(Object obj, Object obj2, int i) {
        this.f758$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC162337iZ
    public void Buj(C137756cn c137756cn) {
        if (this.f758$t != 0) {
            C24750yX.A0G(c137756cn, 0);
            c137756cn.A00();
            C137606cY c137606cY = c137756cn.A01;
            ((C136726b0) c137606cY.A08).A00.A1d();
            c137606cY.A08.D9l(EDJ.A01((ThreadKey) this.A01, new ExtensionIconModel(EnumC34141dR.A1h, ((MigColorScheme) this.A00).Axd())));
            ((C136726b0) c137606cY.A08).A00.A0B.clearFocus();
            return;
        }
        C24750yX.A0G(c137756cn, 0);
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        c137756cn.A00();
        C6UO c6uo = (C6UO) C272118f.A01(49324);
        LBJ lbj = LBJ.A01;
        LBI lbi = LBI.SEND_OR_REQUEST;
        LBH lbh = LBH.A0K;
        c6uo.A02(fbUserSession, lbh, lbi, lbj);
        c137756cn.A01(C0RG.A15, lbh.mValue, C18M.A00(98));
    }
}
