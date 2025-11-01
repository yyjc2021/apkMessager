package p000X;

import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.TmD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59320TmD implements U8a {
    public C30471Nz A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNF) {
            C30471Nz c30471Nz = this.A00;
            TLR tlr = ((SNF) abstractC57240SjS).A00;
            C3Jz c3Jz = new C3Jz();
            c3Jz.A03(Long.valueOf(tlr.A03), "cooldownOnSuccess");
            c3Jz.A03(Long.valueOf(tlr.A02), "cooldownOnFailure");
            c3Jz.A03(Long.valueOf(tlr.A05), "lastRunAt");
            c3Jz.A04("wasLastRunSuccessful", Boolean.valueOf(tlr.A0P));
            C3Jz c3Jz2 = new C3Jz();
            Iterator itA00 = C59351Tmn.A00(tlr.A08);
            while (itA00.hasNext()) {
                Sfj sfj = (Sfj) itA00.next();
                String str = (String) sfj.A00;
                C57261Sjt c57261Sjt = (C57261Sjt) sfj.A01;
                C3Jz c3Jz3 = new C3Jz();
                c3Jz3.A03(Long.valueOf(c57261Sjt.A01), "createdAt");
                c3Jz3.A05("encrypted", c57261Sjt.A02);
                c3Jz3.A05("masked", c57261Sjt.A03);
                c3Jz3.A03(Long.valueOf(c57261Sjt.A00), "entryTtlDays");
                c3Jz2.A01(c3Jz3.A00(), str);
            }
            c3Jz.A01(c3Jz2.A00(), "entries");
            c3Jz.A03(Long.valueOf(tlr.A01), "transparencyContentType");
            C1O1 c1o1 = tlr.A09;
            C3Jz c3Jz4 = new C3Jz();
            Iterator itA002 = C59351Tmn.A00(c1o1);
            while (itA002.hasNext()) {
                Sfj sfj2 = (Sfj) itA002.next();
                c3Jz4.A05((String) sfj2.A00, (String) sfj2.A01);
            }
            c3Jz.A01(c3Jz4.A00(), AbstractC93724aA.A00(483));
            c3Jz.A04("consentRequired", Boolean.valueOf(tlr.A0L));
            c3Jz.A04("userSignalRequired", Boolean.valueOf(tlr.A0O));
            c3Jz.A03(Long.valueOf(tlr.A00), "carrierID");
            c3Jz.A04("useServerOptinState", Boolean.valueOf(tlr.A0N));
            String str2 = tlr.A0G;
            if (str2 != null) {
                c3Jz.A05("headwindCursor", str2);
            }
            String str3 = tlr.A0B;
            if (str3 != null) {
                c3Jz.A05("carrierName", str3);
            }
            String str4 = tlr.A0C;
            if (str4 != null) {
                c3Jz.A05("cursor", str4);
            }
            String str5 = tlr.A0J;
            if (str5 != null) {
                c3Jz.A05("useForLoginKey", str5);
            }
            String str6 = tlr.A0I;
            if (str6 != null) {
                c3Jz.A05("useForFOSKey", str6);
            }
            String str7 = tlr.A0K;
            if (str7 != null) {
                c3Jz.A05("useHeadwindStorageKey", str7);
            }
            String str8 = tlr.A0H;
            if (str8 != null) {
                c3Jz.A05("transparencyDesign", str8);
            }
            C57256Sjo c57256Sjo = tlr.A06;
            if (c57256Sjo != null) {
                C3Jz c3Jz5 = new C3Jz();
                c3Jz5.A04("wifiBannerEnabled", Boolean.valueOf(c57256Sjo.A02));
                c3Jz5.A05("wifiBannerText", c57256Sjo.A01);
                c3Jz5.A05("bannerPromotionText", c57256Sjo.A00);
                c3Jz.A01(c3Jz5.A00(), "wifiBannerConfig");
            }
            C30441Nv c30441Nv = tlr.A07;
            if (c30441Nv != null) {
                try {
                    c3Jz.A02(C3KT.A01(c30441Nv), C18M.A00(1211));
                } catch (IOException unused) {
                }
            }
            String str9 = tlr.A0F;
            if (str9 != null) {
                c3Jz.A05("deferredPingURL", str9);
            }
            String str10 = tlr.A0D;
            if (str10 != null) {
                c3Jz.A05("deferredHeadwindProgram", str10);
            }
            String str11 = tlr.A0E;
            if (str11 != null) {
                c3Jz.A05("deferredHeadwindStorage", str11);
            }
            c3Jz.A03(Long.valueOf(tlr.A04), "deferredDataTTLSec");
            c30471Nz.A01("headers", C24750yX.A03(c3Jz.A00().nodeInner));
        }
    }
}
