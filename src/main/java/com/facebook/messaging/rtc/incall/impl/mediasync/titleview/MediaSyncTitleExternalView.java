package com.facebook.messaging.rtc.incall.impl.mediasync.titleview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.C0AH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37407Hpz;
import p000X.C40673JNq;
import p000X.C41723JmT;
import p000X.C4Np;
import p000X.C53F;
import p000X.C91194Nm;
import p000X.C91204No;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.K09;

/* loaded from: classes8.dex */
public final class MediaSyncTitleExternalView extends FbFrameLayout implements CallerContextable {
    public static final CallerContext A0G = CallerContext.A06(MediaSyncTitleExternalView.class);
    public C4Np A00;
    public C40673JNq A01;
    public C41723JmT A02;
    public final ImageView A03;
    public final TextView A04;
    public final TextView A05;
    public final TextView A06;
    public final ConstraintLayout A07;
    public final C4Np A08;
    public final GlyphButton A09;
    public final GlyphButton A0A;
    public final GlyphButton A0B;
    public final C53F A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSyncTitleExternalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0F = AbstractC165607oQ.A0M();
        this.A0E = C273318u.A00(66848);
        this.A0D = C273318u.A00(67899);
        this.A0C = AbstractC22352AkD.A0G(AbstractC22364AkP.A0F());
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e03e5, this);
        this.A06 = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0da8);
        this.A05 = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0da7);
        this.A04 = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0d97);
        this.A03 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d93);
        GlyphButton glyphButton = (GlyphButton) AbstractC07540Bh.A02(this, C18N.A1X(AbstractC36438HSt.A0m(this.A0D), 36313974259785721L) ? R.id._name_removed__res_0x7f0b0d9f : R.id._name_removed__res_0x7f0b0d99);
        this.A0B = glyphButton;
        AbstractC36436HSr.A1G(glyphButton, EnumC34131dQ.A2l, AbstractC165617oR.A0D(this.A0F));
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0581);
        this.A07 = constraintLayout;
        C4Np c4Np = new C4Np();
        this.A08 = c4Np;
        c4Np.A0A(constraintLayout);
        if (C18N.A1X(AbstractC36438HSt.A0m(this.A0D), 36313974259785721L) && constraintLayout != null) {
            C4Np c4Np2 = new C4Np();
            this.A00 = c4Np2;
            c4Np2.A0A(constraintLayout);
            C4Np c4Np3 = this.A00;
            C24750yX.A0F(c4Np3);
            HashMap map = c4Np3.A00;
            Integer numValueOf = Integer.valueOf(R.id._name_removed__res_0x7f0b0da8);
            AbstractC36440HSv.A1C(numValueOf, map);
            AbstractC36441HSw.A0k(numValueOf, map, R.id._name_removed__res_0x7f0b0d9f);
            C4Np c4Np4 = this.A00;
            C24750yX.A0F(c4Np4);
            HashMap map2 = c4Np4.A00;
            AbstractC36440HSv.A1C(numValueOf, map2);
            C91204No c91204No = (C91204No) map2.get(numValueOf);
            if (c91204No != null) {
                C91194Nm c91194Nm = c91204No.A03;
                c91194Nm.A0E = R.id._name_removed__res_0x7f0b0da7;
                c91194Nm.A0D = -1;
                c91194Nm.A09 = -1;
                c91194Nm.A0B = -1;
                c91194Nm.A0A = -1;
            }
            C4Np c4Np5 = this.A00;
            C24750yX.A0F(c4Np5);
            HashMap map3 = c4Np5.A00;
            Integer numValueOf2 = Integer.valueOf(R.id._name_removed__res_0x7f0b0da7);
            AbstractC36440HSv.A1C(numValueOf2, map3);
            AbstractC36441HSw.A0k(numValueOf2, map3, R.id._name_removed__res_0x7f0b0da8);
            C4Np c4Np6 = this.A00;
            C24750yX.A0F(c4Np6);
            HashMap map4 = c4Np6.A00;
            AbstractC36440HSv.A1C(numValueOf2, map4);
            C91204No c91204No2 = (C91204No) map4.get(numValueOf2);
            if (c91204No2 != null) {
                C91194Nm c91194Nm2 = c91204No2.A03;
                c91194Nm2.A0E = R.id._name_removed__res_0x7f0b0d97;
                c91194Nm2.A0D = -1;
                c91194Nm2.A09 = -1;
                c91194Nm2.A0B = -1;
                c91194Nm2.A0A = -1;
            }
            C4Np c4Np7 = this.A00;
            C24750yX.A0F(c4Np7);
            HashMap map5 = c4Np7.A00;
            Integer numValueOf3 = Integer.valueOf(R.id._name_removed__res_0x7f0b0d97);
            AbstractC36440HSv.A1C(numValueOf3, map5);
            AbstractC36441HSw.A0k(numValueOf3, map5, R.id._name_removed__res_0x7f0b0da7);
            C4Np c4Np8 = this.A00;
            C24750yX.A0F(c4Np8);
            c4Np8.A08(constraintLayout);
        }
        GlyphButton glyphButton2 = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d96);
        this.A09 = glyphButton2;
        AbstractC36436HSr.A1G(glyphButton2, EnumC34131dQ.A4s, AbstractC165617oR.A0D(this.A0F));
        GlyphButton glyphButton3 = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da6);
        this.A0A = glyphButton3;
        AbstractC36436HSr.A1G(glyphButton3, EnumC34131dQ.A2L, AbstractC165617oR.A0D(this.A0F));
        K09.A01(glyphButton2, this, 130);
        K09.A01(glyphButton, this, 131);
        K09.A01(glyphButton3, this, 132);
        C0AH.A0B(this, new C37407Hpz(this, 6));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncTitleExternalView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MediaSyncTitleExternalView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncTitleExternalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
