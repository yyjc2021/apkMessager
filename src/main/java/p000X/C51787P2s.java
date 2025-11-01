package p000X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterWeakPtr;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluConfigHolder;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluIODescriptor;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.impl.basic.NativeConfigFactory;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection.DetectionFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.onecamera.components.mediagraph.iglu.nativegraph.IgluFilterNativeGraph;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.P2s, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51787P2s extends R6O {
    public static final QPw A09;
    public QHD A00;
    public SimpleTextureLoader A01;
    public InterfaceC55858RrB A02;
    public C53535QNa A03;
    public IgluFilterNativeGraph A04;
    public C54444R6c A05;
    public C54444R6c A06;
    public C51793P2y A07;
    public HashSet A08;

    static {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
        AbstractC36435HSq.A0S(bitmapCreateBitmap).drawColor(-65281);
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A00 = 6408;
        c53901QiH.A05 = bitmapCreateBitmap;
        c53901QiH.A06 = true;
        A09 = new QPw(c53901QiH);
    }

    public static synchronized InterfaceC55999Ru2 A00(InterfaceC55982Rti interfaceC55982Rti, C53437QHg c53437QHg, final C51787P2s c51787P2s, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, final InterfaceC55993Rtu interfaceC55993Rtu, Long l, List list, int i, int i2, boolean z) {
        InterfaceC55999Ru2 interfaceC55999Ru22;
        C53535QNa c53535QNa;
        int i3;
        C54444R6c c54444R6c;
        int i4;
        int iA03;
        int iA032;
        InterfaceC55999Ru2 interfaceC55999Ru23 = interfaceC55999Ru2;
        InterfaceC55982Rti interfaceC55982Rti2 = interfaceC55982Rti;
        int i5 = i;
        synchronized (c51787P2s) {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC55629Rlr) it.next()).DHq(l);
                }
            }
            if (interfaceC55982Rti2 == null) {
                interfaceC55982Rti2 = (InterfaceC55982Rti) interfaceC55993Rtu.AtE(1011);
            }
            QPw texture = interfaceC55999Ru23.getTexture();
            C53554QNu c53554QNuBOC = interfaceC55999Ru23.BOC();
            interfaceC55999Ru22 = interfaceC55999Ru23;
            interfaceC55999Ru22 = interfaceC55999Ru23;
            if (texture != null && c53554QNuBOC != null) {
                if (i == -1 || i2 == -1) {
                    throw AnonymousClass001.A0P("updatePipeline not called");
                }
                if (i == 0 || i2 == 0) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i, i2, "invalid output dimension - width: ", ", height: "));
                }
                interfaceC55999Ru22 = interfaceC55999Ru23;
                if (!z) {
                    c53535QNa = c51787P2s.A03;
                    C51788P2t c51788P2t = c53535QNa.A00;
                    c51788P2t.A0A(c53554QNuBOC.A01, c53554QNuBOC.A00, i, i2, 0, false, false);
                    c53535QNa.A00(c53554QNuBOC, c51788P2t.A09());
                    i3 = i2;
                } else if (interfaceC56016RuM != null) {
                    C53554QNu c53554QNuDId = interfaceC56016RuM.DId(interfaceC55999Ru23);
                    interfaceC55999Ru22 = interfaceC55999Ru23;
                    if (c53554QNuDId != null) {
                        c53535QNa = c51787P2s.A03;
                        c53535QNa.A00(c53554QNuBOC, c53554QNuDId);
                        i5 = c53554QNuDId.A01;
                        i3 = c53554QNuDId.A00;
                    }
                }
                try {
                    c51787P2s.A01();
                    c51787P2s.A08.add(c53437QHg);
                    SimpleTextureLoader simpleTextureLoader = c51787P2s.A01;
                    FilterManagerImpl filterManagerImpl = c53437QHg.A00;
                    if (filterManagerImpl == null) {
                        filterManagerImpl = new FilterManagerImpl(simpleTextureLoader, null, false);
                        c53437QHg.A00 = filterManagerImpl;
                        c53437QHg.A01 = c51787P2s;
                    }
                    AbstractC53794QbQ.A01("filterUpdater");
                    AbstractC53794QbQ.A01("applyFilter");
                    interfaceC55982Rti2.A96(filterManagerImpl);
                    AbstractC53794QbQ.A00();
                    AbstractC53794QbQ.A01("applyUniforms");
                    interfaceC55982Rti2.A9L(filterManagerImpl);
                    AbstractC53794QbQ.A00();
                    AbstractC53794QbQ.A01("applyModelTextures");
                    interfaceC55982Rti2.A9B(filterManagerImpl, new InterfaceC55858RrB() { // from class: X.R2q
                        @Override // p000X.InterfaceC55858RrB
                        public final QPw BIh(Long l2, String str) {
                            QPw qPwBIh;
                            C51787P2s c51787P2s2 = this.A00;
                            C54448R6h c54448R6h = (C54448R6h) interfaceC55993Rtu;
                            if (c54448R6h.A06.A00.get(str) != null) {
                                return c54448R6h.A06.A00(str).A00(null).getTexture();
                            }
                            InterfaceC55858RrB interfaceC55858RrB = c51787P2s2.A02;
                            if (interfaceC55858RrB != null && (qPwBIh = interfaceC55858RrB.BIh(l2, str)) != null) {
                                return qPwBIh;
                            }
                            if ("dual".equals(str)) {
                                return null;
                            }
                            C18960nH.A0E("IgluFilterMediaGraphRenderer", AbstractC10760Rg.A0Z(str, " textureKey maps to null texture"));
                            return C51787P2s.A09;
                        }

                        @Override // p000X.InterfaceC55858RrB
                        public /* synthetic */ QPw BIi(Long l2, Long l3, String str) {
                            return l3 != null ? BIh(l3, str) : BIh(l2, str);
                        }

                        @Override // p000X.InterfaceC55858RrB
                        public /* synthetic */ void CqF(String str) {
                        }
                    }, l);
                    AbstractC53794QbQ.A00();
                    AbstractC53794QbQ.A01("applyTransform");
                    interfaceC55982Rti2.A9J(filterManagerImpl, c53535QNa.A02, c53535QNa.A01);
                    AbstractC53794QbQ.A00();
                    AbstractC53794QbQ.A00();
                    c51787P2s.A01();
                    IgluFilterNativeGraph igluFilterNativeGraph = c51787P2s.A04;
                    C06D.A02(igluFilterNativeGraph);
                    igluFilterNativeGraph.updateFilter(filterManagerImpl.getFilterWeakPtr());
                    C52937Pvz c52937Pvz = IgluIODescriptor.Companion;
                    int i6 = texture.A00;
                    int i7 = texture.A01;
                    C52664PrG c52664PrG = texture.A02;
                    int i8 = c52664PrG.A03;
                    int i9 = c52664PrG.A01;
                    int iA00 = QU3.A00(i7 != 36197 ? C0RG.A00 : C0RG.A01);
                    Integer num = C0RG.A15;
                    int iA002 = QU2.A00(num);
                    IgluIODescriptor igluIODescriptor = new IgluIODescriptor();
                    igluIODescriptor.mHybridData = IgluIODescriptor.initHybrid(i6, i7, i8, i9, iA00, iA002);
                    igluFilterNativeGraph.setInputTexture(igluIODescriptor);
                    igluFilterNativeGraph.setClearFramebuffer(true);
                    if (interfaceC56016RuM != null) {
                        interfaceC56016RuM.B3k();
                    }
                    int iA003 = QU2.A00(C0RG.A06);
                    interfaceC55999Ru22 = interfaceC55999Ru23;
                    if (!z) {
                        C51793P2y c51793P2y = c51787P2s.A07;
                        c51793P2y.A0A(i, i2, i, i2, 0, false, false);
                        C54444R6c c54444R6c2 = c51787P2s.A05;
                        if (c54444R6c2 == null) {
                            c51787P2s.A05 = new C54444R6c();
                            AnonymousClass066.A00(((R6O) c51787P2s).A01);
                            AnonymousClass066.A00(((R6O) c51787P2s).A00);
                            c54444R6c = c51787P2s.A05;
                        } else {
                            QPw qPw = c54444R6c2.A05;
                            AnonymousClass066.A00(qPw);
                            if (qPw != null && qPw.A00 == i6) {
                                if (c51787P2s.A06 == null) {
                                    c51787P2s.A06 = new C54444R6c();
                                    AnonymousClass066.A00(((R6O) c51787P2s).A01);
                                    AnonymousClass066.A00(((R6O) c51787P2s).A00);
                                }
                                C54444R6c c54444R6c3 = c51787P2s.A05;
                                c51787P2s.A05 = c51787P2s.A06;
                                c51787P2s.A06 = c54444R6c3;
                            }
                            c54444R6c = c51787P2s.A05;
                        }
                        InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51787P2s).A00;
                        AnonymousClass066.A00(interfaceC55992Rtt);
                        boolean z2 = (interfaceC55992Rtt.Akx().A00 & 32) != 0 && (iA003 == QU2.A00(C0RG.A0B) || iA003 == QU2.A00(C0RG.A1O));
                        c54444R6c.A00(i, i2, z2);
                        QPw qPw2 = c54444R6c.A05;
                        AnonymousClass066.A00(qPw2);
                        int i10 = qPw2.A00;
                        int i11 = qPw2.A01;
                        C52664PrG c52664PrG2 = qPw2.A02;
                        int i12 = c52664PrG2.A03;
                        int i13 = c52664PrG2.A01;
                        int iA004 = z2 ? iA003 : QU2.A00(num);
                        IgluIODescriptor igluIODescriptor2 = new IgluIODescriptor();
                        igluIODescriptor2.mHybridData = IgluIODescriptor.initHybrid(i10, i11, i12, i13, 0, iA004);
                        igluFilterNativeGraph.setOutputTexture(igluIODescriptor2);
                        AbstractC53794QbQ.A01("nativeRender");
                        igluFilterNativeGraph.render("IgluFilterMediaGraphRenderer");
                        AbstractC53794QbQ.A00();
                        c54444R6c.A01(interfaceC55999Ru23);
                        c54444R6c.A06 = c51793P2y.A09();
                        c54444R6c.A01 = 0;
                        c54444R6c.A02 = 0;
                        if (z2) {
                            if (iA003 == QU2.A00(C0RG.A0B)) {
                                i4 = 7;
                            } else if (iA003 == QU2.A00(C0RG.A1O)) {
                                i4 = 6;
                            } else {
                                i4 = 0;
                                if (iA003 == QU2.A00(C0RG.A0C)) {
                                    i4 = -1;
                                }
                            }
                            c54444R6c.A00 = i4;
                        }
                        AbstractC53794QbQ.A01("updateDetectors");
                        GLES20.glBindFramebuffer(36160, 0);
                        A02(filterManagerImpl, interfaceC55982Rti2);
                        AbstractC53794QbQ.A00();
                        interfaceC55999Ru22 = c54444R6c;
                    } else if (interfaceC56016RuM != null) {
                        synchronized (interfaceC56016RuM.Awo()) {
                            try {
                                if (interfaceC56016RuM.Bi2() != null) {
                                    interfaceC55999Ru22 = interfaceC55999Ru23;
                                } else {
                                    if (i5 <= 0 || i3 <= 0 || (i5 == i && i3 == i2)) {
                                        GLES20.glViewport(0, 0, i, i2);
                                    } else {
                                        float f = i / i2;
                                        float f2 = i5;
                                        float f3 = i3;
                                        if (f < f2 / f3) {
                                            iA032 = AbstractC50863Ofy.A03(f2 - (f3 * f), 2.0f);
                                            iA03 = 0;
                                        } else {
                                            iA03 = AbstractC50863Ofy.A03(f3 - (f2 / f), 2.0f);
                                            iA032 = 0;
                                        }
                                        GLES20.glViewport(iA032, iA03, i5 - (iA032 * 2), i3 - (iA03 * 2));
                                    }
                                    igluFilterNativeGraph.useCurrentOutputFramebuffer(iA003);
                                    AbstractC53794QbQ.A01("nativeRender");
                                    igluFilterNativeGraph.render("IgluFilterMediaGraphRenderer");
                                    AbstractC53794QbQ.A00();
                                    interfaceC56016RuM.swapBuffers();
                                    InterfaceC55992Rtt interfaceC55992Rtt2 = ((R6O) c51787P2s).A00;
                                    AnonymousClass066.A00(interfaceC55992Rtt2);
                                    interfaceC55992Rtt2.makeCurrent();
                                    A02(filterManagerImpl, interfaceC55982Rti2);
                                    interfaceC55999Ru22 = interfaceC55999Ru23;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return interfaceC55999Ru22;
    }

    private synchronized void A01() {
        if (this.A04 == null) {
            QHD qhd = this.A00;
            IgluConfigHolder igluConfigHolderCreate = NativeConfigFactory.create(qhd.A00, qhd.A01);
            C24750yX.A0F(igluConfigHolderCreate);
            IgluFilterNativeGraph igluFilterNativeGraph = new IgluFilterNativeGraph();
            this.A04 = igluFilterNativeGraph;
            igluFilterNativeGraph.attach(igluConfigHolderCreate);
            SimpleTextureLoader simpleTextureLoader = this.A01;
            if (simpleTextureLoader != null) {
                simpleTextureLoader.attach(igluConfigHolderCreate);
            }
            igluConfigHolderCreate.release();
        }
    }

    public static final void A02(FilterManagerImpl filterManagerImpl, InterfaceC55982Rti interfaceC55982Rti) {
        DetectionFilterModel detectionFilterModel;
        FilterWeakPtr filterWeakPtr;
        Integer numA0s = AbstractC22354AkF.A0s();
        List listA1H = AbstractC16250gj.A1H(numA0s, 27);
        List listA1H2 = AbstractC16250gj.A1H(numA0s, AbstractC165607oQ.A11());
        Iterator it = listA1H.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            Iterator it2 = listA1H2.iterator();
            while (it2.hasNext()) {
                int iA082 = C18P.A08(it2);
                if (interfaceC55982Rti instanceof C54363R2n) {
                    FilterChain filterChain = ((C54363R2n) interfaceC55982Rti).A01;
                    C24750yX.A0K(filterChain, "null cannot be cast to non-null type com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain");
                    FilterGroup filterGroup = (FilterGroup) ((FilterModel) filterChain.A04.get(iA08));
                    if (filterGroup != null && (detectionFilterModel = (DetectionFilterModel) ((FilterModel) filterGroup.A00.get(iA082))) != null && (filterWeakPtr = filterManagerImpl.getSubFilterManager(iA08).getSubFilterManager(iA082).getFilterWeakPtr()) != null) {
                        detectionFilterModel.updateFrameCount(filterWeakPtr);
                    }
                }
            }
        }
    }
}
