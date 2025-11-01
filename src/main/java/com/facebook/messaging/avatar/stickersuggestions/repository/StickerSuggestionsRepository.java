package com.facebook.messaging.avatar.stickersuggestions.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC42681u7;
import p000X.AbstractC43061un;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C17700kr;
import p000X.C22438Alc;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164777mk;

/* loaded from: classes4.dex */
public final class StickerSuggestionsRepository {
    public FbUserSession A00;
    public C273418w A01;
    public C0K4 A02;
    public AbstractC63382tr A03;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(ThreadKey threadKey, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(12, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 12);
            }
        }
        Object obj = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (((InterfaceC164777mk) this.A02.getValue()).A8B(list)) {
                z = false;
            } else {
                boolean zA15 = threadKey.A15();
                InterfaceC164777mk interfaceC164777mk = (InterfaceC164777mk) this.A02.getValue();
                c29006Dkw.A00 = 1;
                if (interfaceC164777mk.ATo(list, c29006Dkw, zA15) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return Boolean.valueOf(z);
    }

    public final List A01(ThreadKey threadKey, List list) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(list, 1);
        if (!((InterfaceC164777mk) this.A02.getValue()).BXY()) {
            boolean zA15 = threadKey.A15();
            List listBFr = ((InterfaceC164777mk) this.A02.getValue()).BFr(list);
            if (!(listBFr instanceof Collection) || !listBFr.isEmpty()) {
                Iterator it = listBFr.iterator();
                while (it.hasNext()) {
                    if (AnonymousClass001.A1U(((C03R) it.next()).second)) {
                        AbstractC42681u7.A02(null, null, new C22438Alc(this, null, 8, zA15), AbstractC43061un.A01(this.A03), 3);
                    }
                }
            }
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listBFr, 10));
            Iterator it2 = listBFr.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C03R) it2.next()).first);
            }
            return arrayList;
        }
        return C17700kr.A00;
    }
}
