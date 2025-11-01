package p000X;

import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.0Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10080Oe {
    public char A00;
    public char A04;
    public int A05;
    public RandomAccessFile A06;
    public final String A07;
    public int A01 = -1;
    public boolean A02 = true;
    public boolean A03 = false;
    public final byte[] A08 = new byte[512];

    public void A04() throws IOException {
        this.A02 = true;
        RandomAccessFile randomAccessFile = this.A06;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.seek(0L);
            } catch (IOException unused) {
                A00();
            }
        }
        if (this.A06 == null) {
            try {
                this.A06 = new RandomAccessFile(this.A07, "r");
            } catch (IOException unused2) {
                this.A02 = false;
                A00();
            }
        }
        if (this.A02) {
            this.A01 = -1;
            this.A05 = 0;
            this.A00 = (char) 0;
            this.A04 = (char) 0;
            this.A03 = false;
        }
    }

    public C10080Oe(String str) {
        this.A07 = str;
    }

    private void A00() {
        RandomAccessFile randomAccessFile = this.A06;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.A06 = null;
                throw th;
            }
            this.A06 = null;
        }
    }

    public static void A02(C10080Oe c10080Oe) {
        if (c10080Oe.A03) {
            throw new C14670dz("Can only rewind one step!");
        }
        c10080Oe.A01--;
        c10080Oe.A00 = c10080Oe.A04;
        c10080Oe.A03 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return r4 * r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A03() {
        long j = 1;
        long j2 = 0;
        boolean z = true;
        while (true) {
            if (A06()) {
                A01(this);
                if (!Character.isDigit(this.A00)) {
                    if (!z) {
                        A02(this);
                        break;
                    }
                    if (this.A00 != '-') {
                        throw new C14670dz("Couldn't read number!");
                    }
                    j = -1;
                } else {
                    j2 = (j2 * 10) + (this.A00 - '0');
                }
                z = false;
            } else if (z) {
                throw new C14670dz("Couldn't read number because the file ended!");
            }
        }
    }

    public void A05() {
        boolean z = false;
        while (A06()) {
            A01(this);
            if (this.A00 == ' ') {
                z = true;
            } else if (z) {
                A02(this);
                return;
            }
        }
    }

    public boolean A06() {
        RandomAccessFile randomAccessFile;
        if (this.A02 && (randomAccessFile = this.A06) != null) {
            int i = this.A01;
            int i2 = this.A05;
            if (i <= i2 - 1) {
                if (i < i2 - 1) {
                    return true;
                }
                try {
                    this.A05 = randomAccessFile.read(this.A08);
                    this.A01 = -1;
                } catch (IOException unused) {
                    this.A02 = false;
                    A00();
                }
                return A06();
            }
        }
        return false;
    }

    public static void A01(C10080Oe c10080Oe) {
        if (!c10080Oe.A06()) {
            throw AnonymousClass001.A14();
        }
        int i = c10080Oe.A01 + 1;
        c10080Oe.A01 = i;
        c10080Oe.A04 = c10080Oe.A00;
        c10080Oe.A00 = (char) c10080Oe.A08[i];
        c10080Oe.A03 = false;
    }

    public void finalize() {
        int iA03 = C0DX.A03(2002137234);
        A00();
        C0DX.A09(-1024868264, iA03);
    }
}
