package com.facebook.messaging.media.editing.video.player;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.widget.text.BetterTextView;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC1521779z;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40372JBp;
import p000X.AbstractC41810Jo3;
import p000X.AbstractC42001JtZ;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C21742AZd;
import p000X.C22891AtO;
import p000X.C24750yX;
import p000X.C39179Ii0;
import p000X.C39180Ii1;
import p000X.C40782JSb;
import p000X.C43961wV;
import p000X.C51764P1g;
import p000X.C52891PvD;
import p000X.C53763Qaa;
import p000X.C53897QiD;
import p000X.C53906QiN;
import p000X.C53936QjG;
import p000X.C54044Qmv;
import p000X.C6HV;
import p000X.C6HW;
import p000X.EnumC52188Pet;
import p000X.InterfaceC44439Kwh;
import p000X.InterfaceC44616Kza;
import p000X.InterfaceC44622Kzg;
import p000X.InterfaceC55734RnZ;
import p000X.JVN;
import p000X.JXQ;
import p000X.KHU;
import p000X.P6Q;
import p000X.P6T;
import p000X.P6X;
import p000X.PfR;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class VVPMultimediaEditorVideoPlayer extends Layer implements InterfaceC44616Kza, InterfaceC44439Kwh {
    public int A00;
    public int A01;
    public AbstractC42001JtZ A02;
    public EnumC52188Pet A03;
    public C43961wV A04;
    public String A05;
    public boolean A06;
    public Uri A07;
    public MontageBackgroundColor A08;
    public InterfaceC55734RnZ A09;
    public boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C54044Qmv A00(VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer) {
        int i;
        int[] iArr;
        Uri uri = vVPMultimediaEditorVideoPlayer.A07;
        if (uri == null) {
            return null;
        }
        boolean z = vVPMultimediaEditorVideoPlayer.A0A;
        MontageBackgroundColor montageBackgroundColor = vVPMultimediaEditorVideoPlayer.A08;
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0O();
        }
        C53897QiD c53897QiD = new C53897QiD(AnonymousClass001.A0G(path));
        long j = vVPMultimediaEditorVideoPlayer.A01;
        long j2 = vVPMultimediaEditorVideoPlayer.A00;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c53897QiD.A03 = new C51764P1g(timeUnit, j, j2);
        C52891PvD c52891PvDA00 = c53897QiD.A00();
        C53763Qaa c53763Qaa = new C53763Qaa();
        PfR pfR = PfR.A05;
        C53936QjG c53936QjG = new C53936QjG(pfR, "video_track", 0L);
        C53936QjG.A00(c53936QjG, new C53906QiN(new C51764P1g(timeUnit, -1L, -1L), new P6X(0.0f, 0.0f, 1.0f, 0.0f, 1.0f, false, true)), "layout_media_effect");
        AbstractC36438HSt.A1U(c53763Qaa, c53936QjG, c52891PvDA00);
        PfR pfR2 = PfR.A02;
        AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(pfR2, 0L), c52891PvDA00);
        int i2 = -16777216;
        if (montageBackgroundColor == null || (iArr = montageBackgroundColor.A01) == null) {
            i = -16777216;
            if (montageBackgroundColor != null) {
            }
            P6Q p6q = new P6Q(AbstractC41810Jo3.A00(i, i2));
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            p6q.A02 = num;
            c53763Qaa.A03(pfR, p6q, "gradient_filter_id");
            C53763Qaa.A00(new C51764P1g(timeUnit, -1L, -1L), pfR2, c53763Qaa, new P6T(z ? 0.0f : 1.0f), "volume_effect_id");
            return AbstractC40372JBp.A00(pfR, c53763Qaa);
        }
        i = iArr[0];
        int[] iArr2 = montageBackgroundColor.A01;
        if (iArr2 != null) {
            i2 = iArr2[1];
        }
        P6Q p6q2 = new P6Q(AbstractC41810Jo3.A00(i, i2));
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        p6q2.A02 = num2;
        c53763Qaa.A03(pfR, p6q2, "gradient_filter_id");
        C53763Qaa.A00(new C51764P1g(timeUnit, -1L, -1L), pfR2, c53763Qaa, new P6T(z ? 0.0f : 1.0f), "volume_effect_id");
        return AbstractC40372JBp.A00(pfR, c53763Qaa);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A08(float f) {
        super.A08(f);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0W(super.A03, super.A04, super.A00, super.A02);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A09(float f) {
        super.A09(f);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0W(super.A03, super.A04, f, super.A02);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A0A(float f, float f2) {
        super.A0A(f, f2);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0W(f, f2, super.A00, super.A02);
    }

    @Override // p000X.InterfaceC44616Kza
    public int Ahp() {
        InterfaceC44622Kzg interfaceC44622Kzg;
        if (this.A06) {
            return 0;
        }
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        return ((int) ((jxq == null || (interfaceC44622Kzg = jxq.A09) == null) ? 0L : TimeUnit.NANOSECONDS.toMillis(interfaceC44622Kzg.Ahq()))) + Math.max(0, this.A01);
    }

    @Override // p000X.InterfaceC44439Kwh
    public C40782JSb AlD() {
        return new C40782JSb((BetterTextView) AbstractC22353AkE.A0G(this.A04.A01(), R.id._name_removed__res_0x7f0b15f9));
    }

    @Override // p000X.InterfaceC44616Kza
    public AbstractC42001JtZ Avn() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44616Kza
    public int BND() {
        long millis;
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        if (jxq != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
            millis = timeUnit.toMillis(interfaceC44622Kzg != null ? interfaceC44622Kzg.Akq() : 0L);
        } else {
            millis = 0;
        }
        return (int) millis;
    }

    @Override // p000X.InterfaceC44616Kza
    public boolean BRs() {
        return this.A03 == EnumC52188Pet.A04;
    }

    @Override // p000X.InterfaceC44616Kza
    public void BSe() {
        this.A04.A03();
    }

    @Override // p000X.InterfaceC44616Kza
    public void Bcv(int i) {
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0X(TimeUnit.MILLISECONDS.toNanos(i - Math.max(0, this.A01)));
    }

    @Override // p000X.InterfaceC44616Kza
    public void BxC() {
    }

    @Override // p000X.InterfaceC44439Kwh
    public void CVT(MessengerIgluFilter messengerIgluFilter, MessengerIgluFilter messengerIgluFilter2, float f) {
        C24750yX.A0I(messengerIgluFilter, messengerIgluFilter2);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0Z(messengerIgluFilter, messengerIgluFilter2, f);
    }

    @Override // p000X.InterfaceC44616Kza
    public void ChZ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        if (jxq != null) {
            jxq.A01();
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void CmK(AbstractC1521779z abstractC1521779z) {
        C24750yX.A0G(abstractC1521779z, 1);
        KHU khu = new KHU(abstractC1521779z, 1);
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        if (jxq != null) {
            jxq.A0D.add(khu);
        }
        this.A09 = khu;
    }

    @Override // p000X.InterfaceC44616Kza
    public void D1H(JVN jvn) {
        C24750yX.A0G(jvn, 0);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A00 = jvn;
    }

    @Override // p000X.InterfaceC44616Kza
    public void D2E(View.OnLayoutChangeListener onLayoutChangeListener) {
    }

    @Override // p000X.InterfaceC44616Kza
    public void DAm() {
        this.A04.A04();
    }

    @Override // p000X.InterfaceC44616Kza
    public void DBl(FbUserSession fbUserSession, C22891AtO c22891AtO, C6HV c6hv, MontageBackgroundColor montageBackgroundColor, VideoPlayerParams videoPlayerParams, boolean z, boolean z2, boolean z3) {
        Uri uri;
        boolean zA0V = C24750yX.A0V(fbUserSession, videoPlayerParams);
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        if (jxq != null && jxq.A09 != null) {
            MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04);
            float f = z2 ? 0.0f : 1.0f;
            JXQ jxq2 = multimediaEditorVirtualVideoPlayerView.A02;
            if (jxq2 != null) {
                PfR pfR = PfR.A02;
                P6T p6t = new P6T(f);
                InterfaceC44622Kzg interfaceC44622Kzg = jxq2.A09;
                if (interfaceC44622Kzg != null) {
                    interfaceC44622Kzg.DHy(pfR, p6t, "volume_effect_id");
                }
            }
            MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView2 = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04);
            boolean z4 = videoPlayerParams.A26;
            JXQ jxq3 = multimediaEditorVirtualVideoPlayerView2.A02;
            if (jxq3 != null) {
                jxq3.A0G = z4;
                InterfaceC44622Kzg interfaceC44622Kzg2 = jxq3.A09;
                if (interfaceC44622Kzg2 != null) {
                    interfaceC44622Kzg2.D4e(z4);
                }
            }
            JXQ jxq4 = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
            if (jxq4 != null) {
                jxq4.A01();
                return;
            }
            return;
        }
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource == null || (uri = videoDataSource.A07) == null) {
            return;
        }
        this.A07 = uri;
        this.A0A = z2;
        this.A08 = montageBackgroundColor;
        C54044Qmv c54044QmvA00 = A00(this);
        if (c54044QmvA00 != null) {
            MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView3 = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04);
            String str = this.A05;
            String str2 = C6HW.A03(c6hv) ? "vvp_video_story" : C6HV.A00.A09(c6hv) ? "vvp_video_message" : "vvp_video_other";
            C39180Ii1 c39180Ii1 = new C39180Ii1();
            c39180Ii1.A00 = fbUserSession;
            Integer num = C0RG.A0C;
            c39180Ii1.A01 = C21742AZd.A00(num, c39180Ii1, 38);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C39179Ii0 c39179Ii0 = new C39179Ii0();
            c39179Ii0.A00 = fbUserSession;
            c39179Ii0.A01 = C21742AZd.A00(num, c39179Ii0, 37);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            multimediaEditorVirtualVideoPlayerView3.A0Y(fbUserSession, c39179Ii0, c54044QmvA00, c39180Ii1, str, str2);
            JXQ jxq5 = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
            if (jxq5 != null) {
                jxq5.A0G = zA0V;
                InterfaceC44622Kzg interfaceC44622Kzg3 = jxq5.A09;
                if (interfaceC44622Kzg3 != null) {
                    interfaceC44622Kzg3.D4e(zA0V);
                }
            }
            MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView4 = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04);
            KHU khu = new KHU(this, 2);
            JXQ jxq6 = multimediaEditorVirtualVideoPlayerView4.A02;
            if (jxq6 != null) {
                jxq6.A0D.add(khu);
            }
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void DDD() {
        InterfaceC44622Kzg interfaceC44622Kzg;
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02;
        if (jxq == null || (interfaceC44622Kzg = jxq.A09) == null) {
            return;
        }
        interfaceC44622Kzg.pause();
    }

    @Override // p000X.InterfaceC44616Kza
    public void DGX() {
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A0V();
        this.A07 = null;
        this.A0A = false;
        this.A01 = -1;
        this.A00 = -1;
        this.A08 = null;
        AbstractC36439HSu.A1R(this);
    }

    @Override // p000X.InterfaceC44616Kza
    public void DGs(AbstractC1521779z abstractC1521779z) {
        JXQ jxq;
        InterfaceC55734RnZ interfaceC55734RnZ = this.A09;
        if (interfaceC55734RnZ == null || (jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A04)).A02) == null) {
            return;
        }
        jxq.A0D.remove(interfaceC55734RnZ);
    }
}
