package com.facebook.messaging.montage.composer.inspiration.appswitch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC12610aP;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC33509Fqo;
import p000X.AbstractC36436HSr;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.BTK;
import p000X.C09370Kj;
import p000X.C09a;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0MD;
import p000X.C0RG;
import p000X.C0XS;
import p000X.C12410Yz;
import p000X.C12950b3;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C38287IEw;
import p000X.C45611zV;
import p000X.C5L7;
import p000X.C5VO;
import p000X.C6HV;
import p000X.ECE;
import p000X.EnumC39768Iub;
import p000X.EnumC39798Iv5;
import p000X.InterfaceC09350Kg;
import p000X.JWA;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MontageInspirationAppSwitchLauncherImpl {
    public final C273418w A02 = AbstractC36436HSr.A0e();
    public final C273418w A00 = C273318u.A00(98361);
    public final C273418w A01 = C273318u.A00(115645);

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, FbUserSession fbUserSession, EnumC39768Iub enumC39768Iub, MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl, C6HV c6hv, MessengerStoryCreationLoggerData messengerStoryCreationLoggerData, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22712AqD c22712AqD;
        JWA jwa;
        int i;
        Integer numA0k;
        int i2;
        EnumC39798Iv5 enumC39798Iv5;
        int i3;
        MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl2 = montageInspirationAppSwitchLauncherImpl;
        FbUserSession fbUserSession2 = fbUserSession;
        Context context2 = context;
        if (C22712AqD.A02(18, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i4 = c22712AqD.A00;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i4 - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(montageInspirationAppSwitchLauncherImpl2, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i5 = c22712AqD.A00;
        if (i5 == 0) {
            C0AX.A01(objA00);
            if (!((C45611zV) C273418w.A0D(montageInspirationAppSwitchLauncherImpl2.A00)).A0H()) {
                jwa = (JWA) C273418w.A0D(montageInspirationAppSwitchLauncherImpl2.A01);
                C22712AqD.A00(montageInspirationAppSwitchLauncherImpl2, fbUserSession2, context, c22712AqD, 1);
                if (enumC39768Iub == EnumC39768Iub.A02) {
                    i = 2132027573;
                    numA0k = null;
                    i2 = 2132027572;
                } else {
                    i = 2132027561;
                    numA0k = AbstractC22352AkD.A0k(2132027558);
                    i2 = 2132027559;
                }
                enumC39798Iv5 = EnumC39798Iv5.A02;
                i3 = 2132027560;
            } else {
                if (AbstractC33509Fqo.A00.A00(str)) {
                    return true;
                }
                jwa = (JWA) C273418w.A0D(montageInspirationAppSwitchLauncherImpl2.A01);
                C22712AqD.A00(montageInspirationAppSwitchLauncherImpl2, fbUserSession2, context, c22712AqD, 2);
                if (enumC39768Iub == EnumC39768Iub.A02) {
                    i = 2132027573;
                    numA0k = null;
                    i2 = 2132027572;
                } else {
                    i = 2132027569;
                    numA0k = AbstractC22352AkD.A0k(2132027566);
                    i2 = 2132027567;
                }
                enumC39798Iv5 = EnumC39798Iv5.A05;
                i3 = 2132027568;
            }
            objA00 = AbstractC42681u7.A00(c22712AqD, AbstractC43031uk.A00(), new MessengerInspirationAppSwitchDialog$showDialog$2(context2, enumC39768Iub, enumC39798Iv5, jwa, c6hv, messengerStoryCreationLoggerData, numA0k, null, i, i2, i3));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i5 != 1 && i5 != 2) {
                throw AnonymousClass001.A0N();
            }
            context2 = (Context) c22712AqD.A03;
            fbUserSession2 = (FbUserSession) c22712AqD.A02;
            montageInspirationAppSwitchLauncherImpl2 = (MontageInspirationAppSwitchLauncherImpl) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        if (AnonymousClass001.A1U(objA00)) {
            ((C45611zV) C273418w.A0D(montageInspirationAppSwitchLauncherImpl2.A00)).A0J(context2, fbUserSession2);
        }
        return C18N.A0g();
    }

    public static final void A01(Context context, String str, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!C24750yX.areEqual(obj, Uri.EMPTY)) {
                arrayListA0t.add(obj);
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            context.grantUriPermission(str, (Uri) it.next(), 1);
        }
    }

    public static final void A02(Intent intent, Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        String strA00 = ECE.A00(462);
        switch (num.intValue()) {
            case 2:
                str = "TEXT";
                break;
            case 3:
                str = "IMAGE";
                break;
            case 4:
                str = "VIDEO";
                break;
            default:
                str = "FULL_APP_SWITCH_COMPOSER";
                break;
        }
        intent.putExtra(strA00, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(BTK btk, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29007Dkx c29007Dkx;
        MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl;
        BTK btk2 = btk;
        if (C29007Dkx.A03(23, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 23);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA00);
            FbUserSession fbUserSession = (FbUserSession) btk2.A02;
            Context context = (Context) btk2.A00;
            EnumC39768Iub enumC39768Iub = EnumC39768Iub.A02;
            C6HV c6hv = (C6HV) btk2.A01;
            MessengerStoryCreationLoggerData messengerStoryCreationLoggerData = (MessengerStoryCreationLoggerData) btk2.A03;
            AbstractC22360AkL.A1B(this.A02, fbUserSession);
            String strA0k = C18O.A0k(C1CO.A03(), 72904278123610470L);
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = btk2;
            c29007Dkx.A00 = 1;
            montageInspirationAppSwitchLauncherImpl = this;
            objA00 = A00(context, fbUserSession, enumC39768Iub, this, c6hv, messengerStoryCreationLoggerData, strA0k, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                btk2 = (BTK) c29007Dkx.A02;
                montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c29007Dkx.A01;
                C0AX.A01(objA00);
                if (AnonymousClass001.A1U(objA00)) {
                    z = false;
                } else {
                    Intent intent = new Intent("com.facebook.share.MESSENGER_FB_SHARING");
                    intent.addFlags(1);
                    A02(intent, C0RG.A0j);
                    C273418w.A0G(montageInspirationAppSwitchLauncherImpl.A02);
                    intent.putExtra("com.facebook.platform.extra.SHOULD_FINISH_AFTER_SUCCESS", C18N.A1X(C1CO.A05(btk2.A02), 72341328170130215L));
                    C09a.A00().A0C().A0B((Context) btk2.A00, intent);
                }
                return Boolean.valueOf(z);
            }
            btk2 = (BTK) c29007Dkx.A02;
            montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        if (AnonymousClass001.A1U(objA00)) {
            JWA jwa = (JWA) C273418w.A0D(montageInspirationAppSwitchLauncherImpl.A01);
            Context context2 = (Context) btk2.A00;
            EnumC39768Iub enumC39768Iub2 = EnumC39768Iub.A02;
            C6HV c6hv2 = (C6HV) btk2.A01;
            MessengerStoryCreationLoggerData messengerStoryCreationLoggerData2 = (MessengerStoryCreationLoggerData) btk2.A03;
            c29007Dkx.A01 = montageInspirationAppSwitchLauncherImpl;
            c29007Dkx.A02 = btk2;
            c29007Dkx.A00 = 2;
            objA00 = jwa.A00(context2, enumC39768Iub2, c6hv2, messengerStoryCreationLoggerData2, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
            if (AnonymousClass001.A1U(objA00)) {
            }
            return Boolean.valueOf(z);
        }
        z = false;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b A[PHI: r2 r7
      0x012b: PHI (r2v4 X.IEw) = (r2v3 X.IEw), (r2v5 X.IEw) binds: [B:44:0x0129, B:15:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r7v5 com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl) = 
      (r7v4 com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl)
      (r7v6 com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl)
     binds: [B:44:0x0129, B:15:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A04(C38287IEw c38287IEw, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        EnumC39768Iub enumC39768Iub;
        MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl;
        boolean zA1U;
        int i;
        Integer numA0k;
        int i2;
        boolean z;
        String path;
        List listA0w;
        Uri uri;
        String path2;
        C38287IEw c38287IEw2 = c38287IEw;
        if (C22712AqD.A02(19, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i3 = c22712AqD.A00;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i3 - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 19);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i4 = c22712AqD.A00;
        if (i4 == 0) {
            C0AX.A01(objA00);
            enumC39768Iub = c38287IEw2.A07 == C0RG.A01 ? EnumC39768Iub.A03 : EnumC39768Iub.A04;
            FbUserSession fbUserSession = c38287IEw2.A03;
            Activity activity = c38287IEw2.A01;
            C6HV c6hv = c38287IEw2.A04;
            MessengerStoryCreationLoggerData messengerStoryCreationLoggerData = c38287IEw2.A05;
            AbstractC22360AkL.A1B(this.A02, fbUserSession);
            String strA0k = C18O.A0k(C1CO.A03(), 72904278123086181L);
            C22712AqD.A00(this, c38287IEw2, enumC39768Iub, c22712AqD, 1);
            objA00 = A00(activity, fbUserSession, enumC39768Iub, this, c6hv, messengerStoryCreationLoggerData, strA0k, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
            montageInspirationAppSwitchLauncherImpl = this;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    enumC39768Iub = (EnumC39768Iub) c22712AqD.A03;
                    c38287IEw2 = (C38287IEw) c22712AqD.A02;
                    montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c22712AqD.A01;
                    C0AX.A01(objA00);
                    zA1U = AnonymousClass001.A1U(objA00);
                    JWA jwa = (JWA) C273418w.A0D(montageInspirationAppSwitchLauncherImpl.A01);
                    Activity activity2 = c38287IEw2.A01;
                    C6HV c6hv2 = c38287IEw2.A04;
                    MessengerStoryCreationLoggerData messengerStoryCreationLoggerData2 = c38287IEw2.A05;
                    c22712AqD.A01 = montageInspirationAppSwitchLauncherImpl;
                    c22712AqD.A02 = c38287IEw2;
                    c22712AqD.A03 = null;
                    if (zA1U) {
                        c22712AqD.A00 = 4;
                        objA00 = jwa.A00(activity2, enumC39768Iub, c6hv2, messengerStoryCreationLoggerData2, c22712AqD);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        if (AnonymousClass001.A1U(objA00)) {
                        }
                        return Boolean.valueOf(z);
                    }
                    c22712AqD.A00 = 3;
                    if (enumC39768Iub == EnumC39768Iub.A02) {
                        i = 2132027573;
                        numA0k = null;
                        i2 = 2132027572;
                    } else {
                        i = 2132027565;
                        numA0k = AbstractC22352AkD.A0k(2132027562);
                        i2 = 2132027563;
                    }
                    objA00 = AbstractC42681u7.A00(c22712AqD, AbstractC43031uk.A00(), new MessengerInspirationAppSwitchDialog$showDialog$2(activity2, enumC39768Iub, EnumC39798Iv5.A03, jwa, c6hv2, messengerStoryCreationLoggerData2, numA0k, null, i, i2, 2132027564));
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    if (!AnonymousClass001.A1U(objA00)) {
                    }
                    return Boolean.valueOf(z);
                }
                if (i4 == 3) {
                    c38287IEw2 = (C38287IEw) c22712AqD.A02;
                    montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c22712AqD.A01;
                    C0AX.A01(objA00);
                    if (!AnonymousClass001.A1U(objA00)) {
                    }
                    return Boolean.valueOf(z);
                }
                if (i4 != 4) {
                    throw AnonymousClass001.A0N();
                }
                c38287IEw2 = (C38287IEw) c22712AqD.A02;
                montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c22712AqD.A01;
                C0AX.A01(objA00);
                if (AnonymousClass001.A1U(objA00)) {
                    z = false;
                } else {
                    Intent intent = new Intent("com.facebook.share.MESSENGER_FB_SHARING");
                    intent.addFlags(1);
                    String str = c38287IEw2.A08;
                    C24750yX.A0G(str, 1);
                    intent.putExtra("composer_session_id", str);
                    Uri uri2 = c38287IEw2.A02;
                    if (uri2 == null || uri2.getPath() == null) {
                        A02(intent, C0RG.A0C);
                    } else {
                        A02(intent, C0RG.A0N);
                        Uri uri3 = c38287IEw2.A02;
                        if (uri3 != null && (path = uri3.getPath()) != null) {
                            Activity activity3 = c38287IEw2.A01;
                            MediaResource mediaResource = c38287IEw2.A06;
                            File fileA0G = AnonymousClass001.A0G(path);
                            String str2 = (String) AbstractC12100Xa.A0W(AbstractC18130li.A0N(path, new String[]{"."}, 0));
                            if (C24750yX.areEqual(str2, "tmp")) {
                                if (mediaResource == null || (uri = mediaResource.A0G) == null || (path2 = uri.getPath()) == null || (listA0w = C18O.A0w(path2, ".", 0)) == null) {
                                    listA0w = C17700kr.A00;
                                }
                                if (listA0w.size() > 1) {
                                    str2 = (String) AbstractC12100Xa.A0W(listA0w);
                                }
                            }
                            if (C24750yX.areEqual(str2, "tmp")) {
                                if ((mediaResource != null ? mediaResource.A0R : null) == C5VO.A0G) {
                                    str2 = "jpg";
                                } else {
                                    if ((mediaResource != null ? mediaResource.A0R : null) == C5VO.A0I) {
                                        str2 = "mp4";
                                    }
                                }
                            }
                            C0MD c0md = new C0MD();
                            String strA00 = AbstractC12610aP.A00(fileA0G);
                            C24750yX.A0C(strA00);
                            C0MD.A06(activity3, c0md, C0XS.A03, strA00, str2);
                            C09370Kj c09370KjA0A = c0md.A0A();
                            AbstractC12610aP.A01(fileA0G, c09370KjA0A);
                            C12410Yz c12410Yz = new C12410Yz();
                            C12950b3 c12950b3 = new C12950b3();
                            c12950b3.A00 = c09370KjA0A;
                            c12950b3.A01 = c12410Yz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ArrayList<? extends Parcelable> arrayListA1D = AbstractC16250gj.A1D(c12950b3.A00(activity3));
                            intent.putParcelableArrayListExtra(AnonymousClass000.A00(1), arrayListA1D);
                            A01(activity3, "com.facebook.katana", arrayListA1D);
                            A01(activity3, AnonymousClass000.A00(28), arrayListA1D);
                        }
                    }
                    C273418w.A0G(montageInspirationAppSwitchLauncherImpl.A02);
                    intent.putExtra("com.facebook.platform.extra.SHOULD_FINISH_AFTER_SUCCESS", C18N.A1X(C1CO.A05(c38287IEw2.A03), 72341328170064678L));
                    C09a.A00().A0C().A0A(c38287IEw2.A01, intent, c38287IEw2.A00);
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            enumC39768Iub = (EnumC39768Iub) c22712AqD.A03;
            c38287IEw2 = (C38287IEw) c22712AqD.A02;
            montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        if (AnonymousClass001.A1U(objA00)) {
            ListenableFuture listenableFutureA0D = ((C45611zV) C273418w.A0D(montageInspirationAppSwitchLauncherImpl.A00)).A0D(c38287IEw2.A01, c38287IEw2.A03);
            C22712AqD.A00(montageInspirationAppSwitchLauncherImpl, c38287IEw2, enumC39768Iub, c22712AqD, 2);
            objA00 = C5L7.A00(listenableFutureA0D, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
            zA1U = AnonymousClass001.A1U(objA00);
            JWA jwa2 = (JWA) C273418w.A0D(montageInspirationAppSwitchLauncherImpl.A01);
            Activity activity22 = c38287IEw2.A01;
            C6HV c6hv22 = c38287IEw2.A04;
            MessengerStoryCreationLoggerData messengerStoryCreationLoggerData22 = c38287IEw2.A05;
            c22712AqD.A01 = montageInspirationAppSwitchLauncherImpl;
            c22712AqD.A02 = c38287IEw2;
            c22712AqD.A03 = null;
            if (zA1U) {
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
