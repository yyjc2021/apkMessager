package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.AnimatedImageTranscodingData;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.QYf */
/* loaded from: classes10.dex */
public final class C53704QYf {
    public static final RectF A04 = AbstractC50864Ofz.A0R();
    public final C273418w A00;
    public final Context A01;
    public final C54549RAk A02;
    public final InterfaceC56077RvR A03;

    public C53704QYf() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A03 = new C54553RAo(contextA0D, AbstractC53315QBw.A00, false);
        this.A02 = new C54549RAk();
        this.A00 = C273518x.A00(148396);
    }

    public final C53734QZx A00(FbUserSession fbUserSession, MediaResource mediaResource, AbstractC50878OgF abstractC50878OgF) {
        ArrayList arrayListA1E;
        C52872Pus c52872Pus;
        String str;
        Uri uriA04;
        C24750yX.A0H(fbUserSession, 0, abstractC50878OgF);
        C53733QZw c53733QZwAT2 = mediaResource.A0R == C5VO.A0G ? this.A02.AT2(mediaResource.A0G) : this.A03.AT2(mediaResource.A0G);
        EFY efy = new EFY(null, c53733QZwAT2.A0E, c53733QZwAT2.A0C, c53733QZwAT2.A0H, c53733QZwAT2.A0F, c53733QZwAT2.A0B, c53733QZwAT2.A0A, c53733QZwAT2.A0D, c53733QZwAT2.A0G, c53733QZwAT2.A05, c53733QZwAT2.A03, c53733QZwAT2.A04, (int) c53733QZwAT2.A06, c53733QZwAT2.A00, c53733QZwAT2.A07, c53733QZwAT2.A08);
        C53380QEr c53380QEr = (C53380QEr) C273418w.A0D(this.A00);
        AnimatedMediaPreprocessData animatedMediaPreprocessData = mediaResource.A0N;
        ImmutableList immutableList = animatedMediaPreprocessData != null ? animatedMediaPreprocessData.A03 : null;
        if (!C5VN.A02(mediaResource) || immutableList == null || immutableList.isEmpty()) {
            Uri uri = mediaResource.A0E;
            arrayListA1E = uri != null ? AbstractC16250gj.A1E(new C8D8(false), ((HTL) C273418w.A0D(c53380QEr.A00)).A1U(new C53908QiQ(uri, C53908QiQ.A01), false)) : AnonymousClass001.A0t();
        } else {
            arrayListA1E = AbstractC16250gj.A1E(new C8D8(false));
            if (animatedMediaPreprocessData != null && (str = animatedMediaPreprocessData.A07) != null) {
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
                arrayListA1E.add(((HTL) C273418w.A0D(c53380QEr.A00)).A1U(new C53908QiQ(uriA04, C53908QiQ.A01), false));
            }
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                AnimatedImageTranscodingData animatedImageTranscodingData = (AnimatedImageTranscodingData) c4ggA0e.next();
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(animatedImageTranscodingData.A04);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                float[] fArrA01 = QTZ.A01(animatedImageTranscodingData.A03);
                C24750yX.A0F(fArrA01);
                RA7 ra7A1U = ((HTL) C273418w.A0D(c53380QEr.A00)).A1U(new C53908QiQ(uriA042, fArrA01), true);
                float f = animatedImageTranscodingData.A02;
                float f2 = animatedImageTranscodingData.A00;
                float f3 = animatedImageTranscodingData.A01;
                ra7A1U.A04 = f;
                ra7A1U.A02 = f2;
                ra7A1U.A03 = f3;
                RA7.A02(ra7A1U);
                arrayListA1E.add(ra7A1U);
            }
        }
        Op0 op0 = mediaResource.A17 ? Op0.A02 : Op0.A03;
        RectF rectF = mediaResource.A0C;
        if (rectF == null) {
            rectF = A04;
        }
        C50932OhE c50932OhEA02 = abstractC50878OgF.A02(rectF, efy, op0, arrayListA1E, 0.0f, 0, false);
        C53734QZx c53734QZx = new C53734QZx();
        c53734QZx.A08 = c50932OhEA02.A0A;
        c53734QZx.A06 = c50932OhEA02.A08;
        c53734QZx.A07 = c50932OhEA02.A09;
        c53734QZx.A0C = c50932OhEA02.A0D;
        c53734QZx.A0A = c50932OhEA02.A0B;
        c53734QZx.A0O = c50932OhEA02.A0J;
        c53734QZx.A0B = c50932OhEA02.A0C;
        c53734QZx.A05 = c50932OhEA02.A07;
        c53734QZx.A0E = c50932OhEA02.A0G;
        c53734QZx.A0H = c50932OhEA02.A0H == Op0.A03 ? C0RG.A00 : C0RG.A01;
        c53734QZx.A01 = c50932OhEA02.A04;
        c53734QZx.A02 = c50932OhEA02.A05;
        c53734QZx.A03 = c50932OhEA02.A06;
        VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams = c50932OhEA02.A01;
        if (videoTranscodeProfileLevelParams != null) {
            int i = videoTranscodeProfileLevelParams.A01;
            int i2 = videoTranscodeProfileLevelParams.A00;
            Pfp pfp = Pfp.A0B;
            c52872Pus = new C52872Pus();
            c52872Pus.A01 = i;
            c52872Pus.A00 = i2;
            c52872Pus.A02 = pfp;
            c52872Pus.A04 = false;
            c52872Pus.A03 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c52872Pus = null;
        }
        c53734QZx.A0G = c52872Pus;
        c53734QZx.A0J = c50932OhEA02.A02;
        c53734QZx.A0D = c50932OhEA02.A0E;
        if (mediaResource.A0W != null) {
            c53734QZx.A0B = 0;
            c53734QZx.A0A = abstractC50878OgF.A01().A03;
            c53734QZx.A0C = (abstractC50878OgF.A01().A03 * 9) / 16;
        }
        return c53734QZx;
    }
}
