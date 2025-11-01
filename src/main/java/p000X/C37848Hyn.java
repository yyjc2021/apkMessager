package p000X;

import android.graphics.ColorSpace;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Hyn */
/* loaded from: classes8.dex */
public final class C37848Hyn extends C4JS {

    /* renamed from: $t */
    public final int f2230$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C37848Hyn(int i) {
        this.f2230$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x01a4  */
    @Override // p000X.C4JS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C4AG c4ag) {
        JMQ jmq;
        boolean z;
        String str;
        List<C2D2> list;
        String str2;
        InterfaceC90584Kp interfaceC90584Kp;
        Map mapAnh;
        switch (this.f2230$t) {
            case 0:
                if (AbstractC36438HSt.A1Y(c4ag)) {
                    C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
                    if (c2d2A0p != null && !(c2d2A0p.A09() instanceof C2D5)) {
                        c2d2A0p.close();
                        return;
                    } else {
                        C41582Jjy c41582Jjy = (C41582Jjy) this.A02;
                        ((LAU) new LWU(2, this.A00, this, c41582Jjy, this.A01)).A00.executeOnExecutor(C273418w.A0E(c41582Jjy.A00), c2d2A0p);
                        return;
                    }
                }
                return;
            case 1:
                C24750yX.A0G(c4ag, 0);
                if (c4ag.BAr() != null) {
                    C2D2 c2d2A0p2 = AbstractC36435HSq.A0p(c4ag);
                    if ((c2d2A0p2 != null ? c2d2A0p2.A09() : null) instanceof C2D5) {
                        if (C24750yX.areEqual(((C2CD) this.A01).A05, ((NjH) this.A02).A01)) {
                            C2D2 c2d2A0p3 = AbstractC36435HSq.A0p(c4ag);
                            C4LQ c4lq = c2d2A0p3 != null ? (C4LQ) c2d2A0p3.A09() : null;
                            C24750yX.A0K(c4lq, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                            C2D5 c2d5 = (C2D5) c4lq;
                            Map map = ((AbstractC29761Kr) c4ag).A04;
                            if (map != null) {
                                InterfaceC44508Kxq interfaceC44508Kxq = (InterfaceC44508Kxq) this.A00;
                                Object obj = map.get("image_color_space");
                                if (obj != null && (obj instanceof ColorSpace)) {
                                    interfaceC44508Kxq.Brs((ColorSpace) obj);
                                }
                            }
                            InterfaceC44508Kxq interfaceC44508Kxq2 = (InterfaceC44508Kxq) this.A00;
                            C2D2 c2d2A00 = c2d5.A00();
                            if (c2d2A00 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            interfaceC44508Kxq2.CXh(c2d2A00);
                            return;
                        }
                        return;
                    }
                }
                c4ag.AGF();
                ((InterfaceC44508Kxq) this.A00).onFailure(AnonymousClass001.A0T("Photo datasource unavailable or invalid"));
                return;
            case 2:
                MediaMessageItem mediaMessageItem = (MediaMessageItem) this.A01;
                Message messageAzZ = mediaMessageItem.AzZ();
                ThreadKey threadKey = messageAzZ != null ? messageAzZ.A0V : null;
                C273418w c273418w = (C273418w) this.A00;
                CallerContext callerContext = AA5.A04;
                C0M4 c0m4 = c273418w.A00;
                if (C24750yX.areEqual(((C1738489v) c0m4.get()).A01, threadKey)) {
                    ((C1738489v) c0m4.get()).A04(mediaMessageItem);
                    String strAyR = mediaMessageItem.AyR();
                    if (strAyR == null || (jmq = ((AA5) this.A02).A00) == null) {
                        return;
                    }
                    MediaViewFragment mediaViewFragment = jmq.A00;
                    C273418w.A0G(mediaViewFragment.A1B);
                    C131626Ho c131626Ho = (C131626Ho) C273418w.A0D(mediaViewFragment.A19);
                    if (mediaViewFragment.A0A == null) {
                        str = "fbUserSession";
                    } else {
                        ThreadKey threadKey2 = mediaViewFragment.A0X;
                        if (threadKey2 != null) {
                            if (c131626Ho.A03(threadKey2)) {
                                z = C145166q5.A03;
                            }
                            MediaViewFragment.A0P(mediaViewFragment, strAyR, z);
                            return;
                        }
                        str = "threadKey";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 3:
                if (!AbstractC36438HSt.A1Y(c4ag) || (list = (List) c4ag.BAr()) == null) {
                    return;
                }
                try {
                    ArrayList arrayListA0r = C18O.A0r(list);
                    for (C2D2 c2d2 : list) {
                        if (c2d2 == null || !(c2d2.A09() instanceof C2D5)) {
                            arrayListA0r.add(null);
                        } else {
                            arrayListA0r.add(ECJ.A05(c2d2));
                        }
                    }
                    List list2 = (List) this.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        C2D2 c2d2A0p4 = AbstractC36435HSq.A0p((C4AG) it.next());
                        Object obj2 = null;
                        if (c2d2A0p4 != null && (interfaceC90584Kp = (InterfaceC90584Kp) c2d2A0p4.A09()) != null && (mapAnh = interfaceC90584Kp.Anh()) != null) {
                            obj2 = mapAnh.get("image_format");
                        }
                        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                            str2 = "";
                        }
                        arrayListA1R.add(C41739Jmk.A00(C24750yX.A04(str2)));
                    }
                    ((InterfaceC44470KxC) this.A01).BR1(arrayListA0r, arrayListA1R);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C2D2.A04((C2D2) it2.next());
                    }
                    return;
                } catch (Throwable th) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        C2D2.A04((C2D2) it3.next());
                    }
                    throw th;
                }
            default:
                return;
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        switch (this.f2230$t) {
            case 1:
                C24750yX.A0G(c4ag, 0);
                InterfaceC44508Kxq interfaceC44508Kxq = (InterfaceC44508Kxq) this.A00;
                Throwable thAnr = c4ag.Anr();
                if (thAnr == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC44508Kxq.onFailure(thAnr);
                return;
            case 2:
                AA5 aa5 = (AA5) this.A02;
                CallerContext callerContext = AA5.A04;
                if (aa5.A00 != null) {
                    MediaMessageItem mediaMessageItem = (MediaMessageItem) this.A01;
                    C24750yX.A0G(mediaMessageItem, 0);
                    C18960nH.A0N(AbstractC93724aA.A00(264), AbstractC93724aA.A00(646), mediaMessageItem.AzM(), mediaMessageItem.AsZ());
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(c4ag, 0);
                ((InterfaceC44470KxC) this.A01).BQH(c4ag.Anr());
                return;
            default:
                return;
        }
    }

    public C37848Hyn(int i, Object obj, Object obj2, Object obj3) {
        this.f2230$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
