package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes5.dex */
public final class A2I {
    public View.OnTouchListener A00;
    public C54003QlR A01;
    public AudioPlayerWaveformBubbleView A02;
    public C207779tY A03;
    public EnumC139026fD A04;
    public C8tL A05;
    public Integer A06;
    public MigColorScheme A07;
    public List A08;
    public boolean A09;
    public final InterfaceC21945Ad4 A0A;
    public final InterfaceC22258Aie A0B;
    public final boolean A0C;
    public final Context A0D;
    public final BT5 A0E;
    public final C204279mm A0F;

    public A2I(Context context, BT5 bt5, InterfaceC22258Aie interfaceC22258Aie, boolean z) {
        C18P.A1J(context, bt5);
        this.A0D = context;
        this.A0B = interfaceC22258Aie;
        this.A0E = bt5;
        this.A0C = z;
        this.A0F = (C204279mm) AbstractC272018e.A05(69332);
        this.A04 = EnumC139026fD.A02;
        this.A0A = new ABN(this);
    }

    public static final void A00(FbUserSession fbUserSession, MigColorScheme migColorScheme, A2I a2i, int i, boolean z) throws Resources.NotFoundException {
        Number number;
        boolean zA1U = z;
        int iIntValue = i;
        a2i.A07 = migColorScheme;
        a2i.A09 = zA1U;
        BT5 bt5 = a2i.A0E;
        Context context = a2i.A0D;
        Object obj = bt5.A03;
        Integer num = C0RG.A01;
        Resources resources = context.getResources();
        int dimensionPixelSize = obj == num ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190039) / 2 : resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(2132344832);
        C33291be c33291be = new C33291be();
        c33291be.A01 = false;
        c33291be.A00 = true;
        C33331bj c33331bjA00 = c33291be.A00();
        if (!z) {
            zA1U = AnonymousClass001.A1U(migColorScheme.CsK(c33331bjA00));
        }
        C1290065y c1290065y = new C1290065y(AbstractC204249mj.A00(context) ? AbstractC165647oU.A0T(dimensionPixelSize2, dimensionPixelSize) : AbstractC165647oU.A0T(dimensionPixelSize, dimensionPixelSize2));
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = a2i.A02;
        if (audioPlayerWaveformBubbleView != null) {
            int iA00 = C8t6.A00(obj == num ? C0RG.A00 : C0RG.A0C);
            List list = a2i.A08;
            if (list != null && (number = (Number) AbstractC12100Xa.A0a(list, 0)) != null) {
                iIntValue = number.intValue();
            }
            List list2 = a2i.A08;
            audioPlayerWaveformBubbleView.A0G(fbUserSession, c1290065y, list2 != null ? (Integer) AbstractC12100Xa.A0a(list2, 1) : null, iA00, iIntValue, false, zA1U);
        }
    }

    public final void A01(long j, long j2) {
        Long lValueOf = Long.valueOf(j);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = this.A02;
        if (audioPlayerWaveformBubbleView != null) {
            audioPlayerWaveformBubbleView.A0F(AbstractC93754aD.A0A(lValueOf));
        }
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = this.A02;
        if (audioPlayerWaveformBubbleView2 != null) {
            audioPlayerWaveformBubbleView2.setProgress(j / j2);
        }
    }

    public final void A02(FbUserSession fbUserSession, List list) throws Resources.NotFoundException {
        int iIntValue;
        MigColorScheme migColorScheme;
        C24750yX.A0G(fbUserSession, 0);
        if (list != null) {
            this.A08 = list;
            migColorScheme = this.A07;
            if (migColorScheme == null) {
                return;
            }
            Number number = (Number) AbstractC12100Xa.A0a(list, 0);
            iIntValue = number != null ? number.intValue() : -1;
        } else {
            this.A08 = null;
            Integer num = this.A06;
            if (num == null) {
                return;
            }
            iIntValue = num.intValue();
            migColorScheme = this.A07;
            if (migColorScheme == null) {
                return;
            }
        }
        A00(fbUserSession, migColorScheme, this, iIntValue, this.A09);
    }

    public final void A03(MediaResource mediaResource, Long l) {
        ImmutableList immutableList;
        VoiceVisualizer voiceVisualizer;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = this.A02;
        if (audioPlayerWaveformBubbleView != null && (voiceVisualizer = audioPlayerWaveformBubbleView.A0F) != null) {
            voiceVisualizer.A0C.clear();
        }
        WaveformData waveformData = mediaResource.A0a;
        if (waveformData == null || (immutableList = waveformData.A01) == null || immutableList.isEmpty()) {
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = this.A02;
            if (audioPlayerWaveformBubbleView2 != null) {
                audioPlayerWaveformBubbleView2.A0F.A04(VoiceVisualizer.A0J, 1.0f);
            }
        } else {
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView3 = this.A02;
            if (audioPlayerWaveformBubbleView3 != null) {
                audioPlayerWaveformBubbleView3.A0F.A04(immutableList, 1.0f);
            }
        }
        long j = mediaResource.A08;
        Long lValueOf = Long.valueOf(j);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView4 = this.A02;
        if (audioPlayerWaveformBubbleView4 != null) {
            audioPlayerWaveformBubbleView4.A0F(AbstractC93754aD.A0A(lValueOf));
        }
        long jLongValue = l != null ? l.longValue() : j;
        if (this.A04 != EnumC139026fD.A05) {
            A01(jLongValue, j);
        }
    }
}
