package p000X;

import android.content.Context;
import android.view.TextureView;
import com.facebook.onecamera.outputcontrollers.camera.basic.BasicCameraOutputController;

/* renamed from: X.PuF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52836PuF {
    public int A00;
    public Context A01;
    public TextureView A02;
    public ViewOnTouchListenerC54170Qxc A03;
    public C52886Pv8 A04;
    public C51795P3a A05;
    public QQJ A06;
    public C8F9 A07;
    public InterfaceC56101Rvr A08;
    public InterfaceC55913RsF A09;
    public C53689QWx A0A;
    public R7E A0B;
    public String A0C;
    public boolean A0D;

    public int A00() {
        try {
            InterfaceC56169Rx8 interfaceC56169Rx8A01 = this.A04.A01(InterfaceC56165Rx4.A00);
            C24750yX.A0C(interfaceC56169Rx8A01);
            C54043Qmt c54043Qmt = ((BasicCameraOutputController) ((InterfaceC56165Rx4) interfaceC56169Rx8A01)).A00;
            if (c54043Qmt != null) {
                return c54043Qmt.A0O.Ada();
            }
            throw AnonymousClass001.A0T("Camera has been released, cannot get current camera facing");
        } catch (Exception e) {
            C18960nH.A0Q("OneCameraController", e, "getCameraFacing() has encountered an exception");
            return this.A00;
        }
    }

    public void A01() {
        InterfaceC56169Rx8 interfaceC56169Rx8A01 = this.A04.A01(InterfaceC56165Rx4.A00);
        C24750yX.A0C(interfaceC56169Rx8A01);
        C51795P3a c51795P3a = this.A05;
        C54043Qmt c54043Qmt = ((BasicCameraOutputController) ((InterfaceC56165Rx4) interfaceC56169Rx8A01)).A00;
        if (c54043Qmt != null) {
            c54043Qmt.A09(c51795P3a);
        }
    }
}
