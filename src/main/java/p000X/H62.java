package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class H62 implements InterfaceC164347m0 {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public ThreadKey A0B;
    public AnonymousClass154 A0C;

    public final void A00(Bitmap bitmap, FbUserSession fbUserSession, InterfaceC114275Yq interfaceC114275Yq, ThreadKey threadKey, MailboxCallback mailboxCallback, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, SendTamXMAMessageParams sendTamXMAMessageParams, Number number, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C273418w.A0G(this.A04);
        C35884H5w c35884H5w = new C35884H5w(fbUserSession, interfaceC114275Yq, threadKey, C1CO.A08(), mailboxCallback, C112735Qb.A01(null, Integer.valueOf(ThreadKey.A0Y(threadKey) ? 15 : 4), number, str2, str4, str3), mailboxSDK$MentionsParams, this, sendTamXMAMessageParams, str5, str6, str, str7);
        if (bitmap != null) {
            c35884H5w.A00(null, bitmap, null, "image/jpeg");
            return;
        }
        String str8 = sendTamXMAMessageParams.A0J;
        if (!StrictModeDI.empty.equals(str8) && str8 != null && str8.length() != 0) {
            try {
                Uri uriA04 = C0C4.A04(str8);
                if (uriA04 != null && !sendTamXMAMessageParams.A0N) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(AbstractC22364AkP.A0J(uriA04));
                    String str9 = sendTamXMAMessageParams.A0G;
                    if (str9 != null && str9.length() != 0) {
                        try {
                            Uri uriA042 = C0C4.A04(str9);
                            if (uriA042 != null) {
                                arrayListA0t.add(AbstractC22364AkP.A0J(uriA042));
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    ((C41739Jmk) C273418w.A0D(this.A03)).A03(c35884H5w, arrayListA0t);
                    return;
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        c35884H5w.BR1(C17700kr.A00, C24750yX.A07("image/jpeg"));
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkXMAMessageSendBinder";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        boolean z;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C5W2)) {
            return false;
        }
        if (this.A0B.A15()) {
            z = ((C81H) C273418w.A0D(this.A07)).A02(((C5W2) interfaceC164647mX).A02);
        }
        return (((C5W2) interfaceC164647mX).A01 == null || z) ? false : true;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        C24750yX.A0G(threadKey, 0);
        C18P.A1J(interfaceC164647mX, fbUserSession);
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        C7JN c7jn = c5w2.A01;
        if (c7jn != null) {
            C34412GQc c34412GQc = AbstractC33554FrY.A00;
            String strA03 = c34412GQc.A03(this.A01, (C105094wT) C273418w.A0D(this.A09), threadKey, interfaceC164647mX);
            Uri uri = c7jn.A01;
            if (uri == null && C18N.A1X(C1CO.A03(), 72339915123527234L)) {
                uri = c7jn.A00;
            }
            String strValueOf = String.valueOf(uri);
            String str3 = c7jn.A0I;
            if (!c34412GQc.A04(this.A0C, str3)) {
                str3 = c7jn.A0B;
            }
            String str4 = c7jn.A0M;
            String str5 = c7jn.A0K;
            String str6 = c5w2.A03;
            MailboxSDK$MentionsParams mailboxSDK$MentionsParamsA00 = null;
            SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", str3, null, null, null, strValueOf, str4, str5, str6, null, null, null, null, null, null, null, null, 0, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS, false);
            CharSequence charSequence = c5w2.A02;
            if (charSequence != null) {
                mailboxSDK$MentionsParamsA00 = ((C81N) C273418w.A0D(this.A06)).A00(threadKey, charSequence);
            }
            C35679Gyc c35679Gyc = C35679Gyc.A00;
            String str7 = c5w2.A0A;
            A00(null, fbUserSession, null, threadKey, c35679Gyc, mailboxSDK$MentionsParamsA00, sendTamXMAMessageParams, str7 != null ? AbstractC18180ln.A0g(str7) : null, str6, strA03, str, str2, null, null, null);
        }
    }
}
