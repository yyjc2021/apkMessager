package p000X;

import android.graphics.Bitmap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluIODescriptor;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.onecamera.components.mediagraph.iglu.nativegraph.IgluFilterNativeGraph;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QYx */
/* loaded from: classes10.dex */
public final class C53716QYx {
    public FilterManagerImpl A00;
    public QHD A01;
    public SimpleTextureLoader A02;
    public R68 A03;
    public IgluFilterNativeGraph A04;
    public InterfaceC55992Rtt A05;
    public QjH A06;
    public C54444R6c A07;
    public C54444R6c A08;
    public C51793P2y A09;

    public static final IgluIODescriptor A00(InterfaceC55999Ru2 interfaceC55999Ru2, Integer num) {
        QPw texture = interfaceC55999Ru2.getTexture();
        if (texture == null) {
            throw AnonymousClass001.A0O();
        }
        C52937Pvz c52937Pvz = IgluIODescriptor.Companion;
        int i = texture.A00;
        int i2 = texture.A01;
        C52664PrG c52664PrG = texture.A02;
        int i3 = c52664PrG.A03;
        int i4 = c52664PrG.A01;
        int iA00 = QU3.A00(i2 == 36197 ? C0RG.A01 : C0RG.A00);
        int iA002 = QU2.A00(num);
        IgluIODescriptor igluIODescriptor = new IgluIODescriptor();
        igluIODescriptor.mHybridData = IgluIODescriptor.initHybrid(i, i2, i3, i4, iA00, iA002);
        return igluIODescriptor;
    }

    public static final C54444R6c A01(C53716QYx c53716QYx) {
        C54444R6c c54444R6c = c53716QYx.A07;
        if (c54444R6c != null) {
            return c54444R6c;
        }
        C51788P2t c51788P2t = new C51788P2t();
        c51788P2t.A0A(8, 8, 8, 8, 0, false, false);
        C54444R6c c54444R6c2 = new C54444R6c();
        c54444R6c2.A06 = c51788P2t.A09();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
        AbstractC36435HSq.A0S(bitmapCreateBitmap).drawColor(0);
        c54444R6c2.A04 = bitmapCreateBitmap;
        c54444R6c2.A00(8, 8, c54444R6c2.A07);
        c53716QYx.A07 = c54444R6c2;
        return c54444R6c2;
    }

    public final synchronized void A02(InterfaceC55982Rti interfaceC55982Rti, InterfaceC55858RrB interfaceC55858RrB, Long l, List list, float f, int i, int i2) {
        int i3;
        C24750yX.A0G(interfaceC55982Rti, 0);
        FilterManagerImpl filterManagerImpl = this.A00;
        if (filterManagerImpl != null) {
            AbstractC50863Ofy.A1Q("[IgluFilterRenderer#pre-updateFilter]");
            try {
                C0T6.A01("filterUpdater", -525524897);
                try {
                    C0T6.A01("applyTimeBasedCoordinator", 765752659);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC55629Rlr) it.next()).DHq(l);
                    }
                    C0T6.A00(-1076421417);
                    try {
                        C0T6.A01("applyFilter", -28620995);
                        interfaceC55982Rti.A96(filterManagerImpl);
                        C0T6.A00(-1549890247);
                        try {
                            C0T6.A01("applyModelTextures", 834428813);
                            interfaceC55982Rti.A9B(filterManagerImpl, interfaceC55858RrB, l);
                            C0T6.A00(-747123047);
                            try {
                                C0T6.A01("applyTransform", 1391924364);
                                interfaceC55982Rti.A9K(filterManagerImpl, f, i, i2);
                                C0T6.A00(2061060353);
                            } catch (Throwable th) {
                                th = th;
                                i3 = 1477055134;
                            }
                        } catch (Exception e) {
                            C0T6.A00(-1977751564);
                            throw C18N.A0r("Failed to update filter", e);
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = -1970660664;
                        }
                        try {
                            C0T6.A01("applyUniforms", -348632383);
                            interfaceC55982Rti.A9L(filterManagerImpl);
                            C0T6.A00(696803925);
                            AbstractC50863Ofy.A1Q("[IgluFilterRenderer#updateFilter]");
                            C0T6.A00(-818399156);
                        } catch (Throwable th3) {
                            th = th3;
                            i3 = 1860539723;
                            C0T6.A00(i3);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i3 = 1924845042;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i3 = -1132890627;
                }
            } catch (Throwable th6) {
                AbstractC50863Ofy.A1Q("[IgluFilterRenderer#updateFilter]");
                C0T6.A00(-377209957);
                throw th6;
            }
        }
    }
}
