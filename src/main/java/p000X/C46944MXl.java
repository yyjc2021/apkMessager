package p000X;

import com.facebook.cameracore.ardelivery.xplatcache.ARDFileCache;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: X.MXl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46944MXl {
    public MZZ A00;
    public ARDFileCache A01;
    public MQC A02;
    public NCC A03;
    public C0NH A04;

    public final void A00(EnumC40006IyV enumC40006IyV) {
        C48c c48cPutBoolean;
        EnumC40006IyV enumC40006IyV2 = EnumC40006IyV.WITHDRAWN;
        NCC ncc = this.A03;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C273418w.A0D(ncc.A00);
        if (enumC40006IyV != enumC40006IyV2) {
            c48cPutBoolean = fbSharedPreferences.edit();
            c48cPutBoolean.Co4(NCC.A00());
        } else {
            if (fbSharedPreferences.Ac7(NCC.A00(), false)) {
                return;
            }
            Set allKeys = this.A01.getAllKeys();
            C24750yX.A0C(allKeys);
            if (!allKeys.isEmpty()) {
                ImmutableList immutableListA0d = C18N.A0d(allKeys);
                try {
                    Object objA0n = AbstractC93754aD.A0n(C48433N4y.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.ArEffectsFlmCapabilityQuery.BuilderForEffectIds");
                    C49386NnC c49386NnC = (C49386NnC) objA0n;
                    c49386NnC.A01.A07("effect_ids", immutableListA0d);
                    InterfaceC89604Fx interfaceC89604FxACR = c49386NnC.ACR();
                    C24750yX.A0C(interfaceC89604FxACR);
                    interfaceC89604FxACR.setMaxToleratedCacheAgeMs(60000L);
                    interfaceC89604FxACR.setFreshCacheAgeMs(60000L);
                    MQC mqc = this.A02;
                    C49376Nn0 c49376Nn0 = new C49376Nn0(this, allKeys, 0);
                    mqc.A01.A08(mqc.A00, new C49374Nmy(this, 4), c49376Nn0, interfaceC89604FxACR);
                    return;
                } catch (Exception e) {
                    if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                        throw e;
                    }
                    throw AnonymousClass001.A0U(e);
                }
            }
            c48cPutBoolean = C273418w.A0A(ncc.A00).putBoolean(NCC.A00(), true);
        }
        c48cPutBoolean.commit();
    }
}
