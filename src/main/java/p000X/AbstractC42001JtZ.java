package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.View;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.messaging.photos.editing.MontageStickerLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JtZ */
/* loaded from: classes8.dex */
public abstract class AbstractC42001JtZ {
    public static final C865641e A08 = new C865641e(200.0d, 20.0d);
    public C113475Ty A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Matrix A04;
    public final View A05;
    public final Layer A06;
    public final InterfaceC44303KuO A07;

    public AbstractC42001JtZ(View view, Layer layer, C113465Tw c113465Tw) {
        int iA04 = AbstractC93754aD.A04(layer, view, 1);
        this.A06 = layer;
        this.A05 = view;
        this.A04 = AbstractC36435HSq.A0T();
        this.A07 = new C42583KDd(this, iA04);
        if (c113465Tw != null) {
            C113475Ty c113475Ty = new C113475Ty(c113465Tw);
            c113475Ty.A09(A08);
            c113475Ty.A0A(new C39038IfA(this));
            this.A00 = c113475Ty;
        }
    }

    public static float A05(C38806IaL c38806IaL) {
        C113475Ty c113475Ty = c38806IaL.A0C;
        if (c113475Ty == null) {
            return 0.0f;
        }
        return (float) c113475Ty.A09.A00;
    }

    public static PointF A06(PointF pointF, View view, AbstractC42001JtZ abstractC42001JtZ, float f, float f2) {
        PointF pointF2 = new PointF(view.getX() + (view.getWidth() / 2), view.getY() + (view.getHeight() / 2));
        return JER.A00(JER.A00(new PointF(f, f2), pointF2, abstractC42001JtZ.A08()), JER.A00(pointF, pointF2, abstractC42001JtZ.A08()), -abstractC42001JtZ.A08());
    }

    public static void A07(SmartStickerLayer smartStickerLayer) {
        Integer num = smartStickerLayer.A01;
        Integer num2 = C0RG.A00;
        Integer num3 = C0RG.A01;
        if (num == num2) {
            smartStickerLayer.A0B(num3);
        } else if (num == num3) {
            smartStickerLayer.A0B(num2);
        }
    }

    public float A08() {
        if (this instanceof C38806IaL) {
            C38806IaL c38806IaL = (C38806IaL) this;
            float f = ((AbstractC42001JtZ) c38806IaL).A06.A02;
            return AbstractC36435HSq.A00(((int) ((f < 0.0f ? f - 180.0f : f + 180.0f) / 360.0f)) * HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, f, A05(c38806IaL));
        }
        if (this instanceof AbstractC38804IaJ) {
            AbstractC38804IaJ abstractC38804IaJ = (AbstractC38804IaJ) this;
            float f2 = abstractC38804IaJ.A06.A02;
            return AbstractC36435HSq.A00(((int) ((f2 < 0.0f ? f2 - 180.0f : f2 + 180.0f) / 360.0f)) * HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, f2, (float) abstractC38804IaJ.A02.A09.A00);
        }
        if (!(this instanceof C38805IaK)) {
            return this.A06.A02;
        }
        C38805IaK c38805IaK = (C38805IaK) this;
        float f3 = ((AbstractC42001JtZ) c38805IaK).A06.A02;
        return AbstractC36435HSq.A00(((int) ((f3 < 0.0f ? f3 - 180.0f : f3 + 180.0f) / 360.0f)) * HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, f3, (float) c38805IaK.A0G.A09.A00);
    }

    public float A09() {
        float f = this.A06.A00;
        C113475Ty c113475Ty = this.A00;
        if (c113475Ty == null) {
            return f;
        }
        return AbstractC36435HSq.A00(-f, f, (float) c113475Ty.A09.A00);
    }

    public float A0A() {
        float f = this.A06.A00;
        C113475Ty c113475Ty = this.A00;
        if (c113475Ty == null) {
            return f;
        }
        float f2 = (float) c113475Ty.A09.A00;
        if (f2 > 0.5f) {
            f2 = 1.0f - f2;
        }
        return AbstractC36435HSq.A00(1.2f * f, f, f2 / 0.5f);
    }

    public float A0B() {
        float f;
        float f2;
        C113475Ty c113475Ty;
        float fA05;
        if (this instanceof C38806IaL) {
            C38806IaL c38806IaL = (C38806IaL) this;
            f = ((AbstractC42001JtZ) c38806IaL).A06.A03;
            f2 = 1.0f;
            fA05 = A05(c38806IaL);
        } else {
            if (this instanceof AbstractC38804IaJ) {
                AbstractC38804IaJ abstractC38804IaJ = (AbstractC38804IaJ) this;
                f = abstractC38804IaJ.A06.A03;
                f2 = 1.0f;
                c113475Ty = abstractC38804IaJ.A02;
            } else {
                if (!(this instanceof C38805IaK)) {
                    return this.A06.A03;
                }
                C38805IaK c38805IaK = (C38805IaK) this;
                f = ((AbstractC42001JtZ) c38805IaK).A06.A03;
                f2 = 1.0f;
                c113475Ty = c38805IaK.A0G;
            }
            fA05 = (float) c113475Ty.A09.A00;
        }
        return f * (f2 - fA05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float A0C() {
        Layer layer;
        C38805IaK c38805IaK;
        if (this instanceof C38806IaL) {
            C38806IaL c38806IaL = (C38806IaL) this;
            View viewA0F = AbstractC36439HSu.A0F(c38806IaL.A07);
            if (viewA0F != null) {
                int height = viewA0F.getHeight();
                return AbstractC36435HSq.A00((-height) / 5, ((AbstractC42001JtZ) c38806IaL).A06.A04, A05(c38806IaL));
            }
            layer = ((AbstractC42001JtZ) c38806IaL).A06;
        } else {
            if (this instanceof AbstractC38804IaJ) {
                AbstractC38804IaJ abstractC38804IaJ = (AbstractC38804IaJ) this;
                View viewA0F2 = AbstractC36439HSu.A0F(abstractC38804IaJ.A0M());
                c38805IaK = abstractC38804IaJ;
                if (viewA0F2 != null) {
                    int height2 = viewA0F2.getHeight();
                    return AbstractC36435HSq.A00((-height2) / 5, abstractC38804IaJ.A06.A04, (float) abstractC38804IaJ.A02.A09.A00);
                }
            } else if (this instanceof C38805IaK) {
                C38805IaK c38805IaK2 = (C38805IaK) this;
                View viewA0F3 = AbstractC36439HSu.A0F(c38805IaK2.A02);
                c38805IaK = c38805IaK2;
                if (viewA0F3 != null) {
                    int height3 = viewA0F3.getHeight();
                    return AbstractC36435HSq.A00((-height3) / 5, ((AbstractC42001JtZ) c38805IaK2).A06.A04, (float) c38805IaK2.A0G.A09.A00);
                }
            } else {
                layer = this.A06;
            }
            layer = ((AbstractC42001JtZ) c38805IaK).A06;
        }
        return layer.A04;
    }

    public void A0D() {
        Layer layer = this.A06;
        InterfaceC44303KuO interfaceC44303KuO = this.A07;
        C24750yX.A0G(interfaceC44303KuO, 0);
        layer.A0K.A01(interfaceC44303KuO);
        this.A02 = true;
    }

    public void A0E() {
        Integer num;
        JYV jyv;
        if (this instanceof C38795IaA) {
            C40911JXo c40911JXo = ((C38795IaA) this).A03.A00.A0Q;
            if (c40911JXo == null || (jyv = c40911JXo.A01.A0T) == null) {
                return;
            }
            jyv.A00.A0W();
            return;
        }
        if (this instanceof C38802IaH) {
            A07(((C38802IaH) this).A04);
            return;
        }
        if (this instanceof C38806IaL) {
            C38806IaL c38806IaL = (C38806IaL) this;
            if (c38806IaL.A0B.A0D) {
                C38806IaL.A04(c38806IaL, true, false);
                return;
            }
            return;
        }
        if (this instanceof C38800IaF) {
            C38800IaF c38800IaF = (C38800IaF) this;
            MontageStickerLayer montageStickerLayer = c38800IaF.A03;
            ImmutableList immutableList = montageStickerLayer.A01.A01;
            if (immutableList != null && immutableList.size() != 1 && immutableList.size() != 0) {
                montageStickerLayer.A00 = (montageStickerLayer.A00 + 1) % immutableList.size();
                C41734Jmf.A00(montageStickerLayer, EnumC39720Itp.A01);
            }
            c38800IaF.A00.requestFocus();
            return;
        }
        if (this instanceof C38803IaI) {
            A07(((C38803IaI) this).A09);
            return;
        }
        if (this instanceof C38805IaK) {
            final C38805IaK c38805IaK = (C38805IaK) this;
            if (c38805IaK.A0H) {
                return;
            }
            c38805IaK.A0K(true);
            LayerEditText layerEditText = c38805IaK.A0C;
            C38805IaK.A02(layerEditText, c38805IaK);
            layerEditText.postDelayed(new Runnable() { // from class: X.KSA
                public static final String __redex_internal_original_name = "InteractivePollStickerLayerPresenter$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC36438HSt.A1E(c38805IaK.A0C);
                }
            }, 50L);
            return;
        }
        if (this instanceof C38786IZo) {
            C38786IZo c38786IZo = (C38786IZo) this;
            if (((InteractiveStickerLayer) c38786IZo.A04).A00) {
                return;
            }
            c38786IZo.A0Q(AnonymousClass001.A0K(), false);
            return;
        }
        if (!(this instanceof C38788IZq)) {
            if (!(this instanceof C38787IZp)) {
                if (this instanceof C38801IaG) {
                    A07(((C38801IaG) this).A07);
                    return;
                }
                return;
            } else {
                C38787IZp c38787IZp = (C38787IZp) this;
                if (c38787IZp.A0A) {
                    return;
                }
                c38787IZp.A0Q(true);
                return;
            }
        }
        C38788IZq c38788IZq = (C38788IZq) this;
        Integer num2 = c38788IZq.A09;
        Integer num3 = C0RG.A00;
        if (num2.equals(num3)) {
            num = C0RG.A01;
        } else if (num2.equals(C0RG.A01)) {
            num = C0RG.A0C;
        } else {
            if (!num2.equals(C0RG.A0C)) {
                if (num2.equals(C0RG.A0N)) {
                    C38788IZq.A01(c38788IZq, num3);
                    return;
                }
                return;
            }
            num = C0RG.A0N;
        }
        C38788IZq.A01(c38788IZq, num);
    }

    public void A0F() {
        if (this instanceof C38806IaL) {
            C38806IaL.A04((C38806IaL) this, false, false);
            return;
        }
        if (this instanceof C38805IaK) {
            ((C38805IaK) this).A0K(false);
            return;
        }
        if (!(this instanceof C38788IZq)) {
            if (this instanceof C38787IZp) {
                ((C38787IZp) this).A0Q(false);
            }
        } else {
            C38788IZq c38788IZq = (C38788IZq) this;
            if (c38788IZq.A08.equals(C0RG.A00)) {
                C38788IZq.A00(c38788IZq, C0RG.A01);
            }
        }
    }

    public void A0G() {
        Layer layer = this.A06;
        InterfaceC44303KuO interfaceC44303KuO = this.A07;
        C24750yX.A0G(interfaceC44303KuO, 0);
        layer.A0K.A02(interfaceC44303KuO);
        this.A02 = false;
    }

    public final void A0H() {
        this.A03 = true;
        View view = this.A05;
        view.setScaleX(A09());
        view.setScaleY(A0A());
    }

    public final void A0I() {
        this.A03 = true;
        View view = this.A05;
        view.setTranslationX(A0B());
        view.setTranslationY(A0C());
    }

    public void A0J(Object obj) {
        C113475Ty c113475Ty;
        C24750yX.A0G(obj, 0);
        if (obj instanceof EnumC39832Ivd) {
            int iOrdinal = ((EnumC39832Ivd) obj).ordinal();
            if (iOrdinal == 0) {
                A0I();
                return;
            }
            if (iOrdinal == 2) {
                AbstractC36439HSu.A1S(this);
                return;
            }
            if (iOrdinal == 1) {
                A0H();
            } else {
                if (iOrdinal != 3 || (c113475Ty = this.A00) == null) {
                    return;
                }
                c113475Ty.A07(AbstractC36438HSt.A00(this.A06.A0E ? 1 : 0));
            }
        }
    }
}
