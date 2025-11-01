package com.facebook.messaging.communitymessaging.unread.calculator.count;

import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import p000X.AbstractC16250gj;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C124485tY;
import p000X.C124545ti;
import p000X.C124555tj;
import p000X.C124565tk;
import p000X.C186448q1;
import p000X.C186608qJ;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC161437h7;
import p000X.InterfaceC17470kT;

/* loaded from: classes4.dex */
public final class CommunityListUnreadCountsFlowFactory$create$$inlined$map$1$2 implements InterfaceC17470kT {
    public final /* synthetic */ C124485tY A00;
    public final /* synthetic */ InterfaceC17470kT A01;

    @NeverInline
    public CommunityListUnreadCountsFlowFactory$create$$inlined$map$1$2(C124485tY c124485tY, InterfaceC17470kT interfaceC17470kT) {
        this.A01 = interfaceC17470kT;
        this.A00 = c124485tY;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        int i;
        Map linkedHashMap;
        C124565tk c124565tk;
        if (C186448q1.A00(3, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i2 = c186448q1.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 3);
            }
        }
        Object obj2 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c186448q1.A00;
        if (i3 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            InterfaceC17470kT interfaceC17470kT = this.A01;
            InterfaceC161437h7 interfaceC161437h7 = (InterfaceC161437h7) obj;
            if (interfaceC161437h7 instanceof C124555tj) {
                c124565tk = C124565tk.A03;
            } else {
                if (!(interfaceC161437h7 instanceof C124545ti)) {
                    throw C18N.A16();
                }
                ImmutableMap immutableMap = ((C124545ti) interfaceC161437h7).A00;
                Collection<CommunityItemsDataFetcherUnreadCounts> collectionValues = immutableMap.values();
                C24750yX.A0C(collectionValues);
                int i4 = 0;
                if (collectionValues.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    for (CommunityItemsDataFetcherUnreadCounts communityItemsDataFetcherUnreadCounts : collectionValues) {
                        if (communityItemsDataFetcherUnreadCounts == null) {
                            C24750yX.A0F(communityItemsDataFetcherUnreadCounts);
                        }
                        if (communityItemsDataFetcherUnreadCounts.A01 > 0 || communityItemsDataFetcherUnreadCounts.A00 > 0 || communityItemsDataFetcherUnreadCounts.A02) {
                            i++;
                            if (i < 0) {
                                break;
                            }
                        }
                    }
                }
                Collection<CommunityItemsDataFetcherUnreadCounts> collectionValues2 = immutableMap.values();
                C24750yX.A0C(collectionValues2);
                if (!collectionValues2.isEmpty()) {
                    for (CommunityItemsDataFetcherUnreadCounts communityItemsDataFetcherUnreadCounts2 : collectionValues2) {
                        if (communityItemsDataFetcherUnreadCounts2 == null) {
                            C24750yX.A0F(communityItemsDataFetcherUnreadCounts2);
                        }
                        if (communityItemsDataFetcherUnreadCounts2.A00 > 0 && (i4 = i4 + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                C186608qJ c186608qJ = new C186608qJ(this.A00, 36);
                if (immutableMap.isEmpty()) {
                    linkedHashMap = C05A.A0E();
                } else {
                    linkedHashMap = new LinkedHashMap(immutableMap.size());
                    for (Map.Entry entry : immutableMap.entrySet()) {
                        Object objInvoke = c186608qJ.invoke(entry);
                        if (objInvoke != null) {
                            linkedHashMap.put(entry.getKey(), objInvoke);
                        }
                    }
                }
                c124565tk = new C124565tk(i, i4, linkedHashMap);
            }
            c186448q1.A00 = 1;
            if (interfaceC17470kT.emit(c124565tk, c186448q1) == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }
}
