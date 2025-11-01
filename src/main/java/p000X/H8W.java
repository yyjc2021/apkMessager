package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes7.dex */
public final class H8W implements C4LW {

    /* renamed from: $t */
    public final int f2042$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    public H8W(Object obj, Object obj2, String str, String str2, int i, boolean z) {
        this.f2042$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2042$t) {
            case 0:
                C24750yX.A0G(th, 0);
                Class<?> cls = th.getClass();
                C24750yX.A0G(cls, 0);
                ((AbstractC62992t9) this.A00).set(new BTM(C17700kr.A00, "Fail", AbstractC93744aC.A0v("SmartCompose getAndInitializeMantle callback onFailure: %s", Arrays.copyOf(new Object[]{new C08O(cls)}, 1)), (String) null, 8, (DefaultConstructorMarker) null, 10));
                C18960nH.A0Q("MantleSmartCompose", th, "SmartCompose getAndInitializeMantle callback onFailure.");
                return;
            case 1:
                C24750yX.A0G(th, 0);
                Fz4 fz4 = ((C34853GgU) this.A01).A00;
                if (fz4 != null) {
                    boolean z = this.A04;
                    GTD gtd = fz4.A00;
                    BlockUserPersistingState blockUserPersistingState = gtd.A0N;
                    if (blockUserPersistingState == null) {
                        C24750yX.A0O("state");
                        throw C0RU.createAndThrow();
                    }
                    String str = blockUserPersistingState.A07;
                    C24750yX.A0C(str);
                    GTD.A0A(gtd, str, z);
                }
                boolean z2 = this.A04;
                C34447GSv c34447GSv = (C34447GSv) this.A00;
                String str2 = this.A02;
                String str3 = this.A03;
                String string = th.toString();
                FNA fna = FNA.A0M;
                EnumC32520FNw enumC32520FNw = EnumC32520FNw.DEFAULT;
                EnumC32502FMu enumC32502FMu = EnumC32502FMu.A0A;
                if (z2) {
                    c34447GSv.A0F(enumC32520FNw, null, fna, enumC32502FMu, null, str2, str3, string);
                    return;
                } else {
                    c34447GSv.A0G(enumC32520FNw, null, fna, enumC32502FMu, null, str2, str3, string);
                    return;
                }
            default:
                return;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f2042$t) {
            case 0:
                MessengerMantle messengerMantle = (MessengerMantle) obj;
                C26141CTs c26141CTs = (C26141CTs) this.A01;
                if (messengerMantle == null) {
                    ((AbstractC62992t9) this.A00).set(new BTM(C17700kr.A00, "Fail", "messengerMantle is NULL", (String) null, 8, (DefaultConstructorMarker) null, 10));
                    break;
                } else {
                    try {
                        String strA00 = AbstractC93724aA.A00(474);
                        C123965sZ c123965sZ = MantleDataValue.Companion;
                        EnumC123975sa enumC123975sa = EnumC123975sa.A0A;
                        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(strA00, new MantleDataValue(enumC123975sa, this.A03)));
                        String str = this.A02;
                        if (str != null) {
                            linkedHashMapA07.put("inputContext", new MantleDataValue(enumC123975sa, str));
                        }
                        String str2 = c26141CTs.A03;
                        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapA07);
                        C24750yX.A0C(immutableMapCopyOf);
                        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr("Smart Compose", str2, immutableMapCopyOf);
                        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
                        C1E6.A0D(new C35958H8w(1, c26141CTs, (SettableFuture) this.A00, this.A04), listenableFutureRunMantleWithConfigStr);
                        break;
                    } catch (Exception e) {
                        Class<?> cls = e.getClass();
                        C24750yX.A0G(cls, 0);
                        ((AbstractC62992t9) this.A00).set(new BTM(C17700kr.A00, AnonymousClass000.A00(96), AbstractC93744aC.A0v("SmartCompose runMantleWithConfigStr() exception is catched: %s", Arrays.copyOf(new Object[]{new C08O(cls)}, 1)), (String) null, 8, (DefaultConstructorMarker) null, 10));
                        MantleLogger.log(EnumC39883IwS.A05, "runMantleWithConfigStr() exception is catched.");
                        return;
                    }
                }
            case 1:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                if (graphQLResult == null) {
                    graphQLResult = null;
                }
                try {
                    boolean z = this.A04;
                    AbstractC33422FpN.A00(graphQLResult, z);
                    Fz4 fz4 = ((C34853GgU) this.A01).A00;
                    if (fz4 != null) {
                        GTD.A0B(fz4.A00, z);
                    }
                    Object obj2 = this.A00;
                    if (!z) {
                        String str3 = this.A02;
                        String str4 = this.A03;
                        ((C34447GSv) obj2).A0E(EnumC32520FNw.DEFAULT, null, FNA.A0M, EnumC32502FMu.A0A, null, str3, str4);
                        break;
                    } else {
                        String str5 = this.A02;
                        String str6 = this.A03;
                        ((C34447GSv) obj2).A0D(EnumC32520FNw.DEFAULT, null, FNA.A0M, EnumC32502FMu.A0A, null, str5, str6);
                        break;
                    }
                } catch (FQA e2) {
                    onFailure(e2);
                    return;
                }
        }
    }
}
