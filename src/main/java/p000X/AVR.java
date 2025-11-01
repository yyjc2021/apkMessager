package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.prefetch.integration.launcher.VideoGraphQLRecordPostProcessor;

/* loaded from: classes5.dex */
public final class AVR implements Runnable {
    public static final String __redex_internal_original_name = "VideoGraphQLRecordPostProcessor$Companion$process$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public AVR(FbUserSession fbUserSession, String str, String str2, String str3, String str4, boolean z) {
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A03 = str4;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoGraphQLRecordPostProcessor.Companion.A00(this.A00, this.A04, this.A02, this.A01, this.A03, this.A05);
    }
}
