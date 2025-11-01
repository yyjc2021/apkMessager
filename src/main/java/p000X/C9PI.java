package p000X;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImageAttachmentData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22217Ahu A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C208919wN A04;

    public C9PI() {
        super("VideoStickerPlayerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int i3;
        int i4;
        Point point;
        ImageAttachmentData imageAttachmentData = this.A01;
        C18P.A1K(c44301x5, imageAttachmentData);
        C273418w c273418wA00 = C273318u.A00(69336);
        MediaResource mediaResource = imageAttachmentData.A09;
        if (mediaResource != null) {
            i3 = mediaResource.A04;
            i4 = mediaResource.A00;
        } else {
            i3 = imageAttachmentData.A03;
            i4 = imageAttachmentData.A02;
        }
        C206179qE c206179qE = (C206179qE) C273418w.A0D(c273418wA00);
        int i5 = 0;
        if (i3 == 0 || i4 == 0) {
            point = new Point();
        } else {
            int size = View.MeasureSpec.getSize(i);
            C0M4 c0m4 = c206179qE.A00.A00;
            C5R1 c5r1 = (C5R1) c0m4.get();
            int iA02 = i3 > i4 ? c5r1.A02() : c5r1.A04();
            double d = iA02;
            int i6 = (int) (d * (i3 / i4));
            int iMin = Math.min(size, ((C5R1) c0m4.get()).A03());
            if (i6 > iMin) {
                iA02 = (int) (d * (iMin / i6));
                i5 = iMin;
            } else if (i6 < 0) {
                iA02 = (int) (d * (0.0d / i6));
            } else {
                i5 = i6;
            }
            point = new Point(i5, iA02);
        }
        AbstractC53732aN.A05(c44301x5, i, i2, point.x, point.y);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C197949Vq c197949Vq = (C197949Vq) obj;
        ImageAttachmentData imageAttachmentData = this.A01;
        C208919wN c208919wN = this.A04;
        Message message = this.A02;
        InterfaceC22217Ahu interfaceC22217Ahu = this.A03;
        AbstractC93764aE.A0k(1, c197949Vq, imageAttachmentData, c208919wN);
        AbstractC93754aD.A1M(message, interfaceC22217Ahu);
        c197949Vq.A06 = message;
        c197949Vq.A07 = interfaceC22217Ahu;
        c197949Vq.A05 = imageAttachmentData;
        c197949Vq.A09 = null;
        c208919wN.A01 = c197949Vq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9PI c9pi = (C9PI) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9pi.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                ImageAttachmentData imageAttachmentData = this.A01;
                ImageAttachmentData imageAttachmentData2 = c9pi.A01;
                if (imageAttachmentData != null) {
                    if (!imageAttachmentData.equals(imageAttachmentData2)) {
                        return false;
                    }
                } else if (imageAttachmentData2 != null) {
                    return false;
                }
                Message message = this.A02;
                Message message2 = c9pi.A02;
                if (message != null) {
                    if (!message.equals(message2)) {
                        return false;
                    }
                } else if (message2 != null) {
                    return false;
                }
                C208919wN c208919wN = this.A04;
                C208919wN c208919wN2 = c9pi.A04;
                if (c208919wN != null) {
                    if (!c208919wN.equals(c208919wN2)) {
                        return false;
                    }
                } else if (c208919wN2 != null) {
                    return false;
                }
                InterfaceC22217Ahu interfaceC22217Ahu = this.A03;
                InterfaceC22217Ahu interfaceC22217Ahu2 = c9pi.A03;
                if (interfaceC22217Ahu != null) {
                    if (!interfaceC22217Ahu.equals(interfaceC22217Ahu2)) {
                        return false;
                    }
                } else if (interfaceC22217Ahu2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        CallerContext callerContext = C197949Vq.A0A;
        C24750yX.A0G(fbUserSessionA08, 1);
        C197949Vq c197949Vq = new C197949Vq(context, null, 0);
        c197949Vq.A01 = fbUserSessionA08;
        c197949Vq.A00 = context;
        c197949Vq.A03 = C273318u.A01(context, 66532);
        c197949Vq.A04 = AbstractC165607oQ.A0J();
        c197949Vq.A0T(C01932._name_removed__res_0x7f1e0598);
        c197949Vq.A08 = (RichVideoPlayer) AbstractC07540Bh.A02(c197949Vq, R.id._name_removed__res_0x7f0b1320);
        c197949Vq.A02 = (FbDraweeView) AbstractC07540Bh.A02(c197949Vq, R.id._name_removed__res_0x7f0b05db);
        c197949Vq.A08.A0K(C6I3.A0B);
        RichVideoPlayer richVideoPlayer = c197949Vq.A08;
        Context context2 = c197949Vq.A00;
        richVideoPlayer.A0R(new VideoPlugin(context2));
        richVideoPlayer.A0R(new C138286dl(context2));
        richVideoPlayer.A0R(new LoadingSpinnerPlugin(context2));
        richVideoPlayer.A0U(true);
        richVideoPlayer.setBackgroundResource(C01872._name_removed__res_0x7f1800de);
        FbDraweeView fbDraweeView = c197949Vq.A02;
        if (fbDraweeView != null) {
            fbDraweeView.A0B(InterfaceC84623wX.A01);
            fbDraweeView.A00.A00().A04(C01872._name_removed__res_0x7f1800de);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197949Vq;
    }
}
