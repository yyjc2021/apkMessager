package com.facebook.mediaplatform.nativeplugins.messenger;

import android.net.Uri;
import com.facebook.mediaplatform.nativeplugins.messenger.MessengerMediaPlatformHelpersPluginCallbacks;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;
import java.io.File;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C115635cD;
import p000X.C116265dO;
import p000X.C123075qq;
import p000X.C18N;
import p000X.C202139iS;
import p000X.C24080wt;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C50942OhO;

/* loaded from: classes5.dex */
public final class MessengerMediaPlatformHelpersPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C24080wt(MessengerMediaPlatformHelpersPluginPostmailbox.class, "e2EEDataSourceFactory", "<v#0>", 0)};
    public static final C202139iS Companion = new C202139iS();
    public static final String TAG = "MessengerMediaPlatformHelpersPluginPostmailbox";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerMediaPlatformHelpersPluginPostmailbox(AccountSession accountSession) {
        super(accountSession);
        C24750yX.A0G(accountSession, 1);
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 1;
            case 1:
                return 2;
            default:
                return 3;
        }
    }

    /* renamed from: MediaPlatformHelperPluginImpl_MediaPlatformHelperCompactVideoChunksIntoSingleFile$lambda$0 */
    public static final C50942OhO m67xdf398d7(C273418w c273418w) {
        return (C50942OhO) C273418w.A0D(c273418w);
    }

    @Override // com.facebook.mediaplatform.nativeplugins.messenger.Postmailbox
    /* renamed from: MediaPlatformHelperPluginImpl_MediaPlatformHelperCompactVideoChunksIntoSingleFile */
    public void mo68x9543a1e0(long j, String str, String str2, long j2, MessengerMediaPlatformHelpersPluginCallbacks.MediaPlatformHelpersCompactVideoChunksCompletion mediaPlatformHelpersCompactVideoChunksCompletion) {
        AbstractC165637oT.A1P(str, str2, mediaPlatformHelpersCompactVideoChunksCompletion);
        C273418w c273418wA02 = AbstractC29061Hl.A02(AbstractC93764aE.A08(C18N.A0D()), 147562);
        Uri uriA01 = ((C123075qq) C272118f.A01(68528)).A01(null, str, null, j);
        C115635cD c115635cDA02 = C115635cD.A02();
        if (c115635cDA02 == null) {
            MsysError msysError = MsysError.$redex_init_class;
            mediaPlatformHelpersCompactVideoChunksCompletion.run(new MsysError(TAG, A00(C0RG.A01), null));
            return;
        }
        C116265dO c116265dO = c115635cDA02.A06;
        if (c116265dO == null || !Boolean.valueOf(AnonymousClass001.A1S(c116265dO.A02)).booleanValue()) {
            C50942OhO c50942OhO = (C50942OhO) C273418w.A0D(c273418wA02);
            if (c116265dO != null) {
                c50942OhO.AJw();
                c116265dO.A02 = c50942OhO;
            }
        }
        File file = new File(str2);
        if (c116265dO != null) {
            try {
                if (c116265dO.A08(uriA01, file, Long.valueOf(j2), true)) {
                    mediaPlatformHelpersCompactVideoChunksCompletion.run(null);
                    return;
                }
            } catch (UnsupportedOperationException unused) {
                MsysError msysError2 = MsysError.$redex_init_class;
                mediaPlatformHelpersCompactVideoChunksCompletion.run(new MsysError(TAG, A00(C0RG.A0C), null));
                return;
            }
        }
        MsysError msysError3 = MsysError.$redex_init_class;
        mediaPlatformHelpersCompactVideoChunksCompletion.run(new MsysError(TAG, A00(C0RG.A00), null));
    }
}
