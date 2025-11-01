package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbView;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.95d, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95d extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C207629tF A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21984Adh A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21985Adi A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1923695a A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A06;

    public C95d() {
        super("ThreadViewAudioPlayerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int iA00;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A06;
        C18O.A1M(c41681s6, 0, c44301x5);
        AbstractC93754aD.A1M(fbUserSession, c181488gO);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67776);
        AudioAttachmentData audioAttachmentData = c181488gO.A01;
        if (audioAttachmentData != null) {
            Context context = c41681s6.A0C;
            int dimension = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19004e);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                iA00 = View.MeasureSpec.getSize(i);
            } else {
                c29931LmA0L.get();
                iA00 = C178628aW.A00(context, View.MeasureSpec.getSize(i), 0, audioAttachmentData.A00, AnonymousClass001.A1S(audioAttachmentData.A02));
            }
            AbstractC53732aN.A05(c44301x5, i, i2, iA00, dimension);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bd A[PHI: r8
      0x01bd: PHI (r8v4 java.lang.Integer) = (r8v3 java.lang.Integer), (r8v3 java.lang.Integer), (r8v8 java.lang.Integer) binds: [B:13:0x007f, B:15:0x0083, B:76:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ec  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException {
        Integer num;
        boolean z;
        int color;
        Integer num2;
        AvatarAudioMessagePose avatarAudioMessagePose;
        long j;
        FbView fbView;
        int i;
        WaveformData waveformData;
        Uri uri;
        C1924195i c1924195i = (C1924195i) obj;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A06;
        C207629tF c207629tF = this.A01;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C1923695a c1923695a = this.A05;
        InterfaceC21984Adh interfaceC21984Adh = this.A03;
        InterfaceC21985Adi interfaceC21985Adi = this.A04;
        C18Q.A0J(1, c1924195i, fbUserSession, c181488gO, c207629tF);
        AbstractC93764aE.A14(interfaceC187048r6, c1923695a, interfaceC21984Adh);
        C24750yX.A0G(interfaceC21985Adi, 8);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        c207629tF.A01 = c1924195i;
        Message message = c181488gO.A03;
        ImmutableList immutableList = C2A7.A06;
        c1924195i.A0D = message.A1V != null ? c82q.A01(message) : false;
        C1924195i.A07(c1924195i);
        c1924195i.A09 = c181488gO;
        c1924195i.A06 = new C1924295k(interfaceC21984Adh, c181488gO);
        c1924195i.A07 = c207629tF.A02;
        AudioAttachmentData audioAttachmentData = c181488gO.A01;
        if (!C24750yX.areEqual(c1924195i.A04, audioAttachmentData)) {
            c1924195i.A00 = -1;
            c1924195i.A04 = audioAttachmentData;
            c1924195i.A05 = LBS.A04;
            Integer num3 = C0RG.A00;
            c1924195i.A0C = num3;
            C1924195i.A0A(c1924195i);
            if (audioAttachmentData == null) {
                j = -1;
            } else {
                j = audioAttachmentData.A00;
                if (j > 86400000) {
                    C18960nH.A02(C95v.class, StringFormatUtil.formatStrLocaleSafe("Invalid audio attachment duration: %dms", C18N.A1a(j)));
                    j = -2;
                }
            }
            c1924195i.A01 = j;
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
            audioPlayerWaveformBubbleView.A0F(j);
            c1924195i.A0O.A0F(j);
            C54003QlR c54003QlR = c1924195i.A08;
            if (c54003QlR != null) {
                c54003QlR.A0C(c1924195i.A0M);
                c1924195i.A08 = null;
            }
            if (audioAttachmentData == null || (uri = audioAttachmentData.A01) == null) {
                C1924195i.A06(c1924195i);
                audioPlayerWaveformBubbleView.A0H(fbUserSession, num3);
                if (audioAttachmentData == null) {
                    waveformData = audioAttachmentData.A03;
                    if (waveformData == null) {
                        ImmutableList immutableList2 = waveformData.A01;
                        if (AbstractC165607oQ.A1a(immutableList2)) {
                            audioPlayerWaveformBubbleView.A0F.A04(VoiceVisualizer.A0J, 1.0f);
                            if (audioAttachmentData == null) {
                                fbView = audioPlayerWaveformBubbleView.A0D;
                                i = 8;
                                fbView.setVisibility(i);
                                c1924195i.requestLayout();
                            }
                        } else {
                            audioPlayerWaveformBubbleView.A0F.A04(immutableList2, 1.0f);
                        }
                        if (audioAttachmentData.A02 != null) {
                            fbView = audioPlayerWaveformBubbleView.A0D;
                            i = 0;
                        }
                        fbView.setVisibility(i);
                        c1924195i.requestLayout();
                    }
                }
            } else {
                Uri uri2 = (Uri) ((C188628un) C1C7.A02(null, fbUserSession, 131266)).A00.AsH(uri);
                if (uri2 == null) {
                    C6UY c6uy = c1924195i.A0L;
                    if ("mms".equals(uri.getAuthority())) {
                        C1924195i.A06(c1924195i);
                        C1924195i.A00(uri, fbUserSession, c1924195i, true);
                        waveformData = audioAttachmentData.A03;
                        if (waveformData == null) {
                        }
                    } else {
                        if (!c6uy.A00.A08("play_audio_interstitial")) {
                            Context contextA0H = C18P.A0H();
                            if (contextA0H == null) {
                                C24750yX.A0F(contextA0H);
                            }
                            NetworkInfo networkInfo = ((ConnectivityManager) AbstractC93744aC.A0c(contextA0H, 1, 131195)).getNetworkInfo(1);
                            if (networkInfo == null || !networkInfo.isConnected() || !networkInfo.isAvailable()) {
                            }
                            waveformData = audioAttachmentData.A03;
                            if (waveformData == null) {
                            }
                        }
                        audioPlayerWaveformBubbleView.A0H(fbUserSession, C0RG.A0N);
                        C1924195i.A05(c1924195i);
                        waveformData = audioAttachmentData.A03;
                        if (waveformData == null) {
                        }
                    }
                } else {
                    c1924195i.A02 = uri2;
                    num3 = C0RG.A0N;
                    audioPlayerWaveformBubbleView.A0H(fbUserSession, num3);
                    c1924195i.A05 = LBS.A02;
                    c1924195i.A0E(fbUserSession);
                    if (C1924195i.A0B(c1924195i)) {
                        C1924195i.A08(c1924195i);
                    }
                    audioPlayerWaveformBubbleView.A0H(fbUserSession, num3);
                    if (audioAttachmentData == null) {
                    }
                }
            }
        }
        boolean zA0H = C2A7.A0H(message);
        C43961wV c43961wV = c1924195i.A0Q;
        if (zA0H) {
            c43961wV.A04();
        } else {
            c43961wV.A03();
        }
        int i2 = c1923695a.A00;
        boolean zA01 = C0BV.A01(i2);
        AudioAttachmentData audioAttachmentData2 = c1924195i.A04;
        List listA00 = (audioAttachmentData2 == null || (avatarAudioMessagePose = audioAttachmentData2.A02) == null) ? null : avatarAudioMessagePose.A00();
        Context context = c1924195i.getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = c1924195i.A0P;
        C1290065y c1290065yA00 = c1923695a.A00();
        C24750yX.A0C(c1290065yA00);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        int iA00 = enumC45451zD.A00();
        int iA06 = listA00 != null ? AbstractC93754aD.A06(listA00, 0) : i2;
        if (listA00 != null) {
            num = (Integer) listA00.get(1);
            z = false;
        } else {
            num = null;
            z = c1923695a.A01;
        }
        audioPlayerWaveformBubbleView2.A0G(fbUserSessionA0G, c1290065yA00, num, iA00, iA06, z, zA01);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView3 = c1924195i.A0O;
        int iA002 = enumC45451zD.A00();
        if (listA00 != null) {
            color = AbstractC93754aD.A06(listA00, 0);
            num2 = (Integer) listA00.get(1);
        } else {
            double dA00 = AbstractC43351vP.A00(i2);
            int i3 = C01872._name_removed__res_0x7f180036;
            if (dA00 < 0.1d) {
                i3 = C01872._name_removed__res_0x7f180037;
            }
            color = context.getColor(i3);
            num2 = null;
        }
        audioPlayerWaveformBubbleView3.A0G(fbUserSessionA0G, c1290065yA00, num2, iA002, color, false, zA01);
        ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
        C24750yX.A0G(c1924195i.A0E, 0);
        if (!C24750yX.areEqual(threadViewColorSchemeAf5, audioPlayerWaveformBubbleView2.A01)) {
            audioPlayerWaveformBubbleView2.A01 = threadViewColorSchemeAf5;
            AudioPlayerWaveformBubbleView.A00(audioPlayerWaveformBubbleView2);
        }
        if (!C24750yX.areEqual(threadViewColorSchemeAf5, audioPlayerWaveformBubbleView3.A01)) {
            audioPlayerWaveformBubbleView3.A01 = threadViewColorSchemeAf5;
            AudioPlayerWaveformBubbleView.A00(audioPlayerWaveformBubbleView3);
        }
        interfaceC21985Adi.Bq3();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C1924195i c1924195i = (C1924195i) obj;
        C24750yX.A0G(c1924195i, 1);
        c1924195i.A06 = null;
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
                C95d c95d = (C95d) c1gb;
                C207629tF c207629tF = this.A01;
                C207629tF c207629tF2 = c95d.A01;
                if (c207629tF == null) {
                    if (c207629tF2 != null) {
                        return false;
                    }
                }
                C1923695a c1923695a = this.A05;
                C1923695a c1923695a2 = c95d.A05;
                if (c1923695a != null) {
                    if (!c1923695a.equals(c1923695a2)) {
                        return false;
                    }
                } else if (c1923695a2 != null) {
                    return false;
                }
                InterfaceC21984Adh interfaceC21984Adh = this.A03;
                InterfaceC21984Adh interfaceC21984Adh2 = c95d.A03;
                if (interfaceC21984Adh != null) {
                    if (!interfaceC21984Adh.equals(interfaceC21984Adh2)) {
                        return false;
                    }
                } else if (interfaceC21984Adh2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c95d.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C181488gO c181488gO = this.A06;
                C181488gO c181488gO2 = c95d.A06;
                if (c181488gO != null) {
                    if (!c181488gO.equals(c181488gO2)) {
                        return false;
                    }
                } else if (c181488gO2 != null) {
                    return false;
                }
                InterfaceC21985Adi interfaceC21985Adi = this.A04;
                InterfaceC21985Adi interfaceC21985Adi2 = c95d.A04;
                if (interfaceC21985Adi != null) {
                    if (!interfaceC21985Adi.equals(interfaceC21985Adi2)) {
                        return false;
                    }
                } else if (interfaceC21985Adi2 != null) {
                    return false;
                }
                InterfaceC187048r6 interfaceC187048r6 = this.A02;
                InterfaceC187048r6 interfaceC187048r62 = c95d.A02;
                if (interfaceC187048r6 != null) {
                    if (!interfaceC187048r6.equals(interfaceC187048r62)) {
                        return false;
                    }
                } else if (interfaceC187048r62 != null) {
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
        return new C1924195i(context);
    }
}
