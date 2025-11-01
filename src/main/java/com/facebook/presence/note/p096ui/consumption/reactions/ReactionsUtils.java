package com.facebook.presence.note.p096ui.consumption.reactions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Reaction;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165597oP;
import p000X.AbstractC22355AkG;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BMU;
import p000X.BMV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C180828f0;
import p000X.C187188rL;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22559Ane;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C28992Dki;
import p000X.C2BK;
import p000X.C2BR;
import p000X.C2BT;
import p000X.C2BW;
import p000X.C2BZ;
import p000X.C48402Bh;
import p000X.C4GG;
import p000X.C5L7;
import p000X.CMB;
import p000X.DM2;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ReactionsUtils {
    public static final List A00(List list) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (Reaction reaction : ((LightweightInteractions) it.next()).A01) {
                arrayListA0v.add(new Reaction(reaction.A01, reaction.A00));
            }
        }
        List listA00 = C22559Ane.A00(arrayListA0v, 17);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
        Iterator it2 = listA00.iterator();
        while (it2.hasNext()) {
            arrayListA1R.add(((Reaction) it2.next()).A01);
        }
        return arrayListA1R;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010f A[Catch: Exception -> 0x019b, TryCatch #0 {Exception -> 0x019b, blocks: (B:98:0x00f1, B:99:0x00f4, B:100:0x0109, B:102:0x010f, B:104:0x0122, B:107:0x012a, B:108:0x012e, B:110:0x0132, B:130:0x0177, B:113:0x013d, B:116:0x0148, B:119:0x0153, B:122:0x015e, B:125:0x0169, B:131:0x0187, B:133:0x0196, B:95:0x00c9), top: B:139:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0084  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x00ed -> B:99:0x00f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28992Dki c28992Dki;
        C2BR c2br;
        C2BK c2bk;
        C2BW c2bw;
        List listA0t;
        Iterator it;
        Object obj;
        String str;
        Context context2 = context;
        FbUserSession fbUserSession2 = fbUserSession;
        if (interfaceC09350Kg instanceof C28992Dki) {
            c28992Dki = (C28992Dki) interfaceC09350Kg;
            int i = c28992Dki.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28992Dki.label = i - Integer.MIN_VALUE;
            } else {
                c28992Dki = new C28992Dki(this, interfaceC09350Kg);
            }
        }
        Object objA00 = c28992Dki.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c28992Dki.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c2br = (C2BR) C273318u.A05(context2, 66826);
            c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSession2, 66825);
            c2bw = (C2BW) AbstractC29061Hl.A06(fbUserSession2, 69180);
            listA0t = AnonymousClass001.A0t();
            it = list.iterator();
            obj = this;
            while (it.hasNext()) {
            }
            return C22559Ane.A00(listA0t, 18);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        HT4 ht4A0V = (HT4) c28992Dki.L$8;
        it = (Iterator) c28992Dki.L$7;
        listA0t = (List) c28992Dki.L$6;
        c2bw = (C2BW) c28992Dki.L$5;
        c2bk = (C2BK) c28992Dki.L$4;
        c2br = (C2BR) c28992Dki.L$3;
        fbUserSession2 = (FbUserSession) c28992Dki.L$2;
        context2 = (Context) c28992Dki.L$1;
        obj = c28992Dki.L$0;
        try {
            C0AX.A01(objA00);
        } catch (Exception e) {
            C18960nH.A0H("ReactionsUtils", AbstractC165597oP.A00(327), e);
        }
        User user = (User) objA00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0V, BMU.class, -1416221570, 2044075034);
        C24750yX.A0C(c4ggA0h);
        while (c4ggA0h.hasNext()) {
            BMU bmu = (BMU) c4ggA0h.next();
            CMB cmb = (CMB) bmu.A0h(CMB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1646960752);
            String string = cmb != null ? cmb.toString() : null;
            if (string != null) {
                switch (string.hashCode()) {
                    case 81846:
                        if (!string.equals("SAD")) {
                            str = null;
                            break;
                        } else {
                            str = "\u1f622";
                            break;
                        }
                    case 86143:
                        if (string.equals("WOW")) {
                            str = "\u1f62e";
                            break;
                        }
                        break;
                    case 2209714:
                        if (string.equals("HAHA")) {
                            str = "\u1f606";
                            break;
                        }
                        break;
                    case 2336663:
                        if (string.equals("LIKE")) {
                            str = "\u1f44d";
                            break;
                        }
                        break;
                    case 2342770:
                        if (string.equals("LOVE")) {
                            str = "\u2764\ufe0f";
                            break;
                        }
                        break;
                    case 62423425:
                        if (string.equals("ANGRY")) {
                            str = "\u1f621";
                            break;
                        }
                        break;
                    default:
                        str = null;
                        break;
                }
            }
            if (str != null) {
                arrayListA0t.add(new Reaction(str, bmu.getIntValue(1436764042)));
            }
        }
        C24750yX.A0G(user, 1);
        LightweightInteractions lightweightInteractions = new LightweightInteractions();
        lightweightInteractions.A00 = user;
        lightweightInteractions.A01 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        listA0t.add(lightweightInteractions);
        while (it.hasNext()) {
            ht4A0V = AbstractC93734aB.A0V(it);
            HT4 ht4A0J = C18N.A0J(ht4A0V, BMV.class, 1080394658, 986068756);
            if (ht4A0J != null) {
                UserKey userKeyA0a = C18N.A0a(ht4A0J.A0m());
                String str2 = userKeyA0a.f3830id;
                C24750yX.A0C(str2);
                C180828f0 c180828f0A00 = c2bk.A00(c2bw.A00(c2bw.A01(new DM2(str2))));
                String str3 = userKeyA0a.f3830id;
                C24750yX.A0C(str3);
                C187188rL c187188rL = new C187188rL(new C2BZ(c180828f0A00, new DM2(str3)), c2bk, 0);
                C2BT c2btA00 = c2br.A00(context2, fbUserSession2, userKeyA0a);
                c2btA00.A01 = c187188rL;
                C48402Bh c48402BhA00 = c2btA00.A00();
                c28992Dki.L$0 = obj;
                c28992Dki.L$1 = context2;
                c28992Dki.L$2 = fbUserSession2;
                c28992Dki.L$3 = c2br;
                c28992Dki.L$4 = c2bk;
                c28992Dki.L$5 = c2bw;
                c28992Dki.L$6 = listA0t;
                c28992Dki.L$7 = it;
                c28992Dki.L$8 = ht4A0V;
                c28992Dki.label = 1;
                objA00 = C5L7.A00(c48402BhA00, c28992Dki);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                User user2 = (User) objA00;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4A0V, BMU.class, -1416221570, 2044075034);
                C24750yX.A0C(c4ggA0h2);
                while (c4ggA0h2.hasNext()) {
                }
                C24750yX.A0G(user2, 1);
                LightweightInteractions lightweightInteractions2 = new LightweightInteractions();
                lightweightInteractions2.A00 = user2;
                lightweightInteractions2.A01 = arrayListA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                listA0t.add(lightweightInteractions2);
                while (it.hasNext()) {
                }
            }
        }
        return C22559Ane.A00(listA0t, 18);
    }
}
