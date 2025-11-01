package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;

/* renamed from: X.JWl */
/* loaded from: classes8.dex */
public final class C40882JWl {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C40828JUf A01;
    public final /* synthetic */ MontageBackgroundColor A02;
    public final /* synthetic */ boolean A03;

    public C40882JWl(FbUserSession fbUserSession, C40828JUf c40828JUf, MontageBackgroundColor montageBackgroundColor, boolean z) {
        this.A02 = montageBackgroundColor;
        this.A01 = c40828JUf;
        this.A03 = z;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0125, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0129, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Uri uri, C2D2 c2d2, AnimatedMediaPreprocessData animatedMediaPreprocessData, C5VV c5vv, int i, int i2, int i3) {
        boolean zA1X;
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(c5vv, 3);
        if (uri == null) {
            C40828JUf c40828JUf = this.A01;
            C273418w.A0E(c40828JUf.A0A).execute(new KS2(c40828JUf));
            return;
        }
        if (this.A02 != null) {
            C40828JUf.A00(this.A01);
        }
        C2D2 c2d2A07 = c2d2 != null ? c2d2.A07() : null;
        String strA0s = AbstractC93744aC.A0s(uri);
        Bitmap bitmapA0D = c2d2A07 != null ? AbstractC22353AkE.A0D(c2d2A07) : null;
        boolean z = this.A03;
        StringBuilder sb = new StringBuilder(strA0s);
        if (bitmapA0D != null) {
            int iA00 = JEI.A00(bitmapA0D);
            sb.append("_edit");
            sb.append(String.valueOf(iA00));
        }
        if (z) {
            sb.append("_muted");
        }
        String strA03 = C24750yX.A03(sb);
        try {
            C40828JUf c40828JUf2 = this.A01;
            FbUserSession fbUserSession = this.A00;
            MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(c40828JUf2.A0D, null, i, AnonymousClass001.A1S(c2d2A07));
            MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(i);
            if (c2d2A07 != null) {
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A07);
                if (c5vv == C5VV.A03) {
                    int i4 = bitmapA0C.getHeight() <= bitmapA0C.getWidth() ? 0 : 270;
                    c2d2A07 = ((BitmapUtil) C273418w.A0D(c40828JUf2.A03)).A05(c2d2A07, i4);
                }
            } else {
                c2d2A07 = null;
            }
            C1FJ c1fj = new C1FJ(uri);
            JTO jto = (JTO) C273418w.A0D(c40828JUf2.A06);
            C2AH c2ahA02 = C2AA.A02(new KJ3(fbUserSession, c2d2A07, (N22) C1C7.A03(jto.A03, fbUserSession, 114893), jto, animatedMediaPreprocessData, c5vv, mediaResourceCameraPositionA00, mediaResourceSendSourceA0c, i2, i3, z), c1fj, ECH.A18(c40828JUf2.A04));
            C2D2.A04(c2d2A07);
            C273418w.A0G(c40828JUf2.A07);
            C6HV c6hv = c40828JUf2.A0D;
            C6HW c6hw = C6HV.A00;
            if (C6HW.A03(c6hv)) {
                c4a5A03 = C1CO.A03();
                j = 72341671765155293L;
            } else {
                if (!c6hw.A09(c6hv)) {
                    zA1X = false;
                    C137366cA c137366cA = (C137366cA) C273418w.A0D(c40828JUf2.A05);
                    CallerContext callerContext = c40828JUf2.A02;
                    Context context = c40828JUf2.A00;
                    ((C137366cA) C273418w.A0D(c40828JUf2.A05)).A0C(context, c137366cA.A03(context, fbUserSession, callerContext, c40828JUf2.A0E, c2ahA02, strA03, zA1X), null);
                }
                c4a5A03 = C1CO.A03();
                j = 72340593729214043L;
            }
            zA1X = C18N.A1X(c4a5A03, j);
            C137366cA c137366cA2 = (C137366cA) C273418w.A0D(c40828JUf2.A05);
            CallerContext callerContext2 = c40828JUf2.A02;
            Context context2 = c40828JUf2.A00;
            ((C137366cA) C273418w.A0D(c40828JUf2.A05)).A0C(context2, c137366cA2.A03(context2, fbUserSession, callerContext2, c40828JUf2.A0E, c2ahA02, strA03, zA1X), null);
        } finally {
        }
    }
}
