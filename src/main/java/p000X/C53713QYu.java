package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.QYu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53713QYu {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Object A06;
    public String A07;
    public Map A08;
    public byte[] A09;

    public C53713QYu(C6OB c6ob) {
        this.A05 = c6ob.A06;
        this.A04 = c6ob.A05;
        this.A01 = c6ob.A01;
        this.A09 = c6ob.A0A;
        this.A08 = c6ob.A09;
        this.A03 = c6ob.A04;
        this.A02 = c6ob.A03;
        this.A07 = c6ob.A08;
        this.A00 = c6ob.A00;
        this.A06 = c6ob.A07;
    }

    public C6OB A00() {
        Uri uri = this.A05;
        if (uri == null) {
            AbstractC116205dI.A04(uri, "The uri must be set.");
            throw C0RU.createAndThrow();
        }
        long j = this.A04;
        int i = this.A01;
        byte[] bArr = this.A09;
        Map map = this.A08;
        long j2 = this.A03;
        long j3 = this.A02;
        return new C6OB(uri, this.A06, this.A07, map, bArr, i, this.A00, j, j2, j3);
    }

    public C53713QYu() {
        this.A01 = 1;
        this.A08 = Collections.emptyMap();
        this.A02 = -1L;
    }
}
