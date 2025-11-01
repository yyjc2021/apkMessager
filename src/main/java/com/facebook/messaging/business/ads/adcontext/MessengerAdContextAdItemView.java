package com.facebook.messaging.business.ads.adcontext;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36482HUz;
import p000X.AbstractC93764aE;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C2KC;
import p000X.C39157IhZ;
import p000X.EnumC105054wK;
import p000X.EnumC131616Hn;
import p000X.JLQ;
import p000X.K09;

/* loaded from: classes8.dex */
public class MessengerAdContextAdItemView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(MessengerAdContextAdItemView.class);
    public JLQ A00;
    public String A01;
    public final FbDraweeView A02;
    public final RichVideoPlayer A03;
    public final BetterTextView A04;

    public MessengerAdContextAdItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = (JLQ) AbstractC272018e.A05(114994);
        A0E(C01932._name_removed__res_0x7f1e0056);
        setOrientation(1);
        this.A02 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b008b);
        this.A03 = (RichVideoPlayer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b008e);
        this.A04 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b008d);
        RichVideoPlayer richVideoPlayer = this.A03;
        Context context2 = getContext();
        VideoPlugin videoPlugin = new VideoPlugin(context2);
        CoverImagePlugin coverImagePlugin = new CoverImagePlugin(context2, A05);
        LoadingSpinnerPlugin loadingSpinnerPlugin = new LoadingSpinnerPlugin(context2);
        C24750yX.A0G(context2, 1);
        Integer num = C0RG.A01;
        C39157IhZ c39157IhZ = new C39157IhZ(context2, C01932._name_removed__res_0x7f1e0735);
        View view = c39157IhZ.A00;
        if (view != null) {
            C2KC.A01(view, num);
        }
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) videoPlugin, (Object) coverImagePlugin, (Object) loadingSpinnerPlugin, (Object) c39157IhZ);
        if (immutableListM414of != null && !immutableListM414of.isEmpty()) {
            Iterator<E> it = immutableListM414of.iterator();
            while (it.hasNext()) {
                richVideoPlayer.A0R((AbstractC36482HUz) it.next());
            }
        }
        richVideoPlayer.A0O(new PlayerOrigin(EnumC131616Hn.A1U, "ad_context"));
        richVideoPlayer.D1c(EnumC105054wK.A09, true);
        K09.A01(richVideoPlayer, this, 32);
    }

    public MessengerAdContextAdItemView(Context context) {
        this(context, null, 0);
        this.A00 = (JLQ) AbstractC272018e.A05(114994);
    }

    public MessengerAdContextAdItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
