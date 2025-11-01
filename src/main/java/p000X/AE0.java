package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;

/* loaded from: classes5.dex */
public final class AE0 implements InterfaceC22170Agy {
    public FbUserSession A00;
    public C41681s6 A01;
    public InterfaceC187048r6 A02;
    public InterfaceC22305AjS A03;
    public C181488gO A04;
    public Float A05;

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACX() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACi() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[PHI: r3
      0x003d: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v10 java.lang.String) binds: [B:17:0x003a, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC22170Agy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2) {
        String strA15;
        Integer numValueOf;
        float fFloatValue;
        C119085j7 c119085j7A0y;
        C119085j7 c119085j7A0y2;
        C138736ef c138736efAyI = this.A03.AyI();
        Integer numValueOf2 = null;
        if (c138736efAyI == null || (c119085j7A0y2 = c138736efAyI.A0y()) == null) {
            strA15 = null;
            if (c138736efAyI == null) {
                numValueOf = null;
                if (c138736efAyI != null) {
                    c119085j7A0y = c138736efAyI.A0y();
                    if (c119085j7A0y != null) {
                        numValueOf2 = Integer.valueOf(AbstractC165607oQ.A05(c119085j7A0y));
                    }
                }
            }
            int iIntValue = 0;
            int iIntValue2 = 0;
            if (strA15 != null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            try {
                Uri uriA04 = C0C4.A04(strA15);
                if (uriA04 != null) {
                    ImageAttachmentUris imageAttachmentUris = new ImageAttachmentUris(uriA04);
                    if (numValueOf == null || numValueOf2 == null) {
                        fFloatValue = 1.0f;
                    } else {
                        iIntValue2 = numValueOf2.intValue();
                        iIntValue = numValueOf.intValue();
                        fFloatValue = iIntValue2 / iIntValue;
                    }
                    C8W7 c8w7 = new C8W7(this.A01, new C8W6());
                    c8w7.A2P(this.A00);
                    C181488gO c181488gO = this.A04;
                    c8w7.A2T(c181488gO);
                    c8w7.A2S(c181488gO.A03.A0V);
                    c8w7.A2R(this.A02);
                    c8w7.A2Q(new ImageAttachmentData(null, imageAttachmentUris, null, null, null, null, null, null, null, null, null, null, iIntValue, iIntValue2, 0L, false, false, false, false, false));
                    Float f = this.A05;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    }
                    C8W6 c8w6 = c8w7.A01;
                    c8w6.A00 = fFloatValue;
                    c8w6.A0C = c8w1;
                    c8w6.A0B = c8w2;
                    c8w6.A0J = true;
                    return c8w7.A2N();
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        strA15 = AbstractC165607oQ.A15(c119085j7A0y2);
        C119085j7 c119085j7A0y3 = c138736efAyI.A0y();
        if (c119085j7A0y3 != null) {
            numValueOf = Integer.valueOf(AbstractC165607oQ.A04(c119085j7A0y3));
        }
        c119085j7A0y = c138736efAyI.A0y();
        if (c119085j7A0y != null) {
        }
        int iIntValue3 = 0;
        int iIntValue22 = 0;
        if (strA15 != null) {
        }
    }
}
