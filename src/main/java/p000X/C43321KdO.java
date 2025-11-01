package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KdO */
/* loaded from: classes8.dex */
public final class C43321KdO extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2511$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43321KdO(AvatarDetailConfigRepository avatarDetailConfigRepository, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2511$t = 3;
        this.A02 = avatarDetailConfigRepository;
        this.A04 = str;
        this.A03 = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        String str2;
        int i;
        switch (this.f2511$t) {
            case 0:
                obj2 = this.A02;
                str = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                i = 0;
                break;
            case 1:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                str2 = this.A04;
                i = 1;
                break;
            case 2:
                obj2 = this.A02;
                str = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                i = 2;
                break;
            case 3:
                C43321KdO c43321KdO = new C43321KdO((AvatarDetailConfigRepository) this.A02, this.A04, this.A03, interfaceC09350Kg);
                c43321KdO.A01 = obj;
                return c43321KdO;
            case 4:
                obj2 = this.A02;
                obj3 = this.A01;
                str2 = this.A04;
                str = this.A03;
                i = 4;
                break;
            case 5:
                obj3 = this.A01;
                obj2 = this.A02;
                str2 = this.A04;
                str = this.A03;
                i = 5;
                break;
            case 6:
                obj2 = this.A02;
                str = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A02;
                str = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                i = 7;
                break;
            default:
                obj2 = this.A02;
                str = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                i = 8;
                break;
        }
        return new C43321KdO(obj2, obj3, str, str2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43321KdO) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x0146, code lost:
    
        if (r0 != r1) goto L179;
     */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x03b4  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        InterfaceC44213Ksv c49114Ngk;
        IABBwPayPalExtension iABBwPayPalExtension;
        String str;
        Set set;
        Iterator it;
        C0AY c0ay;
        Object objA00;
        Object objBQm = obj;
        switch (this.f2511$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objBQm);
                    C45181LUz c45181LUz = (C45181LUz) this.A02;
                    Context context = c45181LUz.mContext;
                    String strA00 = C45181LUz.A00(c45181LUz);
                    NKm nKm = (NKm) c45181LUz.A07.getValue();
                    InterfaceC50561OYr interfaceC50561OYr = c45181LUz.A04;
                    C24750yX.A0G(strA00, 2);
                    C1BN.A0A();
                    long jA0B = C18N.A0B(C1CO.A03(), 72622094474937288L);
                    String strA0k = C18O.A0k(C1CO.A03(), 72903569451712781L);
                    String strA0k2 = C18O.A0k(C1CO.A03(), 72903569451778318L);
                    ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324617187514112L);
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36324617187841797L);
                    MQ2 mq2 = null;
                    if (context != null) {
                        CIL cil = new CIL(strA00);
                        if (interfaceC50561OYr != null) {
                            mq2 = new MQ2();
                            mq2.A01 = interfaceC50561OYr;
                            mq2.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        c49114Ngk = new MfaRequestHandler(context, mq2, nKm, cil, strA0k, strA0k2, jA0B, zA1X);
                    } else {
                        c49114Ngk = new C49114Ngk();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    InterfaceC44213Ksv interfaceC44213Ksv = c49114Ngk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String str2 = this.A03;
                    String str3 = this.A04;
                    IABAdsContext iABAdsContext = c45181LUz.A05;
                    String str4 = (iABAdsContext == null || (iABBwPayPalExtension = iABAdsContext.A05) == null) ? null : iABBwPayPalExtension.A02;
                    this.A00 = 1;
                    objBQm = interfaceC44213Ksv.BQm(str2, str3, str4, this);
                    if (objBQm == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                }
                str = (String) objBQm;
                if (((C45181LUz) this.A02).A03 != null) {
                    JKA jka = (JKA) this.A01;
                    boolean zA0U = C24750yX.A0U(str, jka);
                    set = NGH.A01;
                    if ((set instanceof Collection) || !set.isEmpty()) {
                        it = set.iterator();
                        while (it.hasNext() && !AbstractC18130li.A0V(str, AnonymousClass001.A0h(it), zA0U)) {
                        }
                    }
                    if (NC9.A0o.A01()) {
                        throw AnonymousClass001.A0q(AnonymousClass000.A00(53));
                    }
                    jka.A00.postMessage(str);
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                try {
                } catch (Exception e) {
                    C18960nH.A0H("MfaBaseIabController", AbstractC10760Rg.A0Z("Failed to set MFA credential cookies for domain: ", this.A03), e);
                }
                if (i2 == 0) {
                    C0AX.A01(objBQm);
                    MfaPlatformCredentialManager mfaPlatformCredentialManager = (MfaPlatformCredentialManager) ((C45181LUz) this.A02).A08.invoke((Context) this.A01);
                    if (mfaPlatformCredentialManager != null) {
                        String str5 = this.A03;
                        this.A00 = 1;
                        objBQm = MfaPlatformCredentialManager.A00(mfaPlatformCredentialManager, str5, this);
                        if (objBQm == c0ay3) {
                            return c0ay3;
                        }
                    }
                    return C0Es.A00;
                }
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objBQm);
                MZT mzt = (MZT) objBQm;
                if (mzt != null) {
                    String str6 = this.A04;
                    Context context2 = (Context) this.A01;
                    C45181LUz c45181LUz2 = (C45181LUz) this.A02;
                    String str7 = this.A03;
                    NP8 np8 = NP8.A00;
                    Set setA06 = c45181LUz2.A06();
                    String str8 = mzt.A02;
                    String str9 = mzt.A00;
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(c45181LUz2.A02);
                    boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324617187776260L);
                    C18Q.A0J(1, context2, setA06, str8, str9);
                    C24750yX.A0G(str7, 5);
                    if (str6 != null) {
                        try {
                            if (str6.length() != 0) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                if (NP8.A04(str7, "login_email", str8)) {
                                    arrayListA0t.add(np8.A05(str7, str8));
                                }
                                if (NP8.A04(str7, setA06.contains(str7) ? AbstractC44809L6o.A00(277) : AbstractC44809L6o.A00(179), str9)) {
                                    arrayListA0t.add(np8.A06(str7, str9, setA06));
                                }
                                if (!arrayListA0t.isEmpty()) {
                                    AbstractC48728NNx.A03(context2, C05A.A03(AbstractC93754aD.A1b(str7, arrayListA0t)), true);
                                    if (zA1X2) {
                                        NP8.A03();
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                C0AY c0ay4 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objBQm);
                    C42342K3v c42342K3v = ((C45173LUq) this.A02).A02;
                    String str10 = this.A03;
                    String str11 = this.A04;
                    this.A00 = 1;
                    objBQm = c42342K3v.A00.BQm(str10, str11, null, this);
                    if (objBQm == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                }
                str = (String) objBQm;
                JKA jka2 = (JKA) this.A01;
                boolean zA0U2 = C24750yX.A0U(str, jka2);
                set = NGH.A01;
                if (set instanceof Collection) {
                    it = set.iterator();
                    while (it.hasNext()) {
                        break;
                    }
                    if (NC9.A0o.A01()) {
                    }
                    break;
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                    return obj;
                }
                C0AX.A01(objBQm);
                C4D0 c4d0 = (C4D0) this.A01;
                Object obj2 = this.A02;
                C22550AnU c22550AnU = new C22550AnU(obj2, this.A04, null, 21);
                C0AR c0ar = C0AR.A00;
                Integer num = C0RG.A00;
                List listA1H = AbstractC16250gj.A1H(AbstractC42681u7.A01(num, c0ar, c22550AnU, c4d0), AbstractC42681u7.A01(num, c0ar, new C22550AnU(obj2, this.A03, null, 22), c4d0));
                this.A00 = 1;
                Object objA002 = AbstractC126935yV.A00(listA1H, this);
                return objA002 != c0ay ? objA002 : c0ay;
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 == 1) {
                        C0AX.A01(objBQm);
                    }
                    C0AX.A01(objBQm);
                    return C0Es.A00;
                }
                C0AX.A01(objBQm);
                C23104AxB c23104AxB = (C23104AxB) this.A02;
                MagicModGenerateImageService magicModGenerateImageService = (MagicModGenerateImageService) C273418w.A0D(c23104AxB.A02);
                FbUserSession fbUserSession2 = c23104AxB.A00;
                String str12 = this.A04;
                String str13 = this.A03;
                C24750yX.A0G(str12, 1);
                C24750yX.A0G(str13, 2);
                Integer num2 = C0RG.A00;
                this.A00 = 1;
                if (C29007Dkx.A03(24, this)) {
                    throw AnonymousClass001.A0R("i4");
                }
                C29007Dkx c29007Dkx = new C29007Dkx(magicModGenerateImageService, this, 24);
                objBQm = c29007Dkx.A03;
                int i6 = c29007Dkx.A00;
                if (i6 == 0) {
                    C0AX.A01(objBQm);
                    MagicModGenerateImageService.A02(magicModGenerateImageService, num2);
                    c29007Dkx.A01 = magicModGenerateImageService;
                    c29007Dkx.A02 = fbUserSession2;
                    c29007Dkx.A00 = 1;
                    objBQm = MagicModGenerateImageService.A00(fbUserSession2, AbstractC41097Jc6.A00(AbstractC22352AkD.A0H(128), num2, "src_opaque_token_handle", str13, str12), magicModGenerateImageService, str12, c29007Dkx);
                    if (objBQm == c0ay) {
                        objBQm = c0ay;
                    }
                    if (objBQm == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i6 != 1 && i6 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    magicModGenerateImageService = (MagicModGenerateImageService) c29007Dkx.A01;
                    C0AX.A01(objBQm);
                }
                MagicModGenerateImageService.A03(magicModGenerateImageService, objBQm instanceof C23966BVf);
                if (objBQm == c0ay) {
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C22380Akg c22380Akg = new C22380Akg(objBQm, this.A02, (InterfaceC09350Kg) null, 14);
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                break;
            case 5:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(objBQm);
                    }
                    C0AX.A01(objBQm);
                    return C0Es.A00;
                }
                C0AX.A01(objBQm);
                C166767qn c166767qn = (C166767qn) this.A01;
                EnumC170477xf enumC170477xf = EnumC170477xf.A03;
                this.A00 = 1;
                objBQm = c166767qn.A00(enumC170477xf);
                if (objBQm == c0ay) {
                    return c0ay;
                }
                C43255Kbi c43255Kbi = new C43255Kbi(this.A02, this.A04, this.A03, 0);
                this.A00 = 2;
                objA00 = ((InterfaceC17500kW) objBQm).collect(c43255Kbi, this);
                break;
            case 6:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objBQm);
                    ImagineGenerationImageRepository imagineGenerationImageRepository = ((C37455Hqz) this.A02).A08;
                    String str14 = this.A03;
                    if (str14 == null) {
                        str14 = "";
                    }
                    String str15 = this.A04;
                    String str16 = str15 != null ? str15 : "";
                    EnumC39840Ivl enumC39840Ivl = (EnumC39840Ivl) this.A01;
                    this.A00 = 1;
                    objA00 = imagineGenerationImageRepository.A05(enumC39840Ivl, str14, str16, this);
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                    return C0Es.A00;
                }
            case 7:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objBQm);
                    C37453Hqx c37453Hqx = (C37453Hqx) this.A02;
                    ImagineEditCanvasRepository imagineEditCanvasRepository = c37453Hqx.A03;
                    String str17 = this.A03;
                    imagineEditCanvasRepository.A08(C42852KNx.A00, str17);
                    C36447HTf c36447HTfA01 = imagineEditCanvasRepository.A01((MediaEditE2eeParams) this.A01, str17, this.A04);
                    C43259Kbo c43259Kbo = new C43259Kbo(c37453Hqx, str17, 3);
                    this.A00 = 1;
                    objA00 = c36447HTfA01.collect(c43259Kbo, this);
                    break;
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                    return C0Es.A00;
                }
            default:
                C0AY c0ay5 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objBQm);
                    C37446Hqn c37446Hqn = (C37446Hqn) this.A02;
                    FeedbackRepository feedbackRepository = c37446Hqn.A04;
                    String str18 = this.A03;
                    String str19 = this.A04;
                    String strA002 = AbstractC41145Jcu.A00((EnumC39840Ivl) this.A01);
                    String strA01 = AbstractC41145Jcu.A01(c37446Hqn.A06);
                    this.A00 = 1;
                    if (feedbackRepository.A00(str18, str19, strA002, strA01, null, this) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objBQm);
                }
                ((C37446Hqn) this.A02).A09.invoke();
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43321KdO(Object obj, Object obj2, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2511$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = str;
        this.A04 = str2;
    }
}
