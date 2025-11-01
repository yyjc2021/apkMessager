package p000X;

/* renamed from: X.BRt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23942BRt extends C0JW {
    public static final C23942BRt A03;
    public static final C23942BRt A04;
    public final CPS A00;
    public final CPS A01;
    public final CPS A02;

    static {
        C29 c29 = C29.A00;
        C2A c2a = C2A.A00;
        A04 = new C23942BRt(c29, c29, c2a);
        C28 c28 = C28.A00;
        A03 = new C23942BRt(c28, c28, c2a);
    }

    public C23942BRt(CPS cps, CPS cps2, CPS cps3) {
        C24750yX.A0G(cps3, 3);
        this.A01 = cps;
        this.A00 = cps2;
        this.A02 = cps3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23942BRt) {
                C23942BRt c23942BRt = (C23942BRt) obj;
                if (!C24750yX.areEqual(this.A01, c23942BRt.A01) || !C24750yX.areEqual(this.A00, c23942BRt.A00) || !C24750yX.areEqual(this.A02, c23942BRt.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A00, C18N.A06(this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EncryptedBackupMetadata(lastSyncTimeHumanFormatted=");
        sbA0k.append(this.A01);
        sbA0k.append(", creationTimeFormatted=");
        sbA0k.append(this.A00);
        sbA0k.append(", backupSizeFormatted=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
