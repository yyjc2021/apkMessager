package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlu */
/* loaded from: classes6.dex */
public final class C29032Dlu extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1452$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29032Dlu(Context context, FbUserSession fbUserSession, L8C l8c, C37971kW c37971kW, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1452$t = 1;
        this.A04 = c37971kW;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = l8c;
        this.A06 = str;
        this.A05 = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        Object obj4;
        String str2;
        int i;
        switch (this.f1452$t) {
            case 0:
                obj2 = this.A04;
                obj3 = this.A03;
                str = this.A05;
                obj4 = this.A02;
                str2 = this.A06;
                i = 0;
                break;
            case 1:
                C37971kW c37971kW = (C37971kW) this.A04;
                return new C29032Dlu((Context) this.A02, (FbUserSession) this.A03, (L8C) this.A01, c37971kW, this.A06, this.A05, interfaceC09350Kg);
            default:
                obj4 = this.A02;
                obj2 = this.A04;
                str = this.A05;
                obj3 = this.A03;
                str2 = this.A06;
                i = 2;
                break;
        }
        C29032Dlu c29032Dlu = new C29032Dlu(obj2, obj3, obj4, str, str2, interfaceC09350Kg, i);
        c29032Dlu.A01 = obj;
        return c29032Dlu;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29032Dlu) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007c  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC17470kT interfaceC17470kT;
        InterfaceC44543KyP interfaceC44543KyPA01;
        EnumC1081956b[] enumC1081956bArr;
        EnumC1081956b enumC1081956b;
        EnumC1081956b enumC1081956b2;
        Object objA02 = obj;
        switch (this.f1452$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA02);
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    C26186CWx c26186CWx = (C26186CWx) this.A04;
                    AiBotCreationService aiBotCreationService = c26186CWx.A01;
                    Context context = (Context) this.A03;
                    FbUserSession fbUserSession = c26186CWx.A00;
                    String str = this.A05;
                    C26747Ciu c26747Ciu = (C26747Ciu) this.A02;
                    String str2 = this.A06;
                    this.A01 = interfaceC17470kT;
                    this.A00 = 1;
                    objA02 = aiBotCreationService.A02(context, fbUserSession, c26747Ciu, str, str2, this);
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                } else if (i != 1) {
                    C0AX.A01(objA02);
                    break;
                } else {
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    C0AX.A01(objA02);
                }
                this.A01 = null;
                this.A00 = 2;
                if (interfaceC17470kT.emit(objA02, this) == c0ay) {
                    return c0ay;
                }
                break;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C37971kW c37971kW = (C37971kW) this.A04;
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                Context context2 = (Context) this.A02;
                c37971kW.A07(context2, fbUserSession2, (L8C) this.A01, c37971kW.A06(context2, fbUserSession2), this.A06, this.A05);
                break;
            default:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA02);
                    C4D0 c4d0 = (C4D0) this.A01;
                    List list = ((C44871L9k) this.A02).A00;
                    String str3 = (String) list.get(0);
                    String str4 = (String) list.get(1);
                    interfaceC44543KyPA01 = LDQ.A01(list.get(2));
                    Context context3 = HY0.A00().A00;
                    C24750yX.A0C(context3);
                    EnumC1081956b enumC1081956bA01 = AbstractC1081856a.A01(HY0.A00().A00.getPackageName());
                    C41647Jl4 c41647Jl4 = (C41647Jl4) this.A04;
                    HY0.A00();
                    C24750yX.A0G(enumC1081956bA01, 0);
                    if (str3 != null) {
                        switch (str3.hashCode()) {
                            case -751905909:
                                if (str3.equals("Barcelona")) {
                                    enumC1081956bArr = new EnumC1081956b[1];
                                    enumC1081956b2 = EnumC1081956b.A02;
                                } else {
                                    enumC1081956bArr = new EnumC1081956b[1];
                                    enumC1081956b2 = EnumC1081956b.A0H;
                                }
                                enumC1081956bArr[0] = enumC1081956b2;
                                break;
                            case 69888:
                                if (str3.equals("FRL")) {
                                    enumC1081956bArr = new EnumC1081956b[1];
                                    enumC1081956b2 = EnumC1081956b.A0G;
                                }
                                enumC1081956bArr[0] = enumC1081956b2;
                                break;
                            case 561774310:
                                if (str3.equals("Facebook")) {
                                    enumC1081956bArr = new EnumC1081956b[]{EnumC1081956b.A03, EnumC1081956b.A0B};
                                    break;
                                }
                                enumC1081956bArr = new EnumC1081956b[1];
                                enumC1081956b2 = EnumC1081956b.A0H;
                                enumC1081956bArr[0] = enumC1081956b2;
                                break;
                            case 567859955:
                                if (str3.equals("Messenger")) {
                                    enumC1081956bArr = new EnumC1081956b[1];
                                    enumC1081956b2 = EnumC1081956b.A0B;
                                }
                                enumC1081956bArr[0] = enumC1081956b2;
                                break;
                            case 2032871314:
                                if (str3.equals("Instagram")) {
                                    enumC1081956bArr = new EnumC1081956b[1];
                                    enumC1081956b2 = EnumC1081956b.A09;
                                }
                                enumC1081956bArr[0] = enumC1081956b2;
                                break;
                        }
                    } else {
                        enumC1081956bArr = (enumC1081956bA01 == EnumC1081956b.A0F || enumC1081956bA01 == EnumC1081956b.A0E || enumC1081956bA01 == (enumC1081956b = EnumC1081956b.A0G)) ? new EnumC1081956b[]{EnumC1081956b.A03, EnumC1081956b.A09, EnumC1081956b.A0B} : new EnumC1081956b[]{EnumC1081956b.A03, EnumC1081956b.A09, enumC1081956b, EnumC1081956b.A0B, EnumC1081956b.A02};
                    }
                    Set setA06 = AbstractC23750vr.A06(enumC1081956bArr);
                    String str5 = this.A05;
                    C118825ig c118825ig = ((C36624HaZ) this.A03).A03;
                    String str6 = this.A06;
                    this.A01 = interfaceC44543KyPA01;
                    this.A00 = 1;
                    objA02 = C41647Jl4.A00(context3, c118825ig, str4, str5, str6, setA06, this, c4d0, enumC1081956bA01, c41647Jl4);
                    if (objA02 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC44543KyPA01 = (InterfaceC44543KyP) this.A01;
                    C0AX.A01(objA02);
                }
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(objA02, 0);
                AbstractC36680HbT.A00((C36624HaZ) this.A03, c36443HSz.A01(), interfaceC44543KyPA01);
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29032Dlu(Object obj, Object obj2, Object obj3, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1452$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A05 = str;
        this.A02 = obj3;
        this.A06 = str2;
    }
}
