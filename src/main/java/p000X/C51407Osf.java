package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import java.io.IOException;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Osf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51407Osf extends Fragment implements InterfaceC55901Rs3 {
    public static final String __redex_internal_original_name = "LiteCameraFragment";
    public int A00;
    public int A01;
    public int A02;
    public View A03;
    public C51387OsF A04;
    public boolean A08;
    public boolean A09;
    public R7L A0A;
    public WeakReference A07 = AbstractC93734aB.A1C(null);
    public WeakReference A06 = AbstractC93734aB.A1C(null);
    public WeakReference A05 = AbstractC93734aB.A1C(null);

    public final R7L A00() {
        R7L r7l = this.A0A;
        if (r7l != null) {
            return r7l;
        }
        C24750yX.A0O("cameraController");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C24750yX.A0G(exc, 0);
        InterfaceC55901Rs3 interfaceC55901Rs3 = (InterfaceC55901Rs3) this.A06.get();
        if (interfaceC55901Rs3 != null) {
            interfaceC55901Rs3.Bsl(exc);
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsp() {
        ((InterfaceC56147Rwm) R7L.A02(A00(), InterfaceC56147Rwm.A00)).CwN();
        InterfaceC55901Rs3 interfaceC55901Rs3 = (InterfaceC55901Rs3) this.A06.get();
        if (interfaceC55901Rs3 != null) {
            interfaceC55901Rs3.Bsp();
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
        C24750yX.A0I(str, str2);
        InterfaceC55901Rs3 interfaceC55901Rs3 = (InterfaceC55901Rs3) this.A06.get();
        if (interfaceC55901Rs3 != null) {
            interfaceC55901Rs3.Bst(str, str2);
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
        this.A08 = false;
        this.A09 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae A[PHI: r9
      0x00ae: PHI (r9v1 int) = (r9v0 int), (r9v3 int) binds: [B:8:0x0025, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws IOException {
        Integer numValueOf;
        boolean z;
        int iA02 = C0DX.A02(81136274);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        int i = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
        if (bundle2 != null && bundle2.containsKey("photo_quality")) {
            i = bundle2.getInt("photo_quality");
        }
        if (bundle2 == null) {
            numValueOf = null;
        } else {
            i = bundle2.containsKey("video_quality") ? bundle2.getInt("video_quality") : 921600;
            if (bundle2.containsKey("video_bitrate")) {
                numValueOf = Integer.valueOf(bundle2.getInt("video_bitrate"));
            }
        }
        if (bundle2 != null) {
            z = bundle2.getBoolean("use_camera2");
        }
        this.A0A = AbstractC52935Pvx.A00(requireActivity(), new R2R(this), numValueOf, z);
        R7L.A00(A00()).D6Q(i);
        R7L.A00(A00()).D2n(i);
        A00().A08(921600);
        A00().A0D(false);
        A00();
        R7L.A00(A00()).D2K(true);
        if (bundle2 != null && bundle2.containsKey("initial_camera_facing")) {
            A00().A07(bundle2.getInt("initial_camera_facing"));
        }
        C0DX.A08(-2084034932, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(353358398);
        C24750yX.A0G(layoutInflater, 0);
        R7L r7lA00 = A00();
        layoutInflater.getContext();
        this.A03 = r7lA00.A04();
        Context context = layoutInflater.getContext();
        C24750yX.A0C(context);
        View view = this.A03;
        if (view == null) {
            C24750yX.A0O("cameraView");
            throw C0RU.createAndThrow();
        }
        C51387OsF c51387OsF = new C51387OsF(context);
        c51387OsF.A05 = view;
        Paint paint = new Paint(1);
        c51387OsF.A04 = paint;
        c51387OsF.addView(view);
        AbstractC36437HSs.A1E(paint, PorterDuff.Mode.CLEAR);
        c51387OsF.A00 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040ba2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c51387OsF;
        C0DX.A08(-171581856, iA02);
        return c51387OsF;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1883523376);
        A00().destroy();
        super.onDestroy();
        C0DX.A08(-80440167, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(155202147);
        A00().pause();
        A00().A0B(this);
        super.onPause();
        C0DX.A08(-1192464501, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1197845324);
        super.onResume();
        A00().A0A(this);
        A00().resume();
        C0DX.A08(-1263619329, iA02);
    }
}
