package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.1i2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36601i2 {
    public final EnumC36231hP A00;
    public final ImmutableList A01;
    public final String A02;

    public C36601i2(EnumC36231hP enumC36231hP, ImmutableList immutableList, String str) {
        C24750yX.A0G(immutableList, 1);
        this.A01 = immutableList;
        this.A00 = enumC36231hP;
        this.A02 = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RankedScores{type=");
        sb.append(this.A00);
        sb.append(",scoresSize=");
        sb.append(this.A01.size());
        sb.append(",defaultRequestId=");
        sb.append(this.A02);
        sb.append('}');
        return sb.toString();
    }
}
