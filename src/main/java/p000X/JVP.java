package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.user.model.UserKey;

/* loaded from: classes8.dex */
public final class JVP {
    public final /* synthetic */ C40995JaQ A00;

    public JVP(C40995JaQ c40995JaQ) {
        this.A00 = c40995JaQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(boolean z) {
        JMM jmm;
        C209259xE c209259xE;
        FOX fox;
        Message messageAzZ;
        C40995JaQ c40995JaQ = this.A00;
        MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
        ThreadKey threadKey = (mediaMessageItemA03 == null || (messageAzZ = mediaMessageItemA03.AzZ()) == null) ? null : messageAzZ.A0V;
        if (threadKey != null && z) {
            int iIntValue = c40995JaQ.A0F.intValue();
            if (iIntValue == 0 || iIntValue == 2) {
                c209259xE = (C209259xE) C273418w.A0D(c40995JaQ.A07);
                fox = FOX.A0J;
            } else {
                if (iIntValue == 1) {
                    c209259xE = (C209259xE) C273418w.A0D(c40995JaQ.A07);
                    fox = FOX.A0I;
                }
                if (mediaMessageItemA03 != null) {
                }
            }
            c209259xE.A01(fox, c40995JaQ.A04, threadKey, mediaMessageItemA03.Ayd());
            FbUserSession fbUserSession = c40995JaQ.A04;
            C24750yX.A0G(fbUserSession, 1);
            C271918d c271918dA00 = C271918d.A00(68355);
            if (mediaMessageItemA03.AuJ() == 2) {
            }
        } else if (mediaMessageItemA03 != null) {
            FbUserSession fbUserSession2 = c40995JaQ.A04;
            C24750yX.A0G(fbUserSession2, 1);
            C271918d c271918dA002 = C271918d.A00(68355);
            if (mediaMessageItemA03.AuJ() == 2) {
                String str = ((FbUserSessionImpl) fbUserSession2).A00;
                UserKey userKeyBDY = mediaMessageItemA03.BDY();
                if (!C24750yX.areEqual(str, userKeyBDY != null ? userKeyBDY.f3830id : null)) {
                    c271918dA002.get();
                    if (C149516xq.A00(fbUserSession2)) {
                        c40995JaQ.A0E = mediaMessageItemA03;
                    }
                }
            }
        }
        MediaMessageItem mediaMessageItemA032 = c40995JaQ.A03();
        if (mediaMessageItemA032 != null && AbstractC41818JoB.A02(c40995JaQ.A04, mediaMessageItemA032) && (jmm = c40995JaQ.A0A) != null) {
            C41971Jsi c41971Jsi = jmm.A00.A0T;
            if (c41971Jsi == null) {
                C24750yX.A0O("mediaViewOverlayController");
                throw C0RU.createAndThrow();
            }
            C40235J5y c40235J5y = c41971Jsi.A0m;
            if (c40235J5y != null) {
                if (c41971Jsi.A0u) {
                    boolean z2 = c41971Jsi.A0w ? false : true;
                    c40235J5y.A01.setVisibility(z2 ? 0 : 8);
                }
            }
            C40236J5z c40236J5z = c41971Jsi.A0o;
            if (c40236J5z != null) {
                c40236J5z.A01.setVisibility(AbstractC165627oS.A01(c41971Jsi.A0v ? 1 : 0));
            }
        }
        JMM jmm2 = c40995JaQ.A0A;
        if (jmm2 != null) {
            MediaViewFragment.A0H(jmm2.A00);
        }
    }
}
