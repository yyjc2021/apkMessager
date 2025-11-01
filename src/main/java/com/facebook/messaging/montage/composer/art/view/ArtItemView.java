package com.facebook.messaging.montage.composer.art.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93754aD;
import p000X.C0DB;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C40994JaO;
import p000X.C41718JmO;
import p000X.C42348K4b;
import p000X.C42583KDd;
import p000X.GQP;
import p000X.InterfaceC44301KuM;
import p000X.RunnableC43056KWe;

/* loaded from: classes8.dex */
public final class ArtItemView extends CustomFrameLayout implements InterfaceC44301KuM, CallerContextable {
    public C41718JmO A00;
    public GQP A01;
    public C40994JaO A02;
    public C42348K4b A03;
    public ViewGroup A04;
    public boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0H(context, 1, attributeSet);
        this.A05 = true;
        A00();
    }

    private final void A00() {
        this.A01 = (GQP) C273418w.A0D(C273318u.A00(100766));
        this.A00 = (C41718JmO) C273418w.A0D(C273318u.A00(114788));
        A0T(C01932._name_removed__res_0x7f1e0076);
        this.A04 = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b0c57);
        C41718JmO c41718JmO = this.A00;
        if (c41718JmO == null) {
            C24750yX.A0O("artAssetLoadingNotifier");
            throw C0RU.createAndThrow();
        }
        c41718JmO.A02 = this;
    }

    private final void A01(FbUserSession fbUserSession) throws Resources.NotFoundException {
        this.A02 = new C40994JaO();
        C42348K4b c42348K4bA0r = AbstractC22355AkG.A0H(531).A0r(this, this.A04, fbUserSession, this.A02);
        this.A03 = c42348K4bA0r;
        c42348K4bA0r.A0M(getWidth(), getHeight());
        C42348K4b c42348K4b = this.A03;
        if (c42348K4b != null) {
            c42348K4b.A0o = false;
            c42348K4b.A0g = true;
            c42348K4b.A0N(fbUserSession);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052 A[PHI: r1
      0x0052: PHI (r1v1 com.google.common.collect.ImmutableList) = (r1v0 com.google.common.collect.ImmutableList), (r1v4 com.google.common.collect.ImmutableList) binds: [B:33:0x0050, B:27:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0U(FbUserSession fbUserSession, ArtItem artItem, Integer num) {
        C41718JmO c41718JmO;
        C40994JaO c40994JaO;
        AbstractC93754aD.A1K(fbUserSession, num);
        C41718JmO c41718JmO2 = this.A00;
        String str = "artAssetLoadingNotifier";
        if (c41718JmO2 != null) {
            c41718JmO2.A01();
            if (artItem.A03 != null) {
                if (this.A02 == null) {
                    A01(fbUserSession);
                }
                C40994JaO c40994JaO2 = this.A02;
                if (c40994JaO2 != null) {
                    c40994JaO2.A04();
                }
                GQP gqp = this.A01;
                if (gqp != null) {
                    SmartStickerLayer smartStickerLayerA02 = gqp.A02(artItem, 0);
                    if (smartStickerLayerA02 != null && (c40994JaO = this.A02) != null) {
                        c40994JaO.A05(smartStickerLayerA02);
                    }
                    C42348K4b c42348K4b = this.A03;
                    if (c42348K4b != null) {
                        c42348K4b.A0L();
                        return;
                    }
                    return;
                }
            } else if (this.A05) {
                ImmutableList immutableList = artItem.A07;
                if (!C0DB.A00(immutableList)) {
                    immutableList = artItem.A06;
                    if (immutableList != null) {
                    }
                } else if (immutableList == null) {
                    c41718JmO = this.A00;
                    if (c41718JmO != null) {
                        c41718JmO.A02();
                        return;
                    }
                } else {
                    if (this.A02 == null) {
                        A01(fbUserSession);
                    }
                    C40994JaO c40994JaO3 = this.A02;
                    if (c40994JaO3 != null) {
                        c40994JaO3.A04();
                    }
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        ArtAsset artAsset = (ArtAsset) it.next();
                        C41718JmO c41718JmO3 = this.A00;
                        if (c41718JmO3 == null) {
                            break;
                        }
                        c41718JmO3.A01++;
                        GQP gqp2 = this.A01;
                        if (gqp2 != null) {
                            Layer layerA03 = gqp2.A03(artAsset, artItem, num);
                            if (layerA03 != null) {
                                layerA03.A0K.A01(new C42583KDd(this, 0));
                                C40994JaO c40994JaO4 = this.A02;
                                if (c40994JaO4 != null) {
                                    c40994JaO4.A05(layerA03);
                                }
                            }
                        }
                    }
                    C42348K4b c42348K4b2 = this.A03;
                    if (c42348K4b2 != null) {
                        c42348K4b2.A0L();
                    }
                    c41718JmO = this.A00;
                    if (c41718JmO != null) {
                    }
                }
            }
            str = "artLayerFactory";
            break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44301KuM
    public void CD5(Integer num) {
        C40994JaO c40994JaO;
        C24750yX.A0G(num, 0);
        if (num != C0RG.A0C || (c40994JaO = this.A02) == null) {
            return;
        }
        Iterator it = c40994JaO.A06.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0w(it).A03(true);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-316375308);
        super.onSizeChanged(i, i2, i3, i4);
        post(new RunnableC43056KWe(this, i, i2));
        C0DX.A0C(-1209889261, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtItemView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A05 = true;
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A05 = true;
        A00();
    }
}
