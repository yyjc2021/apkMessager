package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.MoreObjects;
import java.util.EnumSet;

/* renamed from: X.1h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36041h4 {
    public final int A00;
    public final FbUserSession A01;
    public final EnumSet A02;

    public C36041h4(EnumSet enumSet, int i) {
        C24750yX.A0G(enumSet, 1);
        this.A02 = enumSet;
        this.A00 = i;
        this.A01 = ((C19p) C272118f.A01(66011)).A02();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36041h4) {
                C36041h4 c36041h4 = (C36041h4) obj;
                if (!C24750yX.areEqual(this.A02, c36041h4.A02) || this.A00 != c36041h4.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A02.hashCode();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(C36041h4.class);
        stringHelper.add("listsToLoad", this.A02);
        stringHelper.add("maxContacts", this.A00);
        return C24750yX.A03(stringHelper);
    }

    public C36041h4(EnumSet enumSet, int i, boolean z) {
        this.A02 = enumSet;
        this.A00 = i;
        this.A01 = ((C19p) C272118f.A01(66011)).A02();
    }
}
