package com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BFD;
import p000X.BFE;
import p000X.BFF;
import p000X.BFG;
import p000X.BFI;
import p000X.C06T;
import p000X.C0A;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B;
import p000X.C0RG;
import p000X.C118805ie;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22460Am0;
import p000X.C24750yX;
import p000X.C28533DcN;
import p000X.C29008Dky;
import p000X.C4AO;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C85253y2;
import p000X.C99824lL;
import p000X.EnumC25989CMj;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.LAK;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ParodyRepository {
    public C118805ie A00;
    public C4AO A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:60:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Object objA0u;
        FbUserSession fbUserSession2 = fbUserSession;
        String str3 = str;
        ParodyRepository parodyRepository = this;
        if (C29008Dky.A02(4, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(parodyRepository, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str4 = parodyRepository.A02;
            if (str4 == null) {
                return null;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C24750yX.A0G(str2, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "parody_status");
            C06T.A00(c06tA0Q, str4, "persona_version_id");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BFD.class, "UgcAiBotsParodyMutation", null, "input", "fbandroid", 52181291, 384, 1230448794L, 1230448794L, false, true)));
                c29008Dky.A01 = parodyRepository;
                C29008Dky.A00(context, fbUserSession2, str3, c29008Dky, 1);
                objA00 = C5L7.A00(settableFutureA0T, c29008Dky);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th) {
                th = th;
                parodyRepository = parodyRepository;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
                if (objA0u instanceof C0AK) {
                }
                if (objA0u == null) {
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return objA00;
            }
            str3 = (String) c29008Dky.A04;
            fbUserSession2 = (FbUserSession) c29008Dky.A03;
            parodyRepository = (ParodyRepository) c29008Dky.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
                if (objA0u instanceof C0AK) {
                }
                if (objA0u == null) {
                }
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) != null) {
            C24750yX.A0G(C0RG.A0N, 1);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        if (objA0u == null) {
            Integer num = C0RG.A0N;
            C24750yX.A0G(num, 1);
            C0A c0a = new C0A();
            c0a.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c0a;
        }
        c29008Dky.A01 = null;
        c29008Dky.A02 = null;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 2;
        Object objA01 = parodyRepository.A01(fbUserSession2, str3, c29008Dky);
        return objA01 != c0ay ? objA01 : c0ay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        ParodyRepository parodyRepository;
        Object objA0u;
        C0A c0a;
        HT4 ht4;
        HT4 ht4A0J;
        if (C22460Am0.A02(23, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 23);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
            try {
                objA00 = C22460Am0.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BFG.class, null, "UgcAiBotsParodyQuery", null, "fbandroid", null, -457814467, zA1E ? 1 : 0, 1822665765L, 1822665765L, zA1E, true)), this, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                parodyRepository = this;
            } catch (Throwable th) {
                th = th;
                parodyRepository = this;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) == null) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c0a;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            parodyRepository = (ParodyRepository) c22460Am0.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) == null) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c0a;
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) == null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            HT4 ht4A0F = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BFF.class, -2139108459, 1316876743)) == null) ? null : AbstractC22363AkO.A0F(ht4A0J, BFE.class, 1287064816);
            String strA0m = ht4A0F != null ? ht4A0F.A0m() : null;
            EnumC25989CMj enumC25989CMj = ht4A0F != null ? (EnumC25989CMj) AbstractC22363AkO.A0g(ht4A0F) : null;
            if (strA0m == null || enumC25989CMj == null) {
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 1);
                C0A c0a2 = new C0A();
                c0a2.A00 = num;
                c0a = c0a2;
            } else {
                parodyRepository.A02 = strA0m;
                C0B c0b = new C0B();
                c0b.A01 = strA0m;
                c0b.A00 = enumC25989CMj;
                c0a = c0b;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0a;
    }

    public final void A02(FbUserSession fbUserSession, String str, Function1 function1) {
        C18P.A1I(fbUserSession, str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("persona_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C85253y2(BFI.class, "UgcAiBotsParodyStatusSubscription", "xfb_genai_persona_parody_status_pending_subscribe", -1895360291, 3140622260L, 3140622260L));
        LAK lak = (LAK) C1C7.A02(null, fbUserSession, 131277);
        C24750yX.A0F(c84793wtA0F);
        this.A00 = lak.A00(c84793wtA0F, null, new C28533DcN(function1, this, 0));
    }
}
