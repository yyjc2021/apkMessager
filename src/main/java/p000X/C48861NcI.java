package p000X;

import com.google.common.base.Functions$IdentityFunction;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.NcI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48861NcI implements C0L8 {
    public final /* synthetic */ N2K A00;
    public final /* synthetic */ C46905MVr A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C48861NcI(N2K n2k, C46905MVr c46905MVr, String str, String str2) {
        this.A00 = n2k;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = c46905MVr;
    }

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws Exception {
        C82663sU c82663sU = (C82663sU) obj;
        C7S5 c7s5 = this.A00.A00;
        C0TY c0ty = (C0TY) c82663sU.A01;
        String str = this.A03;
        Object obj2 = c82663sU.A00;
        C06D.A02(obj2);
        String str2 = (String) obj2;
        String str3 = this.A02;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.A01.A07);
        String strA0l = AbstractC44814L6t.A0l(c7s5);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5M.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayDeleteAuthTicketMutation.BuilderForInput");
            C49414Nnh c49414Nnh = (C49414Nnh) objA0n;
            EZI eziA0G = AbstractC44815L6u.A0G(97);
            eziA0G.A0A("actor_id", strA0l);
            eziA0G.A0A("platform_trust_token", str2);
            AbstractC44815L6u.A1E(eziA0G, "authentication_ticket_id", str3, str, mapUnmodifiableMap);
            return M7R.A00(c0ty, NCU.A00(), InterfaceC50832Of0.A00(eziA0G, c49414Nnh.A01, c49414Nnh), new O44(7), Functions$IdentityFunction.INSTANCE);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
