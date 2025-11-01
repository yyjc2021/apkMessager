package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: X.CyQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27603CyQ {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C0K4 A05;

    public static final C03R A00(C2LK c2lk, C27603CyQ c27603CyQ, byte[] bArr, int i) {
        C2EG c2eg = (C2EG) c27603CyQ.A05.getValue();
        if (bArr.length != i) {
            bArr = C14O.A0Q(bArr, 0, i);
        }
        if (!c2lk.A01(new C2CF(C2D2.A03(c2eg.A01(bArr)))) || c2lk.A02 <= 1 || c2lk.A05 == 6) {
            return null;
        }
        return C18O.A0y(Integer.valueOf(c2lk.A01), c2lk.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23949BSm A01(String str, String str2, long j) {
        Integer numValueOf;
        Integer numValueOf2;
        String string;
        byte[] bArr = null;
        Uri uriA01 = ((C123075qq) C273418w.A0D(this.A03)).A01(null, str, str2, j);
        if (C24750yX.areEqual(uriA01.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
            return new C23949BSm(null, ((C2F5) C273418w.A0D(this.A02)).A04(uriA01), null, 3, false);
        }
        String string2 = null;
        try {
            C26163CVa c26163CVa = (C26163CVa) ((C37781kC) C1C7.A02(null, this.A00, 65700)).A08(str, 2, j, true).get();
            Number number = c26163CVa.A02;
            numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
            try {
                Number number2 = c26163CVa.A03;
                numValueOf2 = number2 != null ? Integer.valueOf(number2.intValue()) : null;
                try {
                    bArr = c26163CVa.A06;
                    String str3 = c26163CVa.A04;
                    if (str3 != null) {
                        string2 = Uri.fromFile(AnonymousClass001.A0G(str3)).toString();
                    }
                } catch (Exception e) {
                    e = e;
                    C18960nH.A0H("TamAttachmentHelper", "Error resolving content token", e);
                    if (numValueOf2 != null) {
                    }
                    return new C23949BSm(numValueOf, string2, string, 3, AnonymousClass001.A1S(bArr));
                }
            } catch (Exception e2) {
                e = e2;
                numValueOf2 = null;
            }
        } catch (Exception e3) {
            e = e3;
            numValueOf = null;
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            string = null;
        } else {
            int iIntValue = numValueOf2.intValue();
            string = iIntValue == 0 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : iIntValue == 1 ? "LOCALLY_SENT" : iIntValue == 2 ? "RESOLVED_FROM_WA" : iIntValue == 3 ? "RESOLVED_FROM_EB" : iIntValue == 4 ? "RESOLVED_FROM_DISK_CACHE" : iIntValue == 5 ? "RESOLVED_FROM_IN_MEMORY_FILE_PATH" : iIntValue == 6 ? "RESOLVED_FROM_LOCAL_MAPPING" : iIntValue == 7 ? "RESOLVED_FROM_RECEIVER_FETCH" : iIntValue == 8 ? "RESOLVED_FROM_IN_MEMORY_DATA_BLOB" : iIntValue == 9 ? "LOCALLY_SENT_TEMP_FILE_LOCATION" : iIntValue == 10 ? "RESOLVED_FROM_STICKER_TRANSPORT" : iIntValue == 11 ? "RESOLVED_FROM_MEDIA_PLATFORM" : iIntValue == -1 ? "PENDING_DOWNLOAD" : iIntValue == -2 ? "CONTENT_EXPIRED" : iIntValue == -3 ? "USER_DELETED" : iIntValue == -4 ? "CONTENT_REPLACED" : iIntValue == -5 ? "FILE_NOT_FOUND" : iIntValue == -6 ? "CONTENT_DELETED_BY_MESSAGE_EXPIRATION" : iIntValue == -7 ? "UNKNOWN_FAILURE" : iIntValue == -8 ? "TRANSPORT_FAILURE" : iIntValue == -9 ? "WCMMS_FAILURE" : iIntValue == -10 ? "MEM_FAILURE" : iIntValue == -11 ? "LEGACY_DOWNLOAD_FAILURE" : iIntValue == -12 ? "CONNECTION_BLOCK_FAILURE" : iIntValue == -13 ? "FULL_FALLBACK_FAILURE" : iIntValue == -14 ? "DISK_CACHE_FILE_NOT_FOUND" : iIntValue == -16 ? "MISSING_ATTACHMENT_ROW" : iIntValue == -17 ? "INVALID_CONTENT_TOKEN" : numValueOf2.toString();
        }
        return new C23949BSm(numValueOf, string2, string, 3, AnonymousClass001.A1S(bArr));
    }

    public Integer A02(String str) {
        File fileA0G = AnonymousClass001.A0G(C0C4.A04(str).getPath());
        if (!fileA0G.exists()) {
            return null;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0G));
        int length = (int) fileA0G.length();
        byte[] bArr = new byte[length];
        bufferedInputStream.read(bArr, 0, length);
        bufferedInputStream.close();
        C03R c03rA00 = A00(new C2LK((C2DU) C273418w.A0D(this.A01)), this, bArr, length);
        if (c03rA00 != null) {
            return (Integer) c03rA00.first;
        }
        return null;
    }
}
