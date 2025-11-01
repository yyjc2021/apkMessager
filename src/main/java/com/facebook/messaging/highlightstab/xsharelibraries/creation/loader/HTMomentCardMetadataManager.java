package com.facebook.messaging.highlightstab.xsharelibraries.creation.loader;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C29008Dky;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class HTMomentCardMetadataManager {
    public FbUserSession A00;
    public Map A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0060  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Map map;
        HTMomentCardMetadataManager hTMomentCardMetadataManager;
        ?? r2;
        String str2;
        String str3;
        if (C29008Dky.A02(12, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 12);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            map = this.A01;
            if (map.get(str) != null) {
                hTMomentCardMetadataManager = this;
                str2 = str;
                return hTMomentCardMetadataManager.A01.get(str2);
            }
            HTMomentCardMetadataGraphQLFetcher hTMomentCardMetadataGraphQLFetcher = HTMomentCardMetadataGraphQLFetcher.A00;
            FbUserSession fbUserSession = this.A00;
            c29008Dky.A01 = this;
            c29008Dky.A02 = str;
            c29008Dky.A03 = map;
            c29008Dky.A04 = str;
            c29008Dky.A00 = 1;
            objA00 = hTMomentCardMetadataGraphQLFetcher.A00(fbUserSession, str, c29008Dky);
            if (objA00 == c0ay) {
                return c0ay;
            }
            hTMomentCardMetadataManager = this;
            r2 = str;
            str3 = str;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r7 = c29008Dky.A04;
            map = (Map) c29008Dky.A03;
            r2 = c29008Dky.A02;
            hTMomentCardMetadataManager = (HTMomentCardMetadataManager) c29008Dky.A01;
            C0AX.A01(objA00);
            str3 = r7;
        }
        map.put(str3, objA00);
        str2 = r2;
        return hTMomentCardMetadataManager.A01.get(str2);
    }
}
