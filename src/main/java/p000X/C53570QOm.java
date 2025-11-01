package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QOm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53570QOm {
    public EnumC174368Cd A02;
    public Pg8 A03;
    public Long A04;
    public boolean A08;
    public boolean A0B;
    public boolean A0C;
    public boolean A0E;
    public boolean A0F;
    public Set A05 = AnonymousClass001.A0x();
    public int A00 = 2014;
    public boolean A06 = true;
    public boolean A07 = true;
    public boolean A09 = true;
    public boolean A0A = true;
    public int A01 = 20000;
    public boolean A0D = true;

    public void A00(long j) {
        this.A04 = Long.valueOf(j);
        if (this.A05.contains("maxVideoUploadLengthMs")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A05);
        this.A05 = hashSetA0y;
        hashSetA0y.add("maxVideoUploadLengthMs");
    }
}
