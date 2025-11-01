package p000X;

import android.text.TextUtils;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.models.ModelAssetMetadata;
import com.facebook.models.ModelMetadata;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.O4m */
/* loaded from: classes9.dex */
public final class C49927O4m implements C4LW {

    /* renamed from: $t */
    public final int f2998$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C49927O4m(Object obj, Object obj2, String str, String str2, int i) {
        this.f2998$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2998$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("BCModelDownloader", AbstractC10760Rg.A0Z("Failed to download model ", this.A03), th);
                ((CountDownLatch) this.A01).countDown();
                break;
            case 1:
                C24750yX.A0G(th, 0);
                Class<?> cls = th.getClass();
                C24750yX.A0G(cls, 0);
                ((AbstractC62992t9) this.A00).set(new BTM((String) null, "Fail", AbstractC93744aC.A0v("SmartReply getAndInitializeMantle callback onFailure: %s", AbstractC44811L6q.A1a(new C08O(cls), 1)), C17700kr.A00, (DefaultConstructorMarker) null, 1, 3));
                C18960nH.A0Q(ECE.A00(334), th, "SmartReply getAndInitializeMantle callback onFailure.");
                break;
            default:
                InterfaceC50511OWd interfaceC50511OWd = (InterfaceC50511OWd) this.A01;
                Integer num = C0RG.A0C;
                if (th != null) {
                    th.toString();
                }
                interfaceC50511OWd.CPy(null, num);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00d5  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        LlZ llZ;
        Object obj2;
        HT4 ht4A0J;
        ImmutableList immutableListA0c;
        DynamicDescriptorParams dynamicDescriptorParamsA00;
        switch (this.f2998$t) {
            case 0:
                ModelMetadata modelMetadata = (ModelMetadata) obj;
                if (modelMetadata != null) {
                    ModelAssetMetadata assetMetadata = modelMetadata.getAssetMetadata(this.A02);
                    if (assetMetadata != null && (str = assetMetadata.path) != null) {
                        ((AbstractMap) this.A00).put(this.A03, str);
                    }
                } else {
                    C18960nH.A0E("BCModelDownloader", AbstractC10760Rg.A0Z("Failed to download model ", this.A03));
                }
                ((CountDownLatch) this.A01).countDown();
                break;
            case 1:
                MessengerMantle messengerMantle = (MessengerMantle) obj;
                C207339sj c207339sj = (C207339sj) this.A01;
                if (messengerMantle == null) {
                    ((AbstractC62992t9) this.A00).set(new BTM((String) null, "Fail", ECE.A00(587), C17700kr.A00, (DefaultConstructorMarker) null, 1, 3));
                    break;
                } else {
                    try {
                        String strA00 = AbstractC93724aA.A00(474);
                        C123965sZ c123965sZ = MantleDataValue.Companion;
                        EnumC123975sa enumC123975sa = EnumC123975sa.A0A;
                        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(strA00, new MantleDataValue(enumC123975sa, this.A02)));
                        String strA002 = ECE.A00(545);
                        String str2 = this.A03;
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMapA07.put(strA002, new MantleDataValue(enumC123975sa, str2));
                        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr("Smart Replies", c207339sj.A02, AbstractC165607oQ.A0y(linkedHashMapA07));
                        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
                        C1E6.A0D(new ED8(c207339sj, (SettableFuture) this.A00, 13), listenableFutureRunMantleWithConfigStr);
                        break;
                    } catch (Exception e) {
                        Class<?> cls = e.getClass();
                        C24750yX.A0G(cls, 0);
                        ((AbstractC62992t9) this.A00).set(new BTM((String) null, "Exception", AbstractC93744aC.A0v("SmartReply runMantleWithConfigStr() exception is catched: %s", AbstractC44811L6q.A1a(new C08O(cls), 1)), C17700kr.A00, (DefaultConstructorMarker) null, 1, 3));
                        MantleLogger.log(EnumC39883IwS.A05, ECE.A00(670));
                        return;
                    }
                }
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C48145Mue c48145Mue = (C48145Mue) this.A00;
                String str3 = this.A02;
                String str4 = this.A03;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, -1057854959, 1084854298)) == null || (immutableListA0c = ht4A0J.A0c(1941805863, C58462jc.class, -1504860581)) == null || immutableListA0c.isEmpty()) {
                    llZ = null;
                } else {
                    HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA0c, 0);
                    HT4 ht4A0J2 = C18N.A0J(ht4A0G, C58462jc.class, -303793002, -1880209742);
                    String strA0t = ht4A0G.A0t(90637323);
                    if (ht4A0J2 != null) {
                        String strA0t2 = ht4A0J2.A0t(824862198);
                        if (!TextUtils.isEmpty(strA0t2)) {
                            String strA0t3 = ht4A0J2.A0t(-1085380392);
                            if (TextUtils.isEmpty(strA0t3) || TextUtils.isEmpty(strA0t)) {
                                dynamicDescriptorParamsA00 = null;
                                c48145Mue.A02 = dynamicDescriptorParamsA00;
                                llZ = (LlZ) AbstractC165607oQ.A0G(immutableListA0c, 0).A0L(-1938042241, LlZ.class, -1190328795);
                            } else {
                                String strA0t4 = ht4A0J2.A0t(-1485040125);
                                if (!TextUtils.isEmpty(strA0t4) && !TextUtils.isEmpty(str4)) {
                                    dynamicDescriptorParamsA00 = AbstractC47301Mfo.A00(str3, "appId", strA0t, strA0t3, AbstractC10760Rg.A0k(ht4A0J2.A0t(1877315700), "/", ht4A0J2.A0t(476548041)), ht4A0J2.A0t(295465566), "clientMutationId", strA0t4, "FACEBK", "deviceId", str4, strA0t2, "paymentType", "restrictedEntityId");
                                }
                                c48145Mue.A02 = dynamicDescriptorParamsA00;
                                llZ = (LlZ) AbstractC165607oQ.A0G(immutableListA0c, 0).A0L(-1938042241, LlZ.class, -1190328795);
                            }
                        }
                    }
                }
                if (c48145Mue.A02 != null && llZ != null) {
                    C48145Mue.A00(llZ, (InterfaceC50511OWd) this.A01, c48145Mue);
                    break;
                } else {
                    ((InterfaceC50511OWd) this.A01).CPz(null);
                    break;
                }
                break;
        }
    }
}
