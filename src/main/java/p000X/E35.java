package p000X;

import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E35 extends C0RQ implements Function1 {
    public static final E35 A00 = new E35();

    public E35() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        PaginableList paginableListA0E;
        C22775ArS c22775ArS;
        Integer num;
        InterfaceC30060E6x interfaceC30060E6x = (InterfaceC30060E6x) obj;
        C24750yX.A0G(interfaceC30060E6x, 0);
        if (interfaceC30060E6x instanceof C28392DZd) {
            num = C0RG.A00;
        } else {
            if (!(interfaceC30060E6x instanceof C28390DZb)) {
                if (!(interfaceC30060E6x instanceof C28391DZc)) {
                    throw C18N.A16();
                }
                HT4 ht4 = (HT4) ((C28391DZc) interfaceC30060E6x).A00;
                if (ht4 == null || (paginableListA0E = ht4.A0E("msgr_channel_prompt_submissions_paginating", BNH.class, -1585333527)) == null) {
                    return new BTJ(null, 7);
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(paginableListA0E.list);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    C24750yX.A0F(ht4A0V);
                    C24750yX.A0G(ht4A0V, 0);
                    User userA0Y = C18P.A0Y();
                    String strA0t = ht4A0V.A0t(-1560288530);
                    if (strA0t == null) {
                        strA0t = "";
                    }
                    String strA0r = AbstractC22356AkH.A0r(ht4A0V, -1318083737);
                    long timeValue = 1000 * ht4A0V.getTimeValue(1932333101);
                    String strA0r2 = AbstractC22356AkH.A0r(ht4A0V, 557119639);
                    String strA0r3 = AbstractC22356AkH.A0r(ht4A0V, 629702025);
                    boolean booleanValue = false;
                    boolean zA0c = AbstractC18140lj.A0c(ht4A0V.A0t(1663147559), userA0Y.A17, false);
                    HT4 ht4A0J = C18N.A0J(ht4A0V, BNF.class, -998411062, 752475141);
                    if (ht4A0J != null) {
                        ImmutableList immutableListA0c = ht4A0J.A0c(-1122997398, BNE.class, -128095414);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator<E> it = immutableListA0c.iterator();
                        while (it.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it);
                            String strA0t2 = ht4A0V2.A0t(-867509719);
                            if (strA0t2 != null) {
                                arrayListA0y.add(new MessageReactionCount(strA0t2, null, null, AbstractC22354AkF.A01(ht4A0V2), 0L, false));
                            }
                        }
                        c22775ArS = new C22775ArS(C18N.A0d(arrayListA0y), ht4A0J.A0t(352259510), ht4A0J.getIntValue(1652927956));
                    } else {
                        c22775ArS = new C22775ArS();
                    }
                    TreeJNI treeJNIA0L = ht4A0V.A0L(1133704324, BNG.class, -1899374154);
                    boolean booleanValue2 = treeJNIA0L != null ? treeJNIA0L.getBooleanValue(373873083) : false;
                    TreeJNI treeJNIA0L2 = ht4A0V.A0L(1133704324, BNG.class, -1899374154);
                    boolean booleanValue3 = treeJNIA0L2 != null ? treeJNIA0L2.getBooleanValue(-1294833533) : false;
                    TreeJNI treeJNIA0L3 = ht4A0V.A0L(1133704324, BNG.class, -1899374154);
                    if (treeJNIA0L3 != null) {
                        booleanValue = treeJNIA0L3.getBooleanValue(-1200554768);
                    }
                    BSk bSk = new BSk(6, booleanValue2, booleanValue3, booleanValue);
                    BQR bqr = new BQR();
                    bqr.A04 = strA0t;
                    bqr.A03 = strA0r;
                    bqr.A06 = strA0r2;
                    bqr.A05 = strA0r3;
                    bqr.A00 = timeValue;
                    bqr.A07 = zA0c;
                    bqr.A02 = c22775ArS;
                    bqr.A01 = bSk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) bqr);
                }
                return new BTJ(PaginableList.withMetadata(builderA0x.build(), paginableListA0E), C0RG.A0C, ht4.getBooleanValue(1620209145));
            }
            num = C0RG.A01;
        }
        return new BTJ(num, 3);
    }
}
