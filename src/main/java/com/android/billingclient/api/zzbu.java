package com.android.billingclient.api;

import java.util.Collections;
import java.util.List;
import p000X.C0RU;
import p000X.InterfaceC50431OSk;
import p000X.InterfaceC50432OSl;
import p000X.InterfaceC50434OSn;
import p000X.InterfaceC50435OSo;
import p000X.InterfaceC50436OSp;
import p000X.InterfaceC50437OSq;
import p000X.InterfaceC50498OVp;
import p000X.NEj;

/* loaded from: classes9.dex */
public final class zzbu implements InterfaceC50431OSk, InterfaceC50432OSl, InterfaceC50435OSo, InterfaceC50436OSp, InterfaceC50434OSn, InterfaceC50437OSq, InterfaceC50498OVp {
    public static native void nativeOnAcknowledgePurchaseResponse(int i, String str, long j);

    public static native void nativeOnBillingServiceDisconnected();

    public static native void nativeOnBillingSetupFinished(int i, String str, long j);

    public static native void nativeOnConsumePurchaseResponse(int i, String str, String str2, long j);

    public static native void nativeOnPriceChangeConfirmationResult(int i, String str, long j);

    public static native void nativeOnPurchaseHistoryResponse(int i, String str, PurchaseHistoryRecord[] purchaseHistoryRecordArr, long j);

    public static native void nativeOnPurchasesUpdated(int i, String str, Purchase[] purchaseArr);

    public static native void nativeOnQueryPurchasesResponse(int i, String str, Purchase[] purchaseArr, long j);

    public static native void nativeOnSkuDetailsResponse(int i, String str, SkuDetails[] skuDetailsArr, long j);

    @Override // p000X.InterfaceC50431OSk
    public final void BnP(NEj nEj) {
        nativeOnAcknowledgePurchaseResponse(nEj.A00, nEj.A01, 0L);
    }

    @Override // p000X.InterfaceC50498OVp
    public final void Bri() {
        nativeOnBillingServiceDisconnected();
    }

    @Override // p000X.InterfaceC50498OVp
    public final void Brj(NEj nEj) {
        nativeOnBillingSetupFinished(nEj.A00, nEj.A01, 0L);
    }

    @Override // p000X.InterfaceC50432OSl
    public final void Bxn(NEj nEj, String str) {
        nativeOnConsumePurchaseResponse(nEj.A00, nEj.A01, str, 0L);
    }

    @Override // p000X.InterfaceC50434OSn
    public final void CNQ(NEj nEj, List list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        nativeOnPurchaseHistoryResponse(nEj.A00, nEj.A01, (PurchaseHistoryRecord[]) list.toArray(new PurchaseHistoryRecord[list.size()]), 0L);
    }

    @Override // p000X.InterfaceC50436OSp
    public final void CNS(NEj nEj, List list) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50435OSo
    public final void CNZ(NEj nEj, List list) {
        nativeOnQueryPurchasesResponse(nEj.A00, nEj.A01, (Purchase[]) list.toArray(new Purchase[list.size()]), 0L);
    }

    @Override // p000X.InterfaceC50437OSq
    public final void CUr(NEj nEj, List list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        nativeOnSkuDetailsResponse(nEj.A00, nEj.A01, (SkuDetails[]) list.toArray(new SkuDetails[list.size()]), 0L);
    }
}
