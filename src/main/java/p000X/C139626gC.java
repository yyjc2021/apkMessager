package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.6gC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139626gC {
    public long A00;
    public long A01;
    public long A02;
    public final int A03;
    public final Uri A04;
    public final C6OD A05;
    public final String A06;
    public final byte[] A07;

    public C139626gC(C6OB c6ob, String str) {
        C24750yX.A0G(str, 2);
        this.A06 = str;
        this.A00 = c6ob.A02;
        this.A02 = c6ob.A04;
        this.A04 = c6ob.A06;
        this.A03 = c6ob.A00;
        this.A07 = c6ob.A0A;
        this.A01 = c6ob.A03;
        this.A05 = C6OD.A00(c6ob);
    }

    public final C6OB A00() {
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri = this.A04;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        byte[] bArr = this.A07;
        long j = this.A00;
        long j2 = this.A02;
        long j3 = j - j2;
        long j4 = this.A01;
        if (j4 <= 0) {
            j4 = -1;
        }
        String str = this.A06;
        int i = this.A03;
        C6OD c6od = this.A05;
        if (uri != null) {
            return new C6OB(uri, c6od, str, mapEmptyMap, bArr, 1, i, j3, j2, j4);
        }
        AbstractC116205dI.A04(uri, "The uri must be set.");
        throw C0RU.createAndThrow();
    }
}
