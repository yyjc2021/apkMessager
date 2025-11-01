package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi$performDemaskCardQuery$2;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm3 */
/* loaded from: classes6.dex */
public final class C29041Dm3 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1461$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29041Dm3(LifecycleOwner lifecycleOwner, AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1461$t = 3;
        this.A03 = aiBotCreationViewModel;
        this.A01 = lifecycleOwner;
        this.A04 = str;
        this.A05 = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        String str2;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        switch (this.f1461$t) {
            case 0:
                str = this.A05;
                str2 = this.A04;
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 0;
                break;
            case 1:
                obj2 = this.A03;
                str2 = this.A04;
                obj3 = this.A01;
                str = this.A05;
                obj4 = this.A02;
                i = 1;
                break;
            case 2:
                str = this.A05;
                obj2 = this.A03;
                obj4 = this.A02;
                str2 = this.A04;
                obj3 = this.A01;
                i = 2;
                break;
            case 3:
                return new C29041Dm3((LifecycleOwner) this.A01, (AiBotCreationViewModel) this.A03, this.A04, this.A05, interfaceC09350Kg);
            default:
                return new C29041Dm3((C27258CrW) this.A03, this.A05, this.A04, interfaceC09350Kg);
        }
        return new C29041Dm3(obj2, obj3, obj4, str2, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29041Dm3) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x00db, code lost:
    
        if (r1 == r2) goto L218;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[LOOP:1: B:272:0x023e->B:317:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v22, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.File, java.lang.Object] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object value;
        C22456Alw c22456AlwA00;
        Object value2;
        BSa bSa;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object value3;
        BSa bSa2;
        Object value4;
        String str7;
        BSQ bsq;
        List list;
        Object value5;
        C23939BRq c23939BRq;
        String str8;
        C0WC c0wc;
        Object value6;
        C22456Alw c22456Alw;
        Object file;
        String str9;
        Object objA00;
        String str10;
        Object objA002 = obj;
        switch (this.f1461$t) {
            case 0:
                file = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(objA002);
                    String str11 = this.A05;
                    if (str11 != null && str11.length() != 0 && (str10 = this.A04) != null && str10.length() != 0) {
                        CredentialManagerSaveHelper credentialManagerSaveHelper = (CredentialManagerSaveHelper) this.A03;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        this.A00 = 1;
                        objA00 = CredentialManagerSaveHelper.A00(credentialManagerSaveHelper, fbUserSession, str11, str10, this);
                        break;
                    } else {
                        CredentialManagerSaveHelper credentialManagerSaveHelper2 = (CredentialManagerSaveHelper) this.A03;
                        C46786MPs c46786MPs = credentialManagerSaveHelper2.A01;
                        String str12 = c46786MPs.A01;
                        if (str12 != null && str12.length() != 0 && (str9 = c46786MPs.A00) != null && str9.length() != 0) {
                            FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                            this.A00 = 2;
                            objA00 = CredentialManagerSaveHelper.A00(credentialManagerSaveHelper2, fbUserSession2, str12, str9, this);
                            break;
                        }
                    }
                } else {
                    C0AX.A01(objA002);
                }
                C27322Csc c27322Csc = (C27322Csc) this.A02;
                if (c27322Csc != null) {
                    NL0 nl0 = AbstractC48517N8k.A00;
                    Context context = c27322Csc.A00;
                    C36624HaZ c36624HaZ = c27322Csc.A04;
                    InterfaceC44543KyP interfaceC44543KyP = c27322Csc.A05;
                    FragmentActivity fragmentActivity = c27322Csc.A01;
                    C24750yX.A0K(fragmentActivity, C18M.A00(2));
                    EnumC46604MHm enumC46604MHm = c27322Csc.A03.A0K;
                    if (enumC46604MHm == null) {
                        C24750yX.A0O("loginSource");
                        throw C0RU.createAndThrow();
                    }
                    nl0.A02(fragmentActivity, context, c27322Csc.A02, c36624HaZ, interfaceC44543KyP, enumC46604MHm);
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                try {
                    if (i == 0) {
                        C0AX.A01(objA002);
                        FbW3CGraphApi fbW3CGraphApi = (FbW3CGraphApi) this.A03;
                        String str13 = this.A04;
                        M7X m7xA09 = fbW3CGraphApi.A09(str13);
                        BTR btr = fbW3CGraphApi.A07;
                        FbW3CGraphApi.A05(btr, m7xA09);
                        FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                        SecurityProviderEphemeral securityProviderEphemeral = (SecurityProviderEphemeral) btr.A00;
                        C24750yX.A0K(securityProviderEphemeral, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                        String str14 = this.A05;
                        this.A00 = 1;
                        objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new FbW3CGraphApi$performDemaskCardQuery$2(fbUserSession3, fbW3CGraphApi, securityProviderEphemeral, str13, str14, "", null, null, null, false));
                        if (objA002 == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA002);
                    }
                    ((SettableFuture) this.A02).set((String) objA002);
                } catch (Exception e) {
                    ((AbstractC62992t9) this.A02).setException(e);
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                String str15 = this.A05;
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A03;
                if (str15 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel.A0G;
                    do {
                        value6 = c0wc2.getValue();
                        c22456Alw = (C22456Alw) value6;
                    } while (!c0wc2.AH4(value6, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, str15, null, -2752513, 1, false, true, true, false, false, false, false) : null));
                    aiBotCreationViewModel.A0R.D60(C28054DJz.A00);
                    DA3 da3 = (DA3) this.A02;
                    String str16 = this.A04;
                    C2ON c2on = (C2ON) this.A01;
                    C56332fO c56332fOA01 = DA3.A01(da3);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22359AkK.A1E(c2on, c56332fOA01, "backend_profile_creation_success");
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22358AkJ.A0t(str16));
                    }
                } else {
                    C0WC c0wc3 = aiBotCreationViewModel.A0R;
                    BUq bUq = new BUq();
                    bUq.A00 = "Failed to create FB AI profile";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(c0wc3, bUq);
                    DA3 da32 = (DA3) this.A02;
                    String str17 = this.A04;
                    C2ON c2on2 = (C2ON) this.A01;
                    C56332fO c56332fOA012 = DA3.A01(da32);
                    if (C0JZ.A00(c56332fOA012)) {
                        AbstractC22359AkK.A1E(c2on2, c56332fOA012, "backend_profile_creation_failure");
                        AbstractC22356AkH.A18(c56332fOA012, AbstractC22358AkJ.A0t(str17));
                    }
                    AiBotCreationViewModel.A0D(aiBotCreationViewModel);
                }
                return C0Es.A00;
            case 3:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA002);
                    AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A03;
                    CSA csa = (CSA) C273418w.A0D(aiBotCreationViewModel2.A04);
                    AbstractC22353AkE.A17(aiBotCreationViewModel2.A00);
                    String str18 = this.A04;
                    String str19 = this.A05;
                    this.A00 = 1;
                    objA002 = csa.A01.A00(csa.A00, str18, str19, this);
                    if (objA002 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        c23939BRq = (C23939BRq) this.A02;
                        C0AX.A01(objA002);
                        str8 = c23939BRq.A02;
                        if (str8 != null || str8.length() == 0) {
                            c0wc = ((AiBotCreationViewModel) this.A03).A0E;
                            while (!c0wc.AH4(c0wc.getValue(), CJH.A02)) {
                            }
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA002);
                }
                C23939BRq c23939BRq2 = (C23939BRq) objA002;
                AiBotCreationViewModel aiBotCreationViewModel3 = (AiBotCreationViewModel) this.A03;
                if (aiBotCreationViewModel3.A0E.getValue() == CJH.A03) {
                    C0WC c0wc4 = aiBotCreationViewModel3.A0G;
                    do {
                        value = c0wc4.getValue();
                        C22456Alw c22456Alw2 = (C22456Alw) value;
                        if (c22456Alw2 != null) {
                            String str20 = c23939BRq2.A09;
                            String str21 = c23939BRq2.A0A;
                            String str22 = c23939BRq2.A05;
                            String str23 = c23939BRq2.A04;
                            BTM btm = new BTM(str20, str23, null);
                            BTM btm2 = new BTM(str20, str23, null);
                            String str24 = c23939BRq2.A0C;
                            C22381Akh c22381Akh = c23939BRq2.A00;
                            EnumC25983CMd enumC25983CMd = (EnumC25983CMd) c22381Akh.A06;
                            Map map = (Map) c22381Akh.A01;
                            String strA04 = AiBotCreationViewModel.A04(enumC25983CMd, map);
                            if (strA04 == null) {
                                strA04 = "";
                            }
                            c22456AlwA00 = C22456Alw.A00(null, null, c22381Akh, new C22454Alu(strA04, c22381Akh.A07, (List) c22381Akh.A00, (List) c22381Akh.A05, (List) c22381Akh.A03, (List) c22381Akh.A02, (List) c22381Akh.A04, map, 256), btm, btm2, c22456Alw2, str20, str20, str21, str22, str22, str24, str24, c23939BRq2.A02, null, null, -100352, 1, false, false, false, false, false, false, false);
                        } else {
                            c22456AlwA00 = null;
                        }
                    } while (!c0wc4.AH4(value, c22456AlwA00));
                    C0WC c0wc5 = aiBotCreationViewModel3.A0N;
                    do {
                        value2 = c0wc5.getValue();
                        bSa = (BSa) value2;
                        str = c23939BRq2.A09;
                        str2 = c23939BRq2.A0B;
                        str3 = c23939BRq2.A06;
                        str4 = c23939BRq2.A03;
                        str5 = c23939BRq2.A08;
                        str6 = c23939BRq2.A07;
                    } while (!c0wc5.AH4(value2, new BSa(str, bSa.A05, str3, str4, str6, str2, str5, bSa.A08, bSa.A02, bSa.A09)));
                    C0WC c0wc6 = aiBotCreationViewModel3.A0W;
                    do {
                        value3 = c0wc6.getValue();
                        bSa2 = (BSa) value3;
                    } while (!c0wc6.AH4(value3, new BSa(str, bSa2.A05, str3, str4, str6, str2, str5, bSa2.A08, bSa2.A02, bSa2.A09)));
                    C0WC c0wc7 = aiBotCreationViewModel3.A0P;
                    do {
                        value4 = c0wc7.getValue();
                        str7 = c23939BRq2.A0A;
                        bsq = c23939BRq2.A01;
                        list = c23939BRq2.A0D;
                    } while (!c0wc7.AH4(value4, C23960BSx.A01(bsq, (C23960BSx) value4, str, str7, list)));
                    C0WC c0wc8 = aiBotCreationViewModel3.A0X;
                    do {
                        value5 = c0wc8.getValue();
                    } while (!c0wc8.AH4(value5, C23960BSx.A01(bsq, (C23960BSx) value5, str, str7, list)));
                    this.A02 = c23939BRq2;
                    this.A00 = 2;
                    AiBotCreationViewModel.A09(aiBotCreationViewModel3, str4, str, this, true);
                    c23939BRq = c23939BRq2;
                    str8 = c23939BRq.A02;
                    if (str8 != null) {
                        c0wc = ((AiBotCreationViewModel) this.A03).A0E;
                        while (!c0wc.AH4(c0wc.getValue(), CJH.A02)) {
                        }
                    }
                }
                return C0Es.A00;
            default:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    Object obj2 = this.A01;
                    C0AX.A01(objA002);
                    return obj2;
                }
                C0AX.A01(objA002);
                File fileAZT = AbstractC28831Gk.A00(((C27258CrW) this.A03).A00).AZT(null, 789617390);
                if (!fileAZT.exists()) {
                    fileAZT.mkdir();
                }
                file = new File(fileAZT, this.A05);
                if (!file.exists()) {
                    InputStream inputStreamOpenStream = new URL(this.A04).openStream();
                    C24750yX.A0F(inputStreamOpenStream);
                    this.A01 = file;
                    this.A02 = inputStreamOpenStream;
                    this.A00 = 1;
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream((File) file);
                        try {
                            long jA00 = AbstractC267816n.A00(inputStreamOpenStream, fileOutputStream);
                            fileOutputStream.close();
                            Long lA0l = AbstractC22352AkD.A0l(jA00);
                            if (inputStreamOpenStream != null) {
                                inputStreamOpenStream.close();
                            }
                            return lA0l == c0ay3 ? c0ay3 : file;
                        } finally {
                        }
                    } finally {
                    }
                }
                return file;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29041Dm3(Object obj, Object obj2, Object obj3, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1461$t = i;
        this.A03 = obj;
        this.A04 = str;
        this.A01 = obj2;
        this.A05 = str2;
        this.A02 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29041Dm3(C27258CrW c27258CrW, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1461$t = 4;
        this.A03 = c27258CrW;
        this.A05 = str;
        this.A04 = str2;
    }
}
