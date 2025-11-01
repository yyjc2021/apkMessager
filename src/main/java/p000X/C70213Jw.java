package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.3Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70213Jw {
    public static volatile Integer A04;
    public final long A00;
    public final EnumC57382hd A01;
    public final Integer A02;
    public final Set A03;

    public C70213Jw(EnumC57382hd enumC57382hd, Integer num, Set set, long j) {
        this.A00 = j;
        this.A02 = num;
        this.A01 = enumC57382hd;
        this.A03 = Collections.unmodifiableSet(set);
        Integer numA00 = A00();
        Preconditions.checkArgument((numA00 == C0RG.A00 && this.A00 == -1) || (numA00 == C0RG.A01 && this.A00 != -1));
    }

    public Integer A00() {
        if (this.A03.contains("loadType")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = C0RG.A00;
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70213Jw) {
                C70213Jw c70213Jw = (C70213Jw) obj;
                if (this.A00 != c70213Jw.A00 || A00() != c70213Jw.A00() || this.A01 != c70213Jw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((C18O.A00(this.A00) + 31) * 31) + 25;
        Integer numA00 = A00();
        return (((iA00 * 31) + (numA00 == null ? -1 : numA00.intValue())) * 31) + this.A01.ordinal();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VirtualFolderLoaderParams{endTimeMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", fetchCount=");
        sbA0k.append(25);
        sbA0k.append(", loadType=");
        Integer numA00 = A00();
        sbA0k.append(numA00 != null ? 1 - numA00.intValue() != 0 ? "THREAD_LIST" : "LOAD_MORE" : StrictModeDI.empty);
        sbA0k.append(ECE.A00(234));
        sbA0k.append(this.A01);
        return C18O.A0n(sbA0k);
    }
}
