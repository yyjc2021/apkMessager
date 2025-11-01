package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.MontageStickerLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.HTy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36459HTy implements InterfaceC60151UAv {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        String str;
        boolean z;
        Object[] objArr;
        Uri uriA0B;
        ImageLayer imageLayer;
        if (this instanceof C37947I1r) {
            C37947I1r c37947I1r = (C37947I1r) this;
            switch (c37947I1r.f2239$t) {
                case 2:
                    str = "ImageLayerPresenter";
                    z = true;
                    objArr = new Object[1];
                    ImageLayer imageLayer2 = ((C38793Ia8) c37947I1r.A00).A04;
                    uriA0B = imageLayer2.A00;
                    imageLayer = imageLayer2;
                    break;
                case 3:
                    str = "MontageStickerLayerPresenter";
                    z = true;
                    objArr = new Object[1];
                    MontageStickerLayer montageStickerLayer = ((C38800IaF) c37947I1r.A00).A03;
                    uriA0B = montageStickerLayer.A0B();
                    imageLayer = montageStickerLayer;
                    break;
                case 4:
                    str = "StickerLayerPresenter";
                    z = true;
                    objArr = new Object[1];
                    StickerLayer stickerLayer = ((C38794Ia9) c37947I1r.A00).A07;
                    uriA0B = stickerLayer.A00.A08;
                    imageLayer = stickerLayer;
                    break;
                case 5:
                case 6:
                default:
                    return;
                case 7:
                    Function3 function3 = ((NetworkImageView) c37947I1r.A00).A03;
                    if (function3 != null) {
                        function3.invoke(Long.valueOf(j), drawable, th);
                        return;
                    }
                    return;
            }
            objArr[0] = uriA0B;
            C18960nH.A0N(str, "Failed to load image: %s", objArr);
            imageLayer.A0C = z;
            imageLayer.A0K.A03(EnumC39832Ivd.A02);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        Layer layer;
        ImageView imageView;
        if (!(this instanceof C37947I1r)) {
            if (this instanceof C37948I1s) {
                C37948I1s c37948I1s = (C37948I1s) this;
                AtomicReference atomicReference = c37948I1s.A01;
                C37735Hvm c37735Hvm = new C37735Hvm();
                c37735Hvm.A07("thumbnail_uri", c37948I1s.A00);
                c37735Hvm.A04("thumbnail_width", Double.valueOf(c4lf != null ? c4lf.getWidth() : 0.0d));
                c37735Hvm.A04("thumbnail_height", Double.valueOf(c4lf != null ? c4lf.getHeight() : 0.0d));
                c37735Hvm.A04("thumbnail_size_in_bytes", Double.valueOf(c4lf != null ? c4lf.getSizeInBytes() : 0.0d));
                atomicReference.set(c37735Hvm);
                return;
            }
            return;
        }
        C37947I1r c37947I1r = (C37947I1r) this;
        switch (c37947I1r.f2239$t) {
            case 0:
                if (!(drawable instanceof C36992Hgg)) {
                    AbstractC36971HgL.A02(AbstractC22351AkC.A00(264), "Can only use BKBloksComponentsKeyframeBinderUtil with AnimatableKeyframesDrawable");
                    break;
                } else {
                    C36979HgT c36979HgT = (C36979HgT) c37947I1r.A00;
                    InterfaceC76573fZ interfaceC76573fZ = ((C36992Hgg) drawable).A01;
                    C24750yX.A0C(interfaceC76573fZ);
                    if (!C24750yX.areEqual(c36979HgT.A00, interfaceC76573fZ)) {
                        c36979HgT.A00 = interfaceC76573fZ;
                        C36979HgT.A00(c36979HgT);
                        break;
                    }
                }
                break;
            case 1:
                C37311HnE c37311HnE = (C37311HnE) c37947I1r.A00;
                CallerContext callerContext = C37311HnE.A04;
                if (c4lf != null) {
                    c37311HnE.A02.getLayoutParams().width = (int) (AbstractC36438HSt.A05(c37311HnE.A02.getContext()) * 72.0f);
                    c37311HnE.A02.getLayoutParams().height = -2;
                    c37311HnE.A02.A00(c4lf.getWidth() / c4lf.getHeight());
                    break;
                }
                break;
            case 2:
                C38793Ia8 c38793Ia8 = (C38793Ia8) c37947I1r.A00;
                layer = c38793Ia8.A04;
                if (!layer.A0C) {
                    if (drawable instanceof C7n7) {
                        Drawable drawableAXc = ((C7n7) drawable).AXc();
                        if (drawableAXc instanceof C6F9) {
                            ((C6F9) drawableAXc).A00();
                        }
                    }
                    if (drawable instanceof C6F9) {
                        ((C6F9) drawable).A00();
                    }
                    imageView = c38793Ia8.A01;
                    imageView.setVisibility(4);
                    imageView.setAlpha(layer.A01);
                    layer.A0C = true;
                    layer.A0K.A03(EnumC39832Ivd.A02);
                    break;
                }
                break;
            case 3:
                layer = ((C38800IaF) c37947I1r.A00).A03;
                if (layer.A0C) {
                }
                layer.A0C = true;
                layer.A0K.A03(EnumC39832Ivd.A02);
                break;
            case 4:
                C38794Ia9 c38794Ia9 = (C38794Ia9) c37947I1r.A00;
                layer = c38794Ia9.A07;
                if (!layer.A0C) {
                    imageView = c38794Ia9.A00;
                    imageView.setVisibility(4);
                    imageView.setAlpha(layer.A01);
                    layer.A0C = true;
                    layer.A0K.A03(EnumC39832Ivd.A02);
                    break;
                }
                break;
            case 5:
                if (c4lf != null) {
                    C41681s6 c41681s6 = (C41681s6) c37947I1r.A00;
                    int width = c4lf.getWidth();
                    int height = c4lf.getHeight();
                    if (c41681s6.A02 != null) {
                        c41681s6.A0T(AbstractC22352AkD.A0U(AnonymousClass001.A1a(Integer.valueOf(width), height), 0), "updateState:ImageShareAttachmentComponent.onUpdateActualDimensions");
                        break;
                    }
                }
                break;
            case 6:
                C37879HzV c37879HzV = (C37879HzV) c37947I1r.A00;
                CallerContext callerContext2 = C37879HzV.A07;
                JQY jqy = c37879HzV.A04;
                String str = c37879HzV.A02.A07;
                C24750yX.A0G(str, 0);
                ((C48160Muu) C273418w.A0D(jqy.A01)).A02.add(str);
                break;
            default:
                if (c4lf != null) {
                    int width2 = c4lf.getWidth();
                    int height2 = c4lf.getHeight();
                    NetworkImageView networkImageView = (NetworkImageView) c37947I1r.A00;
                    networkImageView.A01 = C18O.A0y(Integer.valueOf(width2), height2);
                    networkImageView.setScaleType(networkImageView.A04 ? ImageView.ScaleType.MATRIX : width2 > height2 ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP);
                    if (networkImageView.A04) {
                        NetworkImageView.A01(networkImageView, width2, height2);
                    }
                    Function1 function1 = networkImageView.A02;
                    if (function1 != null) {
                        C03R c03r = networkImageView.A05.A00;
                        function1.invoke(c03r != null ? c03r.second : null);
                        break;
                    }
                } else {
                    ((ImageView) c37947I1r.A00).setScaleType(ImageView.ScaleType.CENTER_CROP);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
    }
}
