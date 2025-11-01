package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GRa {
    public Context A00;
    public FbUserSession A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public HNO A06;
    public GKR A07;
    public C2B8 A08;
    public ImmutableList A09;
    public ImmutableSet A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public C32950Ffs A0O;
    public C32950Ffs A0P;
    public C32950Ffs A0Q;
    public static final Function1 A0R = C36227HKd.A00;
    public static final Function1 A0T = C36229HKf.A00;
    public static final Function1 A0S = C36228HKe.A00;
    public static final Function1 A0U = C36230HKg.A00;

    public static final C32950Ffs A00(GRa gRa) {
        C32950Ffs c32950Ffs;
        String str;
        Integer num = gRa.A0B;
        switch (num.intValue()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                C32950Ffs c32950Ffs2 = gRa.A0O;
                if (c32950Ffs2 != null && c32950Ffs2.A0E == num) {
                    return c32950Ffs2;
                }
                C32950Ffs c32950FfsA01 = gRa.A01(num);
                gRa.A0O = c32950FfsA01;
                return c32950FfsA01;
            case 1:
                c32950Ffs = gRa.A0Q;
                if (c32950Ffs == null) {
                    C32950Ffs c32950FfsA012 = gRa.A01(num);
                    gRa.A0Q = c32950FfsA012;
                    return c32950FfsA012;
                }
                return c32950Ffs;
            case 6:
                c32950Ffs = gRa.A0P;
                if (c32950Ffs == null) {
                    C32950Ffs c32950FfsA013 = gRa.A01(num);
                    gRa.A0P = c32950FfsA013;
                    return c32950FfsA013;
                }
                return c32950Ffs;
            default:
                switch (num.intValue()) {
                    case 1:
                        str = "tincan";
                        break;
                    case 2:
                        str = "sms";
                        break;
                    case 3:
                        str = "top_contacts";
                        break;
                    case 4:
                        str = "top_contacts_with_sms";
                        break;
                    case 5:
                        str = "top_contacts_and_specific_users";
                        break;
                    case 6:
                        str = "thread_whitelist_users";
                        break;
                    case 7:
                        str = "all_messenger_contacts";
                        break;
                    case 8:
                        str = "top_contacts_and_ig_users";
                        break;
                    default:
                        str = "default";
                        break;
                }
                throw C18O.A0W("Unsupported load type ", str);
        }
    }

    private final C32950Ffs A01(Integer num) {
        C2B8 c2b8;
        GDU gduA00;
        ECF.A1Q(this.A02, 99209);
        Context context = this.A00;
        if (context == null) {
            C24750yX.A0O("context");
            throw C0RU.createAndThrow();
        }
        if (num == C0RG.A01) {
            c2b8 = C2B8.A0J;
        } else {
            c2b8 = this.A08;
            if (c2b8 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        ImmutableSet immutableSet = this.A0A;
        HNO hno = this.A06;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = this.A0D;
        AbstractC93754aD.A1M(immutableSet, hno);
        C32950Ffs c32950Ffs = new C32950Ffs();
        c32950Ffs.A00 = context;
        c32950Ffs.A06 = c2b8;
        c32950Ffs.A0E = num;
        c32950Ffs.A04 = hno;
        c32950Ffs.A01 = fbUserSession;
        c32950Ffs.A0F = str;
        c32950Ffs.A09 = new C35309Gpr(c32950Ffs, 3);
        c32950Ffs.A05 = new C35337GqJ();
        c32950Ffs.A0A = new F3M(c32950Ffs, 3);
        c32950Ffs.A0D = C18N.A0c();
        c32950Ffs.A02 = (FSE) AbstractC272018e.A07(context, 99263);
        c32950Ffs.A07 = (C41321rL) C272118f.A01(66086);
        c32950Ffs.A0C = (C35339GqL) AbstractC272018e.A07(context, 99212);
        c32950Ffs.A0B = (C33321Fnb) AbstractC272018e.A07(context, 98583);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Context context2 = c32950Ffs.A00;
        GCG gcg = (GCG) C273318u.A05(context2, 99171);
        FbUserSession fbUserSession2 = c32950Ffs.A01;
        C24750yX.A0G(fbUserSession2, 0);
        if (C273418w.A0D(gcg.A01) != C02P.A0Q) {
            C18960nH.A0N("DataSourcesConfigurationProvider", "not supported in this product! (%s)", C273418w.A0D(gcg.A01));
            HashSet hashSetA12 = ECH.A12();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C2N6.A07(immutableListM410of, "dataSourceConfigurations");
            gduA00 = new GDU(immutableListM410of, null, hashSetA12, false);
        } else {
            gduA00 = GCG.A00(fbUserSession2, c2b8, gcg, immutableSet, false, true);
        }
        linkedHashMapA10.putAll(F3T.A00(fbUserSession2, c2b8, gduA00, C272118f.A01(99200)));
        GLC glc = new GLC(GqS.A00, c32950Ffs.A06._loggingName);
        glc.A01(c32950Ffs.A0A);
        glc.A09.add((Object) c32950Ffs.A09);
        glc.A02(linkedHashMapA10.keySet());
        String str2 = c32950Ffs.A0F;
        Set setKeySet = linkedHashMapA10.keySet();
        C24750yX.A0C(setKeySet);
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            AbstractC34260GFe.A00((InterfaceC36393HQs) it.next(), str2);
        }
        F3L f3l = F3L.A01;
        ImmutableList.Builder builder = glc.A08;
        builder.add((Object) f3l);
        builder.add((Object) new C35338GqK(fbUserSession2, context2));
        builder.add((Object) C35340GqM.A01);
        ((GAH) C272118f.A01(99165)).A00(fbUserSession2, null, c2b8, glc, linkedHashMapA10);
        C273318u.A05(context2, 99232);
        c32950Ffs.A08 = C34259GFd.A00(context2, fbUserSession2, glc);
        c32950Ffs.A03 = (C34446GSu) C1C7.A02(null, fbUserSession, 99213);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32950Ffs;
    }

    private final List A02(List list) {
        C2B8 c2b8 = this.A08;
        if ((c2b8 != C2B8.A0M && c2b8 != C2B8.A0O) || this.A0A.isEmpty()) {
            return list;
        }
        Function1 function1 = this.A0H;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ECJ.A1H(arrayListA0t, it, function1);
        }
        return arrayListA0t;
    }

    public final ImmutableList A03(ImmutableList immutableList) {
        ArrayList arrayListA0t;
        ImmutableList immutableListCopyOf;
        List listA01 = C07260Aa.A01(immutableList);
        if (this.A0N) {
            Function1 function1 = this.A0F;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = listA01.iterator();
            while (it.hasNext()) {
                ECJ.A1H(arrayListA0t2, it, function1);
            }
            listA01 = ImmutableList.copyOf((Collection) arrayListA0t2);
        }
        if (!this.A09.isEmpty()) {
            Function1 function12 = this.A0E;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it2 = listA01.iterator();
            while (it2.hasNext()) {
                ECJ.A1H(arrayListA0t3, it2, function12);
            }
            listA01 = arrayListA0t3;
        }
        Integer num = this.A0B;
        if (num == C0RG.A1G) {
            listA01 = A02(listA01);
            if (this.A0M) {
                Function1 function13 = this.A0I;
                arrayListA0t = AnonymousClass001.A0t();
                Iterator it3 = listA01.iterator();
                while (it3.hasNext()) {
                    ECJ.A1H(arrayListA0t, it3, function13);
                }
                immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) listA01);
        } else {
            if (num == C0RG.A0N) {
                List listA02 = A02(listA01);
                Function1 function14 = A0T;
                arrayListA0t = AnonymousClass001.A0t();
                Iterator it4 = listA02.iterator();
                while (it4.hasNext()) {
                    ECJ.A1H(arrayListA0t, it4, function14);
                }
            } else if (num == C0RG.A01) {
                Function1 function15 = this.A0J;
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                Iterator it5 = listA01.iterator();
                while (it5.hasNext()) {
                    ECJ.A1H(arrayListA0t4, it5, function15);
                }
                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t4);
                Function1 function16 = A0S;
                arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it6 = immutableListCopyOf2.iterator();
                while (it6.hasNext()) {
                    ECJ.A1H(arrayListA0t, it6, function16);
                }
            } else {
                if (num == C0RG.A0C) {
                    Function1 function17 = A0U;
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator it7 = listA01.iterator();
                    while (it7.hasNext()) {
                        ECJ.A1H(arrayListA0t, it7, function17);
                    }
                }
                immutableListCopyOf = ImmutableList.copyOf((Collection) listA01);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }
}
