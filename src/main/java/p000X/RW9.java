package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.advancedcryptotransport.PreviewGenerator;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class RW9 implements Runnable {
    public static final String __redex_internal_original_name = "MediaManager$generatePreviewAndResponseAsync$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ InterfaceC55932Rsi A03;
    public final /* synthetic */ InterfaceC164947n1 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public RW9(Context context, Uri uri, InterfaceC55932Rsi interfaceC55932Rsi, InterfaceC164947n1 interfaceC164947n1, String str, String str2, String str3, long j, boolean z) {
        this.A05 = str;
        this.A06 = str2;
        this.A04 = interfaceC164947n1;
        this.A00 = j;
        this.A01 = context;
        this.A07 = str3;
        this.A02 = uri;
        this.A03 = interfaceC55932Rsi;
        this.A08 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IOException {
        String str;
        InterfaceC164947n1 interfaceC164947n1;
        String str2 = this.A05;
        String str3 = this.A06;
        if (PreviewGenerator.generatePreviewFromFullVideoContent(str2, str3)) {
            InterfaceC164947n1 interfaceC164947n12 = this.A04;
            if (interfaceC164947n12 != null) {
                interfaceC164947n12.markerPoint((int) this.A00, "generate_preview_from_video_end");
            }
            File fileA0G = AnonymousClass001.A0G(str3);
            if (fileA0G.exists() && fileA0G.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(str3);
                try {
                    this.A03.CQ6(fileInputStream, (int) fileA0G.length(), this.A08);
                    fileInputStream.close();
                    Context context = this.A01;
                    String str4 = this.A07;
                    Uri uri = this.A02;
                    Uri uriFromFile = Uri.fromFile(fileA0G);
                    C24750yX.A0C(uriFromFile);
                    C0K4 c0k4 = AbstractC99344kW.A02;
                    C143006mP.A02(context, uri, uriFromFile, str4);
                    interfaceC164947n1 = this.A04;
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint((int) this.A00, "fallback_e2ee_attachment_end");
                    }
                    AbstractC99344kW.A06(interfaceC164947n1, (int) this.A00, (short) 2);
                } finally {
                }
            } else {
                str = "Generated preview file doesn't exist";
            }
        } else {
            str = "Generate preview from full video failed";
        }
        C18960nH.A0E("[MP] MediaManager", str);
        interfaceC164947n1 = this.A04;
        if (interfaceC164947n1 != null) {
        }
        AbstractC99344kW.A06(interfaceC164947n1, (int) this.A00, (short) 2);
    }
}
