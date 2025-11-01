package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dls */
/* loaded from: classes6.dex */
public final class C29030Dls extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1450$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29030Dls(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1450$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A04 = str;
        this.A05 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        boolean z;
        int i;
        Object obj4;
        String str2;
        Object obj5;
        Object obj6;
        boolean z2;
        int i2;
        switch (this.f1450$t) {
            case 0:
                obj2 = this.A03;
                obj3 = this.A02;
                str = this.A04;
                z = this.A05;
                i = 0;
                C29030Dls c29030Dls = new C29030Dls(obj2, obj3, str, interfaceC09350Kg, i, z);
                c29030Dls.A01 = obj;
                return c29030Dls;
            case 1:
                z = this.A05;
                obj2 = this.A03;
                str = this.A04;
                obj3 = this.A02;
                i = 1;
                C29030Dls c29030Dls2 = new C29030Dls(obj2, obj3, str, interfaceC09350Kg, i, z);
                c29030Dls2.A01 = obj;
                return c29030Dls2;
            case 2:
                obj4 = this.A03;
                str2 = this.A04;
                obj5 = this.A02;
                obj6 = this.A01;
                z2 = this.A05;
                i2 = 2;
                return new C29030Dls(obj4, obj5, obj6, str2, interfaceC09350Kg, i2, z2);
            case 3:
                obj4 = this.A03;
                obj6 = this.A01;
                str2 = this.A04;
                obj5 = this.A02;
                z2 = this.A05;
                i2 = 3;
                return new C29030Dls(obj4, obj5, obj6, str2, interfaceC09350Kg, i2, z2);
            case 4:
                obj4 = this.A03;
                obj5 = this.A02;
                str2 = this.A04;
                z2 = this.A05;
                obj6 = this.A01;
                i2 = 4;
                return new C29030Dls(obj4, obj5, obj6, str2, interfaceC09350Kg, i2, z2);
            case 5:
                obj4 = this.A03;
                obj6 = this.A01;
                obj5 = this.A02;
                str2 = this.A04;
                z2 = this.A05;
                i2 = 5;
                return new C29030Dls(obj4, obj5, obj6, str2, interfaceC09350Kg, i2, z2);
            default:
                return new C29030Dls(this.A03, this.A02, this.A04, interfaceC09350Kg, 6, this.A05);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29030Dls) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0279 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02c6  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C5RU c5ru;
        String str;
        C0AY c0ay;
        InterfaceC17470kT interfaceC17470kT;
        Object objEmit;
        ImagineEditRepository imagineEditRepository;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        ImagineError unknown;
        JGU jgu;
        Object objA00 = obj;
        switch (this.f1450$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        interfaceC17470kT = (InterfaceC17470kT) this.A01;
                        C0AX.A01(objA00);
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                interfaceC17470kT = (InterfaceC17470kT) this.A01;
                CWw cWw = (CWw) this.A03;
                UgcAiBotPickerFetchSectionService ugcAiBotPickerFetchSectionService = cWw.A01;
                FbUserSession fbUserSession = cWw.A00;
                String str2 = this.A04;
                boolean z = this.A05;
                this.A01 = interfaceC17470kT;
                this.A00 = 1;
                objA00 = ugcAiBotPickerFetchSectionService.A00(fbUserSession, str2, this, z);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                this.A01 = null;
                this.A00 = 2;
                objEmit = interfaceC17470kT.emit(objA00, this);
                if (objEmit == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(objA00);
                    InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A01;
                    boolean z2 = this.A05;
                    BSM bsm = z2 ? (BSM) ((C27840D9e) this.A03).A09.get(this.A04) : null;
                    long jA06 = AnonymousClass001.A06();
                    C27840D9e c27840D9e = (C27840D9e) this.A03;
                    C273418w.A0G(c27840D9e.A01);
                    FbUserSession fbUserSession2 = c27840D9e.A00;
                    long jA0B = C18N.A0B(AbstractC93734aB.A0o(fbUserSession2, 0), 72621686461694781L);
                    if (bsm == null || jA06 - bsm.A00 >= jA0B) {
                        Map map = c27840D9e.A09;
                        String str3 = this.A04;
                        map.remove(str3);
                        AbstractC22357AkI.A0O(c27840D9e.A03).A0C("graphql_query_start");
                        AbstractC22357AkI.A0O(c27840D9e.A03).A0D("graphql_query_start");
                        AbstractC22357AkI.A0O(c27840D9e.A03).A0G("bot_id", str3);
                        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = c27840D9e.A05;
                        Object obj2 = this.A02;
                        C24750yX.A0G(obj2, 0);
                        C24750yX.A0G(str3, 2);
                        C0G7 c0g7A00 = C0G6.A00(new C29019DlS(aiBotImmersivePreviewFetchService, fbUserSession2, obj2, str3, null, 0, z2));
                        C43254Kbh c43254Kbh = new C43254Kbh(c27840D9e, interfaceC17470kT2, str3, 0);
                        this.A00 = 2;
                        objEmit = c0g7A00.collect(c43254Kbh, this);
                    } else {
                        AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(c27840D9e.A03), "single_bot_immersive_query_local_cache_hit", 283774750);
                        BTP btp = new BTP(DKI.A00, C24750yX.A07(bsm.A01), 4);
                        this.A00 = 1;
                        objEmit = interfaceC17470kT2.emit(btp, this);
                    }
                    if (objEmit == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C23109AxG c23109AxG = (C23109AxG) this.A03;
                C81093pf c81093pf = c23109AxG.A04;
                String str4 = this.A04;
                C24750yX.A0G(str4, 0);
                C81093pf.A00(c81093pf).markerStart(283774750, true);
                C81093pf.A06(c81093pf, "entry_point", str4, 283774750);
                C27840D9e c27840D9e2 = c23109AxG.A05;
                Context contextA08 = AbstractC22353AkE.A08(c23109AxG.A00);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                String strValueOf = String.valueOf(threadKey != null ? AbstractC22352AkD.A0l(threadKey.A02) : null);
                boolean z3 = this.A05;
                C24750yX.A0H(lifecycleOwner, 1, strValueOf);
                C22479AmJ c22479AmJ = new C22479AmJ(BTP.A01(AbstractC22356AkH.A13(lifecycleOwner), new C07400Ar(new C29030Dls(c27840D9e2, contextA08, strValueOf, null, 1, z3))), 5);
                C22938AuA c22938AuA = new C22938AuA(this.A01, c23109AxG, null, 9);
                this.A00 = 1;
                objEmit = C0B1.A00(this, c22938AuA, c22479AmJ);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 3:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA00);
                    C23086Awr c23086Awr = (C23086Awr) this.A03;
                    CSA csa = (CSA) C273418w.A0D(c23086Awr.A01);
                    AbstractC22353AkE.A17(c23086Awr.A00);
                    String str5 = this.A04;
                    boolean z4 = this.A05;
                    this.A00 = 1;
                    objA00 = csa.A01.A02(csa.A00, str5, this, z4);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                BTD btd = (BTD) objA00;
                C0WC c0wc = ((C23086Awr) this.A03).A04;
                do {
                } while (!c0wc.AH4(c0wc.getValue(), new BTD(btd.A01, btd.A00, btd.A02, 2, btd.A03)));
                return C0Es.A00;
            case 4:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                boolean z5 = false;
                if (i4 == 0) {
                    C0AX.A01(objA00);
                    CuckooApiManager cuckooApiManager = (CuckooApiManager) this.A03;
                    CuckooApiManager.A01("opt_in", null, null);
                    String str6 = ((User) C273418w.A0D(cuckooApiManager.A00)).A17;
                    C24750yX.A0C(str6);
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(cuckooApiManager.A01);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 2);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new S0X(mailboxFeatureA0Z, mailboxFutureImplA04, str6, 2), false);
                    this.A00 = 1;
                    objA00 = C2C2.A00(mailboxFutureImplA04, this);
                    if (objA00 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i4 != 1) {
                        C0AX.A01(objA00);
                        c5ru = (C5RU) objA00;
                        if (c5ru.A00 != 0) {
                            z5 = true;
                            str = "opt_in_success";
                        } else {
                            str = "opt_in_failure";
                        }
                        CuckooApiManager.A01(str, c5ru.A01, c5ru.A02);
                        return Boolean.valueOf(z5);
                    }
                    C0AX.A01(objA00);
                }
                Number number = (Number) ((MailboxNullable) objA00).value;
                if (number == null) {
                    C18960nH.A0E("CuckooApiManager", "Failed to fetch wa device id");
                    CuckooApiManager.A01("opt_in_failure", null, "Failed to fetch wa device id");
                    return Boolean.valueOf(z5);
                }
                Integer numA0k = AbstractC22352AkD.A0k(number.intValue());
                CBS cbsA00 = CuckooApiManager.A00((CuckooApiManager) this.A03);
                int iIntValue = numA0k.intValue();
                C4AO c4ao = cbsA00.A04(this.A04, (List) this.A02, iIntValue, ((CJN) this.A01).ordinal(), this.A05).A01;
                C24750yX.A0C(c4ao);
                this.A00 = 2;
                objA00 = C2C2.A00(c4ao, this);
                if (objA00 == c0ay3) {
                    return c0ay3;
                }
                c5ru = (C5RU) objA00;
                if (c5ru.A00 != 0) {
                }
                CuckooApiManager.A01(str, c5ru.A01, c5ru.A02);
                return Boolean.valueOf(z5);
            case 5:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C42021Jtx c42021Jtx = (C42021Jtx) this.A03;
                String str7 = ((C41974Jss) ((Map.Entry) this.A01).getValue()).A04;
                Integer num = (Integer) this.A02;
                String str8 = this.A04;
                boolean z6 = this.A05;
                Integer num2 = C0RG.A00;
                boolean zA00 = D1I.A00();
                boolean zA01 = D1I.A01();
                this.A00 = 1;
                objEmit = C42021Jtx.A02(c42021Jtx, num, num2, str7, str8, null, this, false, z6, zA00, zA01);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            default:
                C0AY c0ay4 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA00);
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A02;
                    if (interfaceC880948m != null && interfaceC880948m.BV1()) {
                        this.A00 = 1;
                        if (interfaceC880948m.Bcs(this) == c0ay4) {
                            return c0ay4;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        imagineGeneratedMediaA05 = (ImagineGeneratedMedia) this.A01;
                        C0AX.A01(objA00);
                        jgu = (JGU) objA00;
                        if (!(jgu instanceof C25860CHg)) {
                            ((ImagineEditRepository) this.A03).A0D(new C41762Jn7(null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, imagineGeneratedMediaA05, this.A04, true, false), null);
                            return C0Es.A00;
                        }
                        if (!(jgu instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        imagineEditRepository = (ImagineEditRepository) this.A03;
                        unknown = (ImagineError) ((C39433Iox) jgu).A00;
                        ImagineEditRepository.A02(imagineEditRepository, unknown);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                }
                imagineEditRepository = (ImagineEditRepository) this.A03;
                imagineGeneratedMediaA05 = imagineEditRepository.A05();
                if (imagineGeneratedMediaA05 == null) {
                    unknown = new ImagineError.Unknown(AbstractC165597oP.A00(353), true);
                    ImagineEditRepository.A02(imagineEditRepository, unknown);
                    return C0Es.A00;
                }
                ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
                String str9 = this.A04;
                boolean z7 = this.A05;
                this.A01 = imagineGeneratedMediaA05;
                this.A00 = 2;
                objA00 = imagineNetworkService.A0B(imagineGeneratedMediaA05, str9, this, z7);
                if (objA00 == c0ay4) {
                    return c0ay4;
                }
                jgu = (JGU) objA00;
                if (!(jgu instanceof C25860CHg)) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29030Dls(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1450$t = i;
        this.A03 = obj;
        this.A04 = str;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A05 = z;
    }
}
