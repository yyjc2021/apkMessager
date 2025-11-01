package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Qhh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53870Qhh {
    public float A00;
    public int A01;
    public int A02;
    public Integer A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static int A00(String str) throws NumberFormatException {
        try {
            int i = Integer.parseInt(str.trim());
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC116545dq.A04("SsaStyle", AbstractC10760Rg.A0Z("Ignoring unknown alignment: ", str));
        return -1;
    }

    public static Integer A01(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC116205dI.A05(ECH.A1Z((j > KeyPairVersion.UINT32MAX ? 1 : (j == KeyPairVersion.UINT32MAX ? 0 : -1))));
            return AbstractC50867Og2.A0U(j);
        } catch (IllegalArgumentException e) {
            AbstractC116545dq.A06("SsaStyle", AbstractC10760Rg.A0k("Failed to parse color expression: '", str, "'"), e);
            return null;
        }
    }

    public static boolean A02(String str) throws NumberFormatException {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            AbstractC116545dq.A06("SsaStyle", AbstractC10760Rg.A0k("Failed to parse boolean value: '", str, "'"), e);
            return false;
        }
    }
}
