package com.facebook.rtc.screenshare.casttofriends;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import p000X.AbstractC09130Jc;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass463;
import p000X.BTE;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C201419hA;
import p000X.C210099zF;
import p000X.C22416AlG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28997Dkn;
import p000X.C29000Dkq;
import p000X.C29008Dky;
import p000X.C29045Dm7;
import p000X.C40818JTt;
import p000X.C78343kV;
import p000X.C9UY;
import p000X.HTL;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class StartCastCallUseCase {
    public final C273418w A00 = C273518x.A00(32774);

    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, StartCastCallUseCase startCastCallUseCase, List list, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29000Dkq c29000Dkq;
        C273418w c273418wA00;
        Context context2 = context;
        C0X0 c0x02 = c0x0;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C29000Dkq.A00(5, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(startCastCallUseCase, interfaceC09350Kg, 5);
            }
        }
        Object objA01 = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29000Dkq.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c273418wA00 = C273318u.A00(66873);
            c29000Dkq.A01 = list;
            c29000Dkq.A02 = context2;
            c29000Dkq.A03 = c0x02;
            c29000Dkq.A04 = fbUserSession2;
            c29000Dkq.A05 = c273418wA00;
            c29000Dkq.A00 = 1;
            objA01 = A01(context2, fbUserSession2, startCastCallUseCase, list, c29000Dkq);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            c273418wA00 = (C273418w) c29000Dkq.A05;
            fbUserSession2 = (FbUserSession) c29000Dkq.A04;
            c0x02 = (C0X0) c29000Dkq.A03;
            context2 = (Context) c29000Dkq.A02;
            list = (List) c29000Dkq.A01;
            C0AX.A01(objA01);
        }
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29045Dm7 c29045Dm7 = new C29045Dm7(context2, c0x02, fbUserSession2, c273418wA00, (ThreadKey) objA01, list, null);
        c29000Dkq.A01 = null;
        c29000Dkq.A02 = null;
        c29000Dkq.A03 = null;
        c29000Dkq.A04 = null;
        c29000Dkq.A05 = null;
        c29000Dkq.A00 = 2;
        if (AbstractC42681u7.A00(c29000Dkq, abstractC63382trA00, c29045Dm7) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Context context, FbUserSession fbUserSession, StartCastCallUseCase startCastCallUseCase, List list, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C28997Dkn c28997Dkn;
        Object obj;
        Object next;
        ThreadSummary threadSummary;
        if (C28997Dkn.A00(13, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(startCastCallUseCase, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c28997Dkn.A03;
        Object obj2 = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSetA1B.add(C18N.A0Z(it).A17);
            }
            C40818JTt c40818JTtA1K = ((HTL) C273418w.A0D(C273318u.A00(766))).A1K(context, fbUserSession);
            c28997Dkn.A01 = startCastCallUseCase;
            c28997Dkn.A02 = linkedHashSetA1B;
            c28997Dkn.A00 = 1;
            objA00 = AbstractC42681u7.A00(c28997Dkn, AbstractC22353AkE.A14(), new C22416AlG(c40818JTtA1K, null, 26));
            obj = linkedHashSetA1B;
            if (objA00 != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        Object obj3 = c28997Dkn.A02;
        startCastCallUseCase = (StartCastCallUseCase) c28997Dkn.A01;
        C0AX.A01(objA00);
        obj = obj3;
        Iterator it2 = ((Iterable) objA00).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (C24750yX.areEqual(AbstractC12100Xa.A0x((Iterable) ((BTE) next).A01), obj)) {
                break;
            }
        }
        BTE bte = (BTE) next;
        if (bte == null || (threadSummary = (ThreadSummary) bte.A00) == null || (obj2 = threadSummary.A0i) == null) {
            C273418w.A0G(startCastCallUseCase.A00);
            return ThreadKey.A0I(AbstractC09130Jc.A00());
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, List list, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29008Dky c29008Dky;
        StartCastCallUseCase startCastCallUseCase;
        FbUserSession fbUserSession2 = fbUserSession;
        Context context2 = context;
        C0X0 c0x02 = c0x0;
        if (C29008Dky.A02(24, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (list.size() < 2) {
                AbstractC272018e.A05(68463);
                C201419hA c201419hAA01 = C210099zF.A00().A01("rtc_data_load_failure");
                c201419hAA01.A01("error", "StartCastCallUseCase");
                c201419hAA01.A01("no users to call", "StartCastCallUseCase");
                c201419hAA01.A00();
            } else {
                if (list.size() == 2) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                        if (!C24750yX.areEqual(str, str2)) {
                            long j = Long.parseLong(str);
                            AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A02(null, fbUserSession2, 66124);
                            C9UY c9uy = new C9UY(ThreadKey.A0N(j, Long.parseLong(str2)), null, C18O.A0e(), "messenger_mr_cast_to_friends", null, "messenger_mr_cast_to_friends", null, j, true, true, false, false);
                            C78343kV.A03.A07("StartCastCallUseCase", "starting one-to-one call", new Object[0]);
                            anonymousClass463.A0F(context2, fbUserSession2, c9uy);
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                C40818JTt c40818JTtA1K = ((HTL) C273418w.A0D(C273318u.A00(766))).A1K(context2, fbUserSession2);
                c29008Dky.A01 = this;
                C29008Dky.A00(fbUserSession2, context2, c0x02, c29008Dky, 1);
                objA00 = AbstractC42681u7.A00(c29008Dky, AbstractC22353AkE.A14(), new C22416AlG(list, c40818JTtA1K, null, 27));
                if (objA00 == c0ay) {
                    return c0ay;
                }
                startCastCallUseCase = this;
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 2;
                if (A00(context2, c0x02, fbUserSession2, startCastCallUseCase, (List) objA00, c29008Dky) == c0ay) {
                }
            }
        } else if (i2 == 1) {
            c0x02 = (C0X0) c29008Dky.A04;
            context2 = (Context) c29008Dky.A03;
            fbUserSession2 = (FbUserSession) c29008Dky.A02;
            startCastCallUseCase = (StartCastCallUseCase) c29008Dky.A01;
            C0AX.A01(objA00);
            c29008Dky.A01 = null;
            c29008Dky.A02 = null;
            c29008Dky.A03 = null;
            c29008Dky.A04 = null;
            c29008Dky.A00 = 2;
            if (A00(context2, c0x02, fbUserSession2, startCastCallUseCase, (List) objA00, c29008Dky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return C0Es.A00;
    }
}
