package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class HVF extends FrameLayout {
    public FrameLayout A00;
    public boolean A01;
    public final C273418w A02;
    public final AtomicReference A03;

    public HVF(Context context) {
        boolean zA1V;
        super(context);
        this.A03 = new AtomicReference();
        this.A02 = C273518x.A00(115057);
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        if (c115585c8A00.A3g) {
            zA1V = c115585c8A00.A3f;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c115585c8A00.A4q, 36321413143021132L);
            c115585c8A00.A3f = zA1V;
            c115585c8A00.A3g = true;
        }
        if (zA1V) {
            return;
        }
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        this.A00 = frameLayoutA08;
        frameLayoutA08.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 16));
        FrameLayout frameLayout = this.A00;
        if (frameLayout != null) {
            frameLayout.setId(R.id._name_removed__res_0x7f0b097d);
        }
        addView(this.A00);
    }

    public FrameLayout A00(PlayerOrigin playerOrigin) {
        FrameLayout frameLayout = this.A00;
        return (frameLayout == null || !C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00)) ? this : frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(PlayerOrigin playerOrigin, int i, int i2) {
        boolean z;
        boolean z2;
        FrameLayout frameLayout = this.A00;
        if (frameLayout == null || !C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00)) {
            return;
        }
        FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(frameLayout);
        if (C18N.A1X(C1CO.A03(), 72340997455419670L) || C18N.A1X(C1CO.A03(), 72340997455878426L) || C18N.A1X(C1CO.A03(), 72340997456140573L)) {
            z = true;
        } else {
            z = false;
            if (C18N.A1X(C1CO.A03(), 72340997456337182L)) {
            }
        }
        int i3 = ((ViewGroup.LayoutParams) layoutParamsA0J).width;
        if (i3 >= i) {
            z2 = ((ViewGroup.LayoutParams) layoutParamsA0J).height < i2;
        }
        boolean z3 = (i3 == i && ((ViewGroup.LayoutParams) layoutParamsA0J).height == i2) ? false : true;
        if (!z ? z3 : z2) {
            ((ViewGroup.LayoutParams) layoutParamsA0J).height = i2;
            ((ViewGroup.LayoutParams) layoutParamsA0J).width = i;
            layoutParamsA0J.gravity = 17;
            frameLayout.setLayoutParams(layoutParamsA0J);
        }
        frameLayout.setTag(layoutParamsA0J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zA1V;
        super.onLayout(z, i, i2, i3, i4);
        AbstractC36439HSu.A19(this);
        HVO hvo = (HVO) C273418w.A0D(this.A02);
        HVP hvp = (HVP) C273418w.A0D(hvo.A00);
        if (hvp.A01) {
            zA1V = hvp.A00;
        } else {
            zA1V = C18N.A1V(C1DO.A09, hvp.A02, 72340456290850001L);
            hvp.A00 = zA1V;
            hvp.A01 = true;
        }
        if (zA1V) {
            if (!z && hvo.A03.get() == i && hvo.A05.get() == i2 && hvo.A04.get() == i3 && hvo.A01.get() == i4) {
                return;
            }
            hvo.A03.set(i);
            hvo.A05.set(i2);
            hvo.A04.set(i3);
            hvo.A01.set(i4);
            hvo.A07.incrementAndGet();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        boolean zA1V;
        super.onMeasure(i, i2);
        AbstractC36439HSu.A19(this);
        HVO hvo = (HVO) C273418w.A0D(this.A02);
        HVP hvp = (HVP) C273418w.A0D(hvo.A00);
        if (hvp.A01) {
            zA1V = hvp.A00;
        } else {
            zA1V = C18N.A1V(C1DO.A09, hvp.A02, 72340456290850001L);
            hvp.A00 = zA1V;
            hvp.A01 = true;
        }
        if (zA1V) {
            AtomicInteger atomicInteger = hvo.A06;
            if (atomicInteger.get() == i && hvo.A02.get() == i2) {
                return;
            }
            atomicInteger.set(i);
            hvo.A02.set(i2);
            hvo.A08.incrementAndGet();
        }
    }
}
