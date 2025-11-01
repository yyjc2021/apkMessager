package com.facebook.video.plugins;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.widget.FbImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36482HUz;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass899;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39141IhD;
import p000X.C40689JOg;
import p000X.C41601rw;
import p000X.C62112rg;
import p000X.C6I3;
import p000X.C6IC;
import p000X.C6IT;
import p000X.C6J9;
import p000X.ECK;
import p000X.EnumC105054wK;
import p000X.InterfaceC44587Kz7;
import p000X.JTV;
import p000X.JWK;
import p000X.K0A;
import p000X.KZW;
import p000X.KZX;
import p000X.L6R;

/* loaded from: classes8.dex */
public final class SoundTogglePlugin extends AbstractC36482HUz {
    public static final EnumC105054wK A08 = EnumC105054wK.A2g;
    public VideoPlayerParams A00;
    public boolean A01;
    public final InterfaceC44587Kz7 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final JWK A06;
    public final FbImageView A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundTogglePlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A05 = C273518x.A00(66680);
        this.A03 = C273518x.A00(16431);
        this.A04 = AbstractC93734aB.A0X();
        this.A02 = (InterfaceC44587Kz7) C272118f.A01(114774);
        this.A06 = new JWK(context, this);
        A0D(C01932._name_removed__res_0x7f1e073f);
        this.A07 = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b14f5);
        AbstractC36436HSr.A1R(new C39141IhD(AbstractC93764aE.A08(context), this), this);
        setOnClickListener(new K0A(this, context, 80));
    }

    public static final Boolean A00(SoundTogglePlugin soundTogglePlugin) {
        boolean zBZT;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) soundTogglePlugin).A09;
        if (anonymousClass899 != null) {
            VideoPlayerParams videoPlayerParams = soundTogglePlugin.A00;
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) soundTogglePlugin).A03;
            if (videoPlayerParams == null || ((AbstractC36482HUz) soundTogglePlugin).A05 == null || playerOrigin == null) {
                return null;
            }
            zBZT = anonymousClass899.A0A(playerOrigin, videoPlayerParams.A0u);
        } else {
            L6R l6r = ((AbstractC36482HUz) soundTogglePlugin).A07;
            if (l6r == null) {
                return null;
            }
            zBZT = l6r.BZT();
        }
        return Boolean.valueOf(zBZT);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 com.facebook.video.plugins.SoundTogglePlugin) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0018 A[Catch: all -> 0x006c, TryCatch #0 {, blocks: (B:43:0x0002, B:45:0x0006, B:47:0x000a, B:48:0x0014, B:50:0x0018, B:52:0x001c, B:54:0x0020, B:55:0x002c, B:57:0x0030, B:59:0x0039, B:60:0x003e, B:62:0x0047, B:61:0x0043, B:63:0x004d, B:65:0x0051, B:67:0x0055, B:68:0x0060, B:70:0x0064), top: B:76:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0030 A[Catch: all -> 0x006c, TryCatch #0 {, blocks: (B:43:0x0002, B:45:0x0006, B:47:0x000a, B:48:0x0014, B:50:0x0018, B:52:0x001c, B:54:0x0020, B:55:0x002c, B:57:0x0030, B:59:0x0039, B:60:0x003e, B:62:0x0047, B:61:0x0043, B:63:0x004d, B:65:0x0051, B:67:0x0055, B:68:0x0060, B:70:0x0064), top: B:76:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004d A[Catch: all -> 0x006c, TryCatch #0 {, blocks: (B:43:0x0002, B:45:0x0006, B:47:0x000a, B:48:0x0014, B:50:0x0018, B:52:0x001c, B:54:0x0020, B:55:0x002c, B:57:0x0030, B:59:0x0039, B:60:0x003e, B:62:0x0047, B:61:0x0043, B:63:0x004d, B:65:0x0051, B:67:0x0055, B:68:0x0060, B:70:0x0064), top: B:76:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A01(FbUserSession fbUserSession, SoundTogglePlugin soundTogglePlugin, boolean z) {
        AnonymousClass899 anonymousClass899;
        PlayerOrigin playerOriginB6J;
        int iA02;
        C6I3 c6i3B6N;
        VideoPlayerParams videoPlayerParams;
        L6R l6r;
        synchronized (soundTogglePlugin) {
            if (((AbstractC36482HUz) soundTogglePlugin).A09 != null) {
                C6IC c6ic = ((AbstractC36482HUz) soundTogglePlugin).A06;
                if (c6ic != null) {
                    c6ic.A0A(new C6IT(A08, z));
                    anonymousClass899 = ((AbstractC36482HUz) soundTogglePlugin).A09;
                    if (anonymousClass899 != null) {
                        if (soundTogglePlugin.A00 != null && (l6r = ((AbstractC36482HUz) soundTogglePlugin).A07) != null) {
                            iA02 = l6r.Ahp();
                            playerOriginB6J = l6r.B6J();
                            c6i3B6N = l6r.B6N();
                            videoPlayerParams = soundTogglePlugin.A00;
                            if (videoPlayerParams != null) {
                                AbstractC93754aD.A0z(soundTogglePlugin.A03).execute(z ? new KZW(fbUserSession, c6i3B6N, playerOriginB6J, videoPlayerParams, soundTogglePlugin, iA02) : new KZX(fbUserSession, c6i3B6N, playerOriginB6J, videoPlayerParams, soundTogglePlugin, iA02));
                            }
                        }
                        A02(soundTogglePlugin, z);
                    } else {
                        C6J9 c6j9 = ((AbstractC36482HUz) soundTogglePlugin).A05;
                        if (c6j9 != null && (playerOriginB6J = ((AbstractC36482HUz) soundTogglePlugin).A03) != null) {
                            iA02 = anonymousClass899.A02(playerOriginB6J, c6j9.A03());
                            c6i3B6N = soundTogglePlugin.A0M;
                            videoPlayerParams = soundTogglePlugin.A00;
                            if (videoPlayerParams != null) {
                            }
                        }
                        A02(soundTogglePlugin, z);
                    }
                }
            } else {
                L6R l6r2 = ((AbstractC36482HUz) soundTogglePlugin).A07;
                if (l6r2 != null) {
                    l6r2.D1c(A08, z);
                    anonymousClass899 = ((AbstractC36482HUz) soundTogglePlugin).A09;
                    if (anonymousClass899 != null) {
                    }
                }
            }
        }
    }

    public static final void A02(SoundTogglePlugin soundTogglePlugin, boolean z) {
        boolean zA1V;
        C40689JOg c40689JOg = (C40689JOg) C272118f.A01(115003);
        boolean z2 = !z;
        FbImageView fbImageView = soundTogglePlugin.A07;
        C24750yX.A0G(fbImageView, 1);
        C1BN.A0A();
        int i = C01892.audio_off_outline_20;
        if (z2) {
            i = C01892.audio_hi_outline_20;
        }
        fbImageView.setImageResource(i);
        Context context = fbImageView.getContext();
        fbImageView.setColorFilter(C41601rw.A02.A01(context));
        JTV jtv = (JTV) C273418w.A0D(c40689JOg.A00);
        if (jtv.A03) {
            zA1V = jtv.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, jtv.A04, 36314901972984892L);
            jtv.A02 = zA1V;
            jtv.A03 = true;
        }
        if (!zA1V || context == null) {
            return;
        }
        fbImageView.setBackground(context.getDrawable(C01903.sound_toggle_touch_state_background));
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        this.A00 = null;
        setVisibility(8);
        this.A02.DGn(this.A06);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        String str;
        this.A00 = c6j9 != null ? c6j9.A03 : null;
        setVisibility(0);
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
        VideoPlayerParams videoPlayerParams = this.A00;
        PlayerOrigin playerOrigin = ((AbstractC36482HUz) this).A03;
        if (anonymousClass899 != null && videoPlayerParams != null && playerOrigin != null) {
            C6J9 c6j92 = ((AbstractC36482HUz) this).A05;
            boolean zBbM = this.A02.BbM();
            Boolean boolValueOf = null;
            if (c6j92 != null && (str = (String) c6j92.A02("SoundBlastAudioState")) != null) {
                int iHashCode = str.hashCode();
                boolean z = true;
                if (iHashCode != 899807399) {
                    if (iHashCode != 1569594460) {
                        if (iHashCode == 2122543326 && str.equals("ShouldMuteWatchAndBrowse")) {
                            boolValueOf = Boolean.valueOf(z);
                        }
                    } else if (str.equals("ShouldSoundBlast")) {
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                    }
                } else if (str.equals("ShouldAudioMatchPreclick")) {
                    z = !zBbM;
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
            if (boolValueOf != null) {
                A01(fbUserSessionA0H, this, boolValueOf.booleanValue());
            } else {
                boolValueOf = Boolean.valueOf(anonymousClass899.A0A(playerOrigin, videoPlayerParams.A0u));
            }
            A02(this, boolValueOf.booleanValue());
        }
        this.A02.Cm6(this.A06);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        L6R l6r = ((AbstractC36482HUz) this).A07;
        if (l6r == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = c6j9.A03;
        setVisibility(0);
        C24750yX.A0B(c6j9.A01);
        A02(this, l6r.BZT());
        this.A02.Cm6(this.A06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        String str;
        Boolean boolA00 = A00(this);
        if (boolA00 != null) {
            boolean zBooleanValue = boolA00.booleanValue();
            C6I3 c6i3 = this.A0M;
            if (i == 0 && C6I3.A0Q == c6i3) {
                boolean z = !zBooleanValue;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A04), "video_player_control_impression");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("event", "impression");
                    c62112rgA0A.A7f("player_control", "sound_toggle");
                    String str2 = "";
                    c62112rgA0A.A7f("video_plugin_session_id", "");
                    C6I3 c6i32 = this.A0M;
                    if (c6i32 != null && (str = c6i32.value) != null) {
                        str2 = str;
                    }
                    c62112rgA0A.A7f("surface", str2);
                    c62112rgA0A.A7f("ui_signature", "base");
                    c62112rgA0A.A7f(TraceFieldType.VideoId, ((AbstractC36482HUz) this).A0A);
                    c62112rgA0A.A7f("state_metadata", AbstractC10760Rg.A0Z("toggle_state=", z ? "on" : "off"));
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SoundTogglePlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SoundTogglePlugin(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SoundTogglePlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
