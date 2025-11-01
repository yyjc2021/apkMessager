package p000X;

import com.encryptedmessaging.core.MetaEncryptedMessagingMCFBridgejniDispatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import com.mcftypeholder.McfTypeHolder;
import java.util.List;

/* renamed from: X.2fP */
/* loaded from: classes2.dex */
public final class C56342fP {
    public C56352fS A00;
    public final C273418w A01;
    public final C273418w A02;
    public final FbUserSession A03;

    public C56342fP(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A02 = C273518x.A00(16822);
        this.A01 = C273318u.A00(67523);
    }

    public final void A00(AccountSession accountSession) {
        String str;
        int length;
        C24750yX.A0G(accountSession, 0);
        McfTypeHolder mcfTypeHolderMEMContextGetFromAccountSessionNative = MetaEncryptedMessagingMCFBridgejniDispatcher.MEMContextGetFromAccountSessionNative(accountSession);
        if (mcfTypeHolderMEMContextGetFromAccountSessionNative != null) {
            this.A00 = new C56352fS(350317586, mcfTypeHolderMEMContextGetFromAccountSessionNative);
            C0M4 c0m4 = this.A02.A00;
            C56362fT c56362fT = (C56362fT) c0m4.get();
            synchronized (c56362fT) {
                List list = c56362fT.A02;
                if (list.contains(this)) {
                    C18960nH.A0G("ZeroChatDHostController", "Trying to add the same listener twice. This must be a bug.");
                } else {
                    list.add(this);
                }
            }
            C0M4 c0m42 = this.A01.A00;
            c0m42.get();
            String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36884968685241928L, "");
            C24750yX.A0C(strBGE);
            c0m42.get();
            String strBGE2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36884968685241928L, "");
            C24750yX.A0C(strBGE2);
            boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(114732)).booleanValue();
            C56362fT c56362fT2 = (C56362fT) c0m4.get();
            synchronized (c56362fT2) {
                str = c56362fT2.A00;
            }
            if (zBooleanValue) {
                length = strBGE2.length();
                strBGE = strBGE2;
            } else {
                length = strBGE.length();
            }
            if (length == 0) {
                strBGE = str;
            }
            C56352fS c56352fS = this.A00;
            if (c56352fS != null) {
                MetaEncryptedMessagingMCFBridgejniDispatcher.MEMContextZeroRatingStateChangedNative(c56352fS, strBGE, null, null);
            }
        }
    }
}
