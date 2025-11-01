package p000X;

import android.widget.SeekBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.K1c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42271K1c implements SeekBar.OnSeekBarChangeListener {
    public int A00;
    public boolean A01;
    public final FbUserSession A02;
    public final /* synthetic */ AbstractC39178Ihz A03;

    public C42271K1c(FbUserSession fbUserSession, AbstractC39178Ihz abstractC39178Ihz) {
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = abstractC39178Ihz;
        this.A02 = fbUserSession;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        C24750yX.A0G(seekBar, 0);
        AbstractC39178Ihz abstractC39178Ihz = this.A03;
        if (z) {
            int max = seekBar.getMax();
            int i2 = abstractC39178Ihz.A02;
            long j = abstractC39178Ihz.A01;
            if (i2 != -1) {
                i = 0;
            }
            int i3 = (int) ((j * i) / max);
            int i4 = abstractC39178Ihz.A00;
            if (i4 != -1) {
                i3 += i4;
            }
            C6IC c6ic = ((AbstractC36482HUz) abstractC39178Ihz).A06;
            if (c6ic != null) {
                c6ic.A0A(new C6JV(EnumC105054wK.A2g, i3, -1, this.A00, this.A01, false));
            }
            abstractC39178Ihz.A0l(i3, abstractC39178Ihz.A01);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        boolean zA0B;
        int iA00;
        C24750yX.A0G(seekBar, 0);
        AbstractC39178Ihz abstractC39178Ihz = this.A03;
        abstractC39178Ihz.A0C = true;
        L6Q l6q = ((AbstractC36482HUz) abstractC39178Ihz).A08;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) abstractC39178Ihz).A09;
        VideoPlayerParams videoPlayerParams = abstractC39178Ihz.A09;
        if (l6q != null) {
            zA0B = l6q.isPlaying();
        } else {
            if (anonymousClass899 == null || videoPlayerParams == null) {
                return;
            }
            zA0B = anonymousClass899.A0B(((AbstractC36482HUz) abstractC39178Ihz).A03, videoPlayerParams.A0u);
        }
        this.A01 = zA0B;
        L6Q l6q2 = ((AbstractC36482HUz) abstractC39178Ihz).A08;
        AnonymousClass899 anonymousClass8992 = ((AbstractC36482HUz) abstractC39178Ihz).A09;
        VideoPlayerParams videoPlayerParams2 = abstractC39178Ihz.A09;
        if (l6q2 != null) {
            iA00 = l6q2.Ahp();
        } else if (anonymousClass8992 == null || videoPlayerParams2 == null) {
            iA00 = -1;
        } else {
            iA00 = anonymousClass8992.A00(((AbstractC36482HUz) abstractC39178Ihz).A03, videoPlayerParams2.A0u);
        }
        this.A00 = iA00;
        C6IC c6ic = ((AbstractC36482HUz) abstractC39178Ihz).A06;
        if (c6ic != null) {
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 1);
            C39126Igy c39126Igy = new C39126Igy();
            c39126Igy.A00 = -1;
            c39126Igy.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c39126Igy);
            if (this.A01) {
                AbstractC36448HTg.A02(EnumC105054wK.A2M, c6ic);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) throws NumberFormatException {
        C6I3 c6i3A04;
        PlayerOrigin playerOriginB6J;
        boolean zA09;
        C77173i9 c77173i9;
        C167327sI c167327sIA06;
        C24750yX.A0G(seekBar, 0);
        AbstractC39178Ihz abstractC39178Ihz = this.A03;
        abstractC39178Ihz.A0C = false;
        int progress = seekBar.getProgress();
        int max = seekBar.getMax();
        int i = abstractC39178Ihz.A02;
        long j = abstractC39178Ihz.A01;
        if (i != -1) {
            progress = 0;
        }
        int i2 = (int) ((j * progress) / max);
        int i3 = abstractC39178Ihz.A00;
        if (i3 != -1) {
            i2 += i3;
        }
        C6IC c6ic = ((AbstractC36482HUz) abstractC39178Ihz).A06;
        VideoPlayerParams videoPlayerParams = abstractC39178Ihz.A09;
        L6Q l6q = ((AbstractC36482HUz) abstractC39178Ihz).A08;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) abstractC39178Ihz).A09;
        String str = videoPlayerParams != null ? videoPlayerParams.A0u : null;
        if (l6q != null) {
            c6i3A04 = l6q.B6N();
            playerOriginB6J = l6q.B6J();
            zA09 = l6q.BYm();
        } else {
            if (anonymousClass899 == null || videoPlayerParams == null) {
                return;
            }
            c6i3A04 = anonymousClass899.A04();
            playerOriginB6J = ((AbstractC36482HUz) abstractC39178Ihz).A03;
            zA09 = anonymousClass899.A09(playerOriginB6J, str);
        }
        if (c6ic != null) {
            if (videoPlayerParams != null && (c77173i9 = videoPlayerParams.A0d) != null && str != null && playerOriginB6J != null) {
                RunnableC43171KaF runnableC43171KaF = new RunnableC43171KaF(c6i3A04, playerOriginB6J, videoPlayerParams, this, abstractC39178Ihz, c77173i9, str, i2, zA09);
                if (!videoPlayerParams.A2C || (c167327sIA06 = ((C131276Fw) C273418w.A0D(abstractC39178Ihz.A0K)).A06(playerOriginB6J, str)) == null) {
                    runnableC43171KaF.run();
                } else {
                    c167327sIA06.A0p.post(runnableC43171KaF);
                }
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 1);
                C39126Igy c39126Igy = new C39126Igy();
                c39126Igy.A01 = num;
                c39126Igy.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c39126Igy);
            }
            C6IC c6ic2 = ((AbstractC36482HUz) abstractC39178Ihz).A06;
            if (c6ic2 != null) {
                AbstractC36448HTg.A03(EnumC105054wK.A2M, c6ic2, i2);
            }
        }
    }
}
