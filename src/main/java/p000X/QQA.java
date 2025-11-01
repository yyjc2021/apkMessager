package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class QQA {
    public final Uri A00;
    public final ImmutableList A01;

    @Deprecated
    public final ImmutableList A02;
    public final ImmutableMap A03;

    @Deprecated
    public final ImmutableMap A04;
    public final UUID A05;

    @Deprecated
    public final UUID A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final byte[] A0A;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QQA(C6LZ c6lz) {
        boolean z;
        boolean z2 = c6lz.A04;
        if (z2) {
            z = c6lz.A00 != null;
        }
        AbstractC116205dI.A06(z);
        UUID uuid = c6lz.A03;
        AbstractC116205dI.A01(uuid);
        this.A05 = uuid;
        this.A06 = uuid;
        this.A00 = c6lz.A00;
        ImmutableMap immutableMap = c6lz.A02;
        this.A04 = immutableMap;
        this.A03 = immutableMap;
        this.A08 = c6lz.A05;
        this.A07 = z2;
        this.A09 = c6lz.A06;
        ImmutableList immutableList = c6lz.A01;
        this.A02 = immutableList;
        this.A01 = immutableList;
        byte[] bArr = c6lz.A07;
        this.A0A = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QQA) {
                QQA qqa = (QQA) obj;
                if (!this.A05.equals(qqa.A05) || !AbstractC57752iI.A00(this.A00, qqa.A00) || !AbstractC57752iI.A00(this.A03, qqa.A03) || this.A08 != qqa.A08 || this.A07 != qqa.A07 || this.A09 != qqa.A09 || !this.A01.equals(qqa.A01) || !Arrays.equals(this.A0A, qqa.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A0A, AnonymousClass002.A03(this.A01, (((((AnonymousClass002.A03(this.A03, (C18N.A06(this.A05) + AnonymousClass001.A03(this.A00)) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31));
    }
}
