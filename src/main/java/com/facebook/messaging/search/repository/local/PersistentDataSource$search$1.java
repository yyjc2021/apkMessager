package com.facebook.messaging.search.repository.local;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C118565i9;
import p000X.C122715q4;
import p000X.C123125qv;
import p000X.C123255rC;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22550AnU;
import p000X.C273418w;
import p000X.C32826Fct;
import p000X.C32910Fed;
import p000X.C33904Fxt;
import p000X.C43376KeO;
import p000X.C4BV;
import p000X.C4D0;
import p000X.ECH;
import p000X.Ff5;
import p000X.G65;
import p000X.G6v;
import p000X.G8Y;
import p000X.InterfaceC09350Kg;
import p000X.TI8;

@DebugMetadata(m488c = "com.facebook.messaging.search.repository.local.PersistentDataSource$search$1", m489f = "PersistentDataSource.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, m490l = {123, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 130}, m491m = "invokeSuspend", n = {"contactsEntities", "usernameContactsEntities$delegate", "rankUsingOdml", "usernameContactsEntities$delegate", "threads", "rankUsingOdml", "threads", "ftsContacts", "rankUsingOdml"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes7.dex */
public final class PersistentDataSource$search$1 extends C0NU implements Function2 {
    public final /* synthetic */ G65 $inputContext;
    public final /* synthetic */ String $query;
    public final /* synthetic */ Function1 $resultListener;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ C32826Fct this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersistentDataSource$search$1(G65 g65, C32826Fct c32826Fct, String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        super(2, interfaceC09350Kg);
        this.$inputContext = g65;
        this.$query = str;
        this.this$0 = c32826Fct;
        this.$resultListener = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        PersistentDataSource$search$1 persistentDataSource$search$1 = new PersistentDataSource$search$1(this.$inputContext, this.this$0, this.$query, interfaceC09350Kg, this.$resultListener);
        persistentDataSource$search$1.L$0 = obj;
        return persistentDataSource$search$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((PersistentDataSource$search$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x023f  */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4BV c4bvA01;
        C0K4 c0k4A01;
        boolean zA00;
        C32910Fed c32910Fed;
        List listA00;
        Ff5 ff5;
        List listA002;
        Ff5 ff52;
        ?? A0t;
        C32826Fct c32826Fct;
        List listA003;
        G8Y g8y;
        List list;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4D0 c4d0 = (C4D0) this.L$0;
            G8Y g8y2 = this.$inputContext.A01;
            if (g8y2 == null || !g8y2.A00(this.$query)) {
                C22550AnU c22550AnU = new C22550AnU(this.this$0, this.$query, null, 38);
                C0AR c0ar = C0AR.A00;
                Integer num = C0RG.A00;
                c4bvA01 = AbstractC42681u7.A01(num, c0ar, c22550AnU, c4d0);
                c0k4A01 = AnonymousClass016.A01(new C43376KeO(c4d0, this.this$0, this.$query, 12));
                C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, new C22550AnU(this.this$0, this.$query, null, 39), c4d0);
                zA00 = ((C118565i9) C273418w.A0D(this.this$0.A06)).A00(this.this$0.A01);
                c32910Fed = (C32910Fed) C273418w.A0D(this.this$0.A0B);
                this.L$0 = c4bvA01;
                this.L$1 = c0k4A01;
                this.L$2 = c32910Fed;
                this.Z$0 = zA00;
                this.label = 1;
                obj = c122715q4A01.AAi(this);
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i != 1) {
            if (i == 2) {
                zA00 = this.Z$0;
                ff5 = (Ff5) this.L$2;
                listA00 = (List) this.L$1;
                c0k4A01 = (C0K4) this.L$0;
                C0AX.A01(obj);
                List listA004 = ff5.A00((List) obj, zA00);
                listA002 = C17700kr.A00;
                A0t = listA004;
                if (ECH.A0R(this.this$0.A07).A05()) {
                    ff52 = (Ff5) C273418w.A0D(this.this$0.A02);
                    C4BV c4bv = (C4BV) c0k4A01.getValue();
                    this.L$0 = listA00;
                    this.L$1 = listA004;
                    this.L$2 = ff52;
                    this.Z$0 = zA00;
                    this.label = 3;
                    obj = c4bv.AAi(this);
                    list = listA004;
                    if (obj == c0ay) {
                        return c0ay;
                    }
                    listA002 = ff52.A00((List) obj, zA00);
                    A0t = list;
                }
                C32826Fct c32826Fct2 = this.this$0;
                if (this.$query.length() < 4) {
                }
                if (!listA002.isEmpty()) {
                }
                c32826Fct = this.this$0;
                ECH.A0R(c32826Fct.A07);
                ArrayList arrayList = A0t;
                if (C18N.A1X(C1CO.A05(c32826Fct.A01), 72343054744757714L)) {
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(listA00, arrayList);
                C273418w.A0G(this.this$0.A05);
                List listA005 = TI8.A00(arrayListA0e);
                String strBGH = C273418w.A0B(((C33904Fxt) C273418w.A0D(this.this$0.A0A)).A00).BGH(C1DM.A4T);
                G6v g6v = (G6v) C273418w.A0D(this.this$0.A09);
                C32826Fct c32826Fct3 = this.this$0;
                ECH.A0R(c32826Fct3.A07);
                listA003 = g6v.A00(C18N.A1X(C1CO.A05(c32826Fct3.A01), 72343054744430033L) ? ClientDataSourceIdentifier.A0s : ClientDataSourceIdentifier.A0K, strBGH, listA005);
                listA003.size();
                String str = this.$query;
                g8y = this.$inputContext.A01;
                if (g8y == null) {
                    this.$resultListener.invoke(listA003);
                }
                return C0Es.A00;
            }
            if (i != 3) {
                throw AnonymousClass001.A0N();
            }
            zA00 = this.Z$0;
            ff52 = (Ff5) this.L$2;
            List list2 = (List) this.L$1;
            listA00 = (List) this.L$0;
            C0AX.A01(obj);
            list = list2;
            listA002 = ff52.A00((List) obj, zA00);
            A0t = list;
            C32826Fct c32826Fct22 = this.this$0;
            if (this.$query.length() < 4) {
                ECH.A0R(c32826Fct22.A07);
                if (C18N.A1X(C1CO.A05(c32826Fct22.A01), 72343054744954325L)) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : listA00) {
                        if (((C123125qv) obj2).A00 != -12) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    listA00 = arrayListA0t;
                }
            }
            if (!listA002.isEmpty()) {
                ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(listA002, A0t);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                A0t = AnonymousClass001.A0t();
                Iterator it = arrayListA0e2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (hashSetA0x.add(((C123255rC) next).A02.A17)) {
                        A0t.add(next);
                    }
                }
            }
            c32826Fct = this.this$0;
            ECH.A0R(c32826Fct.A07);
            ArrayList arrayList2 = A0t;
            if (C18N.A1X(C1CO.A05(c32826Fct.A01), 72343054744757714L)) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj3 : A0t) {
                    C123255rC c123255rC = (C123255rC) obj3;
                    boolean zA0D = c123255rC.A02.A0D();
                    boolean zA1O = AnonymousClass001.A1O((c123255rC.A01.A00 > 0.0d ? 1 : (c123255rC.A01.A00 == 0.0d ? 0 : -1)));
                    if (!zA0D || !zA1O) {
                        arrayListA0t2.add(obj3);
                    }
                }
                arrayList2 = arrayListA0t2;
            }
            ArrayList arrayListA0e3 = AbstractC12100Xa.A0e(listA00, arrayList2);
            C273418w.A0G(this.this$0.A05);
            List listA0052 = TI8.A00(arrayListA0e3);
            String strBGH2 = C273418w.A0B(((C33904Fxt) C273418w.A0D(this.this$0.A0A)).A00).BGH(C1DM.A4T);
            G6v g6v2 = (G6v) C273418w.A0D(this.this$0.A09);
            C32826Fct c32826Fct32 = this.this$0;
            ECH.A0R(c32826Fct32.A07);
            listA003 = g6v2.A00(C18N.A1X(C1CO.A05(c32826Fct32.A01), 72343054744430033L) ? ClientDataSourceIdentifier.A0s : ClientDataSourceIdentifier.A0K, strBGH2, listA0052);
            listA003.size();
            String str2 = this.$query;
            g8y = this.$inputContext.A01;
            if (g8y == null || !g8y.A00(str2)) {
                this.$resultListener.invoke(listA003);
            }
            return C0Es.A00;
        }
        zA00 = this.Z$0;
        c32910Fed = (C32910Fed) this.L$2;
        c0k4A01 = (C0K4) this.L$1;
        c4bvA01 = (C4BV) this.L$0;
        C0AX.A01(obj);
        listA00 = c32910Fed.A00((List) obj, zA00);
        ff5 = (Ff5) C273418w.A0D(this.this$0.A02);
        this.L$0 = c0k4A01;
        this.L$1 = listA00;
        this.L$2 = ff5;
        this.Z$0 = zA00;
        this.label = 2;
        obj = c4bvA01.AAi(this);
        if (obj == c0ay) {
            return c0ay;
        }
        List listA0042 = ff5.A00((List) obj, zA00);
        listA002 = C17700kr.A00;
        A0t = listA0042;
        if (ECH.A0R(this.this$0.A07).A05()) {
        }
        C32826Fct c32826Fct222 = this.this$0;
        if (this.$query.length() < 4) {
        }
        if (!listA002.isEmpty()) {
        }
        c32826Fct = this.this$0;
        ECH.A0R(c32826Fct.A07);
        ArrayList arrayList22 = A0t;
        if (C18N.A1X(C1CO.A05(c32826Fct.A01), 72343054744757714L)) {
        }
        ArrayList arrayListA0e32 = AbstractC12100Xa.A0e(listA00, arrayList22);
        C273418w.A0G(this.this$0.A05);
        List listA00522 = TI8.A00(arrayListA0e32);
        String strBGH22 = C273418w.A0B(((C33904Fxt) C273418w.A0D(this.this$0.A0A)).A00).BGH(C1DM.A4T);
        G6v g6v22 = (G6v) C273418w.A0D(this.this$0.A09);
        C32826Fct c32826Fct322 = this.this$0;
        ECH.A0R(c32826Fct322.A07);
        listA003 = g6v22.A00(C18N.A1X(C1CO.A05(c32826Fct322.A01), 72343054744430033L) ? ClientDataSourceIdentifier.A0s : ClientDataSourceIdentifier.A0K, strBGH22, listA00522);
        listA003.size();
        String str22 = this.$query;
        g8y = this.$inputContext.A01;
        if (g8y == null) {
        }
        return C0Es.A00;
    }
}
