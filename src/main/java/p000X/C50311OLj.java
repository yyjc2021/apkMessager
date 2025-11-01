package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.OLj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50311OLj extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f3045$t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50311OLj(Object obj, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f3045$t = i;
        this.A02 = obj;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        String str2;
        long j;
        int i;
        int i2 = this.f3045$t;
        Object obj2 = this.A02;
        if (i2 != 0) {
            str2 = this.A04;
            str = this.A03;
            j = this.A01;
            i = 1;
        } else {
            str = this.A03;
            str2 = this.A04;
            j = this.A01;
            i = 0;
        }
        return new C50311OLj(obj2, str, str2, interfaceC09350Kg, i, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C50311OLj) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA00 = obj;
        if (this.f3045$t == 0) {
            C0AY c0ay = C0AY.A02;
            if (this.A00 != 0) {
                C0AX.A01(objA00);
            } else {
                C0AX.A01(objA00);
                MQV mqv = (MQV) this.A02;
                String str = this.A03;
                this.A00 = 1;
                FbInjector.A00();
                C1OB c1obA0M = AbstractC22353AkE.A0M(mqv.A00);
                C06T c06tA02 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "ad_id_str");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C45609Lgq.class, null, "KnotsConfigQuery", null, "fbandroid", null, 472471041, 0, 1191025553L, 1191025553L, false, true));
                c84793wtA0F.A04 = 86400000L;
                ((AbstractC91064Mx) c84793wtA0F).A03 = 86400000L;
                C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                try {
                    c1obA0M.ASb(new C49374Nmy(c0ppA15, 15), new C34864Ggf(c0ppA15, 1), c84793wtA0F);
                } catch (Exception unused) {
                    c0ppA15.resumeWith(null);
                }
                objA00 = c0ppA15.A00();
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            String str2 = (String) objA00;
            C47169MdZ c47169MdZ = C47882Mpr.A01;
            C47882Mpr c47882Mpr = C47882Mpr.A02;
            if (c47882Mpr == null) {
                synchronized (c47169MdZ) {
                    c47882Mpr = C47882Mpr.A02;
                    if (c47882Mpr == null) {
                        c47882Mpr = new C47882Mpr();
                        c47882Mpr.A00 = C0Am.A00(C0RG.A00, 0, 64);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C47882Mpr.A02 = c47882Mpr;
                    }
                }
            }
            String str3 = this.A04;
            String str4 = this.A03;
            long j = this.A01;
            if (!c47882Mpr.A00.DG3(new C23950BSn(str3, str4, j, str2, 0))) {
                AbstractC93744aC.A0O(((MQV) this.A02).A01).flowEndFail(j, "emit_data_failed", null);
            }
        } else {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            C47884Mpu c47884Mpu = ((MPL) this.A02).A00;
            String str5 = this.A04;
            String str6 = this.A03;
            long j2 = this.A01;
            boolean zA0Q = C24750yX.A0Q(0, str5, str6);
            BSl bSl = new BSl(j2, str5, 2, str6);
            C47967MrI c47967MrIA0I = c47884Mpu.A00.A0I();
            DBUtil__DBUtil_androidKt.A02(c47967MrIA0I.A01, new C50239OHz(bSl, c47967MrIA0I, 5), false, zA0Q);
        }
        return C0Es.A00;
    }
}
