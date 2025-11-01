package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.base.Function;
import java.io.File;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class KJ3 implements Function {
    public C2D2 A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final N22 A04;
    public final AnimatedMediaPreprocessData A05;
    public final C5VV A06;
    public final MediaResourceCameraPosition A07;
    public final MediaResourceSendSource A08;
    public final boolean A09;
    public final /* synthetic */ JTO A0A;

    public KJ3(FbUserSession fbUserSession, C2D2 c2d2, N22 n22, JTO jto, AnimatedMediaPreprocessData animatedMediaPreprocessData, C5VV c5vv, MediaResourceCameraPosition mediaResourceCameraPosition, MediaResourceSendSource mediaResourceSendSource, int i, int i2, boolean z) {
        this.A0A = jto;
        this.A03 = fbUserSession;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = c2d2 != null ? c2d2.A07() : null;
        this.A06 = c5vv;
        this.A08 = mediaResourceSendSource;
        this.A07 = mediaResourceCameraPosition;
        this.A09 = z;
        this.A05 = animatedMediaPreprocessData;
        this.A04 = n22;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws IOException {
        Uri uri = (Uri) obj;
        boolean z = false;
        Uri uriFromFile = null;
        byte b = 0;
        if (this.A00 != null) {
            File fileA01 = this.A04.A01("orca-overlay-", ".png");
            try {
                try {
                    JIH.A00.A01(AbstractC22353AkE.A0D(this.A00), fileA01, C0RG.A0N, 0);
                    uriFromFile = Uri.fromFile(fileA01);
                } catch (Pk3 e) {
                    throw AnonymousClass001.A0U(e);
                }
            } finally {
                C2D2 c2d2 = this.A00;
                if (c2d2 != null) {
                    c2d2.close();
                    this.A00 = null;
                }
            }
        }
        C5VV c5vv = this.A06;
        if (c5vv == C5VV.A05 && this.A07.A00 == EnumC113705Vb.A03) {
            z = true;
        }
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A03(uri);
        c5vsA00.A02 = this.A02;
        c5vsA00.A01 = this.A01;
        c5vsA00.A0E = uriFromFile;
        c5vsA00.A07(C5VO.A0I);
        c5vsA00.A09(this.A08);
        MediaResourceCameraPosition mediaResourceCameraPosition = this.A07;
        C24750yX.A0G(mediaResourceCameraPosition, 0);
        c5vsA00.A0Y = mediaResourceCameraPosition;
        c5vsA00.A05(c5vv);
        c5vsA00.A0m = null;
        c5vsA00.A1F = true;
        c5vsA00.A0N = this.A05;
        c5vsA00.A1C = this.A09;
        c5vsA00.A17 = z;
        c5vsA00.A0K = null;
        this.A0A.A04.A0C(this.A03, c5vsA00);
        return AbstractC93734aB.A0p(c5vsA00);
    }
}
