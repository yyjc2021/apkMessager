package p000X;

import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GDR {
    public FLP A00;
    public String A01;

    public static GDR A00(FLP flp, String str) {
        if (Platform.stringIsNullOrEmpty(str)) {
            throw AnonymousClass001.A0L("queueEntityId cannot be null nor empty");
        }
        GDR gdr = new GDR();
        Preconditions.checkNotNull(str);
        gdr.A01 = str;
        gdr.A00 = flp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gdr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GDR) {
                GDR gdr = (GDR) obj;
                if (!this.A01.equals(gdr.A01) || this.A00 != gdr.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A04(this.A01, 527));
    }

    public String toString() {
        return String.format("id:%s, type:%s", this.A01, this.A00.name());
    }
}
