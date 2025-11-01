package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlt */
/* loaded from: classes6.dex */
public final class C29031Dlt extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1451$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29031Dlt(C42021Jtx c42021Jtx, Integer num, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1451$t = 2;
        this.A02 = c42021Jtx;
        this.A04 = str;
        this.A01 = num;
        this.A03 = str2;
        this.A05 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        B5T b5t;
        boolean z;
        String str;
        String str2;
        int i;
        switch (this.f1451$t) {
            case 0:
                b5t = (B5T) this.A02;
                z = this.A05;
                str = this.A04;
                str2 = this.A03;
                i = 0;
                break;
            case 1:
                b5t = (B5T) this.A02;
                z = this.A05;
                str = this.A04;
                str2 = this.A03;
                i = 1;
                break;
            default:
                return new C29031Dlt((C42021Jtx) this.A02, (Integer) this.A01, this.A04, this.A03, interfaceC09350Kg, this.A05);
        }
        C29031Dlt c29031Dlt = new C29031Dlt(b5t, str, str2, interfaceC09350Kg, i, z);
        c29031Dlt.A01 = obj;
        return c29031Dlt;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29031Dlt) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0078 A[PHI: r8
      0x0078: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:91:0x0076, B:89:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0082 A[PHI: r8
      0x0082: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String), (r8v4 java.lang.String) binds: [B:91:0x0076, B:93:0x007a, B:95:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List listA1H;
        C22454Alu c22454Alu;
        switch (this.f1451$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BQF bqf = (BQF) this.A01;
                B5T b5t = (B5T) this.A02;
                LithoView lithoView = b5t.A01;
                if (lithoView != null) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5t.A04);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5t.A03);
                    AbstractC27651CzM abstractC27651CzM = b5t.A02;
                    if (abstractC27651CzM == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C22456Alw c22456Alw = bqf.A00;
                    String str = null;
                    if (c22456Alw != null && (c22454Alu = c22456Alw.A04) != null) {
                        str = c22454Alu.A07;
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (c22456Alw == null || (str = c22456Alw.A0J) == null) {
                        String str2 = "";
                        if (c22456Alw != null) {
                            C22454Alu c22454Alu2 = c22456Alw.A04;
                            if (c22454Alu2 == null || (listA1H = (List) c22454Alu2.A04) == null) {
                                listA1H = AbstractC16250gj.A1H("", "", "");
                            }
                            Bundle bundle = b5t.mArguments;
                            Serializable serializable = bundle != null ? bundle.getSerializable("UgcConversationSelectionFragment.entry_point") : null;
                            Serializable serializable2 = serializable instanceof C2ON ? serializable : null;
                            C2ON c2on = C2ON.A0W;
                            boolean zA1W = C18O.A1W(serializable2, c2on);
                            Bundle bundle2 = b5t.mArguments;
                            Serializable serializable3 = bundle2 != null ? bundle2.getSerializable("UgcConversationSelectionFragment.entry_point") : null;
                            if (serializable3 instanceof C2ON) {
                                boolean z = serializable3 == c2on;
                                boolean z2 = this.A05;
                                String str3 = this.A04;
                                String str4 = this.A03;
                                C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                                C24750yX.A0G(listA1H, 6);
                                C25195Bs0 c25195Bs0 = new C25195Bs0();
                                c25195Bs0.A00 = fbUserSessionA0C;
                                c25195Bs0.A02 = migColorSchemeA0o;
                                c25195Bs0.A01 = abstractC27651CzM;
                                c25195Bs0.A06 = str;
                                c25195Bs0.A04 = str2;
                                c25195Bs0.A07 = listA1H;
                                c25195Bs0.A0A = zA1W;
                                c25195Bs0.A09 = z;
                                c25195Bs0.A08 = z2;
                                c25195Bs0.A05 = str3;
                                c25195Bs0.A03 = str4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c25195Bs0);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                Object obj2 = this.A02;
                AbstractC42681u7.A02(null, null, new C29027Dlp(obj2, this.A04, this.A03, (InterfaceC09350Kg) null, 0, this.A05), c4d0, 3);
                C22672ApY.A03(obj2, c4d0, 20);
                break;
            default:
                C0AY c0ay = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                    break;
                } else {
                    C0AX.A01(obj);
                    C42021Jtx c42021Jtx = (C42021Jtx) this.A02;
                    String str5 = this.A04;
                    Integer num = (Integer) this.A01;
                    String str6 = this.A03;
                    boolean z3 = this.A05;
                    Integer num2 = C0RG.A00;
                    boolean zA00 = D1I.A00();
                    boolean zA01 = D1I.A01();
                    this.A00 = 1;
                    if (C42021Jtx.A02(c42021Jtx, num, num2, str5, str6, null, this, false, z3, zA00, zA01) == c0ay) {
                        return c0ay;
                    }
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29031Dlt(B5T b5t, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1451$t = i;
        this.A02 = b5t;
        this.A05 = z;
        this.A04 = str;
        this.A03 = str2;
    }
}
