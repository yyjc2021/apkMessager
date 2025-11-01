package p000X;

import com.instagram.common.bloks.payload.BloksACQResources;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes8.dex */
public abstract class JGE {
    public static BloksComponentQueryResources A00(InterfaceC44583Kz3 interfaceC44583Kz3) {
        ArrayList arrayListA0t;
        BloksComponentQueryResources bloksComponentQueryResources = new BloksComponentQueryResources();
        Integer numCgt = interfaceC44583Kz3.Cgt();
        Integer num = C0RG.A0C;
        if (numCgt != num) {
            interfaceC44583Kz3.DB9();
            return null;
        }
        while (true) {
            Integer numBlV = interfaceC44583Kz3.BlV();
            Integer num2 = C0RG.A0N;
            if (numBlV == num2) {
                return bloksComponentQueryResources;
            }
            String strCgs = interfaceC44583Kz3.Cgs();
            boolean zA1U = C18O.A1U(AbstractC36527HXe.A00(strCgs), 32);
            interfaceC44583Kz3.BlV();
            if (!zA1U && "acq".equals(strCgs)) {
                Integer numCgt2 = interfaceC44583Kz3.Cgt();
                Integer num3 = C0RG.A00;
                if (numCgt2 == num3) {
                    arrayListA0t = AnonymousClass001.A0t();
                    while (true) {
                        Integer numBlV2 = interfaceC44583Kz3.BlV();
                        Integer num4 = C0RG.A01;
                        if (numBlV2 == num4) {
                            break;
                        }
                        BloksACQResources bloksACQResources = new BloksACQResources();
                        if (interfaceC44583Kz3.Cgt() != num) {
                            interfaceC44583Kz3.DB9();
                        } else {
                            while (interfaceC44583Kz3.BlV() != num2) {
                                String strCgs2 = interfaceC44583Kz3.Cgs();
                                boolean zA1U2 = C18O.A1U(AbstractC36527HXe.A00(strCgs2), 32);
                                interfaceC44583Kz3.BlV();
                                if (!zA1U2) {
                                    HashSet hashSetA0x = null;
                                    if ("app_id".equals(strCgs2)) {
                                        bloksACQResources.appId = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                    } else if ("consumed_params".equals(strCgs2)) {
                                        bloksACQResources.consumedParams = HXj.A01(interfaceC44583Kz3);
                                    } else if ("cache_keys".equals(strCgs2)) {
                                        if (interfaceC44583Kz3.Cgt() == num3) {
                                            hashSetA0x = AnonymousClass001.A0x();
                                            while (interfaceC44583Kz3.BlV() != num4) {
                                                InterfaceC44636Kzv.A00(interfaceC44583Kz3, hashSetA0x);
                                            }
                                        }
                                        bloksACQResources.cacheKeys = hashSetA0x;
                                    } else if ("cache_ttl".equals(strCgs2)) {
                                        bloksACQResources.cacheTtl = Long.valueOf(interfaceC44583Kz3.Cgu().Bhz());
                                    }
                                }
                                interfaceC44583Kz3.DB9();
                            }
                            arrayListA0t.add(bloksACQResources);
                        }
                    }
                } else {
                    arrayListA0t = null;
                }
                bloksComponentQueryResources.asyncComponentQueries = arrayListA0t;
            }
            interfaceC44583Kz3.DB9();
        }
    }
}
