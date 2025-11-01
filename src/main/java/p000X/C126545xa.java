package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5xa */
/* loaded from: classes4.dex */
public final class C126545xa {
    public final Context A00;
    public final AudioManager A01;
    public final C1GO A02;
    public final C114085Wt A03;
    public final C82883ss A04;
    public final C2A7 A05;
    public final C78773lK A06;
    public final C114775aW A07;
    public final C1ZI A08;
    public final L8G A09;

    public C126545xa() {
        Context contextA00 = FbInjector.A00();
        AudioManager audioManager = (AudioManager) C28231Dh.A01(C18N.A0D(), 131211);
        L8G l8g = (L8G) C272118f.A01(68226);
        C78773lK c78773lK = (C78773lK) C272118f.A01(81983);
        this.A00 = contextA00;
        this.A01 = audioManager;
        this.A09 = l8g;
        this.A06 = c78773lK;
        this.A02 = (C1GO) C272118f.A01(65725);
        this.A05 = (C2A7) C272118f.A01(16759);
        this.A07 = (C114775aW) C272118f.A01(68226);
        this.A03 = (C114085Wt) C272118f.A01(49288);
        this.A04 = (C82883ss) C272118f.A01(32873);
        this.A08 = AbstractC93764aE.A0M();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri A00(ThreadKey threadKey) {
        Uri uriA02;
        if (threadKey == null) {
            return null;
        }
        C78773lK c78773lK = this.A06;
        if (c78773lK != null) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(c78773lK.A09);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C51032No) C273418w.A0D(c78773lK.A04)).A00);
            C28051Cd c28051Cd = C1DM.A4D;
            String strBGH = fbSharedPreferencesA0B.BGH(C18O.A0K(C1DM.A3S.A06(Uri.encode(threadKey.toString())), ECE.A00(96)));
            if (strBGH == null || !((C40351pV) C273418w.A0D(c78773lK.A05)).A03() || (uriA02 = C0C4.A01(c78773lK.A0A, strBGH)) == null) {
                uriA02 = c78773lK.A02();
            }
        }
        return AbstractC78843lT.A00(this.A00, uriA02);
    }
}
