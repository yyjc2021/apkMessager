package com.facebook.messaging.avatar.avatardetail.repository;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC07270Ab;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22644Ap6;
import p000X.AbstractC26201CYi;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.BQN;
import p000X.BT1;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0C9;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0R;
import p000X.C0S;
import p000X.C0T;
import p000X.C0U;
import p000X.C0V;
import p000X.C0W;
import p000X.C18N;
import p000X.C22455Alv;
import p000X.C22550AnU;
import p000X.C22613AoX;
import p000X.C23898BQb;
import p000X.C24750yX;
import p000X.C26754Cj1;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C29016DlC;
import p000X.C29026Dlo;
import p000X.EnumC118355hZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AvatarDetailConfigRepository {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ConcurrentHashMap A05;

    /* JADX WARN: Removed duplicated region for block: B:64:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AvatarDetailConfigRepository avatarDetailConfigRepository, String str, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object next;
        Throwable th;
        String str2;
        if (C29006Dkw.A02(10, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(avatarDetailConfigRepository, interfaceC09350Kg, 10);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C24750yX.areEqual(((BT1) next).A00, "pose_template_name")) {
                    break;
                }
            }
            BT1 bt1 = (BT1) next;
            if (bt1 == null || (str2 = bt1.A01) == null) {
                th = C0U.A00;
                return new C0W(th);
            }
            PoseRepository poseRepository = (PoseRepository) C273418w.A0D(avatarDetailConfigRepository.A04);
            c29006DkwA00.A00 = 1;
            objA01 = poseRepository.A01(str, str2, c29006DkwA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        if (objA01 == null) {
            th = C0T.A00;
            return new C0W(th);
        }
        C0V c0v = new C0V();
        c0v.A00 = objA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0v;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(AvatarDetailConfigRepository avatarDetailConfigRepository, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22613AoX c22613AoXA00;
        BQN bqn;
        Object objPutIfAbsent;
        Uri uriA04;
        EnumC118355hZ enumC118355hZA00;
        if (C22613AoX.A03(37, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(avatarDetailConfigRepository, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Object objA0D = C273418w.A0D(avatarDetailConfigRepository.A02);
            C22613AoX.A01(avatarDetailConfigRepository, str, c22613AoXA00, 1);
            objA00 = AbstractC42681u7.A00(c22613AoXA00, AbstractC22353AkE.A14(), new C22550AnU(objA0D, str, null, 25));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            str = (String) c22613AoXA00.A02;
            avatarDetailConfigRepository = (AvatarDetailConfigRepository) c22613AoXA00.A01;
            C0AX.A01(objA00);
        }
        C23898BQb c23898BQb = (C23898BQb) objA00;
        if (c23898BQb != null) {
            C26754Cj1 c26754Cj1 = (C26754Cj1) C273418w.A0D(avatarDetailConfigRepository.A01);
            C24750yX.A0G(str, 2);
            C0M4 c0m4 = c26754Cj1.A00.A00;
            String strA04 = ((C0C9) c0m4.get()).A04(c23898BQb.A00, c23898BQb.A06, c23898BQb.A04, false);
            if (strA04 != null) {
                try {
                    uriA04 = C0C4.A04(strA04);
                } catch (SecurityException unused) {
                }
                if (uriA04 != null) {
                    String strA042 = ((C0C9) c0m4.get()).A04(c23898BQb.A01, c23898BQb.A0B, c23898BQb.A09, false);
                    if (strA042 != null) {
                        Uri uriA042 = C0C4.A04(strA042);
                        if (uriA042 != null) {
                            String str2 = c23898BQb.A08;
                            EnumC118355hZ enumC118355hZA002 = AbstractC22644Ap6.A00(c23898BQb.A05);
                            if (enumC118355hZA002 == null || (enumC118355hZA00 = AbstractC22644Ap6.A00(c23898BQb.A0A)) == null) {
                                bqn = null;
                            } else {
                                String str3 = c23898BQb.A03;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = c23898BQb.A02;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                C24750yX.A0G(str2, 1);
                                bqn = new BQN();
                                bqn.A06 = str2;
                                bqn.A07 = str;
                                bqn.A00 = uriA04;
                                bqn.A02 = enumC118355hZA002;
                                bqn.A01 = uriA042;
                                bqn.A03 = enumC118355hZA00;
                                bqn.A04 = str4;
                                bqn.A05 = str3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                }
            }
            return C0Es.A00;
        }
        bqn = null;
        ConcurrentHashMap concurrentHashMap = avatarDetailConfigRepository.A05;
        Object objA002 = concurrentHashMap.get(str);
        if (objA002 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (objA002 = AbstractC07270Ab.A00(null)))) != null) {
            objA002 = objPutIfAbsent;
        }
        c22613AoXA00.A01 = null;
        c22613AoXA00.A02 = null;
        c22613AoXA00.A00 = 2;
        if (((InterfaceC12030Wt) objA002).emit(bqn, c22613AoXA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(AvatarDetailConfigRepository avatarDetailConfigRepository, List list, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29006Dkw c29006DkwA00;
        Object next;
        Throwable th;
        String str;
        if (C29006Dkw.A02(9, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(avatarDetailConfigRepository, interfaceC09350Kg, 9);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C24750yX.areEqual(((BT1) next).A00, "background_template_name")) {
                    break;
                }
            }
            BT1 bt1 = (BT1) next;
            if (bt1 == null || (str = bt1.A01) == null) {
                th = C0S.A00;
                return new C0W(th);
            }
            Object objA0D = C273418w.A0D(avatarDetailConfigRepository.A03);
            c29006DkwA00.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29006DkwA00, AbstractC22353AkE.A14(), new C29016DlC(objA0D, str, null, 2, true));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        if (objA00 == null) {
            th = C0R.A00;
            return new C0W(th);
        }
        C0V c0v = new C0V();
        c0v.A00 = objA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0v;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(UserKey userKey, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22613AoX c22613AoXA00;
        String str;
        Object obj;
        Throwable thA02;
        if (C22613AoX.A03(35, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            str = userKey.f3830id;
            Object objA0D = C273418w.A0D(this.A02);
            C24750yX.A0F(str);
            C22613AoX.A01(this, str, c22613AoXA00, 1);
            objA00 = AbstractC42681u7.A00(c22613AoXA00, AbstractC22353AkE.A14(), new C22550AnU(objA0D, str, null, 24));
            if (objA00 == c0ay) {
                return c0ay;
            }
            obj = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                List list = (List) objA00;
                Object objA0p = C18N.A0p(list);
                C24750yX.A0K(objA0p, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.Result<*>");
                AbstractC26201CYi abstractC26201CYi = (AbstractC26201CYi) objA0p;
                Object obj2 = list.get(1);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.Result<*>");
                AbstractC26201CYi abstractC26201CYi2 = (AbstractC26201CYi) obj2;
                thA02 = abstractC26201CYi.A02();
                if (thA02 == null || (thA02 = abstractC26201CYi2.A02()) != null) {
                    return new C0W(thA02);
                }
                Object objA01 = abstractC26201CYi.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.model.AvatarDetailPose");
                Object objA012 = abstractC26201CYi2.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.model.AvatarDetailEnvironment");
                BTS bts = new BTS((C22455Alv) objA01, (C22455Alv) objA012, 12);
                C0V c0v = new C0V();
                c0v.A00 = bts;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c0v;
            }
            str = (String) c22613AoXA00.A02;
            obj = c22613AoXA00.A01;
            C0AX.A01(objA00);
        }
        C29026Dlo c29026Dlo = new C29026Dlo(objA00, obj, str, null, 6);
        c22613AoXA00.A01 = null;
        c22613AoXA00.A02 = null;
        c22613AoXA00.A00 = 2;
        objA00 = AbstractC42831uN.A00(c22613AoXA00, c29026Dlo);
        if (objA00 == c0ay) {
            return c0ay;
        }
        List list2 = (List) objA00;
        Object objA0p2 = C18N.A0p(list2);
        C24750yX.A0K(objA0p2, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.Result<*>");
        AbstractC26201CYi abstractC26201CYi3 = (AbstractC26201CYi) objA0p2;
        Object obj22 = list2.get(1);
        C24750yX.A0K(obj22, "null cannot be cast to non-null type com.facebook.messaging.avatar.avatardetail.repository.Result<*>");
        AbstractC26201CYi abstractC26201CYi22 = (AbstractC26201CYi) obj22;
        thA02 = abstractC26201CYi3.A02();
        if (thA02 == null) {
        }
        return new C0W(thA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22613AoX c22613AoXA00;
        AvatarDetailConfigRepository avatarDetailConfigRepository;
        if (C22613AoX.A03(36, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 36);
            }
        }
        Object obj = c22613AoXA00.A03;
        Object obj2 = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C22613AoX.A01(this, str, c22613AoXA00, 1);
            if (A01(this, str, c22613AoXA00) == obj2) {
                return obj2;
            }
            avatarDetailConfigRepository = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                str = (String) c22613AoXA00.A02;
                avatarDetailConfigRepository = (AvatarDetailConfigRepository) c22613AoXA00.A01;
                C0AX.A01(obj);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A02 = null;
                c22613AoXA00.A00 = 3;
                if (A01(avatarDetailConfigRepository, str, c22613AoXA00) == obj2) {
                    return obj2;
                }
                return C0Es.A00;
            }
            str = (String) c22613AoXA00.A02;
            avatarDetailConfigRepository = (AvatarDetailConfigRepository) c22613AoXA00.A01;
            C0AX.A01(obj);
        }
        Object objA0D = C273418w.A0D(avatarDetailConfigRepository.A02);
        C22613AoX.A01(avatarDetailConfigRepository, str, c22613AoXA00, 2);
        Object objA00 = AbstractC42681u7.A00(c22613AoXA00, AbstractC22353AkE.A14(), new C22550AnU(objA0D, str, null, 23));
        if (objA00 != obj2) {
            objA00 = C0Es.A00;
        }
        if (objA00 == obj2) {
            return obj2;
        }
        c22613AoXA00.A01 = null;
        c22613AoXA00.A02 = null;
        c22613AoXA00.A00 = 3;
        if (A01(avatarDetailConfigRepository, str, c22613AoXA00) == obj2) {
        }
        return C0Es.A00;
    }
}
