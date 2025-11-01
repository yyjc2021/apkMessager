package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.base.Function;
import java.io.File;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class KJ4 implements Function {
    public C2D2 A00;
    public final FbUserSession A01;
    public final N22 A02;
    public final ThreadKey A03;
    public final C5VV A04;
    public final C5VO A05;
    public final MediaResourceCameraPosition A06;
    public final MediaResourceSendSource A07;
    public final String A08;
    public final boolean A09;
    public final /* synthetic */ JTO A0A;

    public KJ4(FbUserSession fbUserSession, C2D2 c2d2, N22 n22, JTO jto, ThreadKey threadKey, C5VV c5vv, C5VO c5vo, MediaResourceCameraPosition mediaResourceCameraPosition, MediaResourceSendSource mediaResourceSendSource, String str, boolean z) {
        this.A0A = jto;
        this.A01 = fbUserSession;
        this.A00 = c2d2 == null ? null : c2d2.A07();
        this.A04 = c5vv;
        this.A05 = c5vo;
        this.A08 = str;
        this.A07 = mediaResourceSendSource;
        this.A06 = mediaResourceCameraPosition;
        this.A09 = z;
        this.A03 = threadKey;
        this.A02 = n22;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws IOException {
        MediaResource mediaResource = (MediaResource) obj;
        boolean z = false;
        Uri uriFromFile = null;
        if (this.A00 != null) {
            File fileA01 = this.A02.A01("orca-overlay-", ".png");
            try {
                try {
                    C2D2 c2d2 = this.A00;
                    JIH.A00.A01(c2d2 == null ? null : AbstractC22353AkE.A0D(c2d2), fileA01, C0RG.A0N, 0);
                    C2D2 c2d22 = this.A00;
                    if (c2d22 != null) {
                        c2d22.close();
                        this.A00 = null;
                    }
                    uriFromFile = Uri.fromFile(fileA01);
                } catch (Pk3 e) {
                    throw AnonymousClass001.A0U(e);
                }
            } catch (Throwable th) {
                C2D2 c2d23 = this.A00;
                if (c2d23 != null) {
                    c2d23.close();
                    this.A00 = null;
                }
                throw th;
            }
        }
        C5VV c5vv = this.A04;
        if (c5vv == C5VV.A05 && this.A06.A00 == EnumC113705Vb.A03) {
            z = true;
        }
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A08(mediaResource);
        c5vsA00.A0E = uriFromFile;
        c5vsA00.A07(this.A05);
        c5vsA00.A09(this.A07);
        MediaResourceCameraPosition mediaResourceCameraPosition = this.A06;
        C24750yX.A0G(mediaResourceCameraPosition, 0);
        c5vsA00.A0Y = mediaResourceCameraPosition;
        c5vsA00.A05(c5vv);
        c5vsA00.A0m = this.A08;
        c5vsA00.A1C = this.A09;
        c5vsA00.A17 = z;
        c5vsA00.A0K = this.A03;
        this.A0A.A04.A0C(this.A01, c5vsA00);
        return AbstractC93734aB.A0p(c5vsA00);
    }
}
