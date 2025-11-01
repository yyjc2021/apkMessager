package com.facebook.messaging.montage.viewer.util;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22362AkN;
import p000X.AbstractC37626Htz;
import p000X.AbstractC39246IkN;
import p000X.AbstractC49292Ff;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0X5;
import p000X.C22671ApX;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C38784IZf;

/* loaded from: classes8.dex */
public final class StoriesRTLViewPager extends AbstractC39246IkN {
    public final FbUserSession A00;
    public final C22671ApX A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesRTLViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A01 = (C22671ApX) C272118f.A01(100778);
        this.A00 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(this));
    }

    private final int A00(int i) {
        if (i < 0 || !AbstractC49292Ff.A00(AbstractC93734aB.A0B(this)) || C22671ApX.A00(this.A00)) {
            return i;
        }
        if (A0J() == null) {
            return 0;
        }
        return (r0.A0D() - i) - 1;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int A0I() {
        return A00(((ViewPager) this).A02);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public C0X5 A0J() {
        C0X5 c0x5 = this.A0A;
        return c0x5 instanceof C38784IZf ? ((AbstractC37626Htz) c0x5).A01 : c0x5;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void A0M(int i) {
        super.A0M(A00(i));
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void A0S(int i, boolean z) {
        super.A0S(A00(i), z);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void A0T(C0X5 c0x5) {
        boolean z;
        if (c0x5 == null || !AbstractC49292Ff.A00(AbstractC93734aB.A0B(this)) || C22671ApX.A00(this.A00)) {
            z = false;
        } else {
            z = true;
            c0x5 = new C38784IZf(c0x5, this);
        }
        super.A0T(c0x5);
        if (z) {
            A0S(0, false);
        }
    }

    @Override // com.facebook.widget.CustomViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1284704605);
        super.onAttachedToWindow();
        C0DX.A0C(1438765423, iA06);
    }

    @Override // com.facebook.widget.CustomViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-284386369);
        super.onDetachedFromWindow();
        C0DX.A0C(-1122347224, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesRTLViewPager(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A01 = (C22671ApX) C272118f.A01(100778);
        this.A00 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(this));
    }
}
