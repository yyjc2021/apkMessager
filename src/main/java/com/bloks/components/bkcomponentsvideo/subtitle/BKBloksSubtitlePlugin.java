package com.bloks.components.bkcomponentsvideo.subtitle;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.subtitles.views.FbSubtitleView;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36482HUz;
import p000X.AbstractC40458JFb;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C0M4;
import p000X.C131276Fw;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39125Igx;
import p000X.C39140IhC;
import p000X.C40798JSx;
import p000X.C4LW;
import p000X.C6G2;
import p000X.C6IC;
import p000X.C6IX;
import p000X.C6J9;
import p000X.ECH;
import p000X.HZL;
import p000X.JFY;
import p000X.KHK;
import p000X.KHL;
import p000X.KJX;
import p000X.KU1;
import p000X.Kb4;
import p000X.T9F;
import p000X.TFL;
import p000X.U8P;
import p000X.U8Q;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class BKBloksSubtitlePlugin extends HZL {
    public VideoPlayerParams A00;
    public C6IX A01;
    public C40798JSx A02;
    public FbSubtitleView A03;
    public ListenableFuture A04;
    public SoftReference A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final Context A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C273418w A0E;
    public final U8P A0F;
    public final U8Q A0G;
    public final C4LW A0H;
    public final AnonymousClass469 A0I;
    public final Map A0J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BKBloksSubtitlePlugin(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A09 = context;
        this.A0J = new ConcurrentHashMap();
        this.A0E = AbstractC165607oQ.A0K();
        this.A0D = C273518x.A00(66885);
        this.A0C = C273518x.A00(69041);
        this.A0A = C273318u.A00(67283);
        this.A0B = C273518x.A00(67590);
        this.A0I = MoreExecutors.listeningDecorator(ECH.A18(C273518x.A00(16437)));
        A0g(C39140IhC.A00(this, 1), C39140IhC.A00(this, 2), C39140IhC.A00(this, 3), C39140IhC.A00(this, 0), C39140IhC.A00(this, 4));
        this.A0H = KJX.A01(this, 0);
        this.A0F = new KHK(this);
        this.A0G = new KHL(this);
    }

    public static final void A00(BKBloksSubtitlePlugin bKBloksSubtitlePlugin) {
        VideoDataSource videoDataSource;
        Uri uri;
        C40798JSx c40798JSx;
        VideoPlayerParams videoPlayerParams = bKBloksSubtitlePlugin.A00;
        if (videoPlayerParams == null || (videoDataSource = videoPlayerParams.A0a) == null || (uri = videoDataSource.A05) == null) {
            return;
        }
        String str = videoPlayerParams.A0u;
        String strValueOf = String.valueOf(uri);
        Map map = bKBloksSubtitlePlugin.A0J;
        if (map.containsKey(strValueOf) && (c40798JSx = (C40798JSx) map.get(strValueOf)) != null) {
            C273418w.A0E(bKBloksSubtitlePlugin.A0E).execute(new KU1(bKBloksSubtitlePlugin, c40798JSx));
            return;
        }
        ListenableFuture listenableFuture = bKBloksSubtitlePlugin.A04;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            bKBloksSubtitlePlugin.A04 = null;
        }
        ListenableFuture listenableFutureSubmit = bKBloksSubtitlePlugin.A0I.submit(new Kb4(bKBloksSubtitlePlugin, strValueOf, str, 2));
        C24750yX.A0C(listenableFutureSubmit);
        bKBloksSubtitlePlugin.A04 = listenableFutureSubmit;
        C273418w.A0J(bKBloksSubtitlePlugin.A0E, bKBloksSubtitlePlugin.A0H, listenableFutureSubmit);
    }

    public static final void A01(BKBloksSubtitlePlugin bKBloksSubtitlePlugin, C6IX c6ix) {
        TFL tfl;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(bKBloksSubtitlePlugin.A09);
        FbSubtitleView fbSubtitleView = bKBloksSubtitlePlugin.A03;
        if (fbSubtitleView == null || bKBloksSubtitlePlugin.A02 == null || c6ix == null) {
            return;
        }
        int iOrdinal = c6ix.ordinal();
        if (iOrdinal == 4) {
            fbSubtitleView.A0H(fbUserSessionA0M);
            return;
        }
        if (iOrdinal != 7) {
            if (iOrdinal == 9 || iOrdinal == 10) {
                fbSubtitleView.A0G();
            } else {
                if (!fbSubtitleView.A07 || (tfl = fbSubtitleView.A02) == null) {
                    return;
                }
                tfl.A0C = true;
            }
        }
    }

    public static final void A02(BKBloksSubtitlePlugin bKBloksSubtitlePlugin, boolean z) {
        FbSubtitleView fbSubtitleView = bKBloksSubtitlePlugin.A03;
        if (fbSubtitleView != null) {
            if (((AbstractC36482HUz) bKBloksSubtitlePlugin).A07 == null && ((AbstractC36482HUz) bKBloksSubtitlePlugin).A09 == null) {
                return;
            }
            VideoPlayerParams videoPlayerParams = bKBloksSubtitlePlugin.A00;
            if (videoPlayerParams == null) {
                fbSubtitleView.setVisibility(8);
                return;
            }
            boolean zA1S = z & AnonymousClass001.A1S(bKBloksSubtitlePlugin.A02);
            int i = zA1S ? 0 : 8;
            if (zA1S == bKBloksSubtitlePlugin.A08 && i == fbSubtitleView.getVisibility()) {
                return;
            }
            bKBloksSubtitlePlugin.A08 = zA1S;
            fbSubtitleView.setVisibility(i);
            SoftReference softReference = bKBloksSubtitlePlugin.A05;
            C6IC c6ic = softReference != null ? (C6IC) softReference.get() : null;
            bKBloksSubtitlePlugin.A0C.get();
            if (c6ic != null) {
                C24750yX.A0G(videoPlayerParams.A0u, 1);
                C39125Igx c39125Igx = new C39125Igx();
                c39125Igx.A00 = zA1S;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c39125Igx);
            }
        }
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "BKBloksSubtitlePlugin";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        ListenableFuture listenableFuture = this.A04;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            this.A04 = null;
        }
        A0p(null);
        this.A05 = null;
        this.A00 = null;
        FbSubtitleView fbSubtitleView = this.A03;
        if (fbSubtitleView != null) {
            fbSubtitleView.A0G();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        this.A06 = false;
        A0N();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C6J9 c6j9) {
        boolean z;
        VideoPlayerParams videoPlayerParams;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            z = false;
        } else {
            boolean z2 = videoPlayerParams.A20;
            z = true;
            if (z2) {
            }
        }
        ((HZL) this).A00 = c6j9;
        if (!z) {
            if (c6j9 != null) {
                A0d(c6j9, true);
                return;
            }
            return;
        }
        VideoPlayerParams videoPlayerParams2 = c6j9 != null ? c6j9.A03 : null;
        this.A00 = videoPlayerParams2;
        C0M4 c0m4 = this.A0D;
        if (c0m4 != null && videoPlayerParams2 != null) {
            ((C131276Fw) c0m4.get()).A0G(((AbstractC36482HUz) this).A03, videoPlayerParams2.A0u);
        }
        this.A05 = new SoftReference(((AbstractC36482HUz) this).A06);
        this.A06 = true;
        A0o();
    }

    @Override // p000X.HZL, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        ((HZL) this).A00 = c6j9;
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        this.A00 = videoPlayerParams;
        C0M4 c0m4 = this.A0D;
        if (c0m4 != null && videoPlayerParams != null) {
            ((C131276Fw) c0m4.get()).A0G(((AbstractC36482HUz) this).A03, videoPlayerParams.A0u);
        }
        A00(this);
        this.A05 = new SoftReference(((AbstractC36482HUz) this).A06);
    }

    public final void A0o() {
        C40798JSx c40798JSx;
        if (this.A00 != null) {
            if (!(((AbstractC36482HUz) this).A08 == null && ((AbstractC36482HUz) this).A09 == null) && A0m()) {
                this.A07 = true;
                this.A08 = true;
                FbSubtitleView fbSubtitleView = this.A03;
                if (fbSubtitleView != null && (c40798JSx = this.A02) != null) {
                    String str = c40798JSx.A01;
                    this.A0C.get();
                    C1BN.A09();
                    fbSubtitleView.A01 = C18N.A0B(C1CO.A08(), 36594396967667906L);
                    fbSubtitleView.A05 = str;
                    fbSubtitleView.A0I(null, this.A0F, this.A0G, this.A02, JFY.A00(((AbstractC36482HUz) this).A03, ((HZL) this).A00, false) ? T9F.A00(fbSubtitleView.A0C) : null);
                }
                A01(this, this.A01);
            }
        }
    }

    public final void A0p(C40798JSx c40798JSx) {
        if (((AbstractC36482HUz) this).A09 == null && ((AbstractC36482HUz) this).A07 == null) {
            return;
        }
        if (!C24750yX.areEqual(this.A02, c40798JSx) || this.A02 == null) {
            this.A02 = c40798JSx;
            if (c40798JSx != null) {
                A0o();
            } else {
                FbSubtitleView fbSubtitleView = this.A03;
                if (fbSubtitleView != null) {
                    fbSubtitleView.A0F();
                }
                this.A07 = false;
            }
            A02(this, this.A02 != null);
        }
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        FbSubtitleView fbSubtitleView = this.A03;
        if (fbSubtitleView != null) {
            AbstractC40458JFb.A00(fbSubtitleView, c6g2, AbstractC22351AkC.A00(118));
        } else {
            c6g2.A05("BKBloksSubtitlePlugin", AbstractC93724aA.A00(856), "");
        }
    }
}
