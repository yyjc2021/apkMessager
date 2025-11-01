package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.messaging.montage.model.art.CompositionInfo;

/* loaded from: classes8.dex */
public final class KDE implements InterfaceC44447Kwp {
    public Context A00;
    public Resources A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C40632JMa A04;
    public EditorToolsIcon A05;
    public EditorToolsIcon A06;
    public EditorToolsIcon A07;
    public EditorToolsIcon A08;
    public EditorToolsIcon A09;
    public EditorToolsIcon A0A;
    public boolean A0B;

    @Override // p000X.InterfaceC44447Kwp
    public void BSC() {
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView;
        C43961wV c43961wV;
        C40632JMa c40632JMa = this.A04;
        if (c40632JMa != null) {
            C42349K4c c42349K4cA01 = C41842JqN.A01(c40632JMa.A00);
            InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(c42349K4cA01.A1L);
            if (interfaceC44619KzdA00 == null || !interfaceC44619KzdA00.BVv()) {
                J7F j7f = c42349K4cA01.A15;
                if (j7f != null && (colorAdjustmentGLSurfaceView = j7f.A01) != null) {
                    colorAdjustmentGLSurfaceView.queueEvent(new RunnableC43004KUe(AbstractC36439HSu.A0I(colorAdjustmentGLSurfaceView), colorAdjustmentGLSurfaceView));
                }
            } else {
                CompositionInfo compositionInfoA0S = c42349K4cA01.A11.A0S();
                if (compositionInfoA0S != null) {
                    interfaceC44619KzdA00.A91(compositionInfoA0S.A01, compositionInfoA0S.A02, compositionInfoA0S.A03, compositionInfoA0S.A04);
                }
                J7F j7f2 = c42349K4cA01.A15;
                if (j7f2 != null && (c43961wV = j7f2.A02) != null) {
                    c43961wV.A03();
                }
            }
        }
        this.A05.A0F();
        this.A06.A0F();
        this.A08.A0F();
        this.A0A.A0F();
    }

    @Override // p000X.InterfaceC44447Kwp
    public void D9M() {
        EditorToolsIcon editorToolsIcon = this.A05;
        editorToolsIcon.A0G();
        this.A06.A0G();
        this.A08.A0G();
        this.A0A.A0G();
        editorToolsIcon.callOnClick();
        if (!this.A0B && AbstractC36435HSq.A0I(this.A01) != 2) {
            this.A07.A0H();
            this.A05.A0H();
            this.A06.A0H();
            this.A08.A0H();
            this.A0A.A0H();
            ((C470925g) this.A03.get()).A01("editor_tools_color_adjustment_sub_text_timeout", 2500L);
            this.A0B = true;
        }
        EditorToolsIcon editorToolsIcon2 = this.A09;
        if (editorToolsIcon2 != null) {
            editorToolsIcon2.setSelected(false);
            this.A09.A0J(-1);
        }
        editorToolsIcon.A0J(-16777216);
        editorToolsIcon.setSelected(true);
        this.A09 = editorToolsIcon;
    }
}
