package com.facebook.messaging.livelocation.plugins.core.xmactahandler;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import java.util.List;
import p000X.AbstractC18130li;
import p000X.AbstractC26701Ci9;
import p000X.AbstractC42681u7;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C118265hN;
import p000X.C118275hO;
import p000X.C118285hP;
import p000X.C18N;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes5.dex */
public final class LocationSharingCtaHandler {
    public Context A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.HT4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, C118265hN c118265hN, LocationSharingCtaHandler locationSharingCtaHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004Dku;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        C118265hN c118265hN2;
        if (C29004Dku.A02(1, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(locationSharingCtaHandler, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (c118265hN != null && (c118275hOA0y = c118265hN.A0y()) != null && (c118285hPA11 = c118275hOA0y.A11()) != null) {
                int iIntValue = new Integer(c118285hPA11.getIntValue(-1350568534)).intValue();
                c29004Dku.A01 = c118265hN;
                c29004Dku.A00 = 1;
                objA00 = AbstractC42681u7.A00(c29004Dku, AbstractC26701Ci9.A00, new LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2(fbUserSession, locationSharingCtaHandler, null, iIntValue));
                c118265hN2 = c118265hN;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ?? r9 = (HT4) c29004Dku.A01;
        C0AX.A01(objA00);
        c118265hN2 = r9;
        String str = (String) objA00;
        if (str != null) {
            List listA0M = AbstractC18130li.A0M(str, new char[]{','}, 0);
            Bundle bundleA00 = LocationMapCardDialogFragment.A0F.A00(c118265hN2.A0q(), c118265hN2.A0i(), null, Double.parseDouble(C18N.A0w(listA0M, 0)), Double.parseDouble(C18N.A0w(listA0M, 1)));
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable(AbstractC93724aA.A00(1144), bundleA00);
            return bundleA0G;
        }
        return null;
    }
}
