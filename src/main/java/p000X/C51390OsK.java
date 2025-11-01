package p000X;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OsK, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51390OsK extends FrameLayout implements InterfaceC55848Rqw, InterfaceC55703Rn4 {
    public TextView A00;
    public AlphaMaskTextureViewRenderer A01;
    public Function0 A02;

    @Override // p000X.InterfaceC55848Rqw
    public void C67() {
        this.A01.C67();
    }

    @Override // p000X.InterfaceC55703Rn4
    public void C6r(RSVideoFrame rSVideoFrame) {
        C24750yX.A0G(rSVideoFrame, 0);
        this.A01.C6r(rSVideoFrame);
    }

    @Override // p000X.InterfaceC55848Rqw
    public void C72(int i, int i2, int i3) {
        this.A01.C72(i, i2, i3);
    }
}
