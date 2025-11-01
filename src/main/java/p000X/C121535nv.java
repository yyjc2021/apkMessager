package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121535nv {
    public final C124895uK A00(C121415nj c121415nj, C119195jf c119195jf, C119255jl c119255jl) throws Exception {
        C24750yX.A0G(c119255jl, 2);
        C121255nT c121255nT = c121415nj.A0D;
        QuickPromotionDefinition.ContextualFilter contextualFilter = c119255jl.A00;
        QuickPromotionDefinition.ContextualFilter.Type type = contextualFilter.type;
        C24750yX.A0G(type, 0);
        EnumC124885uJ enumC124885uJ = EnumC124885uJ.values()[((FbSharedPreferences) c121255nT.A00.A00.get()).Atr(AbstractC121185nL.A00(type), 0)];
        if (enumC124885uJ != EnumC124885uJ.A03) {
            C119215jh c119215jh = c121415nj.A0A;
            C119285jo c119285joA00 = c119215jh.A00(c119255jl);
            if (c119285joA00 == null) {
                FbUserSession fbUserSession = c119215jh.A00;
                AbstractC1519779e abstractC1519779eA00 = ((C119265jm) C273418w.A0D(c119215jh.A01)).A00(QuickPromotionDefinition.ContextualFilter.Type.A3i);
                if (abstractC1519779eA00 == null) {
                    C121385ng c121385ng = c121415nj.A09;
                    if (c121385ng != null) {
                        C273418w.A06(c121385ng.A00).CqM(EnumC16870jG.MEDIUM_SEVERITY, "FacebookQpErrorReporting", AbstractC10760Rg.A0Z("No filter returned for ", contextualFilter.type.name()));
                    }
                    return new C124895uK(null, ImmutableList.m411of((Object) c119255jl), false);
                }
                c119285joA00 = new C119285jo(fbUserSession, abstractC1519779eA00);
            }
            if (enumC124885uJ != EnumC124885uJ.A02) {
                try {
                    ImmutableSet immutableSet = c121415nj.A0I;
                    C24750yX.A0G(immutableSet, 2);
                    if (!c119285joA00.A00.A02((InterstitialTrigger) AbstractC12100Xa.A0O(immutableSet), contextualFilter, c119195jf.A00)) {
                    }
                } catch (Exception e) {
                    C121385ng c121385ng2 = c121415nj.A09;
                    if (c121385ng2 != null) {
                        C273418w.A06(c121385ng2.A00).CqN(EnumC16870jG.MEDIUM_SEVERITY, "FacebookQpErrorReporting", AbstractC10760Rg.A0Z(contextualFilter.type.name(), " evaluation error"), e);
                    }
                    throw e;
                }
            }
            c119285joA00.A00.A01(c119195jf.A00);
            return new C124895uK(null, ImmutableList.m411of((Object) c119255jl), false);
        }
        return new C124895uK(null, null, true);
    }
}
