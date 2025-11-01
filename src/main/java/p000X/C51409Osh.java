package p000X;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.camera.DialogTexts;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.docauth.DocAuthManager;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Osh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51409Osh extends Fragment implements InterfaceC55967RtP, InterfaceC55692Rmt {
    public static final String __redex_internal_original_name = "ExperimentalCameraFragment";
    public long A00;
    public C53689QWx A01;
    public TextureViewSurfaceTextureListenerC51385OsA A02;
    public boolean A03;
    public boolean A04;
    public static final /* synthetic */ C0K8[] A0B = {new C0R7(C51409Osh.class, "camDelegate", "getCamDelegate()Lcom/facebook/smartcapture/camera/CameraDelegate;", 0), new C0R7(C51409Osh.class, "initListener", "getInitListener()Lcom/facebook/optic/previewview/CameraPreviewView$OnInitialisedListener;", 0)};
    public static final AtomicBoolean A0A = AbstractC36435HSq.A1K(true);
    public final InterfaceC23460v8 A08 = new C55059RYy();
    public final InterfaceC23460v8 A09 = new C55059RYy();
    public boolean A05 = true;
    public DialogTexts A06 = new DialogTexts("", "", "", "", "", "", "", "");
    public final AbstractC10740Re A07 = registerForActivityResult(new C0S3(), new C48852Nc9(this, 6));

    public static final Object A01(C53393QFe c53393QFe, C51409Osh c51409Osh) {
        Object objA05;
        C53689QWx c53689QWx = c51409Osh.A01;
        if (c53689QWx != null && (objA05 = c53689QWx.A03.A05(c53393QFe)) != null) {
            return objA05;
        }
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = c51409Osh.A02;
        if (textureViewSurfaceTextureListenerC51385OsA != null) {
            return textureViewSurfaceTextureListenerC51385OsA.A0Q.BDS().A05(c53393QFe);
        }
        C24750yX.A0O("cameraPreview");
        throw C0RU.createAndThrow();
    }

    public static final boolean A02(C51409Osh c51409Osh) {
        AlertDialog.Builder negativeButton;
        DialogInterfaceOnDismissListenerC54105QpH dialogInterfaceOnDismissListenerC54105QpH;
        if (AbstractC08530Ft.A00(c51409Osh.requireContext(), "android.permission.CAMERA") == 0) {
            return true;
        }
        if (!c51409Osh.A03) {
            if (!A0A.compareAndSet(true, false)) {
                if (c51409Osh.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                    negativeButton = new AlertDialog.Builder(c51409Osh.requireContext()).setTitle(c51409Osh.A06.A03).setMessage(c51409Osh.A06.A02).setPositiveButton(c51409Osh.A06.A01, new DialogInterfaceOnClickListenerC54104QpG(c51409Osh, 0)).setNegativeButton(c51409Osh.A06.A00, (DialogInterface.OnClickListener) null);
                    dialogInterfaceOnDismissListenerC54105QpH = new DialogInterfaceOnDismissListenerC54105QpH(c51409Osh, 0);
                } else if (c51409Osh.A04) {
                    negativeButton = new AlertDialog.Builder(c51409Osh.requireContext()).setTitle(c51409Osh.A06.A07).setMessage(c51409Osh.A06.A06).setPositiveButton(c51409Osh.A06.A05, new DialogInterfaceOnClickListenerC54104QpG(c51409Osh, 1)).setNegativeButton(c51409Osh.A06.A04, (DialogInterface.OnClickListener) null);
                    dialogInterfaceOnDismissListenerC54105QpH = new DialogInterfaceOnDismissListenerC54105QpH(c51409Osh, 1);
                }
                negativeButton.setOnDismissListener(dialogInterfaceOnDismissListenerC54105QpH).create().show();
                c51409Osh.A03 = true;
            }
            c51409Osh.A07.A01("android.permission.CAMERA");
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(C51409Osh c51409Osh) {
        FixedSizes fixedSizes;
        Object parcelable;
        boolean z;
        C54491R7y c54491R7y;
        Bundle bundle = c51409Osh.mArguments;
        if (bundle == null) {
            if (A02(c51409Osh)) {
                return true;
            }
            if (c51409Osh.A00 <= 0) {
                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = c51409Osh.A02;
                if (textureViewSurfaceTextureListenerC51385OsA != null) {
                    textureViewSurfaceTextureListenerC51385OsA.A01 = 0;
                    AbstractC54007Qlg.A01("CameraPreviewView", AbstractC10760Rg.A0V("Initial camera facing set to: ", 0));
                    TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA2 = c51409Osh.A02;
                    if (textureViewSurfaceTextureListenerC51385OsA2 != null) {
                        textureViewSurfaceTextureListenerC51385OsA2.A0A = false;
                        textureViewSurfaceTextureListenerC51385OsA2.A03 = PfD.HIGH;
                        textureViewSurfaceTextureListenerC51385OsA2.A04 = PfD.DEACTIVATED;
                        R8E r8e = new R8E(c51409Osh);
                        if (textureViewSurfaceTextureListenerC51385OsA2.A06 != null && textureViewSurfaceTextureListenerC51385OsA2.A0Q.isConnected()) {
                            r8e.C9I(textureViewSurfaceTextureListenerC51385OsA2.A06);
                        }
                        textureViewSurfaceTextureListenerC51385OsA2.A07 = r8e;
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA3 = c51409Osh.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA3 != null) {
                            textureViewSurfaceTextureListenerC51385OsA3.A0O.setQuickScaleEnabled(false);
                            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA4 = c51409Osh.A02;
                            if (textureViewSurfaceTextureListenerC51385OsA4 != null) {
                                textureViewSurfaceTextureListenerC51385OsA4.A0C = false;
                                c51409Osh.A00 = SystemClock.elapsedRealtime();
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            fixedSizes = (FixedSizes) bundle.getParcelable("fixed_photo_size", FixedSizes.class);
            parcelable = bundle.getParcelable("texts", DialogTexts.class);
        } else {
            fixedSizes = (FixedSizes) bundle.getParcelable("fixed_photo_size");
            parcelable = bundle.getParcelable("texts");
        }
        DialogTexts dialogTexts = (DialogTexts) parcelable;
        if (dialogTexts == null) {
            dialogTexts = c51409Osh.A06;
        }
        c51409Osh.A06 = dialogTexts;
        if (fixedSizes != null) {
            C54489R7w c54489R7w = new C54489R7w();
            c54489R7w.A00 = fixedSizes;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            z = fixedSizes.A02;
            c54491R7y = c54489R7w;
        } else {
            z = true;
            c54491R7y = new C54491R7y();
        }
        c51409Osh.A05 = z;
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA5 = c51409Osh.A02;
        if (textureViewSurfaceTextureListenerC51385OsA5 != null) {
            textureViewSurfaceTextureListenerC51385OsA5.A05 = c54491R7y;
            if (A02(c51409Osh)) {
            }
        }
        C24750yX.A0O("cameraPreview");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55967RtP
    public C53992Qki B5Z() {
        C53393QFe c53393QFe = AbstractC53883Qhv.A0l;
        C24750yX.A0D(c53393QFe);
        return (C53992Qki) A01(c53393QFe, this);
    }

    @Override // p000X.InterfaceC55967RtP
    public C53992Qki B77() {
        C53393QFe c53393QFe = AbstractC53883Qhv.A0r;
        C24750yX.A0D(c53393QFe);
        return (C53992Qki) A01(c53393QFe, this);
    }

    @Override // p000X.InterfaceC55967RtP
    public int BBJ(int i) {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        return interfaceC56033Ruf.ADD(interfaceC56033Ruf.Ada(), i);
    }

    @Override // p000X.InterfaceC55692Rmt
    public void CMA(C53726QZp c53726QZp) {
        byte[] bArr;
        C24750yX.A0G(c53726QZp, 0);
        DocAuthManager docAuthManager = (DocAuthManager) this.A08.BMe(A0B[0]);
        if (docAuthManager == null || (bArr = c53726QZp.A09) == null) {
            return;
        }
        docAuthManager.onPreviewFrame(bArr);
    }

    @Override // p000X.InterfaceC55967RtP
    public void Cwy(DocAuthManager docAuthManager) {
        this.A08.D61(docAuthManager, A0B[0]);
    }

    @Override // p000X.InterfaceC55967RtP
    public void Cx3(int i) {
        if (this.A00 != 0) {
            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
            if (textureViewSurfaceTextureListenerC51385OsA == null) {
                C24750yX.A0O("cameraPreview");
                throw C0RU.createAndThrow();
            }
            textureViewSurfaceTextureListenerC51385OsA.post(new RRD(this, i));
        }
    }

    @Override // p000X.InterfaceC55967RtP
    public void D24(InterfaceC55807Rq1 interfaceC55807Rq1) {
        this.A09.D61(interfaceC55807Rq1, A0B[1]);
    }

    @Override // p000X.InterfaceC55967RtP
    public boolean DEe(InterfaceC55914RsG interfaceC55914RsG) {
        if (!A03(this)) {
            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
            if (textureViewSurfaceTextureListenerC51385OsA != null) {
                if (textureViewSurfaceTextureListenerC51385OsA.A0Q.isConnected()) {
                    C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
                    C24750yX.A0D(c53393QFe);
                    Number number = (Number) A01(c53393QFe, this);
                    if (number == null || number.intValue() != 0) {
                        C53735QZy c53735QZy = new C53735QZy();
                        C53735QZy.A00(c53393QFe, c53735QZy, 0);
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA2 = this.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA2 != null) {
                            textureViewSurfaceTextureListenerC51385OsA2.A0Q.BkU(new P3T(this, interfaceC55914RsG, 20), c53735QZy.A01());
                            return true;
                        }
                    } else {
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA3 = this.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA3 != null) {
                            textureViewSurfaceTextureListenerC51385OsA3.A05(interfaceC55914RsG);
                            return true;
                        }
                    }
                } else if (SystemClock.elapsedRealtime() - this.A00 > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                    interfaceC55914RsG.C3K(AnonymousClass001.A0P("Camera is disconnected."));
                }
            }
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1629385730);
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = new TextureViewSurfaceTextureListenerC51385OsA(requireActivity());
        this.A02 = textureViewSurfaceTextureListenerC51385OsA;
        C0DX.A08(439777174, iA02);
        return textureViewSurfaceTextureListenerC51385OsA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i;
        int iA02 = C0DX.A02(-1779128419);
        super.onPause();
        if (this.A00 == 0) {
            i = -1611750824;
        } else {
            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
            if (textureViewSurfaceTextureListenerC51385OsA == null) {
                C24750yX.A0O("cameraPreview");
                throw C0RU.createAndThrow();
            }
            textureViewSurfaceTextureListenerC51385OsA.A04();
            i = 198263183;
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1984178723);
        super.onResume();
        A03(this);
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.A0B = false;
        if (textureViewSurfaceTextureListenerC51385OsA.isAvailable()) {
            TextureViewSurfaceTextureListenerC51385OsA.A03(textureViewSurfaceTextureListenerC51385OsA);
        }
        C0DX.A08(629408800, iA02);
    }
}
