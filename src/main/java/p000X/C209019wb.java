package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.9wb */
/* loaded from: classes5.dex */
public final class C209019wb {
    public final C100044lm A00 = (C100044lm) C272118f.A01(132571);
    public final C273418w A01 = C273518x.A00(16422);
    public final EnumC198229Yc[] A02 = {EnumC198229Yc.A03, EnumC198229Yc.A04, EnumC198229Yc.A05, EnumC198229Yc.A06, EnumC198229Yc.A02, EnumC198229Yc.A07, EnumC198229Yc.A08, EnumC198229Yc.A09, EnumC198229Yc.A0A};

    public final boolean A00(AbstractC89774Gq abstractC89774Gq) {
        C24750yX.A0G(abstractC89774Gq, 1);
        try {
            C1I4 c1i4A00 = this.A00.A00(abstractC89774Gq, C4G4.A01, null);
            c1i4A00.A01();
            if (c1i4A00.A02.get() != null) {
                return true;
            }
            ((ExecutorService) C273418w.A0D(this.A01)).execute(new RunnableC21585ASj(abstractC89774Gq, this));
            return false;
        } catch (Exception e) {
            A5t.A02("RtcRemoteSoundsDownloader", e, "checkFileHasBeenDownloadedAndMaybeDownload(): Failed while checking if file has been downloaded");
            return false;
        }
    }
}
