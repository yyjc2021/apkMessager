package com.facebook.video.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36482HUz;
import p000X.C0RG;
import p000X.C138286dl;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2KC;
import p000X.C39099IgW;
import p000X.C39100IgX;
import p000X.C39157IhZ;
import p000X.C4GG;
import p000X.C6I3;
import p000X.ECK;
import p000X.HWW;

/* loaded from: classes8.dex */
public class FbVideoView extends RichVideoPlayer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbVideoView(Context context, AttributeSet attributeSet, int i) {
        ImmutableList immutableListM412of;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0O(PlayerOrigin.A0m);
        A0K(C6I3.A0J);
        A0R(new VideoPlugin(context));
        if (this instanceof C39100IgX) {
            immutableListM412of = C18N.A0c();
        } else {
            if (this instanceof C39099IgW) {
                CoverImagePlugin coverImagePlugin = new CoverImagePlugin(context, C39099IgW.A03);
                if (!coverImagePlugin.A00) {
                    coverImagePlugin.A00 = true;
                    ImageView imageView = ((HWW) coverImagePlugin).A00;
                    if (imageView != null) {
                        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    }
                }
                immutableListM412of = ImmutableList.m413of((Object) coverImagePlugin, (Object) new LoadingSpinnerPlugin(context), (Object) new C138286dl(context));
            } else {
                Integer num = C0RG.A01;
                C39157IhZ c39157IhZ = new C39157IhZ(context, C01932._name_removed__res_0x7f1e0735);
                View view = c39157IhZ.A00;
                if (view != null) {
                    C2KC.A01(view, num);
                }
                immutableListM412of = ImmutableList.m412of((Object) c39157IhZ, (Object) new LoadingSpinnerPlugin(context));
            }
            C24750yX.A0C(immutableListM412of);
        }
        C4GG c4ggA0e = C18N.A0e(immutableListM412of);
        while (c4ggA0e.hasNext()) {
            AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) c4ggA0e.next();
            C24750yX.A0F(abstractC36482HUz);
            A0R(abstractC36482HUz);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FbVideoView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ FbVideoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FbVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
