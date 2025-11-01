package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class O55 implements C4LW {

    /* renamed from: $t */
    public final int f3009$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    @NeverInline
    public O55(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f3009$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A03 = str;
        this.A00 = obj;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "password_saving_success";
            case 1:
                return "password_saving_success_on_feed";
            case 2:
                return "password_saving_failure";
            case 3:
                return "password_saving_session_invalid";
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                return "sms_retriever_failure";
            case 8:
                return "sms_retriever_success";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "password_saving";
            case 1:
                return "registration_existing_login_redirect";
            case 2:
                return "flash_call_spinner";
            default:
                return "sms_retriever";
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3009$t) {
            case 0:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), ""), (InterfaceC44543KyP) this.A01, this.A00);
                break;
            case 1:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), ""), (InterfaceC44543KyP) this.A01, this.A00);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C51718Oyn c51718Oyn = (C51718Oyn) this.A01;
                Throwable th2 = c51718Oyn.A07;
                Throwable th3 = c51718Oyn.A08;
                C54376R3b c54376R3b = (C54376R3b) this.A02;
                c54376R3b.A0E = null;
                C273418w.A06(c54376R3b.A07).softReport("foreground_location_framework", "Location package operation failed", th);
                ((C54046Qn1) C273418w.A0D(c54376R3b.A05)).A06(null, th2, th3);
                break;
            default:
                C24750yX.A0G(th, 0);
                String str = this.A03;
                if (!C24750yX.areEqual(str, "new_to_family_fb_default") && !C24750yX.areEqual(str, "new_to_app_fb_default")) {
                    L8B l8b = (L8B) AbstractC165617oR.A0o(this.A00);
                    HashMap map = (HashMap) this.A02;
                    String message = th.getMessage();
                    C24750yX.A0G(map, 0);
                    Integer num = C0RG.A0J;
                    Integer num2 = C0RG.A01;
                    L8B.A01(L8C.A0A, l8b, num, num2, num2, num2, null, message, map);
                    break;
                } else {
                    C41588Jk4 c41588Jk4 = (C41588Jk4) AbstractC165617oR.A0o(this.A01);
                    String strA0Z = AbstractC10760Rg.A0Z(th.getMessage(), AbstractC22810u3.A00(th));
                    Integer num3 = C0RG.A00;
                    C41588Jk4.A00(c41588Jk4, num3.intValue() != 0 ? "confirmation_flow_state" : "registration_flow_state", A01(num3), num3.intValue() != 0 ? "confirmation_funnel" : "registration_funnel", A00(C0RG.A0C), strA0Z);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableListCopyOf;
        ArrayList arrayListA0v;
        InterfaceC44543KyP interfaceC44543KyP;
        C36443HSz c36443HSzA0Y;
        InterfaceC44543KyP interfaceC44543KyP2;
        C36443HSz c36443HSzA0Y2;
        Integer numValueOf;
        EnumC37701k2 enumC37701k2;
        switch (this.f3009$t) {
            case 0:
                String str = (String) obj;
                if (str != null) {
                    ((C44984LFy) this.A02).A04(this.A03, str);
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                } else {
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    str = "";
                }
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(c36443HSzA0Y, str), interfaceC44543KyP, this.A00);
                return;
            case 1:
                String str2 = (String) obj;
                if (str2 != null) {
                    ((C44984LFy) this.A02).A04(this.A03, str2);
                    interfaceC44543KyP2 = (InterfaceC44543KyP) this.A01;
                    c36443HSzA0Y2 = AbstractC44810L6p.A0Y();
                } else {
                    interfaceC44543KyP2 = (InterfaceC44543KyP) this.A01;
                    c36443HSzA0Y2 = AbstractC44810L6p.A0Y();
                    str2 = "";
                }
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(c36443HSzA0Y2, str2), interfaceC44543KyP2, this.A00);
                return;
            case 2:
                C48212Mw1 c48212Mw1 = (C48212Mw1) obj;
                C51718Oyn c51718Oyn = (C51718Oyn) this.A01;
                Throwable th = c51718Oyn.A07;
                Throwable th2 = c51718Oyn.A08;
                C54376R3b c54376R3b = (C54376R3b) this.A02;
                c54376R3b.A0E = null;
                if (c48212Mw1 != null) {
                    MYM mym = (MYM) C273418w.A0D(c54376R3b.A09);
                    synchronized (mym) {
                        List list = mym.A0B;
                        immutableListCopyOf = ImmutableList.copyOf((Collection) list);
                        list.clear();
                    }
                    C24750yX.A0C(immutableListCopyOf);
                    if (immutableListCopyOf.size() > 0) {
                        immutableListCopyOf.size();
                    }
                    C48673NGf c48673NGf = c48212Mw1.A01;
                    String str3 = c48212Mw1.A0D;
                    Boolean bool = c48212Mw1.A04;
                    C4UK c4uk = c48212Mw1.A02;
                    List list2 = c48212Mw1.A0N;
                    Boolean bool2 = c48212Mw1.A06;
                    C52714Ps6 c52714Ps6 = c48212Mw1.A00;
                    List list3 = c48212Mw1.A0I;
                    List list4 = c48212Mw1.A0H;
                    Boolean bool3 = c48212Mw1.A03;
                    List list5 = c48212Mw1.A0G;
                    Integer num = c48212Mw1.A0A;
                    List list6 = c48212Mw1.A0L;
                    C48212Mw1 c48212Mw12 = new C48212Mw1(c52714Ps6, c48673NGf, c4uk, bool3, bool, c48212Mw1.A05, bool2, c48212Mw1.A07, c48212Mw1.A08, c48212Mw1.A09, num, c48212Mw1.A0B, c48212Mw1.A0C, str3, c48212Mw1.A0E, c48212Mw1.A0F, list5, list4, list3, immutableListCopyOf, c48212Mw1.A0K, list6, c48212Mw1.A0M, list2);
                    String str4 = this.A03;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C48673NGf c48673NGf2 = c48212Mw12.A01;
                    C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(c54376R3b.A05);
                    if (c48673NGf2 == null) {
                        c54046Qn1.A06(c48212Mw12, th, th2);
                        return;
                    }
                    try {
                        C54046Qn1.A04(c54046Qn1, true);
                        C54046Qn1.A02(c54046Qn1, true);
                        C54046Qn1.A03(c54046Qn1, true);
                        C54046Qn1.A05(c54046Qn1, false);
                        c54046Qn1.A03++;
                        C1BN.A09();
                        AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_scan_success");
                        if (abstractC62122riA00 != null) {
                            C54046Qn1.A01(abstractC62122riA00, c54046Qn1, c48212Mw12, null, null, c54046Qn1.A0B.now(), C273418w.A00(c54046Qn1.A0E));
                            abstractC62122riA00.A03();
                        }
                        c54046Qn1.A08 = Long.MIN_VALUE;
                    } catch (IllegalStateException unused) {
                    }
                    c54376R3b.A01.get();
                    Qml qml = (Qml) c54376R3b.A03.get();
                    C42H c42h = (C42H) C273418w.A0D(c54376R3b.A0C);
                    synchronized (c42h) {
                        arrayListA0v = AnonymousClass001.A0v(c42h.A02.values());
                    }
                    qml.A06(fbUserSession, c48212Mw12, str4, arrayListA0v, true);
                    return;
                }
                return;
            default:
                OperationResult operationResult = (OperationResult) obj;
                String str5 = this.A03;
                if (C24750yX.areEqual(str5, "new_to_family_fb_default") || C24750yX.areEqual(str5, "new_to_app_fb_default")) {
                    C41588Jk4 c41588Jk4 = (C41588Jk4) AbstractC165617oR.A0o(this.A01);
                    Integer num2 = C0RG.A00;
                    C41588Jk4.A00(c41588Jk4, num2.intValue() != 0 ? "confirmation_flow_state" : "registration_flow_state", A01(num2), num2.intValue() != 0 ? "confirmation_funnel" : "registration_funnel", A00(num2), null);
                    return;
                }
                L8B l8b = (L8B) AbstractC165617oR.A0o(this.A00);
                HashMap map = (HashMap) this.A02;
                String str6 = null;
                if (operationResult == null || (enumC37701k2 = operationResult.errorCode) == null) {
                    numValueOf = null;
                    if (operationResult != null) {
                    }
                    C24750yX.A0G(map, 0);
                    Integer num3 = C0RG.A0I;
                    Integer num4 = C0RG.A01;
                    L8B.A01(L8C.A0A, l8b, num3, num4, num4, num4, numValueOf == null ? C18N.A0l(numValueOf.intValue()) : null, str6, map);
                    return;
                }
                numValueOf = Integer.valueOf(enumC37701k2.mAsInt);
                str6 = operationResult.errorDescription;
                C24750yX.A0G(map, 0);
                Integer num32 = C0RG.A0I;
                Integer num42 = C0RG.A01;
                L8B.A01(L8C.A0A, l8b, num32, num42, num42, num42, numValueOf == null ? C18N.A0l(numValueOf.intValue()) : null, str6, map);
                return;
        }
    }
}
