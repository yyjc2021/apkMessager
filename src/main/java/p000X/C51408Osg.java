package p000X;

import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.docauth.DocAuthManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.Osg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51408Osg extends Fragment implements InterfaceC55967RtP, InterfaceC55692Rmt {
    public static final /* synthetic */ C0K8[] A06 = {new C0R7(C51408Osg.class, "camDelegate", "getCamDelegate()Lcom/facebook/smartcapture/camera/CameraDelegate;", 0), new C0R7(C51408Osg.class, "initListener", "getInitListener()Lcom/facebook/optic/previewview/CameraPreviewView$OnInitialisedListener;", 0)};
    public static final String __redex_internal_original_name = "CameraFragment";
    public long A00;
    public C53689QWx A01;
    public TextureViewSurfaceTextureListenerC51385OsA A02;
    public final InterfaceC23460v8 A04 = new C55058RYx();
    public final InterfaceC23460v8 A05 = new C55058RYx();
    public boolean A03 = true;

    public static final Object A01(C53393QFe c53393QFe, C51408Osg c51408Osg) {
        Object objA05;
        C53689QWx c53689QWx = c51408Osg.A01;
        if (c53689QWx != null && (objA05 = c53689QWx.A03.A05(c53393QFe)) != null) {
            return objA05;
        }
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = c51408Osg.A02;
        if (textureViewSurfaceTextureListenerC51385OsA != null) {
            return textureViewSurfaceTextureListenerC51385OsA.A0Q.BDS().A05(c53393QFe);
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
        DocAuthManager docAuthManager = (DocAuthManager) this.A04.BMe(A06[0]);
        if (docAuthManager == null || (bArr = c53726QZp.A09) == null) {
            return;
        }
        docAuthManager.onPreviewFrame(bArr);
    }

    @Override // p000X.InterfaceC55967RtP
    public void Cwy(DocAuthManager docAuthManager) {
        this.A04.D61(docAuthManager, A06[0]);
    }

    @Override // p000X.InterfaceC55967RtP
    public void Cx3(int i) {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.post(new RRC(this, i));
    }

    @Override // p000X.InterfaceC55967RtP
    public void D24(InterfaceC55807Rq1 interfaceC55807Rq1) {
        this.A05.D61(interfaceC55807Rq1, A06[1]);
    }

    @Override // p000X.InterfaceC55967RtP
    public boolean DEe(InterfaceC55914RsG interfaceC55914RsG) {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA != null) {
            if (!textureViewSurfaceTextureListenerC51385OsA.A0Q.isConnected()) {
                if (SystemClock.elapsedRealtime() - this.A00 <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                    return true;
                }
                interfaceC55914RsG.C3K(AnonymousClass001.A0P("Camera is disconnected."));
                return true;
            }
            C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
            C24750yX.A0D(c53393QFe);
            Number number = (Number) A01(c53393QFe, this);
            if (number == null || number.intValue() != 0) {
                C53735QZy c53735QZy = new C53735QZy();
                C53735QZy.A00(c53393QFe, c53735QZy, 0);
                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA2 = this.A02;
                if (textureViewSurfaceTextureListenerC51385OsA2 != null) {
                    textureViewSurfaceTextureListenerC51385OsA2.A0Q.BkU(new P3T(this, interfaceC55914RsG, 19), c53735QZy.A01());
                    return true;
                }
            } else {
                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA3 = this.A02;
                if (textureViewSurfaceTextureListenerC51385OsA3 != null) {
                    textureViewSurfaceTextureListenerC51385OsA3.A05(interfaceC55914RsG);
                    return true;
                }
            }
        }
        C24750yX.A0O("cameraPreview");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-143001755);
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = new TextureViewSurfaceTextureListenerC51385OsA(requireActivity());
        this.A02 = textureViewSurfaceTextureListenerC51385OsA;
        C0DX.A08(46410130, iA02);
        return textureViewSurfaceTextureListenerC51385OsA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(441977787);
        super.onPause();
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.A04();
        C0DX.A08(912779833, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1943562222);
        super.onResume();
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A02;
        if (textureViewSurfaceTextureListenerC51385OsA == null) {
            C24750yX.A0O("cameraPreview");
            throw C0RU.createAndThrow();
        }
        textureViewSurfaceTextureListenerC51385OsA.A0B = false;
        if (textureViewSurfaceTextureListenerC51385OsA.isAvailable()) {
            TextureViewSurfaceTextureListenerC51385OsA.A03(textureViewSurfaceTextureListenerC51385OsA);
        }
        C0DX.A08(-688920572, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        Object parcelable;
        boolean z;
        C54491R7y c54491R7y;
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA;
        FixedSizes fixedSizes;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            int i = bundle2.getInt("initial_camera_facing", 0);
            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA2 = this.A02;
            if (textureViewSurfaceTextureListenerC51385OsA2 != null) {
                textureViewSurfaceTextureListenerC51385OsA2.A01 = i;
                AbstractC54007Qlg.A01("CameraPreviewView", AbstractC10760Rg.A0V("Initial camera facing set to: ", i));
                if (Build.VERSION.SDK_INT < 33) {
                    if (bundle2 != null) {
                        parcelable = bundle2.getParcelable("fixed_photo_size", FixedSizes.class);
                        fixedSizes = (FixedSizes) parcelable;
                        if (fixedSizes == null) {
                            C54489R7w c54489R7w = new C54489R7w();
                            c54489R7w.A00 = fixedSizes;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            z = fixedSizes.A02;
                            c54491R7y = c54489R7w;
                        }
                        this.A03 = z;
                        textureViewSurfaceTextureListenerC51385OsA = this.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA != null) {
                            textureViewSurfaceTextureListenerC51385OsA.A0A = false;
                            textureViewSurfaceTextureListenerC51385OsA.A03 = PfD.HIGH;
                            textureViewSurfaceTextureListenerC51385OsA.A04 = PfD.DEACTIVATED;
                            textureViewSurfaceTextureListenerC51385OsA.A05 = c54491R7y;
                            R8D r8d = new R8D(this);
                            if (textureViewSurfaceTextureListenerC51385OsA.A06 != null && textureViewSurfaceTextureListenerC51385OsA.A0Q.isConnected()) {
                                r8d.C9I(textureViewSurfaceTextureListenerC51385OsA.A06);
                            }
                            textureViewSurfaceTextureListenerC51385OsA.A07 = r8d;
                            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA3 = this.A02;
                            if (textureViewSurfaceTextureListenerC51385OsA3 != null) {
                                textureViewSurfaceTextureListenerC51385OsA3.A0O.setQuickScaleEnabled(false);
                                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA4 = this.A02;
                                if (textureViewSurfaceTextureListenerC51385OsA4 != null) {
                                    textureViewSurfaceTextureListenerC51385OsA4.A0C = false;
                                    this.A00 = SystemClock.elapsedRealtime();
                                    return;
                                }
                            }
                        }
                    }
                    z = true;
                    c54491R7y = new C54491R7y();
                    this.A03 = z;
                    textureViewSurfaceTextureListenerC51385OsA = this.A02;
                    if (textureViewSurfaceTextureListenerC51385OsA != null) {
                    }
                } else {
                    if (bundle2 != null) {
                        parcelable = bundle2.getParcelable("fixed_photo_size");
                        fixedSizes = (FixedSizes) parcelable;
                        if (fixedSizes == null) {
                        }
                        this.A03 = z;
                        textureViewSurfaceTextureListenerC51385OsA = this.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA != null) {
                        }
                    }
                    z = true;
                    c54491R7y = new C54491R7y();
                    this.A03 = z;
                    textureViewSurfaceTextureListenerC51385OsA = this.A02;
                    if (textureViewSurfaceTextureListenerC51385OsA != null) {
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT < 33) {
        }
        C24750yX.A0O("cameraPreview");
        throw C0RU.createAndThrow();
    }
}
