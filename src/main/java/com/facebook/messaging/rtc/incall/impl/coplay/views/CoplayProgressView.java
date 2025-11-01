package com.facebook.messaging.rtc.incall.impl.coplay.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.BitSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BYY;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C25392Bvs;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CoplayProgressView extends RelativeLayout {
    public LithoView A00;
    public LithoView A01;
    public String A02;
    public String A03;
    public String A04;
    public float A05;
    public final C273418w A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayProgressView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(CoplayProgressView coplayProgressView) {
        LithoView lithoView;
        if (coplayProgressView.A02 == null || coplayProgressView.A04 == null || (lithoView = coplayProgressView.A01) == null) {
            return;
        }
        if (C273418w.A0D(coplayProgressView.A06) == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = coplayProgressView.getContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        String str = coplayProgressView.A02;
        float f = coplayProgressView.A05;
        float f2 = f / 100.0f;
        String strA0f = C18O.A0f(context, Integer.valueOf((int) f), 2132032081);
        String str2 = coplayProgressView.A04;
        C25392Bvs c25392Bvs = new C25392Bvs();
        BYY byy = new BYY(c25392Bvs, c41681s6A0L, 0, 0);
        String[] strArr = {"gameIconUri", "progress", "progressText", "socialText"};
        byy.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byy.A02 = bitSetA1D;
        byy.A01 = c25392Bvs;
        byy.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25392Bvs.A01 = str;
        bitSetA1D.set(0);
        c25392Bvs.A00 = f2;
        bitSetA1D.set(1);
        c25392Bvs.A02 = strA0f;
        bitSetA1D.set(2);
        c25392Bvs.A03 = str2;
        bitSetA1D.set(3);
        c25392Bvs.A04 = true;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 4);
        byy.A0D();
        lithoView.A10(byy.A01);
    }

    public final float getProgress() {
        return this.A05;
    }

    public final void setProgress(float f) {
        this.A05 = f;
        AbstractC165637oT.A12(getContext());
        A00(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoplayProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = C273318u.A00(83224);
        Context context2 = getContext();
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e015e, this);
        this.A01 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b123a);
        this.A00 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b0ccf);
        setBackground(context2.getDrawable(C01903.coplay_gradient_background));
    }

    public /* synthetic */ CoplayProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
