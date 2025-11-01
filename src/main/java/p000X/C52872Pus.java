package p000X;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.Pus, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52872Pus {
    public int A00;
    public int A01;
    public Pfp A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52872Pus c52872Pus = (C52872Pus) obj;
                if (this.A02 != c52872Pus.A02 || this.A01 != c52872Pus.A01 || this.A00 != c52872Pus.A00 || this.A04 != c52872Pus.A04 || !C24750yX.areEqual(this.A03, c52872Pus.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A03;
        Pfp pfp = this.A02;
        Integer numValueOf = Integer.valueOf(this.A01);
        Integer numValueOf2 = Integer.valueOf(this.A00);
        Boolean boolValueOf = Boolean.valueOf(this.A04);
        return Arrays.hashCode(str != null ? new Object[]{pfp, numValueOf, numValueOf2, false, boolValueOf, str} : new Object[]{pfp, numValueOf, numValueOf2, false, boolValueOf});
    }

    public String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("codec", this.A02);
        mapA0w.put("profile", Integer.valueOf(this.A01));
        mapA0w.put("level", Integer.valueOf(this.A00));
        mapA0w.put("useBframe", C18N.A0g());
        mapA0w.put("mediaCodecName", this.A03);
        return AbstractC54086QoK.A03(C52872Pus.class, mapA0w);
    }
}
