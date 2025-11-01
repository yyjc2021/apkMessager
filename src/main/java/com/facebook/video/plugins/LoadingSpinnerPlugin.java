package com.facebook.video.plugins;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import java.lang.ref.WeakReference;
import p000X.AbstractC1521779z;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36482HUz;
import p000X.AbstractC40458JFb;
import p000X.C0RG;
import p000X.C1070450z;
import p000X.C131276Fw;
import p000X.C131896Is;
import p000X.C18N;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C39140IhC;
import p000X.C42411tf;
import p000X.C6G2;
import p000X.C6IX;
import p000X.C6J9;
import p000X.HandlerC138466e5;
import p000X.L6Q;

/* loaded from: classes8.dex */
public class LoadingSpinnerPlugin extends AbstractC36482HUz {
    public static final C273418w A08 = C273518x.A00(147522);
    public C6J9 A00;
    public Integer A01;
    public C39140IhC A02;
    public C39140IhC A03;
    public final ViewGroup A04;
    public final C273418w A05;
    public final C273418w A06;
    public final HandlerC138466e5 A07;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.6e5] */
    public LoadingSpinnerPlugin(Context context, int i) {
        super(context, null, 0);
        this.A01 = C0RG.A00;
        this.A05 = C27791Ba.A00(context, 147526);
        this.A06 = C273518x.A00(66885);
        A0D(i);
        this.A04 = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b0cd1);
        final boolean zA1X = C18N.A1X(C1070450z.A00((C1070450z) C273418w.A0D(this.A05)), 36312995032865100L);
        this.A07 = new Handler(this, zA1X) { // from class: X.6e5
            public WeakReference A00;
            public final boolean A01;

            {
                super(Looper.getMainLooper());
                this.A00 = new WeakReference(this);
                this.A01 = zA1X;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                VideoPlayerParams videoPlayerParams;
                C6J9 c6j9;
                VideoPlayerParams videoPlayerParams2;
                LoadingSpinnerPlugin loadingSpinnerPlugin = (LoadingSpinnerPlugin) this.A00.get();
                if (loadingSpinnerPlugin != null) {
                    C6J9 c6j92 = loadingSpinnerPlugin.A00;
                    boolean z = true;
                    if (c6j92 == null || (videoPlayerParams = c6j92.A03) == null || !videoPlayerParams.A2C) {
                        L6Q l6q = ((AbstractC36482HUz) loadingSpinnerPlugin).A08;
                        if (l6q == null) {
                            return;
                        }
                        if (l6q.B6L() != C6IX.A03) {
                            z = false;
                        }
                    } else if ((C18N.A1X(C1070450z.A00((C1070450z) C273418w.A0D(loadingSpinnerPlugin.A05)), 36312995034503519L) && (c6j9 = loadingSpinnerPlugin.A00) != null && (videoPlayerParams2 = c6j9.A03) != null && videoPlayerParams2.A0y) || this.A01) {
                        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) loadingSpinnerPlugin).A09;
                        PlayerOrigin playerOrigin = ((AbstractC36482HUz) loadingSpinnerPlugin).A03;
                        C6J9 c6j93 = loadingSpinnerPlugin.A00;
                        String strA03 = c6j93 != null ? c6j93.A03() : null;
                        if (anonymousClass899 != null && strA03 != null && playerOrigin != null && anonymousClass899.A06(playerOrigin, strA03) == C6IX.A08) {
                            return;
                        }
                    }
                    LoadingSpinnerPlugin.A02(loadingSpinnerPlugin, z);
                }
            }
        };
        A0g(C18N.A1X(C1070450z.A00((C1070450z) C273418w.A0D(this.A05)), 36311380097829921L) ? new AbstractC1521779z[]{C39140IhC.A00(this, 56), new AbstractC1521779z(this) { // from class: X.6It
            public final WeakReference A00;

            {
                super(false);
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ boolean A04() {
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00.get();
                return (abstractC36482HUz == null || abstractC36482HUz.A0D) ? false : true;
            }

            @Override // p000X.HVH
            public Class A05() {
                return C138496e8.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                LoadingSpinnerPlugin loadingSpinnerPlugin = this.A01;
                loadingSpinnerPlugin.A07.removeMessages(0);
                LoadingSpinnerPlugin.A02(loadingSpinnerPlugin, false);
            }
        }} : new AbstractC1521779z[]{A0i(), C39140IhC.A00(this, 56), new AbstractC1521779z(this) { // from class: X.6It
            public final WeakReference A00;

            {
                super(false);
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ boolean A04() {
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00.get();
                return (abstractC36482HUz == null || abstractC36482HUz.A0D) ? false : true;
            }

            @Override // p000X.HVH
            public Class A05() {
                return C138496e8.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                LoadingSpinnerPlugin loadingSpinnerPlugin = this.A01;
                loadingSpinnerPlugin.A07.removeMessages(0);
                LoadingSpinnerPlugin.A02(loadingSpinnerPlugin, false);
            }
        }});
    }

    public static final void A00(LoadingSpinnerPlugin loadingSpinnerPlugin, boolean z) {
        C6IX c6ixB6L;
        C6J9 c6j9 = loadingSpinnerPlugin.A00;
        if (c6j9 == null || !c6j9.A03.A2C) {
            L6Q l6q = ((AbstractC36482HUz) loadingSpinnerPlugin).A08;
            if (l6q == null) {
                if (z) {
                    loadingSpinnerPlugin.A0f("PlaybackController", "LoadingSpinnerPlugin.onLoad");
                    return;
                }
                return;
            }
            c6ixB6L = l6q.B6L();
        } else {
            C131276Fw c131276Fw = (C131276Fw) C273418w.A0D(loadingSpinnerPlugin.A06);
            String strA03 = c6j9.A03();
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) loadingSpinnerPlugin).A03;
            if (playerOrigin == null) {
                playerOrigin = PlayerOrigin.A0m;
            }
            c6ixB6L = c131276Fw.A07(playerOrigin, strA03).A06();
        }
        A01(loadingSpinnerPlugin, c6ixB6L == C6IX.A03);
    }

    public static final void A01(LoadingSpinnerPlugin loadingSpinnerPlugin, boolean z) {
        HandlerC138466e5 handlerC138466e5 = loadingSpinnerPlugin.A07;
        handlerC138466e5.removeMessages(0);
        if (z) {
            handlerC138466e5.sendEmptyMessageDelayed(0, 1000L);
        } else {
            A02(loadingSpinnerPlugin, false);
        }
    }

    public static final void A02(LoadingSpinnerPlugin loadingSpinnerPlugin, boolean z) {
        ViewGroup viewGroup;
        C273418w.A0G(loadingSpinnerPlugin.A05);
        int iIntValue = loadingSpinnerPlugin.A01.intValue();
        int i = 4;
        if (iIntValue == 0) {
            viewGroup = loadingSpinnerPlugin.A04;
            if (z) {
                i = 0;
            }
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            viewGroup = loadingSpinnerPlugin.A04;
        }
        viewGroup.setVisibility(i);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        removeMessages(0);
        A02(this, false);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        removeMessages(0);
        A02(this, false);
        this.A00 = null;
        A0h(this.A02, this.A03);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        this.A0D = false;
        this.A01 = C0RG.A00;
        this.A00 = c6j9;
        if (c6j9 == null || !c6j9.A03.A2C) {
            return;
        }
        C39140IhC c39140IhCA00 = this.A02;
        if (c39140IhCA00 == null) {
            c39140IhCA00 = C39140IhC.A00(this, 54);
            this.A02 = c39140IhCA00;
        }
        C39140IhC c39140IhCA002 = this.A03;
        if (c39140IhCA002 == null) {
            c39140IhCA002 = C39140IhC.A00(this, 55);
            this.A03 = c39140IhCA002;
        }
        A0g(c39140IhCA00, c39140IhCA002);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        if (z) {
            this.A01 = C0RG.A00;
        }
        if (C18N.A1X(C1070450z.A00((C1070450z) C273418w.A0D(this.A05)), 36311380097895458L)) {
            return;
        }
        A00(this, true);
    }

    public C131896Is A0i() {
        return new C131896Is(this);
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        AbstractC40458JFb.A00(this.A04, c6g2, "LoadingSpinner");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingSpinnerPlugin(Context context) {
        boolean zA1V;
        C24750yX.A0G(context, 1);
        C42411tf c42411tf = (C42411tf) C273418w.A0D(A08);
        if (!c42411tf.A06) {
            zA1V = C18N.A1V(C1DO.A09, c42411tf.A08, 72343136349005399L);
            c42411tf.A05 = zA1V;
            c42411tf.A06 = true;
        } else {
            zA1V = c42411tf.A05;
        }
        this(context, zA1V ? C01932._name_removed__res_0x7f1e0122 : C01932._name_removed__res_0x7f1e039d);
    }
}
