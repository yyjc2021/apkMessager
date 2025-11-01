package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.6Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133256Oa {
    public final int A00;
    public final C133386Oo A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x001d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C133256Oa(String str, byte[] bArr, byte[] bArr2, int i, int i2, int i3, boolean z) {
        int i4;
        String str2;
        String str3;
        AbstractC116205dI.A05((bArr2 == null) ^ AnonymousClass001.A1O(i));
        this.A03 = z;
        this.A02 = str;
        this.A00 = i;
        this.A04 = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    str3 = "cbc1";
                    if (str.equals(str3)) {
                        i4 = 2;
                        break;
                    }
                    AbstractC116545dq.A04("TrackEncryptionBox", AbstractC10760Rg.A0k("Unsupported protection scheme type '", str, "'. Assuming AES-CTR crypto mode."));
                    i4 = 1;
                    break;
                case 3046671:
                    str3 = "cbcs";
                    if (str.equals(str3)) {
                    }
                    AbstractC116545dq.A04("TrackEncryptionBox", AbstractC10760Rg.A0k("Unsupported protection scheme type '", str, "'. Assuming AES-CTR crypto mode."));
                    i4 = 1;
                    break;
                case 3049879:
                    str2 = "cenc";
                    if (!str.equals(str2)) {
                        AbstractC116545dq.A04("TrackEncryptionBox", AbstractC10760Rg.A0k("Unsupported protection scheme type '", str, "'. Assuming AES-CTR crypto mode."));
                    }
                    i4 = 1;
                    break;
                case 3049895:
                    str2 = "cens";
                    if (!str.equals(str2)) {
                    }
                    i4 = 1;
                    break;
            }
        } else {
            i4 = 1;
        }
        C133386Oo c133386Oo = new C133386Oo();
        c133386Oo.A01 = i4;
        c133386Oo.A03 = bArr;
        c133386Oo.A02 = i2;
        c133386Oo.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c133386Oo;
    }
}
