package p000X;

import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.ConditionVariable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluConfigHolder;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluIODescriptor;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.impl.basic.NativeConfigFactory;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.onecamera.components.mediagraph.iglu.nativegraph.IgluFilterNativeGraph;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class R6L implements InterfaceC55910RsC, InterfaceC56156Rwv {
    public QjH A00;
    public final QYK A01;
    public final R69 A02;

    public R6L(QYK qyk) {
        qyk = qyk == null ? QYK.A01 : qyk;
        this.A01 = qyk;
        this.A02 = new R69(qyk);
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        if (!(this instanceof P31)) {
            if (this instanceof P30) {
                P30 p30 = (P30) this;
                if (P30.A05(p30)) {
                    return;
                }
                AbstractC53794QbQ.A01("GlProcessorGraph.init");
                p30.A0W = true;
                RAT rat = p30.A0J;
                QWc qWc = rat.A01;
                if (qWc.A00.compareAndSet(false, true)) {
                    QWc.A00(qWc);
                }
                rat.A00.A01.set(true);
                AbstractC53794QbQ.A00();
                return;
            }
            return;
        }
        C24750yX.A0G(interfaceC55992Rtt, 0);
        C53716QYx c53716QYx = ((P31) this).A03;
        synchronized (c53716QYx) {
            AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-attach]");
            c53716QYx.A05 = interfaceC55992Rtt;
            R68 r68 = c53716QYx.A03;
            r68.AAP(interfaceC55992Rtt);
            if (c53716QYx.A04 == null || c53716QYx.A00 == null) {
                QHD qhd = c53716QYx.A01;
                IgluConfigHolder igluConfigHolderCreate = NativeConfigFactory.create(qhd.A00, qhd.A01);
                C24750yX.A0F(igluConfigHolderCreate);
                IgluFilterNativeGraph igluFilterNativeGraph = new IgluFilterNativeGraph();
                igluFilterNativeGraph.attach(igluConfigHolderCreate);
                c53716QYx.A04 = igluFilterNativeGraph;
                SimpleTextureLoader simpleTextureLoader = c53716QYx.A02;
                simpleTextureLoader.attach(igluConfigHolderCreate);
                FilterManagerImpl filterManagerImpl = FilterManagerImpl.$redex_init_class;
                c53716QYx.A00 = new FilterManagerImpl(simpleTextureLoader, r68, false);
                igluConfigHolderCreate.release();
                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#attach]");
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        if (this instanceof P30) {
            P30 p30 = (P30) this;
            if (P30.A05(p30)) {
                return;
            }
            AbstractC53794QbQ.A01("GlProcessorGraph.detach");
            p30.A0W = false;
            Long l = p30.A0C;
            if (l != null) {
                GLES30.glDeleteSync(l.longValue());
                p30.A0C = null;
            }
            RAT rat = p30.A0J;
            rat.A01.A00.set(false);
            rat.A00.A01.set(false);
            AbstractC53794QbQ.A00();
            return;
        }
        if (this instanceof P31) {
            C53716QYx c53716QYx = ((P31) this).A03;
            synchronized (c53716QYx) {
                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-detach]");
                c53716QYx.A03.AO1();
                c53716QYx.A02.detach();
                FilterManagerImpl filterManagerImpl = c53716QYx.A00;
                if (filterManagerImpl != null) {
                    filterManagerImpl.release();
                }
                c53716QYx.A00 = null;
                IgluFilterNativeGraph igluFilterNativeGraph = c53716QYx.A04;
                if (igluFilterNativeGraph != null) {
                    igluFilterNativeGraph.detach();
                }
                c53716QYx.A04 = null;
                C54444R6c c54444R6c = c53716QYx.A07;
                if (c54444R6c != null) {
                    c54444R6c.AO1();
                }
                c53716QYx.A07 = null;
                C54444R6c c54444R6c2 = c53716QYx.A08;
                if (c54444R6c2 != null) {
                    c54444R6c2.AO1();
                }
                c53716QYx.A08 = null;
                c53716QYx.A05 = null;
                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#detach]");
            }
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public int Adz() {
        return this instanceof P30 ? 1 : 0;
    }

    @Override // p000X.InterfaceC56156Rwv
    public int AjC() {
        return 0;
    }

    @Override // p000X.InterfaceC56156Rwv
    public boolean BRv() {
        if (!(this instanceof P30)) {
            return true;
        }
        List list = ((P30) this).A0L.A03.A00;
        int iA0F = AbstractC50863Ofy.A0F(list);
        for (int i = 0; i < iA0F; i++) {
            InterfaceC22245AiP interfaceC22245AiP = ((R6K) list.get(i)).A03;
            if (interfaceC22245AiP != null && interfaceC22245AiP.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A00 = qjH;
        qjH.A03(this.A02);
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BWx(InterfaceC55993Rtu interfaceC55993Rtu) {
        return BRv();
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BaY() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x01f4 A[Catch: all -> 0x0350, TRY_ENTER, TryCatch #1 {all -> 0x0350, blocks: (B:219:0x0065, B:222:0x0073, B:225:0x0082, B:228:0x00b7, B:230:0x00c7, B:233:0x00cf, B:236:0x00da, B:238:0x00de, B:240:0x00e8, B:251:0x0102, B:252:0x0104, B:254:0x0110, B:256:0x0114, B:258:0x011e, B:259:0x0147, B:289:0x01e8, B:290:0x01e9, B:321:0x02df, B:323:0x02ed, B:345:0x034b, B:324:0x02f7, B:325:0x02fd, B:327:0x0303, B:344:0x0347, B:294:0x01f4, B:295:0x021e, B:319:0x02d6, B:320:0x02d7, B:247:0x00f6, B:248:0x00f9, B:249:0x00fc, B:250:0x00ff, B:343:0x0342), top: B:362:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02ed A[Catch: all -> 0x0350, TryCatch #1 {all -> 0x0350, blocks: (B:219:0x0065, B:222:0x0073, B:225:0x0082, B:228:0x00b7, B:230:0x00c7, B:233:0x00cf, B:236:0x00da, B:238:0x00de, B:240:0x00e8, B:251:0x0102, B:252:0x0104, B:254:0x0110, B:256:0x0114, B:258:0x011e, B:259:0x0147, B:289:0x01e8, B:290:0x01e9, B:321:0x02df, B:323:0x02ed, B:345:0x034b, B:324:0x02f7, B:325:0x02fd, B:327:0x0303, B:344:0x0347, B:294:0x01f4, B:295:0x021e, B:319:0x02d6, B:320:0x02d7, B:247:0x00f6, B:248:0x00f9, B:249:0x00fc, B:250:0x00ff, B:343:0x0342), top: B:362:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02f7 A[Catch: all -> 0x0350, TryCatch #1 {all -> 0x0350, blocks: (B:219:0x0065, B:222:0x0073, B:225:0x0082, B:228:0x00b7, B:230:0x00c7, B:233:0x00cf, B:236:0x00da, B:238:0x00de, B:240:0x00e8, B:251:0x0102, B:252:0x0104, B:254:0x0110, B:256:0x0114, B:258:0x011e, B:259:0x0147, B:289:0x01e8, B:290:0x01e9, B:321:0x02df, B:323:0x02ed, B:345:0x034b, B:324:0x02f7, B:325:0x02fd, B:327:0x0303, B:344:0x0347, B:294:0x01f4, B:295:0x021e, B:319:0x02d6, B:320:0x02d7, B:247:0x00f6, B:248:0x00f9, B:249:0x00fc, B:250:0x00ff, B:343:0x0342), top: B:362:0x0065 }] */
    @Override // p000X.InterfaceC56156Rwv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void Cps(InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        int i;
        Integer num;
        C54444R6c c54444R6c;
        int i2;
        Iterator it;
        FilterManagerImpl filterManagerImpl;
        int i3;
        int i4;
        int i5;
        if (this instanceof P30) {
            P30 p30 = (P30) this;
            C24750yX.A0G(interfaceC55993Rtu, 0);
            if (((C54448R6h) interfaceC55993Rtu).A06.A00.get(AbstractC10760Rg.A0V("input_", 0)) != null) {
                try {
                    AbstractC53794QbQ.A01("GlProcessorGraph.renderInternal");
                    InterfaceC55999Ru2 interfaceC55999Ru2AtE = interfaceC55993Rtu.AtE(0);
                    if (!p30.A0Q || interfaceC55993Rtu.AqG() != 0) {
                        C24750yX.A0F(interfaceC55999Ru2AtE);
                        P30.A00(p30, interfaceC55999Ru2AtE, interfaceC55993Rtu, false);
                    }
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        if (!(this instanceof P31)) {
            try {
                interfaceC55993Rtu.CvN(Cpt(interfaceC55993Rtu.AtE(0), null, interfaceC55993Rtu, l));
                return;
            } catch (Throwable th) {
                C55178Rbr.A00(((C54448R6h) interfaceC55993Rtu).A03, "MediaGraph.render() failed.", th);
                return;
            }
        }
        P31 p31 = (P31) this;
        C24750yX.A0G(interfaceC55993Rtu, 0);
        AbstractC56314S0i.A02("[IgluDynamicMediaGraph#render starts]", new Object[0]);
        try {
            if (p31.A05.A01.A07.isEmpty()) {
                i = 493949175;
            } else {
                List listAqH = interfaceC55993Rtu.AqH();
                if (listAqH.isEmpty()) {
                    i = 1940167992;
                } else {
                    InterfaceC56016RuM interfaceC56016RuM = (InterfaceC56016RuM) listAqH.get(0);
                    C53716QYx c53716QYx = p31.A03;
                    C24750yX.A0F(interfaceC56016RuM);
                    AbstractC50863Ofy.A1Q(AnonymousClass001.A0Z(l, "[IgluFilterRenderer#pre-updateOutput] ", AbstractC50864Ofz.A18(interfaceC56016RuM, 0)));
                    C53554QNu c53554QNuDIf = interfaceC56016RuM.DIf(C53716QYx.A01(c53716QYx), null, l);
                    AbstractC50863Ofy.A1Q(AnonymousClass001.A0Z(l, "[IgluFilterRenderer#updateOutput] ", AnonymousClass001.A0k()));
                    if (c53554QNuDIf == null) {
                        i = 548694726;
                    } else {
                        C0T6.A01("IgluDynamicMediaGraph.render", 2126045821);
                        int i6 = c53554QNuDIf.A01;
                        int i7 = c53554QNuDIf.A00;
                        if (!p31.A07 && i6 > (i5 = p31.A01) && i5 < 720) {
                            i7 = (int) ((i7 / i6) * i5);
                            i6 = i5;
                        }
                        if (i6 <= 0 || i7 <= 0) {
                            i = 39865479;
                        } else {
                            InterfaceC55992Rtt interfaceC55992Rtt = c53716QYx.A05;
                            if (interfaceC55992Rtt == null) {
                                throw AnonymousClass001.A0O();
                            }
                            if ((interfaceC55992Rtt.Akx().A00 & 32) != 0) {
                                int iB3k = interfaceC56016RuM.B3k();
                                num = iB3k != -1 ? iB3k != 6 ? iB3k != 7 ? C0RG.A15 : C0RG.A0B : C0RG.A1O : C0RG.A0C;
                            } else {
                                num = C0RG.A15;
                            }
                            AbstractC50863Ofy.A1Q("[IgluDynamicMediaGraph#pre-render]");
                            if (listAqH.size() != 1) {
                                C53716QYx c53716QYx2 = p31.A03;
                                InterfaceC55982Rti interfaceC55982RtiA00 = p31.A05.A00(interfaceC55993Rtu, num, i6, i7);
                                C53912QiU c53912QiU = p31.A05.A01;
                                C54367R2r c54367R2r = new C54367R2r(c53912QiU, interfaceC55993Rtu);
                                c53912QiU.A02 = c54367R2r;
                                List list = c53912QiU.A06.A00;
                                C24750yX.A0C(list);
                                int i8 = i6;
                                int i9 = i7;
                                c53716QYx2.A02(interfaceC55982RtiA00, c54367R2r, l, list, p31.A00, i8, i9);
                                synchronized (c53716QYx2) {
                                    try {
                                        C24750yX.A0G(num, 3);
                                        IgluFilterNativeGraph igluFilterNativeGraph = c53716QYx2.A04;
                                        if (igluFilterNativeGraph == null) {
                                            throw AnonymousClass001.A0P("Native Graph is null");
                                        }
                                        FilterManagerImpl filterManagerImpl2 = c53716QYx2.A00;
                                        if (filterManagerImpl2 == null) {
                                            throw AnonymousClass001.A0P("Filter Manager is null");
                                        }
                                        IgluIODescriptor igluIODescriptorA00 = C53716QYx.A00(C53716QYx.A01(c53716QYx2), C0RG.A15);
                                        c54444R6c = c53716QYx2.A08;
                                        if (c54444R6c == null) {
                                            c54444R6c = new C54444R6c();
                                            if (c53716QYx2.A06 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (c53716QYx2.A05 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c53716QYx2.A08 = c54444R6c;
                                        }
                                        C51793P2y c51793P2y = c53716QYx2.A09;
                                        c51793P2y.A0A(i6, i7, i8, i9, 0, false, false);
                                        int iA00 = QU2.A00(num);
                                        if (iA00 != QU2.A00(C0RG.A0B)) {
                                            boolean z = iA00 == QU2.A00(C0RG.A1O);
                                            c54444R6c.A00(i6, i7, z);
                                            c54444R6c.A06 = c51793P2y.A09();
                                            c54444R6c.A01 = 0;
                                            c54444R6c.A02 = 0;
                                            if (l != null) {
                                                c54444R6c.A03 = l.longValue();
                                            }
                                            try {
                                                C0T6.A01("nativeSetup", 1121226693);
                                                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-nativeSetup]");
                                                igluFilterNativeGraph.setClearFramebuffer(true);
                                                igluFilterNativeGraph.setInputTexture(igluIODescriptorA00);
                                                igluFilterNativeGraph.setOutputTexture(C53716QYx.A00(c54444R6c, num));
                                                igluFilterNativeGraph.updateFilter(filterManagerImpl2.getFilterWeakPtr());
                                                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeSetup]");
                                                C0T6.A00(1014994565);
                                                try {
                                                    C0T6.A01("nativeRender", 1747465965);
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-nativeRender]");
                                                    igluFilterNativeGraph.render("IgluFilterRenderer");
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeRender]");
                                                    C0T6.A00(1325128393);
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeRender]");
                                                    i2 = 58970637;
                                                    C0T6.A00(i2);
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeSetup]");
                                                i2 = 1410820722;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                interfaceC55993Rtu.CvN(c54444R6c);
                                AbstractC50863Ofy.A1Q("[IgluDynamicMediaGraph#render-multi-output]");
                                QPm qPm = p31.A05;
                                it = qPm.A03.iterator();
                                if (!it.hasNext()) {
                                    it.next();
                                    throw AnonymousClass001.A0R("getKeyframeTrackNames");
                                }
                                Iterator itA0z = C18N.A0z(qPm.A02);
                                while (itA0z.hasNext()) {
                                    C24750yX.A0C(itA0z.next());
                                }
                                i = -59209343;
                            } else {
                                InterfaceC55992Rtt interfaceC55992Rtt2 = c53716QYx.A05;
                                if (interfaceC55992Rtt2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if ((interfaceC55992Rtt2.Akx().A00 & 32) == 0) {
                                    InterfaceC55982Rti interfaceC55982RtiA002 = p31.A05.A00(interfaceC55993Rtu, num, i6, i7);
                                    C53912QiU c53912QiU2 = p31.A05.A01;
                                    C54367R2r c54367R2r2 = new C54367R2r(c53912QiU2, interfaceC55993Rtu);
                                    c53912QiU2.A02 = c54367R2r2;
                                    List list2 = c53912QiU2.A06.A00;
                                    C24750yX.A0C(list2);
                                    c53716QYx.A02(interfaceC55982RtiA002, c54367R2r2, l, list2, p31.A00, i6, i7);
                                    synchronized (c53716QYx) {
                                        try {
                                            C24750yX.A0G(num, 2);
                                            IgluFilterNativeGraph igluFilterNativeGraph2 = c53716QYx.A04;
                                            if (igluFilterNativeGraph2 != null && (filterManagerImpl = c53716QYx.A00) != null) {
                                                IgluIODescriptor igluIODescriptorA002 = C53716QYx.A00(C53716QYx.A01(c53716QYx), C0RG.A15);
                                                try {
                                                    C0T6.A01("nativeSetup", 1276324453);
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-nativeSetup]");
                                                    igluFilterNativeGraph2.setClearFramebuffer(true);
                                                    igluFilterNativeGraph2.setInputTexture(igluIODescriptorA002);
                                                    igluFilterNativeGraph2.updateFilter(filterManagerImpl.getFilterWeakPtr());
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeSetup]");
                                                    C0T6.A00(-924619335);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeSetup]");
                                                    i3 = 933961317;
                                                }
                                                try {
                                                    C0T6.A01("nativeRender", 1476564388);
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-nativeRender]");
                                                    Object objAwo = interfaceC56016RuM.Awo();
                                                    C24750yX.A0C(objAwo);
                                                    synchronized (objAwo) {
                                                        if (interfaceC56016RuM.Bi2() != null) {
                                                            AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeRender]");
                                                            i4 = 1001232074;
                                                        } else {
                                                            GLES20.glViewport(0, 0, i6, i7);
                                                            igluFilterNativeGraph2.useCurrentOutputFramebuffer(QU2.A00(num));
                                                            igluFilterNativeGraph2.render("IgluFilterRenderer");
                                                            interfaceC56016RuM.swapBuffers();
                                                            InterfaceC55992Rtt interfaceC55992Rtt3 = c53716QYx.A05;
                                                            if (interfaceC55992Rtt3 != null) {
                                                                interfaceC55992Rtt3.makeCurrent();
                                                            }
                                                            AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeRender]");
                                                            i4 = -1931690334;
                                                        }
                                                    }
                                                    C0T6.A00(i4);
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    AbstractC50863Ofy.A1Q("[IgluFilterRenderer#nativeRender]");
                                                    i3 = -1266456765;
                                                    C0T6.A00(i3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            throw th7;
                                        }
                                    }
                                    AbstractC50863Ofy.A1Q("[IgluDynamicMediaGraph#render-single-output]");
                                }
                                QPm qPm2 = p31.A05;
                                it = qPm2.A03.iterator();
                                if (!it.hasNext()) {
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            try {
                C0T6.A00(i);
            } catch (Throwable th8) {
            }
        }
        C0T6.A00(i);
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ InterfaceC55999Ru2 Cpt(InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        if (this instanceof P30) {
            P30 p30 = (P30) this;
            AbstractC93754aD.A1K(interfaceC55999Ru2, interfaceC55993Rtu);
            try {
                AbstractC53794QbQ.A01("GlProcessorGraph.render");
                interfaceC55999Ru2 = P30.A00(p30, interfaceC55999Ru2, interfaceC55993Rtu, true);
            } finally {
                try {
                } finally {
                }
            }
        }
        return interfaceC55999Ru2;
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        if (this instanceof P30) {
            P30 p30 = (P30) this;
            if (i == 0) {
                float f = p30.A01;
                p30.A04 = AbstractC36435HSq.A0A(i2, f);
                p30.A03 = AbstractC36435HSq.A0A(i3, f);
                p30.A07 = i4;
                p30.A05 = i5;
                p30.A00 = AbstractC36438HSt.A05(p30.A0H);
                p30.A02 = 0;
                p30.A06 = 0;
                R66 r66 = p30.A0K;
                if (r66 != null) {
                    int i6 = p30.A04;
                    int i7 = p30.A03;
                    C54122Qpj c54122Qpj = r66.A00;
                    if (i6 > 0 && i7 > 0) {
                        int iMax = Math.max(i6, i7);
                        int i8 = (i6 * 600) / iMax;
                        c54122Qpj.A02 = i8;
                        int i9 = (i7 * 600) / iMax;
                        c54122Qpj.A01 = i9;
                        c54122Qpj.A02 = i8 - (i8 % 2);
                        c54122Qpj.A01 = i9 - (i9 % 2);
                    }
                    if (c54122Qpj.A0G) {
                        c54122Qpj.A05.post(c54122Qpj.A0C);
                        if (c54122Qpj.A0E) {
                            ConditionVariable conditionVariable = c54122Qpj.A04;
                            conditionVariable.block();
                            conditionVariable.close();
                        }
                    }
                }
                RAT rat = p30.A0J;
                boolean z2 = p30.A0G;
                AHG ahg = new AHG();
                ahg.A00 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                rat.CjM(ahg);
                rat.CjM(new AHR(p30.A04, p30.A03));
                rat.CjM(new AHQ(z ? C0RG.A00 : C0RG.A01));
                rat.CjM(new AHS(p30.A06 / 90, p30.A02));
                rat.CjM(new AHT(p30.A07, p30.A05, p30.A00));
            }
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DJt(Object obj) {
        if (this instanceof P30) {
            ((InterfaceC55634Rlw) obj).Cjd((P30) this);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        if (!(this instanceof P30)) {
            if (this instanceof P31) {
                C53716QYx c53716QYx = ((P31) this).A03;
                AbstractC56314S0i.A02("[IgluFilterRenderer#pre-release]", new Object[0]);
                c53716QYx.A03.release();
                c53716QYx.A06 = null;
                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#release]");
                return;
            }
            return;
        }
        P30 p30 = (P30) this;
        if (P30.A05(p30)) {
            return;
        }
        AbstractC53794QbQ.A01("GlProcessorGraph.release");
        List list = p30.A0N;
        if (!list.isEmpty()) {
            p30.A0D = AnonymousClass001.A0v(list);
            P30.A03(p30, C17700kr.A00);
        }
        RAT rat = p30.A0J;
        Arrays.fill(rat.A01.A02, false);
        rat.A00.A00.A00();
        rat.A02.clear();
        AbstractC53794QbQ.A00();
    }
}
