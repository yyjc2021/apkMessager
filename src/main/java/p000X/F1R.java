package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.media.editing.ContentFramingLayout;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class F1R extends AbstractC34186GBk implements HN6, CallerContextable {
    public static final String __redex_internal_original_name = "MontageViewerPhotoController";
    public Context A00;
    public Resources A01;
    public Animatable A02;
    public FbUserSession A03;
    public CallerContext A04;
    public FbDraweeView A05;
    public C0M4 A06;
    public C0M4 A07;
    public ImageAttachmentData A08;
    public ContentFramingLayout A09;
    public InterfaceC36298HMz A0A;
    public HQ5 A0B;
    public InterfaceC36391HQq A0C;
    public C177868Xh A0D;
    public InterfaceC165107nL A0E;
    public C43961wV A0F;
    public Executor A0G;

    public static void A00(F1R f1r) {
        FbDraweeView fbDraweeView = f1r.A05;
        if (fbDraweeView != null) {
            fbDraweeView.A05(null);
        }
        f1r.A08 = null;
        C30371EKd c30371EKd = (C30371EKd) C1C7.A04(f1r.A03, 101160);
        InterfaceC36298HMz interfaceC36298HMz = f1r.A0A;
        C24750yX.A0G(interfaceC36298HMz, 0);
        c30371EKd.A03.remove(interfaceC36298HMz);
    }

    public static void A01(F1R f1r) {
        InterfaceC84623wX interfaceC84623wX;
        if (f1r.A08 == null || f1r.A05 == null) {
            return;
        }
        C30371EKd c30371EKd = (C30371EKd) C1C7.A04(f1r.A03, 101160);
        FbDraweeView fbDraweeView = f1r.A05;
        ImageAttachmentData imageAttachmentData = f1r.A08;
        int i = imageAttachmentData.A03;
        int i2 = imageAttachmentData.A02;
        C24750yX.A0G(fbDraweeView, 1);
        Context contextA0B = AbstractC93734aB.A0B(fbDraweeView);
        IFC ifcA00 = c30371EKd.A00(contextA0B);
        if (AbstractC22358AkJ.A04(contextA0B) != 2) {
            interfaceC84623wX = ((double) i) / ((double) i2) >= ((double) ifcA00.A01) / ((double) ifcA00.A00) ? InterfaceC84623wX.A05 : InterfaceC84623wX.A01;
            C24750yX.A0F(interfaceC84623wX);
        } else {
            double d = ifcA00.A01 / ifcA00.A00;
            Boolean bool = false;
            interfaceC84623wX = (bool.equals(true) || Math.abs(((i / i2) - d) / d) >= 0.15d) ? InterfaceC84623wX.A05 : InterfaceC84623wX.A01;
        }
        fbDraweeView.A0B(interfaceC84623wX);
    }

    @Override // p000X.HN6
    public void pause() {
        Animatable animatable = this.A02;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
