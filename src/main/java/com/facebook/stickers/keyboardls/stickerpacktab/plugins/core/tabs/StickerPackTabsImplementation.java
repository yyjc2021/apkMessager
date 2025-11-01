package com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.tabs;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C139266fc;
import p000X.C1C7;
import p000X.C1E6;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C1EZ;
import p000X.C206349qa;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C39057IfT;
import p000X.C42359K4n;
import p000X.C45190LWk;
import p000X.C475727j;
import p000X.C49207Njl;
import p000X.C4G2;
import p000X.C4GG;
import p000X.C58434TFg;
import p000X.C5VY;
import p000X.C7V2;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC142416lP;
import p000X.EnumC147146tj;
import p000X.EnumC28211Dd;
import p000X.InterfaceC44608KzS;
import p000X.InterfaceC76673fl;
import p000X.MRU;
import p000X.TEn;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class StickerPackTabsImplementation {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;

    public static C58434TFg A00(Context context, FbUserSession fbUserSession, InterfaceC44608KzS interfaceC44608KzS, StickerPackTabsImplementation stickerPackTabsImplementation) {
        boolean z;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
        EnumC142416lP enumC142416lP = EnumC142416lP.A03;
        EnumC147146tj enumC147146tj = EnumC147146tj.A06;
        synchronized (c139266fc) {
            z = !c139266fc.A04(enumC147146tj, enumC142416lP).isEmpty();
        }
        if (z) {
            C4GG it = c139266fc.A04(enumC147146tj, enumC142416lP).iterator();
            while (it.hasNext()) {
                StickerPack stickerPack = (StickerPack) it.next();
                stickerPackTabsImplementation.A01.get();
                String str = stickerPack.A0B;
                ImmutableList immutableList = stickerPack.A08;
                String str2 = stickerPack.A0C;
                Preconditions.checkNotNull(str2);
                C5VY c5vy = C5VY.A0E;
                C206349qa c206349qa = (C206349qa) stickerPackTabsImplementation.A02.get();
                Uri uri = stickerPack.A05;
                Uri uri2 = null;
                if (uri != null) {
                    long jA00 = C273418w.A00(c206349qa.A00);
                    String queryParameter = uri.getQueryParameter("oe");
                    List<String> pathSegments = uri.getPathSegments();
                    if (jA00 >= ((pathSegments == null || pathSegments.isEmpty() || !pathSegments.contains("v") || queryParameter == null) ? 0L : Long.parseLong(queryParameter, 16) * 1000)) {
                        uri = null;
                    }
                    uri2 = uri;
                }
                C24750yX.A0G(fbUserSession, 1);
                AbstractC22363AkO.A1V(context, str, immutableList, str2, interfaceC44608KzS);
                C39057IfT c39057IfT = new C39057IfT();
                c39057IfT.A02 = fbUserSession;
                c39057IfT.A00 = context;
                c39057IfT.A09 = str;
                c39057IfT.A0A = str2;
                c39057IfT.A03 = C273318u.A01(context, 98415);
                c39057IfT.A08 = immutableList;
                c39057IfT.A04 = interfaceC44608KzS;
                c39057IfT.A06 = c5vy;
                c39057IfT.A01 = uri2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c39057IfT);
            }
        }
        TEn tEn = new TEn();
        tEn.A00(builderA0x.build());
        tEn.A00 = 1;
        return new C58434TFg(tEn);
    }

    public static void A01(InterfaceC44608KzS interfaceC44608KzS, StickerPackTabsImplementation stickerPackTabsImplementation) {
        C0M4 c0m4 = stickerPackTabsImplementation.A00;
        ((C49207Njl) c0m4.get()).A01 = new C42359K4n(interfaceC44608KzS, stickerPackTabsImplementation, 5);
        C49207Njl c49207Njl = (C49207Njl) c0m4.get();
        EnumC147146tj enumC147146tj = EnumC147146tj.A06;
        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A04;
        MRU mru = new MRU();
        mru.A01 = enumC147146tj;
        mru.A00 = enumC28211Dd;
        Bundle bundleA07 = ECG.A07();
        EnumC142416lP enumC142416lP = EnumC142416lP.A03;
        EnumC28211Dd enumC28211Dd2 = mru.A00;
        boolean zA1Z = AbstractC22357AkI.A1Z(enumC28211Dd2);
        bundleA07.putParcelable(AbstractC93724aA.A00(346), new FetchStickerPacksParams(enumC28211Dd2, enumC142416lP, C0RG.A0C, C7V2.A00(mru.A01)));
        InterfaceC76673fl interfaceC76673fl = c49207Njl.A04;
        FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
        try {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA07, fbUserSessionA0F, C49207Njl.A05, (BlueServiceOperationFactory) c49207Njl.A02.get(), AbstractC93724aA.A00(40), -2132323465), zA1Z);
            C45190LWk c45190LWk = new C45190LWk(12, mru, (C139266fc) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 66663), c49207Njl);
            C4G2 c4g2 = c49207Njl.A01;
            if (c4g2 != null) {
                c4g2.CD3(c1ezA00, mru);
            }
            C1E6.A0C(c49207Njl.A03, c45190LWk, c1ezA00);
            c49207Njl.A00 = new C475727j(c45190LWk, c1ezA00);
        } catch (Exception e) {
            C4G2 c4g22 = c49207Njl.A01;
            if (c4g22 != null) {
                c4g22.CCM(mru, e);
            }
        }
    }
}
