package p000X;

import java.util.Iterator;

/* renamed from: X.OGk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC50202OGk implements Iterator {
    public int A00 = 2;
    public Object A01;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        r7 = 0;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        r5 = r6.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        if (r2 >= r5) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
    
        r1 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        if (r1 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
    
        r0 = com.facebook.secure.strictmodedi.StrictModeDI.empty;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003e, code lost:
    
        r0 = r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        r0 = p000X.L6v.A00(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0077, code lost:
    
        if (r3 >= r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
    
        r5.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r3 >= r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
    
        r5.charAt(r6 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r4.A04 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
    
        r4 = r9.length();
        r3 = p000X.AbstractC44813L6s.A0k(r4, r5 * 16);
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009c, code lost:
    
        r2 = r9.indexOf("%s", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
    
        if (r2 == (-1)) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a4, code lost:
    
        r3.append((java.lang.CharSequence) r9, r0, r2);
        r1 = r7 + 1;
        r3.append(r6[r7]);
        r0 = r2 + 2;
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        if (r1 >= r5) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
    
        r3.append((java.lang.CharSequence) r9, r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        if (r7 >= r5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b9, code lost:
    
        r0 = p000X.AbstractC44814L6t.A04(" [", r3, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r0 >= r5) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        r0 = p000X.AbstractC44814L6t.A04(", ", r3, r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c8, code lost:
    
        r3.append(']');
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d6, code lost:
    
        throw new java.lang.IndexOutOfBoundsException(r3.toString());
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean hasNext() {
        int i;
        int length;
        String string;
        CharSequence charSequence;
        Object[] objArrA1a;
        String str;
        String strA00;
        int i2;
        int i3 = this.A00;
        if (i3 == 4) {
            throw new IllegalStateException();
        }
        int i4 = i3 - 1;
        if (i4 != 0) {
            if (i4 != 2) {
                this.A00 = 4;
                MBd mBd = (MBd) this;
                loop0: do {
                    i = mBd.A00;
                    while (true) {
                        length = mBd.A00;
                        if (length == -1) {
                            ((AbstractC50202OGk) mBd).A00 = 3;
                            string = null;
                            break loop0;
                        }
                        charSequence = mBd.A03;
                        int length2 = charSequence.length();
                        if (length < 0) {
                            objArrA1a = AnonymousClass001.A1a("index", length);
                            str = "%s (%s) must not be negative";
                            break loop0;
                        }
                        if (length <= length2) {
                            while (true) {
                                if (length >= length2) {
                                    break;
                                }
                                if (charSequence.charAt(length) != ((MBe) mBd.A05).A00) {
                                    length++;
                                } else if (length != -1) {
                                    i2 = length + 1;
                                    mBd.A00 = i2;
                                }
                            }
                            length = charSequence.length();
                            mBd.A00 = -1;
                            i2 = -1;
                            if (i2 != i) {
                                break;
                            }
                            int i5 = i2 + 1;
                            mBd.A00 = i5;
                            if (i5 > charSequence.length()) {
                                mBd.A00 = -1;
                            }
                        } else {
                            if (length2 < 0) {
                                throw AbstractC10760Rg.A03("negative size: ", length2);
                            }
                            objArrA1a = AbstractC44815L6u.A1Z("index", length, length2);
                            str = "%s (%s) must not be greater than size (%s)";
                        }
                    }
                } while (i == length);
                int i6 = mBd.A01;
                if (i6 == 1) {
                    length = charSequence.length();
                    mBd.A00 = -1;
                    if (length > i) {
                        charSequence.charAt(length - 1);
                    }
                } else {
                    mBd.A01 = i6 - 1;
                }
                string = charSequence.subSequence(i, length).toString();
                this.A01 = string;
                if (this.A00 != 3) {
                    this.A00 = 1;
                }
            }
            return false;
        }
        return true;
        objArrA1a[i] = strA00;
        int i7 = i7 + 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        this.A00 = 2;
        Object obj = this.A01;
        this.A01 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }
}
