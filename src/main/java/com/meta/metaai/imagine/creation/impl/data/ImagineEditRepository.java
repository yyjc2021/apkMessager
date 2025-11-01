package com.meta.metaai.imagine.creation.impl.data;

import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.graphservice.tree.TreeJNI;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC07270Ab;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40487JGg;
import p000X.AbstractC41145Jcu;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C03R;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C29005Dkv;
import p000X.C29026Dlo;
import p000X.C29053DmF;
import p000X.C39433Iox;
import p000X.C39487Ipq;
import p000X.C41740Jml;
import p000X.C41762Jn7;
import p000X.C42000JtW;
import p000X.C43307Kcp;
import p000X.C43331KdY;
import p000X.C4D0;
import p000X.EnumC39840Ivl;
import p000X.InterfaceC09350Kg;
import p000X.JGU;
import p000X.JT5;
import p000X.L69;

/* loaded from: classes8.dex */
public final class ImagineEditRepository {
    public final Application A00;
    public final AnonymousClass473 A01;
    public final C42000JtW A02;
    public final C39487Ipq A03;
    public final ImageAspectRatio A04;
    public final ImagineNetworkService A05;
    public final C4D0 A06;
    public final C0WC A07;
    public final C0WC A08;
    public final C0WF A09;
    public final C0WF A0A;
    public final C0WF A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final MetaAIFeedbackNetworkService A0E;
    public final Function0 A0F;
    public final C0WC A0G;

    public ImagineEditRepository(Application application, AnonymousClass473 anonymousClass473, C42000JtW c42000JtW, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, Function0 function0, C4D0 c4d0, boolean z, boolean z2) {
        C41740Jml c41740Jml;
        C24750yX.A0G(c42000JtW, 6);
        this.A01 = anonymousClass473;
        this.A00 = application;
        this.A05 = imagineNetworkService;
        this.A06 = c4d0;
        this.A04 = imageAspectRatio;
        this.A02 = c42000JtW;
        this.A0C = z;
        this.A0D = z2;
        this.A0F = function0;
        this.A0E = metaAIFeedbackNetworkService;
        C39487Ipq c39487Ipq = new C39487Ipq();
        this.A03 = c39487Ipq;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41740Jml(AnonymousClass001.A0t(), -1));
        this.A08 = c0vwA10;
        this.A0B = c0vwA10;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0G = c0vwA00;
        this.A0A = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(C17700kr.A00);
        this.A07 = c0vwA002;
        this.A09 = c0vwA002;
        application.registerComponentCallbacks(c39487Ipq);
        if (!this.A0D || (c41740Jml = AbstractC40487JGg.A00(this.A01).A00) == null) {
            return;
        }
        this.A08.D60(c41740Jml);
    }

    public static C41762Jn7 A00(C41762Jn7 c41762Jn7, ImagineGeneratedMedia imagineGeneratedMedia) {
        boolean z = c41762Jn7.A04;
        boolean z2 = c41762Jn7.A05;
        String str = c41762Jn7.A03;
        return new C41762Jn7(c41762Jn7.A00, imagineGeneratedMedia, c41762Jn7.A02, str, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Bitmap bitmap, JT5 jt5, ImagineEditRepository imagineEditRepository, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        if (C28997Dkn.A00(26, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(imagineEditRepository, interfaceC09350Kg, 26);
            }
        }
        Object objA05 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA05);
            AbstractC36439HSu.A1V(imagineEditRepository, jt5, c28997Dkn, 1);
            objA05 = bitmap == null ? null : imagineEditRepository.A05.A05(bitmap, c28997Dkn);
            if (objA05 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    C0AX.A01(objA05);
                }
                throw AnonymousClass001.A0N();
            }
            jt5 = (JT5) c28997Dkn.A02;
            imagineEditRepository = (ImagineEditRepository) c28997Dkn.A01;
            C0AX.A01(objA05);
        }
        String str = (String) objA05;
        if (str == null) {
            if (jt5 != null) {
                JT5.A00(jt5, "image_upload_failure");
            }
            return null;
        }
        if (jt5 != null) {
            JT5.A00(jt5, "image_upload_success");
        }
        ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
        c28997Dkn.A01 = null;
        c28997Dkn.A02 = null;
        c28997Dkn.A00 = 2;
        objA05 = imagineNetworkService.A0D(str, c28997Dkn);
        return objA05 == c0ay ? c0ay : objA05;
    }

    public static final void A02(ImagineEditRepository imagineEditRepository, ImagineError imagineError) {
        while (!AbstractC22355AkG.A1a(imagineError, imagineEditRepository.A0G)) {
        }
        imagineEditRepository.A02.A06(imagineError != null ? imagineError.toString() : null);
        ImagineError imagineError2 = null;
        if (!(imagineError instanceof ImagineError.NoMEmuProfile)) {
            imagineError2 = imagineError;
        }
        C41762Jn7 c41762Jn7A04 = imagineEditRepository.A04();
        if (c41762Jn7A04 != null) {
            imagineEditRepository.A0D(new C41762Jn7(imagineError2, c41762Jn7A04.A01, null, null, false, false), null);
        }
    }

    public static final void A03(ImagineEditRepository imagineEditRepository, String str, List list) {
        Object value;
        ArrayList arrayListA0g;
        int i;
        C0WC c0wc = imagineEditRepository.A08;
        do {
            value = c0wc.getValue();
            C41740Jml c41740Jml = (C41740Jml) value;
            List list2 = c41740Jml.A01;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C41762Jn7 c41762Jn7A00 = (C41762Jn7) it.next();
                ImagineGeneratedMedia imagineGeneratedMedia = c41762Jn7A00.A01;
                if (C24750yX.areEqual(imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null, str)) {
                    c41762Jn7A00 = A00(c41762Jn7A00, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, list, null, 4063231));
                }
                arrayListA1R.add(c41762Jn7A00);
            }
            arrayListA0g = AbstractC12100Xa.A0g(arrayListA1R);
            i = c41740Jml.A00;
            C24750yX.A0G(arrayListA0g, 0);
        } while (!c0wc.AH4(value, new C41740Jml(arrayListA0g, i)));
    }

    public final C41762Jn7 A04() {
        C0WC c0wc = this.A08;
        List list = AbstractC36439HSu.A0j(c0wc).A01;
        int i = AbstractC36439HSu.A0j(c0wc).A00;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return (C41762Jn7) list.get(i);
    }

    public final ImagineGeneratedMedia A05() {
        C0WC c0wc = this.A08;
        if (AbstractC36439HSu.A0j(c0wc).A01.isEmpty()) {
            return null;
        }
        return ((C41762Jn7) AbstractC12100Xa.A0U(AbstractC36439HSu.A0j(c0wc).A01)).A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(Bitmap bitmap, JT5 jt5, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29005Dkv c29005Dkv;
        ImagineEditRepository imagineEditRepository;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object obj = str;
        int i2 = i;
        if (C29005Dkv.A01(9, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i3 = c29005Dkv.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 9);
            }
        }
        Object objA01 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i4 = c29005Dkv.A01;
        if (i4 == 0) {
            C0AX.A01(objA01);
            c29005Dkv.A02 = this;
            c29005Dkv.A03 = obj;
            c29005Dkv.A00 = i2;
            c29005Dkv.A01 = 1;
            objA01 = A01(bitmap, jt5, this, c29005Dkv);
            if (objA01 == c0ay) {
                return c0ay;
            }
            imagineEditRepository = this;
        } else {
            if (i4 != 1) {
                throw AnonymousClass001.A0N();
            }
            i2 = c29005Dkv.A00;
            obj = c29005Dkv.A03;
            imagineEditRepository = (ImagineEditRepository) c29005Dkv.A02;
            C0AX.A01(objA01);
        }
        String str2 = (String) objA01;
        if (str2 != null) {
            C0WC c0wc = imagineEditRepository.A08;
            List list = AbstractC36439HSu.A0j(c0wc).A01;
            if (i2 >= 0 && i2 < list.size() && (imagineGeneratedMedia = ((C41762Jn7) list.get(i2)).A01) != null && C24750yX.areEqual(imagineGeneratedMedia.A0F, obj)) {
                AbstractC36439HSu.A0j(c0wc).A01.set(i2, A00((C41762Jn7) list.get(i2), ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, str2, null, null, 4194301)));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(Bitmap bitmap, JT5 jt5, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        ImagineEditRepository imagineEditRepository;
        C41762Jn7 c41762Jn7A04;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (C43307Kcp.A01(40, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 40);
            }
        }
        Object objA01 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            objA01 = A01(bitmap, jt5, this, c43307Kcp);
            if (objA01 == c0ay) {
                return c0ay;
            }
            imagineEditRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            imagineEditRepository = (ImagineEditRepository) c43307Kcp.A01;
            C0AX.A01(objA01);
        }
        String str = (String) objA01;
        if (str == null || (c41762Jn7A04 = imagineEditRepository.A04()) == null || (imagineGeneratedMedia = c41762Jn7A04.A01) == null) {
            return false;
        }
        C41762Jn7 c41762Jn7A00 = A00(c41762Jn7A04, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, str, null, null, 4194301));
        imagineEditRepository.A08.D60(new C41740Jml(AnonymousClass001.A0t(), -1));
        imagineEditRepository.A0D(c41762Jn7A00, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(EnumC39840Ivl enumC39840Ivl, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(42, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 42);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0E;
                String strA00 = AbstractC41145Jcu.A00(enumC39840Ivl);
                c23000AvB.A00 = 1;
                objA00 = metaAIFeedbackNetworkService.A00(str, str2, strA00, "IMAGINE", "FOA_INTENTS", null, c23000AvB);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C18N.A0g();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        Object objA0U = (JGU) objA00;
        if (objA0U instanceof C25860CHg) {
            Object objBPN = ((L69) ((C25860CHg) objA0U).A00).BPN();
            objA0U = AbstractC36440HSv.A0U(objBPN != null && ((TreeJNI) objBPN).getBooleanValue(348678395));
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            return ((C25860CHg) objA0U).A00;
        }
        if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return C18N.A0g();
    }

    public final void A09() {
        C0WC c0wc = this.A08;
        int i = AbstractC36439HSu.A0j(c0wc).A00;
        if (i > 0) {
            List list = AbstractC36439HSu.A0j(c0wc).A01;
            if (((C41762Jn7) list.get(i)).A00 != null) {
                list.remove(i);
                c0wc.getValue();
                c0wc.D60(new C41740Jml(list, i - 1));
            }
        }
    }

    public final void A0A() {
        A09();
        C0WC c0wc = this.A08;
        int i = AbstractC36439HSu.A0j(c0wc).A00;
        if (i > 0) {
            List list = AbstractC36439HSu.A0j(c0wc).A01;
            C24750yX.A0G(list, 0);
            c0wc.D60(new C41740Jml(list, i - 1));
        }
    }

    public final void A0B() {
        C0WC c0wc = this.A08;
        int i = AbstractC36439HSu.A0j(c0wc).A00;
        if (i < AbstractC36439HSu.A0j(c0wc).A01.size()) {
            int i2 = i + 1;
            List list = AbstractC36439HSu.A0j(c0wc).A01;
            C24750yX.A0G(list, 0);
            c0wc.D60(new C41740Jml(list, i2));
        }
    }

    public final void A0C() {
        ImagineGeneratedMedia imagineGeneratedMedia;
        C41762Jn7 c41762Jn7A04 = A04();
        if (c41762Jn7A04 != null) {
            if (!c41762Jn7A04.A04) {
                ImagineGeneratedMedia imagineGeneratedMedia2 = c41762Jn7A04.A01;
                if (imagineGeneratedMedia2 != null) {
                    C43331KdY.A00(this, imagineGeneratedMedia2, this.A06, 10);
                    return;
                }
                return;
            }
            ImagineGeneratedMedia imagineGeneratedMedia3 = c41762Jn7A04.A01;
            if (imagineGeneratedMedia3 == null || (imagineGeneratedMedia = c41762Jn7A04.A02) == null) {
                return;
            }
            AbstractC42681u7.A02(null, null, new C29026Dlo(this, imagineGeneratedMedia, imagineGeneratedMedia3, c41762Jn7A04.A03, null, 15), this.A06, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(C41762Jn7 c41762Jn7, Integer num) {
        A09();
        C0WC c0wc = this.A08;
        List listSubList = AbstractC36439HSu.A0j(c0wc).A01;
        int i = AbstractC36439HSu.A0j(c0wc).A00 + 1;
        if (num != null) {
            C066307b c066307bA1J = AbstractC16250gj.A1J(listSubList);
            int iIntValue = num.intValue();
            if (c066307bA1J.A00(iIntValue)) {
                listSubList.add(iIntValue, c41762Jn7);
            } else {
                if (i != listSubList.size()) {
                    listSubList = listSubList.subList(0, i);
                }
                listSubList.add(c41762Jn7);
            }
        }
        c0wc.getValue();
        c0wc.D60(new C41740Jml(listSubList, i));
        ImagineGeneratedMedia imagineGeneratedMedia = c41762Jn7.A01;
        if (imagineGeneratedMedia != null) {
            String str = imagineGeneratedMedia.A08;
            if (str.length() == 0 || !AbstractC165627oS.A1a(this.A0F)) {
                return;
            }
            MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia.A03;
            AbstractC42681u7.A02(null, null, new C29053DmF(this, mediaEditE2eeParams, str, null, 48), this.A06, 3);
        }
    }

    public final void A0E(C03R c03r) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value;
        int i;
        List list;
        C41762Jn7 c41762Jn7A04 = A04();
        if (c41762Jn7A04 == null || (imagineGeneratedMedia = c41762Jn7A04.A01) == null || C24750yX.areEqual(imagineGeneratedMedia.A0J, c03r)) {
            return;
        }
        C41762Jn7 c41762Jn7A00 = A00(c41762Jn7A04, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, null, c03r, 4194175));
        C0WC c0wc = this.A08;
        do {
            value = c0wc.getValue();
            C41740Jml c41740Jml = (C41740Jml) value;
            i = c41740Jml.A00;
            list = c41740Jml.A01;
            list.set(i, c41762Jn7A00);
        } while (!c0wc.AH4(value, new C41740Jml(list, i)));
    }
}
