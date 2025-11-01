package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.BitSet;

/* renamed from: X.AFm */
/* loaded from: classes5.dex */
public final class C21283AFm implements InterfaceC162707jE {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C2JG A04;
    public final /* synthetic */ C2JG A05;
    public final /* synthetic */ C2JG A06;
    public final /* synthetic */ C2JG A07;
    public final /* synthetic */ C2JG A08;
    public final /* synthetic */ VideoPlayerParams A09;
    public final /* synthetic */ VideoAttachment A0A;
    public final /* synthetic */ C196529Nv A0B;
    public final /* synthetic */ boolean A0C;

    public C21283AFm(Drawable drawable, Uri uri, C479229a c479229a, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C2JG c2jg6, VideoPlayerParams videoPlayerParams, VideoAttachment videoAttachment, C196529Nv c196529Nv, boolean z) {
        this.A02 = c479229a;
        this.A0B = c196529Nv;
        this.A0A = videoAttachment;
        this.A04 = c2jg;
        this.A01 = uri;
        this.A0C = z;
        this.A09 = videoPlayerParams;
        this.A05 = c2jg2;
        this.A06 = c2jg3;
        this.A03 = c2jg4;
        this.A08 = c2jg5;
        this.A00 = drawable;
        this.A07 = c2jg6;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        C2CD c2cdA04;
        C78673l8 c78673l8;
        MediaResource mediaResource;
        Uri uri;
        C479229a c479229a = this.A02;
        C196529Nv c196529Nv = this.A0B;
        VideoAttachment videoAttachment = this.A0A;
        C2JG c2jg = this.A04;
        Uri uri2 = this.A01;
        boolean z = this.A0C;
        VideoPlayerParams videoPlayerParams = this.A09;
        C2JG c2jg2 = this.A05;
        C2JG c2jg3 = this.A06;
        C2JG c2jg4 = this.A03;
        C2JG c2jg5 = this.A08;
        Drawable drawable = this.A00;
        C2JG c2jg6 = this.A07;
        Uri uri3 = (Uri) C187728sQ.A00(c479229a, c196529Nv, new Object[]{c196529Nv.A0A}, 43);
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C9JU c9juA05 = C9Q0.A05(c2h4A0V.A00);
        c9juA05.A01.A02 = c196529Nv.A00;
        c9juA05.A02.set(0);
        C188738uz c188738uz = c196529Nv.A0C;
        int i = videoAttachment.A06;
        int i2 = videoAttachment.A03;
        C273418w.A0G(c188738uz.A00);
        c9juA05.A01.A0A = new C188158tn(i, i2);
        c9juA05.A02.set(1);
        if (AbstractC165627oS.A1Y(c2jg) || uri2 == null) {
            uri2 = uri3;
        }
        C9Q0 c9q0 = c9juA05.A01;
        c9q0.A00 = uri2;
        c9q0.A0J = z;
        c9q0.A09 = videoPlayerParams;
        BitSet bitSet = c9juA05.A02;
        bitSet.set(4);
        c9q0.A08 = c196529Nv.A06;
        bitSet.set(2);
        c9juA05.A01.A07 = AbstractC165627oS.A1Y(c2jg2) ? C6I3.A09 : C6I3.A0F;
        c9juA05.A01.A0B = AbstractC165627oS.A1Y(c2jg2) ? c196529Nv.A07 : c196529Nv.A08;
        c9juA05.A02.set(3);
        c9juA05.A01.A0C = (InterfaceC22232AiA) c2jg3.A00();
        c9juA05.A01.A01 = (View.OnClickListener) c2jg4.A00();
        c9juA05.A01.A0E = (InterfaceC44473KxF) c2jg5.A00();
        boolean zA1Y = AbstractC165627oS.A1Y(c2jg2);
        C9Q0 c9q02 = c9juA05.A01;
        c9q02.A0I = zA1Y;
        c9q02.A03 = c196529Nv.A01;
        c9juA05.A1R(AbstractC165627oS.A1Y(c2jg) ? null : drawable);
        if (!z || (mediaResource = videoAttachment.A0E) == null || (uri = mediaResource.A0E) == null) {
            c2cdA04 = null;
        } else {
            C2F8 c2f8A01 = C2F8.A01(uri);
            c2f8A01.A0C = IEK.A00(mediaResource);
            c2cdA04 = c2f8A01.A04();
        }
        C9Q0 c9q03 = c9juA05.A01;
        c9q03.A04 = c2cdA04;
        c9q03.A0M = c196529Nv.A0K;
        c9q03.A0K = c196529Nv.A0I;
        c9q03.A05 = c196529Nv.A02;
        c9q03.A06 = c196529Nv.A04;
        c9q03.A0L = c196529Nv.A0J;
        c9q03.A0H = c196529Nv.A0G;
        c9q03.A0G = c196529Nv.A0F;
        c9juA05.A01.A0D = (AbstractC131886Ir) c2jg6.A00();
        AbstractC88894Cm.A04(c9juA05.A02, c9juA05.A03);
        c9juA05.A0D();
        c2h4A0V.A00(c9juA05.A01);
        if (videoAttachment.A0J) {
            EnumC78663l7 enumC78663l7 = EnumC78663l7.A0f;
            Integer num = C0RG.A0C;
            Integer num2 = C0RG.A0l;
            C29Y c29y = C29X.A02;
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA0V = AbstractC165637oT.A0V(num3, c2gd, 1);
            long jA02 = C8t6.A02(num3);
            c78673l8 = new C78673l8(AbstractC120875mq.A00(AbstractC165637oT.A0U(C61682qx.A00(C61682qx.A00(c29xA0V, C0RG.A15, 1, jA02), C0RG.A1O, 0, jA02), AbstractC480029j.A08(c2h4A0V, 2132023450), 0), 0.7f), enumC78663l7, num, num2);
        } else {
            c78673l8 = null;
        }
        c2h4A0V.A00(c78673l8);
        return new C2YA(C2H5.A0T(c41681s6, c2h4A0V), c03rArrA1Q, null);
    }
}
