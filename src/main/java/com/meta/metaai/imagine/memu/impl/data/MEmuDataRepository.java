package com.meta.metaai.imagine.memu.impl.data;

import android.graphics.Bitmap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C066307b;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C38204IBp;
import p000X.C38205IBq;
import p000X.C38206IBr;
import p000X.C38207IBs;
import p000X.C39433Iox;
import p000X.C39542Iqj;
import p000X.C39543Iqk;
import p000X.C40317J9m;
import p000X.C41749Jmu;
import p000X.C41750Jmv;
import p000X.C43306Kco;
import p000X.C43307Kcp;
import p000X.C43331KdY;
import p000X.C5U2;
import p000X.EnumC40004IyT;
import p000X.EnumC40016Iyf;
import p000X.HT4;
import p000X.I3J;
import p000X.I3T;
import p000X.IAL;
import p000X.IAM;
import p000X.IAN;
import p000X.IAP;
import p000X.IAQ;
import p000X.IAR;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44729L3l;
import p000X.InterfaceC44730L3m;
import p000X.InterfaceC44731L3n;
import p000X.InterfaceC44732L3o;
import p000X.InterfaceC60216UDy;
import p000X.J9R;
import p000X.JGU;
import p000X.JZG;
import p000X.KNA;
import p000X.KNB;
import p000X.KNC;
import p000X.L2Q;
import p000X.L2R;
import p000X.L2S;
import p000X.L2T;
import p000X.L2U;
import p000X.L2V;
import p000X.L2W;
import p000X.L2X;
import p000X.TSj;
import p000X.U5H;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MEmuDataRepository {
    public static final List A03 = AbstractC16250gj.A1H("me as royalty, sitting on a fancy chair", "me in the 1600s, walking in the city", "me as a superhero flying through a city", "me as an angel in the sky wearing a halo", "me in a 1960s film poster in a modern city, featuring bold colors, dynamic compositions, and a sense of nostalgic wonder.", "me in ethereal, dreamlike, pastel color palette, soft lighting, surreal props and lighting effects", "me in an impressionistic style painting with bold brushstrokes and textured paint, the color palette is a mix of muted greens, yellows, and earthy tones", "me riding a dinosaur, photo-realistic, in retro film style", "me in a surrealist painting, sitting on a fancy chair", "me in a retro-themed diner, with neon lights, milkshakes, and a jukebox playing classic tunes", "me with retro-futuristic elements in the 90s, in neon-clothing");
    public MEmuNetworkService A00;
    public List A01;
    public List A02;

    /* JADX WARN: Removed duplicated region for block: B:61:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MEmuDataRepository mEmuDataRepository, C41749Jmu c41749Jmu, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        if (C43307Kcp.A01(49, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(mEmuDataRepository, interfaceC09350Kg, 49);
            }
        }
        Object objA03 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            if (c41749Jmu != null || str2 != null) {
                MEmuNetworkService mEmuNetworkService = mEmuDataRepository.A00;
                c43307Kcp.A01 = str;
                c43307Kcp.A00 = 1;
                objA03 = mEmuNetworkService.A03(c41749Jmu, str, str2, c43307Kcp);
                if (objA03 == c0ay) {
                    return c0ay;
                }
            }
            return KNC.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        str = (String) c43307Kcp.A01;
        C0AX.A01(objA03);
        JGU jgu = (JGU) objA03;
        if (jgu instanceof C25860CHg) {
            C40317J9m c40317J9m = (C40317J9m) ((C25860CHg) jgu).A00;
            if (c40317J9m != null) {
                String str3 = c40317J9m.A01;
                String str4 = c40317J9m.A02;
                EnumC40004IyT enumC40004IyT = c40317J9m.A00;
                C24750yX.A0H(str3, 1, str4);
                C40317J9m c40317J9m2 = new C40317J9m();
                c40317J9m2.A01 = str3;
                c40317J9m2.A02 = str4;
                c40317J9m2.A00 = enumC40004IyT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(str, 1);
                KNB knb = new KNB();
                knb.A01 = str;
                knb.A00 = c40317J9m2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return knb;
            }
        } else if (!(jgu instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return KNC.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.L3m] */
    public static final InterfaceC60216UDy A01(InterfaceC44730L3m interfaceC44730L3m, EnumC40004IyT enumC40004IyT) {
        ?? A0x = 0;
        if (enumC40004IyT != null) {
            if (interfaceC44730L3m != 0) {
                ImmutableList immutableListA0c = ((HT4) interfaceC44730L3m).A0c(-1185250696, C38204IBp.class, 1680340775);
                A0x = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((HT4) ((InterfaceC44729L3l) next)).A0h(EnumC40004IyT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1439500848) == enumC40004IyT) {
                        A0x.add(next);
                    }
                }
            }
            return U5H.A01;
        }
        if (interfaceC44730L3m != 0) {
            A0x = AbstractC165607oQ.A0x((HT4) interfaceC44730L3m, C38204IBp.class, -1185250696, 1680340775);
        }
        List list = (List) A0x;
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                HT4 ht4 = (HT4) ((InterfaceC44729L3l) it2.next());
                String strA0m = ht4.A0m();
                String strA0n = ht4.A0n();
                if (strA0m != null && strA0n != null) {
                    J9R j9r = new J9R();
                    j9r.A00 = strA0m;
                    j9r.A01 = strA0n;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(j9r);
                }
            }
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA0t);
            if (interfaceC60216UDyA00 != null) {
                return interfaceC60216UDyA00;
            }
        }
        return U5H.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC60216UDy A02(InterfaceC44732L3o interfaceC44732L3o) {
        if (interfaceC44732L3o != 0) {
            ImmutableList immutableListA0c = ((HT4) interfaceC44732L3o).A0c(1097546742, C38206IBr.class, 1763799708);
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
            Iterator<E> it = immutableListA0c.iterator();
            while (it.hasNext()) {
                HT4 ht4 = (HT4) ((InterfaceC44731L3n) it.next());
                Double dValueOf = null;
                Boolean boolValueOf = ht4.hasFieldValue(-700989482) ? Boolean.valueOf(ht4.getBooleanValue(-700989482)) : null;
                EnumC40004IyT enumC40004IyT = (EnumC40004IyT) ht4.A0h(EnumC40004IyT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1439500848);
                if (ht4.hasFieldValue(747315766)) {
                    dValueOf = Double.valueOf(ht4.getDoubleValue(747315766));
                }
                EnumC40016Iyf enumC40016Iyf = (EnumC40016Iyf) ht4.A0h(EnumC40016Iyf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1700459158);
                JZG jzg = new JZG();
                jzg.A02 = boolValueOf;
                jzg.A00 = enumC40004IyT;
                jzg.A03 = dValueOf;
                jzg.A01 = enumC40016Iyf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0y.add(jzg);
            }
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA0y);
            if (interfaceC60216UDyA00 != null) {
                return interfaceC60216UDyA00;
            }
        }
        return U5H.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        Object c0ak;
        if (C23000AvB.A01(46, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 46);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                if (bitmap == null) {
                    return null;
                }
                C43331KdY c43331KdY = new C43331KdY(this, bitmap, null, 44);
                c23000AvB.A00 = 1;
                objA00 = C5U2.A00(c23000AvB, c43331KdY, LocationComponentOptions.STALE_STATE_DELAY_MS);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            c0ak = (String) objA00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        if (C0AW.A00(c0ak) == null) {
            return c0ak;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(ImagineSource imagineSource, String str, String str2, List list, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C43306Kco c43306KcoA01;
        String str3;
        String str4;
        Object objA18;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        if (C43306Kco.A02(0, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 0);
            }
        }
        Object objA04 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        InterfaceC44732L3o interfaceC44732L3o = null;
        if (i2 != 0) {
            if (i2 == 1) {
                C0AX.A01(objA04);
                objA18 = (JGU) objA04;
                if (!(objA18 instanceof C25860CHg)) {
                    Object obj11 = (L2T) ((C25860CHg) objA18).A00;
                    InterfaceC60216UDy interfaceC60216UDyA01 = A01((obj11 == null || (obj4 = (L2S) ((HT4) obj11).A0L(663230207, IAN.class, 2035702361)) == null || (obj5 = (L2R) ((HT4) obj4).A0L(-309425751, IAM.class, 1310104319)) == null) ? null : (InterfaceC44730L3m) AbstractC165607oQ.A0H((HT4) obj5, C38205IBq.class, 1571294705, 404145407), null);
                    if (obj11 != null && (obj2 = (L2S) ((HT4) obj11).A0L(663230207, IAN.class, 2035702361)) != null && (obj3 = (L2Q) ((HT4) obj2).A0L(1674584840, IAL.class, 203335313)) != null) {
                        interfaceC44732L3o = (InterfaceC44732L3o) AbstractC165607oQ.A0H((HT4) obj3, C38207IBs.class, -1014839925, 2143837464);
                    }
                    objA18 = AbstractC36435HSq.A18(new C41750Jmv(interfaceC60216UDyA01, A02(interfaceC44732L3o), obj11 == null || (obj = (L2S) ((HT4) obj11).A0L(663230207, IAN.class, 2035702361)) == null || ((HT4) obj).A0L(96784904, I3J.class, -468772182) == null));
                } else if (!(objA18 instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (!(objA18 instanceof C25860CHg)) {
                    if (!(objA18 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    return C39433Iox.A00(C39542Iqj.A00);
                }
                return objA18;
            }
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA04);
            objA18 = (JGU) objA04;
            if (!(objA18 instanceof C25860CHg)) {
                Object obj12 = (L2X) ((C25860CHg) objA18).A00;
                InterfaceC60216UDy interfaceC60216UDyA012 = A01((obj12 == null || (obj9 = (L2W) ((HT4) obj12).A0L(-1040594542, IAR.class, -515153664)) == null || (obj10 = (L2V) ((HT4) obj9).A0L(-309425751, IAQ.class, -692822939)) == null) ? null : (InterfaceC44730L3m) AbstractC165607oQ.A0H((HT4) obj10, C38205IBq.class, 1571294705, 404145407), EnumC40004IyT.CAMERA_ROLL);
                if (obj12 != null && (obj7 = (L2W) ((HT4) obj12).A0L(-1040594542, IAR.class, -515153664)) != null && (obj8 = (L2U) ((HT4) obj7).A0L(1674584840, IAP.class, 1041497055)) != null) {
                    interfaceC44732L3o = (InterfaceC44732L3o) AbstractC165607oQ.A0H((HT4) obj8, C38207IBs.class, -1014839925, 2143837464);
                }
                objA18 = AbstractC36435HSq.A18(new C41750Jmv(interfaceC60216UDyA012, A02(interfaceC44732L3o), obj12 == null || (obj6 = (L2W) ((HT4) obj12).A0L(-1040594542, IAR.class, -515153664)) == null || ((HT4) obj6).A0L(96784904, I3T.class, -699790367) == null));
            } else if (!(objA18 instanceof C39433Iox)) {
                throw C18N.A16();
            }
            if (!(objA18 instanceof C25860CHg)) {
                if (!(objA18 instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                return C39433Iox.A00(C39542Iqj.A00);
            }
            return objA18;
        }
        C0AX.A01(objA04);
        if (z2) {
            MEmuNetworkService mEmuNetworkService = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj13 : list) {
                if (((C41749Jmu) obj13).A01 == C0RG.A0N) {
                    arrayListA0t.add(obj13);
                }
            }
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA0t);
            c43306KcoA01.A01 = this;
            c43306KcoA01.A00 = 1;
            objA04 = mEmuNetworkService.A06(c43306KcoA01, interfaceC60216UDyA00);
            if (objA04 == c0ay) {
                return c0ay;
            }
            objA18 = (JGU) objA04;
            if (!(objA18 instanceof C25860CHg)) {
            }
            if (!(objA18 instanceof C25860CHg)) {
            }
            return objA18;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C41749Jmu) it.next()).A01 == C0RG.A0C) {
                    MEmuNetworkService mEmuNetworkService2 = this.A00;
                    InterfaceC60216UDy interfaceC60216UDyA002 = TSj.A00(list);
                    if (imagineSource != null) {
                        int iOrdinal = imagineSource.ordinal();
                        str3 = iOrdinal != 1 ? iOrdinal != 6 ? null : "IG_DIRECT" : "IG_STORIES";
                        str4 = iOrdinal != 1 ? iOrdinal != 6 ? null : "MEMU_STICKERS" : "MEMU";
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    c43306KcoA01.A01 = this;
                    c43306KcoA01.A00 = 2;
                    objA04 = mEmuNetworkService2.A04(str, str2, str3, str4, c43306KcoA01, interfaceC60216UDyA002, z);
                    if (objA04 == c0ay) {
                        return c0ay;
                    }
                    objA18 = (JGU) objA04;
                    if (!(objA18 instanceof C25860CHg)) {
                    }
                    if (!(objA18 instanceof C25860CHg)) {
                    }
                    return objA18;
                }
            }
        }
        return C39433Iox.A00(C39543Iqk.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(47, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 47);
            }
        }
        Object objA05 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA05);
            MEmuNetworkService mEmuNetworkService = this.A00;
            c23000AvB.A00 = 1;
            objA05 = mEmuNetworkService.A05(list, c23000AvB);
            if (objA05 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA05);
        }
        JGU jgu = (JGU) objA05;
        if (jgu instanceof C25860CHg) {
            return ((C25860CHg) jgu).A00;
        }
        if (jgu instanceof C39433Iox) {
            return null;
        }
        throw C18N.A16();
    }

    public final List A06() {
        int size = this.A01.size();
        if (size == 0) {
            return C17700kr.A00;
        }
        C066307b c066307b = new C066307b(0, 3);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            String strA0w = AbstractC22356AkH.A0w(this.A01.get(AbstractC22352AkD.A03(it) % size));
            KNA kna = new KNA();
            kna.A00 = strA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(kna);
        }
        return arrayListA1R;
    }
}
