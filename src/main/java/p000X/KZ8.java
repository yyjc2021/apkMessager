package p000X;

import com.facebook.api.feedtype.FeedType;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes8.dex */
public final class KZ8 implements Runnable {
    public static final String __redex_internal_original_name = "CoverImageLogger$logCoverImageImpression$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C37735Hvm A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41589Jk5 A03;
    public final /* synthetic */ PlayerOrigin A04;
    public final /* synthetic */ String A05;

    public KZ8(C37735Hvm c37735Hvm, FbUserSession fbUserSession, C41589Jk5 c41589Jk5, PlayerOrigin playerOrigin, String str, long j) {
        this.A05 = str;
        this.A00 = j;
        this.A01 = c37735Hvm;
        this.A03 = c41589Jk5;
        this.A02 = fbUserSession;
        this.A04 = playerOrigin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37735Hvm c37735Hvm;
        String str = this.A05;
        if (str != null) {
            long j = this.A00;
            if (j < 0 || (c37735Hvm = this.A01) == null) {
                return;
            }
            C41589Jk5 c41589Jk5 = this.A03;
            PlayerOrigin playerOrigin = this.A04;
            if (C41589Jk5.A00(playerOrigin)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "thumbnail_impression");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.VideoId, str);
                    c62112rgA0A.A6X(TraceFieldType.Duration, Long.valueOf(j));
                    c62112rgA0A.A7f("player_origin", playerOrigin.A00);
                    String str2 = playerOrigin.A01;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c62112rgA0A.A7f("player_suborigin", str2);
                    c62112rgA0A.A7f("tracking", null);
                    ((JL1) C273418w.A0D(c41589Jk5.A01)).A00.get(FeedType.A0c);
                    c62112rgA0A.A6X(ECE.A00(219), -1L);
                    c62112rgA0A.A7h(c37735Hvm, "thumbnail_context");
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
