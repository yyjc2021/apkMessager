package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.zip.ZipEntry;
import redex.C$StoreFenceHelper;

/* renamed from: X.0wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23890wX extends C24190xA implements Comparable {
    public final int A00;
    public final ZipEntry A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C23890wX c23890wX = (C23890wX) obj;
                if (!this.A01.equals(c23890wX.A01) || this.A00 != c23890wX.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return super.A01.compareTo(((C24190xA) obj).A01);
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }

    @NeverInline
    public C23890wX(String str, ZipEntry zipEntry, int i) {
        String strValueOf = String.valueOf(zipEntry.getCrc());
        super.A01 = str;
        super.A00 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = zipEntry;
        this.A00 = i;
    }
}
