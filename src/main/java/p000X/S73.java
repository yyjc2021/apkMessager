package p000X;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class S73 extends AbstractC56408S5c implements UCW {
    public RenderNode A00;
    public final TNH A01;
    public final AndroidEdgeEffectOverscrollEffect A02;

    public S73(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, TNH tnh, U6A u6a) {
        this.A02 = androidEdgeEffectOverscrollEffect;
        this.A01 = tnh;
        A0F(u6a);
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0294  */
    @Override // p000X.UCW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APU(UCD ucd) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        RenderNode renderNode;
        int width;
        int height;
        boolean zDraw;
        float f;
        float f2;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.A02;
        androidEdgeEffectOverscrollEffect.A06(ucd.BEG());
        UBM ubmAkY = ucd.AkY();
        C58666Tad c58666Tad = (C58666Tad) ubmAkY;
        C58667Tae c58667Tae = c58666Tad.A02;
        Canvas canvasA00 = AbstractC58481TIl.A00(c58667Tae.A02.A01);
        MutableState mutableState = androidEdgeEffectOverscrollEffect.A05;
        mutableState.getValue();
        if (!TMv.A01(ucd.BEG())) {
            if (canvasA00.isHardwareAccelerated()) {
                float fDFA = ucd.DFA(30.0f);
                TNH tnh = this.A01;
                EdgeEffect edgeEffect3 = tnh.A09;
                if ((edgeEffect3 == null || !AbstractC56225RyY.A1O(edgeEffect3)) && !TNH.A01(tnh.A0A) && ((edgeEffect = tnh.A03) == null || !AbstractC56225RyY.A1O(edgeEffect))) {
                    boolean z = TNH.A01(tnh.A04);
                    EdgeEffect edgeEffect4 = tnh.A05;
                    if ((edgeEffect4 == null || !AbstractC56225RyY.A1O(edgeEffect4)) && !TNH.A01(tnh.A06) && ((edgeEffect2 = tnh.A07) == null || !AbstractC56225RyY.A1O(edgeEffect2))) {
                        boolean z2 = TNH.A01(tnh.A08);
                        if (z) {
                            renderNode = this.A00;
                            if (renderNode == null) {
                                renderNode = new RenderNode("AndroidEdgeEffectOverscrollEffect");
                                this.A00 = renderNode;
                            }
                            width = canvasA00.getWidth();
                            if (!z2) {
                                width += C09670Ly.A01(fDFA) * 2;
                            }
                            height = canvasA00.getHeight();
                        } else if (z2) {
                            renderNode = this.A00;
                            if (renderNode == null) {
                                renderNode = new RenderNode("AndroidEdgeEffectOverscrollEffect");
                                this.A00 = renderNode;
                            }
                            width = canvasA00.getWidth();
                            height = canvasA00.getHeight() + (C09670Ly.A01(fDFA) * 2);
                        }
                        renderNode.setPosition(0, 0, width, height);
                        RenderNode renderNode2 = this.A00;
                        if (renderNode2 == null) {
                            renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
                            this.A00 = renderNode2;
                        }
                        RecordingCanvas recordingCanvasBeginRecording = renderNode2.beginRecording();
                        if (TNH.A01(tnh.A06)) {
                            EdgeEffect edgeEffectA00 = tnh.A06;
                            if (edgeEffectA00 == null) {
                                edgeEffectA00 = TNH.A00(tnh, EnumC56735STs.A02);
                                tnh.A06 = edgeEffectA00;
                            }
                            RecordingCanvas recordingCanvas = recordingCanvasBeginRecording;
                            int iSave = recordingCanvas.save();
                            recordingCanvas.rotate(90.0f);
                            edgeEffectA00.draw(recordingCanvas);
                            recordingCanvas.restoreToCount(iSave);
                            edgeEffectA00.finish();
                        }
                        EdgeEffect edgeEffect5 = tnh.A05;
                        if (edgeEffect5 == null || !AbstractC56225RyY.A1O(edgeEffect5)) {
                            zDraw = false;
                        } else {
                            EdgeEffect edgeEffectA03 = tnh.A03();
                            RecordingCanvas recordingCanvas2 = recordingCanvasBeginRecording;
                            int iSave2 = recordingCanvas2.save();
                            recordingCanvas2.rotate(270.0f);
                            zDraw = edgeEffectA03.draw(recordingCanvas2);
                            recordingCanvas2.restoreToCount(iSave2);
                            if (TNH.A01(tnh.A05)) {
                                float fA04 = AbstractC56224RyX.A04(androidEdgeEffectOverscrollEffect.A05(), KeyPairVersion.UINT32MAX);
                                EdgeEffect edgeEffectA002 = tnh.A06;
                                if (edgeEffectA002 == null) {
                                    edgeEffectA002 = TNH.A00(tnh, EnumC56735STs.A02);
                                    tnh.A06 = edgeEffectA002;
                                }
                                TV2.A01(edgeEffectA002, TV2.A00(edgeEffectA03), 1.0f - fA04);
                            }
                        }
                        if (TNH.A01(tnh.A0A)) {
                            EdgeEffect edgeEffectA003 = tnh.A0A;
                            if (edgeEffectA003 == null) {
                                edgeEffectA003 = TNH.A00(tnh, EnumC56735STs.A03);
                                tnh.A0A = edgeEffectA003;
                            }
                            RecordingCanvas recordingCanvas3 = recordingCanvasBeginRecording;
                            int iSave3 = recordingCanvas3.save();
                            recordingCanvas3.rotate(180.0f);
                            edgeEffectA003.draw(recordingCanvas3);
                            recordingCanvas3.restoreToCount(iSave3);
                            edgeEffectA003.finish();
                        }
                        EdgeEffect edgeEffect6 = tnh.A09;
                        if (edgeEffect6 != null && AbstractC56225RyY.A1O(edgeEffect6)) {
                            EdgeEffect edgeEffectA05 = tnh.A05();
                            if (!edgeEffectA05.draw(recordingCanvasBeginRecording)) {
                                zDraw = zDraw;
                                if (TNH.A01(tnh.A09)) {
                                    float fA01 = AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A05());
                                    EdgeEffect edgeEffectA004 = tnh.A0A;
                                    if (edgeEffectA004 == null) {
                                        edgeEffectA004 = TNH.A00(tnh, EnumC56735STs.A03);
                                        tnh.A0A = edgeEffectA004;
                                    }
                                    TV2.A01(edgeEffectA004, TV2.A00(edgeEffectA05), fA01);
                                }
                            }
                        }
                        if (TNH.A01(tnh.A08)) {
                            EdgeEffect edgeEffectA005 = tnh.A08;
                            if (edgeEffectA005 == null) {
                                edgeEffectA005 = TNH.A00(tnh, EnumC56735STs.A02);
                                tnh.A08 = edgeEffectA005;
                            }
                            RecordingCanvas recordingCanvas4 = recordingCanvasBeginRecording;
                            int iSave4 = recordingCanvas4.save();
                            recordingCanvas4.rotate(270.0f);
                            edgeEffectA005.draw(recordingCanvas4);
                            recordingCanvas4.restoreToCount(iSave4);
                            edgeEffectA005.finish();
                        }
                        EdgeEffect edgeEffect7 = tnh.A07;
                        if (edgeEffect7 != null && AbstractC56225RyY.A1O(edgeEffect7)) {
                            EdgeEffect edgeEffectA04 = tnh.A04();
                            RecordingCanvas recordingCanvas5 = recordingCanvasBeginRecording;
                            int iSave5 = recordingCanvas5.save();
                            recordingCanvas5.rotate(90.0f);
                            boolean zDraw2 = edgeEffectA04.draw(recordingCanvas5);
                            recordingCanvas5.restoreToCount(iSave5);
                            if (!zDraw2) {
                                zDraw = zDraw;
                                if (TNH.A01(tnh.A07)) {
                                    float fA03 = AbstractC56224RyX.A03(androidEdgeEffectOverscrollEffect.A05());
                                    EdgeEffect edgeEffectA006 = tnh.A08;
                                    if (edgeEffectA006 == null) {
                                        edgeEffectA006 = TNH.A00(tnh, EnumC56735STs.A02);
                                        tnh.A08 = edgeEffectA006;
                                    }
                                    TV2.A01(edgeEffectA006, TV2.A00(edgeEffectA04), fA03);
                                }
                            }
                        }
                        if (TNH.A01(tnh.A04)) {
                            EdgeEffect edgeEffectA007 = tnh.A04;
                            if (edgeEffectA007 == null) {
                                edgeEffectA007 = TNH.A00(tnh, EnumC56735STs.A03);
                                tnh.A04 = edgeEffectA007;
                            }
                            edgeEffectA007.draw(recordingCanvasBeginRecording);
                            edgeEffectA007.finish();
                        }
                        EdgeEffect edgeEffect8 = tnh.A03;
                        if (edgeEffect8 != null && AbstractC56225RyY.A1O(edgeEffect8)) {
                            EdgeEffect edgeEffectA02 = tnh.A02();
                            RecordingCanvas recordingCanvas6 = recordingCanvasBeginRecording;
                            int iSave6 = recordingCanvas6.save();
                            recordingCanvas6.rotate(180.0f);
                            boolean zDraw3 = edgeEffectA02.draw(recordingCanvas6);
                            recordingCanvas6.restoreToCount(iSave6);
                            if (!zDraw3) {
                                boolean z3 = zDraw;
                                if (TNH.A01(tnh.A03)) {
                                    float fA012 = AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A05());
                                    EdgeEffect edgeEffectA008 = tnh.A04;
                                    if (edgeEffectA008 == null) {
                                        edgeEffectA008 = TNH.A00(tnh, EnumC56735STs.A03);
                                        tnh.A04 = edgeEffectA008;
                                    }
                                    TV2.A01(edgeEffectA008, TV2.A00(edgeEffectA02), 1.0f - fA012);
                                }
                                zDraw = z3;
                            }
                        }
                        if (zDraw) {
                            mutableState.D60(C0Es.A00);
                        }
                        float f3 = fDFA;
                        if (z2) {
                            f3 = 0.0f;
                        }
                        if (z) {
                            fDFA = 0.0f;
                        }
                        EnumC56738STv enumC56738STvAvp = ucd.Avp();
                        C58649TaM c58649TaM = new C58649TaM();
                        c58649TaM.A00 = recordingCanvasBeginRecording;
                        long jBEG = ucd.BEG();
                        C58450TGl c58450TGl = c58667Tae.A02;
                        InterfaceC60178UCi interfaceC60178UCi = c58450TGl.A02;
                        EnumC56738STv enumC56738STv = c58450TGl.A03;
                        UB7 ub7 = c58450TGl.A01;
                        long j = c58450TGl.A00;
                        GraphicsLayer graphicsLayer = c58666Tad.A00;
                        ubmAkY.CyP(ucd);
                        UBM.A00(c58649TaM, ubmAkY, enumC56738STvAvp, jBEG);
                        c58666Tad.A00 = null;
                        c58649TaM.CtZ();
                        try {
                            U9D u9d = c58666Tad.A01;
                            u9d.DFr(f3, fDFA);
                            try {
                                ucd.APe();
                                c58649TaM.CsS();
                                ubmAkY.CyP(interfaceC60178UCi);
                                UBM.A00(ub7, ubmAkY, enumC56738STv, j);
                                c58666Tad.A00 = graphicsLayer;
                                RenderNode renderNode3 = this.A00;
                                if (renderNode3 == null) {
                                    renderNode3 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
                                    this.A00 = renderNode3;
                                }
                                renderNode3.endRecording();
                                int iSave7 = canvasA00.save();
                                canvasA00.translate(f, f2);
                                RenderNode renderNode4 = this.A00;
                                if (renderNode4 == null) {
                                    renderNode4 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
                                    this.A00 = renderNode4;
                                }
                                canvasA00.drawRenderNode(renderNode4);
                                canvasA00.restoreToCount(iSave7);
                                return;
                            } finally {
                                u9d.DFr(-f3, -fDFA);
                            }
                        } catch (Throwable th) {
                            c58649TaM.CsS();
                            ubmAkY.CyP(interfaceC60178UCi);
                            UBM.A00(ub7, ubmAkY, enumC56738STv, j);
                            c58666Tad.A00 = graphicsLayer;
                            throw th;
                        }
                    }
                }
            } else {
                TNH tnh2 = this.A01;
                EdgeEffect edgeEffect9 = tnh2.A09;
                if (edgeEffect9 != null) {
                    edgeEffect9.finish();
                }
                EdgeEffect edgeEffect10 = tnh2.A03;
                if (edgeEffect10 != null) {
                    edgeEffect10.finish();
                }
                EdgeEffect edgeEffect11 = tnh2.A05;
                if (edgeEffect11 != null) {
                    edgeEffect11.finish();
                }
                EdgeEffect edgeEffect12 = tnh2.A07;
                if (edgeEffect12 != null) {
                    edgeEffect12.finish();
                }
                EdgeEffect edgeEffect13 = tnh2.A0A;
                if (edgeEffect13 != null) {
                    edgeEffect13.finish();
                }
                EdgeEffect edgeEffect14 = tnh2.A04;
                if (edgeEffect14 != null) {
                    edgeEffect14.finish();
                }
                EdgeEffect edgeEffect15 = tnh2.A06;
                if (edgeEffect15 != null) {
                    edgeEffect15.finish();
                }
                EdgeEffect edgeEffect16 = tnh2.A08;
                if (edgeEffect16 != null) {
                    edgeEffect16.finish();
                }
            }
        }
        ucd.APe();
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }
}
