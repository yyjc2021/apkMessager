package com.meta.metaai.promptsheet.creation.impl.data;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.promptsheet.service.PromptSheetAINetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C2OO;
import p000X.C38228ICn;
import p000X.C38229ICo;
import p000X.C38230ICp;
import p000X.C39433Iox;
import p000X.C40321J9q;
import p000X.C43306Kco;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44752L4i;
import p000X.InterfaceC44753L4j;
import p000X.InterfaceC44754L4k;
import p000X.InterfaceC44755L4l;
import p000X.JAI;
import p000X.JGU;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class PromptSheetAIRepository {
    public Context A00;
    public AnonymousClass473 A01;
    public PromptSheetAINetworkService A02;

    /* JADX WARN: Removed duplicated region for block: B:113:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(C40321J9q c40321J9q, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C43306Kco c43306KcoA01;
        HT4 ht4;
        String strA0t;
        String strA0m;
        C2OO c2oo;
        String strA0t2;
        Integer num;
        if (C43306Kco.A02(26, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            PromptSheetAINetworkService promptSheetAINetworkService = this.A02;
            c43306KcoA01.A01 = this;
            c43306KcoA01.A00 = 1;
            objA00 = promptSheetAINetworkService.A00(c40321J9q, c43306KcoA01);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            Object obj = (InterfaceC44754L4k) ((HT4) ((InterfaceC44755L4l) ((C25860CHg) objA18).A00)).A0L(379240847, C38230ICp.class, 192441487);
            ArrayList arrayListA0y = null;
            if (obj != null) {
                ImmutableList immutableListA0b = ((HT4) obj).A0b(141036126, C38229ICo.class);
                arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                Iterator<E> it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    Object obj2 = (InterfaceC44752L4i) ((HT4) ((InterfaceC44753L4j) it.next())).A0T(C38228ICn.class, -1348165407);
                    if (obj2 != null && (strA0t = (ht4 = (HT4) obj2).A0t(458492715)) != null && (strA0m = ht4.A0m()) != null && (c2oo = (C2OO) ht4.A0h(C2OO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1422950858)) != null && (strA0t2 = ht4.A0t(96632902)) != null) {
                        int iOrdinal = c2oo.ordinal();
                        if (iOrdinal == 0) {
                            num = C0RG.A00;
                            C24750yX.A0G(num, 3);
                            JAI jai = new JAI();
                            jai.A02 = strA0m;
                            jai.A03 = strA0t;
                            jai.A00 = num;
                            jai.A01 = strA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0y.add(jai);
                        } else {
                            if (iOrdinal == 1) {
                                num = C0RG.A0N;
                            } else if (iOrdinal == 2) {
                                num = C0RG.A0C;
                            } else if (iOrdinal == 4) {
                                num = C0RG.A01;
                            }
                            C24750yX.A0G(num, 3);
                            JAI jai2 = new JAI();
                            jai2.A02 = strA0m;
                            jai2.A03 = strA0t;
                            jai2.A00 = num;
                            jai2.A01 = strA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0y.add(jai2);
                        }
                    }
                }
            }
            objA18 = AbstractC36435HSq.A18(arrayListA0y);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (objA18 instanceof C39433Iox) {
            return C17700kr.A00;
        }
        throw C18N.A16();
    }
}
