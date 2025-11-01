package com.facebook.advancedcryptotransportmedia.mca;

import com.facebook.msys.mcf.MsysError;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C1290966j;
import p000X.C1291466p;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.InterfaceC164947n1;
import p000X.InterfaceC55862RrG;

/* loaded from: classes4.dex */
public abstract class MailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback {
    private void callbackJNI(long j, long j2, int i, int i2, String str, String str2, boolean z, String str3, String str4, String str5, Number number, byte[] bArr, byte[] bArr2, int i3, byte[] bArr3, Number number2, String str6, byte[] bArr4, String str7, String str8, boolean z2, Number number3, int i4, Number number4, Number number5, Number number6, String str9, Number number7, String str10, boolean z3, MsysError msysError) {
        C1290966j c1290966j = (C1290966j) this;
        C24750yX.A0G(str8, 19);
        InterfaceC164947n1 interfaceC164947n1 = c1290966j.A02;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerAnnotate(c1290966j.A00, "original_content_type", i4);
        }
        if (interfaceC164947n1 != null) {
            int i5 = c1290966j.A00;
            interfaceC164947n1.markerAnnotate(i5, "fallback_content_type", number4 != null ? number4.toString() : null);
            interfaceC164947n1.markerAnnotate(i5, "fallback_attachment_type", number5 != null ? number5.toString() : null);
            interfaceC164947n1.markerAnnotate(i5, "fetch_content_type_result", number6 != null ? number6.toString() : null);
        }
        if (msysError != null) {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(c1290966j.A00, "content_token_query_fail");
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("MetadataRetrievedCallback error: ");
            sbA0k.append(msysError);
            sbA0k.append(", attachmentPk: ");
            sbA0k.append(c1290966j.A01);
            sbA0k.append(", contentToken: ");
            C18960nH.A0E("[MP] ArmadilloMediaMetaDataProvider", AnonymousClass001.A0e(c1290966j.A04, sbA0k));
            c1290966j.A03.C4W(null, AnonymousClass001.A0Z(msysError, "MetadataRetrievedCallback error: ", AnonymousClass001.A0k()));
            return;
        }
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(c1290966j.A00, "content_token_query_end");
        }
        Long lA0Y = number2 != null ? AbstractC93744aC.A0Y(number2) : null;
        C1291466p c1291466p = new C1291466p(Boolean.valueOf(z2), Integer.valueOf(i3), number3 != null ? Integer.valueOf(number3.intValue()) : null, lA0Y, number != null ? AbstractC93744aC.A0Y(number) : null, number7 != null ? AbstractC93744aC.A0Y(number7) : null, str6, str7, str4, str5, str, str2, str8, str9, str10, str3, bArr, bArr2, bArr3, bArr4, i2, i, -1, -1, j, j2, z, z3);
        if (z || str4 != null || str5 != null || str3 != null || str2 != null || bArr != null) {
            c1290966j.A03.CEK(c1291466p);
            return;
        }
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(c1290966j.A00, "content_token_query_metadata_invalid");
        }
        C18960nH.A0E("[MP] ArmadilloMediaMetaDataProvider", AbstractC10760Rg.A0u("MetadataRetrievedCallback metadata is invalid, attachmentPk: ", ", contentToken: ", c1290966j.A04, c1290966j.A01));
        InterfaceC55862RrG interfaceC55862RrG = c1290966j.A03;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("MetadataRetrievedCallback metadata is invalid, isLegacyAttachment: ");
        sbA0k2.append(false);
        sbA0k2.append(", receiverFetchId: ");
        sbA0k2.append(false);
        sbA0k2.append(", receiverFetchCdnUrl: ");
        sbA0k2.append(false);
        sbA0k2.append(", stickerCdnUrl: ");
        sbA0k2.append(false);
        sbA0k2.append(", persistedPath: ");
        sbA0k2.append(false);
        sbA0k2.append(AbstractC50862Ofx.A00(137));
        sbA0k2.append(false);
        interfaceC55862RrG.C4W(c1291466p, sbA0k2.toString());
    }
}
