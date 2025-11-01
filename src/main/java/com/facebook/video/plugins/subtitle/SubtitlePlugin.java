package com.facebook.video.plugins.subtitle;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;
import com.facebook.video.subtitles.views.FbSubtitleView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import p000X.A0Y;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC36482HUz;
import p000X.AbstractC40458JFb;
import p000X.AbstractC40460JFd;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass899;
import p000X.C131276Fw;
import p000X.C138336ds;
import p000X.C138376dw;
import p000X.C167327sI;
import p000X.C17700kr;
import p000X.C186198pb;
import p000X.C186208pc;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39125Igx;
import p000X.C40798JSx;
import p000X.C40866JVs;
import p000X.C41678Jld;
import p000X.C4GG;
import p000X.C56522SCd;
import p000X.C58402TDf;
import p000X.C6G2;
import p000X.C6I3;
import p000X.C6IC;
import p000X.C6IX;
import p000X.C6J9;
import p000X.C7Ln;
import p000X.C85303yD;
import p000X.EnumC138356du;
import p000X.HVB;
import p000X.HZL;
import p000X.InterfaceC44537KyJ;
import p000X.InterfaceC89054Dg;
import p000X.InterfaceC90234Iy;
import p000X.JFY;
import p000X.L6R;
import p000X.RunnableC43179KaN;
import p000X.T9F;
import p000X.TFL;
import p000X.U8P;
import p000X.U8Q;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class SubtitlePlugin extends HZL {
    public C85303yD A00;
    public C56522SCd A01;
    public VideoPlayerParams A02;
    public C6IX A03;
    public C40798JSx A04;
    public FbSubtitleView A05;
    public String A06;
    public SoftReference A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final InterfaceC89054Dg A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C138376dw A0M;
    public final C138336ds A0N;
    public final U8P A0O;
    public final U8Q A0P;
    public final InterfaceC44537KyJ A0Q;
    public volatile EnumC138356du A0R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitlePlugin(final Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0O = new U8P() { // from class: X.6dq
            @Override // p000X.U8P
            public int Ahk() {
                SubtitlePlugin subtitlePlugin = this.A00;
                AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) subtitlePlugin).A09;
                if (anonymousClass899 == null) {
                    L6Q l6q = ((AbstractC36482HUz) subtitlePlugin).A08;
                    if (l6q != null) {
                        return l6q.Ahp();
                    }
                    return 0;
                }
                VideoPlayerParams videoPlayerParams = subtitlePlugin.A02;
                if (videoPlayerParams == null) {
                    return 0;
                }
                String str = videoPlayerParams.A0u;
                PlayerOrigin playerOrigin = ((AbstractC36482HUz) subtitlePlugin).A03;
                if (playerOrigin != null) {
                    return anonymousClass899.A00(playerOrigin, str);
                }
                throw AnonymousClass001.A0O();
            }
        };
        this.A0C = new InterfaceC89054Dg() { // from class: X.6dr
            @Override // p000X.InterfaceC89054Dg
            public void Cd1(boolean z) {
                TFL tfl;
                TFL tfl2;
                SubtitlePlugin subtitlePlugin = this;
                subtitlePlugin.A09 = z;
                FbSubtitleView fbSubtitleView = subtitlePlugin.A05;
                if (fbSubtitleView != null) {
                    if (z) {
                        if (!fbSubtitleView.A07 || (tfl2 = fbSubtitleView.A02) == null) {
                            return;
                        }
                        tfl2.A0C = true;
                        return;
                    }
                    C24750yX.A0G(AbstractC93754aD.A0M(context), 0);
                    if (!fbSubtitleView.A07 || (tfl = fbSubtitleView.A02) == null) {
                        return;
                    }
                    if (tfl.A09 == null) {
                        tfl.A0D = true;
                    } else {
                        TFL.A00(tfl);
                    }
                    fbSubtitleView.A0C.setVisibility(0);
                }
            }
        };
        this.A0N = new C138336ds(this);
        this.A0P = new U8Q() { // from class: X.6dt
            @Override // p000X.U8Q
            public float Ahn() {
                String str;
                Number number;
                SubtitlePlugin subtitlePlugin = this.A00;
                VideoPlayerParams videoPlayerParams = subtitlePlugin.A02;
                if (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null || (number = (Number) ((C206409qg) C273418w.A0D(subtitlePlugin.A0H)).A00.A03(str)) == null) {
                    return 1.0f;
                }
                return number.floatValue();
            }
        };
        this.A0R = EnumC138356du.A04;
        this.A0K = C273518x.A00(66680);
        this.A0D = C273518x.A00(16431);
        this.A0G = C273518x.A00(67284);
        this.A0E = C273518x.A00(65727);
        this.A0J = C273318u.A00(115032);
        this.A0L = C273518x.A00(66885);
        this.A0I = C273518x.A00(69041);
        this.A0F = C273318u.A00(67283);
        this.A0H = C273518x.A00(67590);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        A0g(new C186208pc(fbUserSessionA06, this, 4), new C186198pb(this, 42), new C186198pb(this, 43), new C186198pb(this, 41), new C186198pb(this, 40), new C186208pc(fbUserSessionA06, this, 5), new C186198pb(this, 38), new C186198pb(this, 39));
        this.A0Q = new InterfaceC44537KyJ() { // from class: X.6dv
            @Override // p000X.InterfaceC44537KyJ
            public void CPb(C40798JSx c40798JSx) {
                C24750yX.A0G(c40798JSx, 0);
                SubtitlePlugin subtitlePlugin = this;
                AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) subtitlePlugin).A09;
                String str = c40798JSx.A02;
                if (anonymousClass899 == null) {
                    L6R l6r = ((AbstractC36482HUz) subtitlePlugin).A07;
                    if (!C24750yX.areEqual(str, l6r != null ? l6r.BNI() : null)) {
                        return;
                    }
                } else {
                    C6J9 c6j9 = ((AbstractC36482HUz) subtitlePlugin).A05;
                    if (!C24750yX.areEqual(str, c6j9 != null ? c6j9.A03() : null)) {
                        C18960nH.A0F("SubtitlePlugin", "Subtitle is for incorrect video ID. Skipping setting subtitles");
                        return;
                    }
                }
                subtitlePlugin.A0q(fbUserSessionA06, c40798JSx);
            }

            @Override // p000X.InterfaceC44537KyJ
            public void CPf() {
                this.A0q(fbUserSessionA06, null);
            }

            @Override // p000X.InterfaceC44537KyJ
            public void CPh() {
                this.A0q(fbUserSessionA06, null);
            }
        };
        this.A0M = new C138376dw(this);
    }

    public static final void A00(FbUserSession fbUserSession, C6IX c6ix, SubtitlePlugin subtitlePlugin) {
        TFL tfl;
        FbSubtitleView fbSubtitleView = subtitlePlugin.A05;
        if (fbSubtitleView == null || c6ix == null) {
            return;
        }
        int iOrdinal = c6ix.ordinal();
        if (iOrdinal == 4) {
            fbSubtitleView.A0H(fbUserSession);
            return;
        }
        if (iOrdinal != 7) {
            if (iOrdinal == 9 || iOrdinal == 10) {
                subtitlePlugin.A0R = EnumC138356du.A04;
                FbSubtitleView fbSubtitleView2 = subtitlePlugin.A05;
                if (fbSubtitleView2 != null) {
                    fbSubtitleView2.A0G();
                    return;
                }
                return;
            }
            subtitlePlugin.A0R = EnumC138356du.A04;
            FbSubtitleView fbSubtitleView3 = subtitlePlugin.A05;
            if (fbSubtitleView3 == null || !fbSubtitleView3.A07 || (tfl = fbSubtitleView3.A02) == null) {
                return;
            }
            tfl.A0C = true;
        }
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "SubtitlePlugin";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        C85303yD c85303yD = this.A00;
        if (c85303yD != null) {
            c85303yD.cancel(true);
            this.A00 = null;
        }
        A0q(C1BN.A08(AbstractC272018e.A07(AbstractC93734aB.A0B(this), 65552)), null);
        this.A07 = null;
        this.A02 = null;
        this.A0R = EnumC138356du.A04;
        FbSubtitleView fbSubtitleView = this.A05;
        if (fbSubtitleView != null) {
            fbSubtitleView.A0G();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        this.A08 = false;
        A0N();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        VideoPlayerParams videoPlayerParams;
        boolean z = (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || videoPlayerParams.A20 || C18O.A1W(super.A0M, C6I3.A09)) ? false : true;
        ((HZL) this).A00 = c6j9;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
        if (anonymousClass899 != null) {
            this.A03 = anonymousClass899.A06(((AbstractC36482HUz) this).A03, ((AbstractC36482HUz) this).A0A);
        }
        if (!z) {
            if (c6j9 != null) {
                A0d(c6j9, true);
                return;
            }
            return;
        }
        VideoPlayerParams videoPlayerParams2 = c6j9 != null ? c6j9.A03 : null;
        this.A02 = videoPlayerParams2;
        if (videoPlayerParams2 != null) {
            ((C131276Fw) C273418w.A0D(this.A0L)).A0G(((AbstractC36482HUz) this).A03, videoPlayerParams2.A0u);
        }
        this.A07 = new SoftReference(((AbstractC36482HUz) this).A06);
        this.A08 = true;
        A0o();
    }

    @Override // p000X.AbstractC36482HUz
    @Deprecated(message = "")
    public void A0Y(C6J9 c6j9) {
        super.A0Y(c6j9);
        this.A0R = EnumC138356du.A04;
    }

    @Override // p000X.HZL, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        ((HZL) this).A00 = c6j9;
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        this.A02 = videoPlayerParams;
        if (videoPlayerParams != null) {
            String str = videoPlayerParams.A0u;
            ((C131276Fw) C273418w.A0D(this.A0L)).A0G(((AbstractC36482HUz) this).A03, str);
        }
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        A0s(HVB.A00(fbUserSession, c6j9));
        this.A07 = new SoftReference(((AbstractC36482HUz) this).A06);
    }

    @Override // p000X.HZL
    public int A0j() {
        return C01932._name_removed__res_0x7f1e076b;
    }

    @Override // p000X.HZL
    public int A0k() {
        return C01932._name_removed__res_0x7f1e076c;
    }

    @Override // p000X.HZL
    public void A0l(View view) {
        this.A05 = (FbSubtitleView) view.findViewById(R.id._name_removed__res_0x7f0b15d6);
    }

    @Override // p000X.HZL
    public boolean A0n(C6J9 c6j9) {
        return (c6j9 != null && c6j9.A04()) || this.A04 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0o() {
        String string;
        if (this.A02 != null) {
            if (!(((AbstractC36482HUz) this).A08 == null && ((AbstractC36482HUz) this).A09 == null) && A0m()) {
                this.A0A = true;
                FbSubtitleView fbSubtitleView = this.A05;
                if (fbSubtitleView != null) {
                    C40798JSx c40798JSx = this.A04;
                    C56522SCd c56522SCd = this.A01;
                    if (c56522SCd == null || c56522SCd.A0V(-1099189116) || c56522SCd.A0Y().isEmpty() || c40798JSx == null) {
                        if (AbstractC40460JFd.A00(this.A01)) {
                            string = getContext().getString(2132018853);
                        }
                        C58402TDf c58402TDfA00 = JFY.A00(((AbstractC36482HUz) this).A03, ((HZL) this).A00, true) ? T9F.A00(fbSubtitleView.A0C) : null;
                        fbSubtitleView.A0I(this.A0N, this.A0O, this.A0P, this.A04, c58402TDfA00);
                    } else {
                        string = c40798JSx.A01;
                    }
                    C273418w.A0G(this.A0I);
                    C1BN.A09();
                    fbSubtitleView.A01 = C18N.A0B(C1CO.A08(), 36594396967667906L);
                    fbSubtitleView.A05 = string;
                    if (JFY.A00(((AbstractC36482HUz) this).A03, ((HZL) this).A00, true)) {
                    }
                    fbSubtitleView.A0I(this.A0N, this.A0O, this.A0P, this.A04, c58402TDfA00);
                }
                A00(C1BN.A08(AbstractC272018e.A07(AbstractC93734aB.A0B(this), 65552)), this.A03, this);
            }
        }
    }

    public final void A0p() {
        C40866JVs c40866JVs = (C40866JVs) C273418w.A0D(this.A0J);
        C56522SCd c56522SCd = this.A01;
        C6J9 c6j9 = ((AbstractC36482HUz) this).A05;
        this.A06 = c40866JVs.A00(c6j9 != null ? c6j9.A01 : null, c56522SCd);
    }

    public final void A0q(FbUserSession fbUserSession, C40798JSx c40798JSx) {
        C24750yX.A0G(fbUserSession, 0);
        if (((AbstractC36482HUz) this).A09 == null && ((AbstractC36482HUz) this).A07 == null) {
            return;
        }
        if (!C24750yX.areEqual(this.A04, c40798JSx) || this.A04 == null) {
            this.A04 = c40798JSx;
            boolean z = false;
            if (c40798JSx != null) {
                A0o();
                z = true;
            } else {
                FbSubtitleView fbSubtitleView = this.A05;
                if (fbSubtitleView != null) {
                    fbSubtitleView.A0F();
                }
                this.A0A = false;
            }
            A0r(fbUserSession, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00b4 A[PHI: r12
      0x00b4: PHI (r12v4 com.facebook.video.common.playerorigin.PlayerOrigin) = 
      (r12v0 com.facebook.video.common.playerorigin.PlayerOrigin)
      (r12v5 com.facebook.video.common.playerorigin.PlayerOrigin)
     binds: [B:149:0x00b2, B:147:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00ba A[PHI: r12
      0x00ba: PHI (r12v3 com.facebook.video.common.playerorigin.PlayerOrigin) = 
      (r12v0 com.facebook.video.common.playerorigin.PlayerOrigin)
      (r12v4 com.facebook.video.common.playerorigin.PlayerOrigin)
     binds: [B:149:0x00b2, B:151:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0101 A[PHI: r0 r4
      0x0101: PHI (r0v8 java.lang.String) = (r0v11 java.lang.String), (r0v11 java.lang.String), (r0v17 java.lang.String) binds: [B:173:0x00fa, B:175:0x00ff, B:172:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      0x0101: PHI (r4v3 java.lang.String) = (r4v8 java.lang.String), (r4v8 java.lang.String), (r4v9 java.lang.String) binds: [B:173:0x00fa, B:175:0x00ff, B:172:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0104 A[PHI: r0 r4 r6
      0x0104: PHI (r0v10 java.lang.String) = (r0v8 java.lang.String), (r0v11 java.lang.String) binds: [B:177:0x0102, B:175:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r4v7 java.lang.String) = (r4v3 java.lang.String), (r4v8 java.lang.String) binds: [B:177:0x0102, B:175:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r6v4 boolean) = (r6v2 boolean), (r6v5 boolean) binds: [B:177:0x0102, B:175:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x013d A[PHI: r10 r12
      0x013d: PHI (r10v0 X.6I3) = (r10v3 X.6I3), (r10v5 X.6I3) binds: [B:154:0x00c0, B:151:0x00b8] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r12v1 com.facebook.video.common.playerorigin.PlayerOrigin) = 
      (r12v3 com.facebook.video.common.playerorigin.PlayerOrigin)
      (r12v4 com.facebook.video.common.playerorigin.PlayerOrigin)
     binds: [B:154:0x00c0, B:151:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0r(FbUserSession fbUserSession, boolean z) {
        boolean z2;
        PlayerOrigin playerOriginB6J;
        C6I3 c6i3A04;
        Integer numValueOf;
        String str;
        String str2;
        boolean z3;
        C167327sI c167327sIA05;
        C7Ln c7Ln;
        C6IC c6ic;
        C24750yX.A0G(fbUserSession, 0);
        FbSubtitleView fbSubtitleView = this.A05;
        if (fbSubtitleView == null) {
            return;
        }
        if (((AbstractC36482HUz) this).A07 == null && ((AbstractC36482HUz) this).A09 == null) {
            return;
        }
        VideoPlayerParams videoPlayerParams = this.A02;
        int i = 8;
        if (videoPlayerParams == null) {
            fbSubtitleView.setVisibility(8);
            return;
        }
        if (z) {
            C273418w.A0G(this.A0I);
            if (AbstractC40460JFd.A00(this.A01) || this.A04 != null) {
                z2 = true;
                i = 0;
            } else {
                z2 = false;
            }
        }
        if (z2 == this.A0B && i == fbSubtitleView.getVisibility()) {
            return;
        }
        this.A0B = z2;
        C40798JSx c40798JSx = this.A04;
        if (z2 && !videoPlayerParams.A1a && c40798JSx != null) {
            String str3 = videoPlayerParams.A0u;
            if (!C24750yX.areEqual(str3, c40798JSx.A02)) {
                C273418w.A06(this.A0E).DBR("SubtitleMismatch", AbstractC10760Rg.A0x("subtitle video id does not match with the video player param: subtitle video id: ", c40798JSx.A02, " player video id:", str3));
            }
        }
        fbSubtitleView.setVisibility(i);
        C273418w.A0G(this.A0I);
        SoftReference softReference = this.A07;
        if (softReference != null && (c6ic = (C6IC) softReference.get()) != null) {
            C24750yX.A0G(videoPlayerParams.A0u, 1);
            C39125Igx c39125Igx = new C39125Igx();
            c39125Igx.A00 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c39125Igx);
        }
        L6R l6r = ((AbstractC36482HUz) this).A07;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
        if (l6r == null && anonymousClass899 == null) {
            throw C18N.A0k();
        }
        VideoPlayerParams videoPlayerParams2 = this.A02;
        String str4 = null;
        String str5 = videoPlayerParams2 != null ? videoPlayerParams2.A0u : null;
        if (l6r == null || (playerOriginB6J = l6r.B6J()) == null) {
            playerOriginB6J = ((AbstractC36482HUz) this).A03;
            if (l6r != null) {
                c6i3A04 = l6r.B6N();
                if (c6i3A04 == null) {
                    c6i3A04 = anonymousClass899 != null ? anonymousClass899.A04() : C6I3.A0J;
                    if (l6r != null) {
                        numValueOf = Integer.valueOf(l6r.Ahp());
                    } else if (anonymousClass899 == null) {
                        numValueOf = null;
                    } else {
                        if (playerOriginB6J == null) {
                            throw AnonymousClass001.A0O();
                        }
                        numValueOf = Integer.valueOf(anonymousClass899.A00(playerOriginB6J, str5));
                    }
                }
            }
        }
        EnumC138356du enumC138356du = z2 ? EnumC138356du.A03 : EnumC138356du.A02;
        if (anonymousClass899 != null && anonymousClass899.A01.get() && str5 != null && playerOriginB6J != null && (c167327sIA05 = anonymousClass899.A05(playerOriginB6J, str5)) != null && (c7Ln = (C7Ln) c167327sIA05.A1u.get()) != null) {
            str = c7Ln.A01;
            str2 = c7Ln.A00;
            if (str2 == null) {
                str2 = c7Ln.A02;
            }
            if (str != null) {
                z3 = false;
                if (videoPlayerParams2 != null) {
                    ImmutableMap immutableMap = videoPlayerParams2.A0e;
                    if (immutableMap != null) {
                        str4 = (String) immutableMap.get("upstream_player_source");
                    }
                }
            }
            if (this.A0R == enumC138356du) {
                this.A0R = enumC138356du;
                if (z3) {
                    str = this.A06;
                }
                C273418w.A0E(this.A0D).execute(new RunnableC43179KaN(fbUserSession, c6i3A04, enumC138356du, playerOriginB6J, videoPlayerParams2, this, numValueOf, str5, str, str2, str4));
                return;
            }
            return;
        }
        str = null;
        str2 = null;
        if (videoPlayerParams2 != null) {
            z3 = true;
            if (videoPlayerParams2.A1a) {
            }
        }
        if (this.A0R == enumC138356du) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0s(C56522SCd c56522SCd) {
        List listA01;
        this.A01 = c56522SCd;
        A0p();
        Context contextA0B = AbstractC93734aB.A0B(this);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(contextA0B, 65552));
        if (AbstractC40460JFd.A00(this.A01)) {
            A0o();
            return;
        }
        String str = this.A06;
        if (str != null && str.length() != 0 && c56522SCd != null && !c56522SCd.A0V(-1099189116) && !c56522SCd.A0Y().isEmpty()) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            ImmutableList immutableListA0Y = c56522SCd.A0Y();
            if (immutableListA0Y.isEmpty()) {
                listA01 = C17700kr.A00;
            } else {
                C4GG c4ggA0e = C18N.A0e(immutableListA0Y);
                while (c4ggA0e.hasNext()) {
                    BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c4ggA0e.next();
                    if (baseModelWithTree != null && baseModelWithTree.A0T(-1097462182) != null) {
                        builderA0x2.add((Object) baseModelWithTree);
                    }
                }
                listA01 = C1C4.A01(builderA0x2);
            }
            if (!listA01.isEmpty()) {
                Iterator it = listA01.iterator();
                while (it.hasNext()) {
                    String strA0T = ((BaseModelWithTree) it.next()).A0T(-1097462182);
                    if (strA0T != null) {
                        builderA0x.add((Object) strA0T);
                    }
                }
            }
            if (!C1C4.A01(builderA0x).contains(this.A06)) {
            }
        } else if (!A0Y.A00((A0Y) C273418w.A0D(this.A0I))) {
            A0q(fbUserSessionA08, null);
            return;
        }
        C85303yD c85303yD = this.A00;
        if (c85303yD != null) {
            c85303yD.cancel(true);
            this.A00 = null;
        }
        C41678Jld c41678Jld = (C41678Jld) C273418w.A0D(this.A0G);
        VideoPlayerParams videoPlayerParams = this.A02;
        String str2 = videoPlayerParams != null ? videoPlayerParams.A0u : null;
        c41678Jld.A01(contextA0B, fbUserSessionA08, c56522SCd, this.A0M, this.A0Q, str2, this.A06);
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        FbSubtitleView fbSubtitleView = this.A05;
        if (fbSubtitleView != null) {
            AbstractC40458JFb.A00(fbSubtitleView, c6g2, AbstractC22351AkC.A00(118));
        } else {
            c6g2.A05("SubtitlePlugin", "SubtitleViewNotSetup", "");
        }
    }
}
