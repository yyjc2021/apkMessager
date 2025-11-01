package p000X;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112875Qx implements C4AK {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;

    public C112875Qx(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2) {
        this.A01 = immutableList;
        this.A03 = str;
        this.A00 = immutableList2;
        this.A02 = str2;
    }

    @Override // p000X.C4AK
    public String BF5() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        ImmutableList immutableList = this.A01;
        if (immutableList != null && !immutableList.isEmpty()) {
            String str = this.A03;
            ImmutableList immutableList2 = this.A00;
            if (immutableList2 != null && !immutableList2.isEmpty()) {
                sbA0k.append("FOREIGN KEY (");
                Joiner joiner = new Joiner(", ");
                Function function = C275219w.A03;
                sbA0k.append(joiner.join(new C36721iF(function, immutableList)));
                sbA0k.append(") REFERENCES ");
                sbA0k.append(str);
                sbA0k.append(" (");
                sbA0k.append(new Joiner(", ").join(new C36721iF(function, immutableList2)));
                sbA0k.append(")");
                String str2 = this.A02;
                if (!Platform.stringIsNullOrEmpty(str2)) {
                    sbA0k.append(" ");
                    sbA0k.append(str2);
                }
                return sbA0k.toString();
            }
        }
        throw AnonymousClass001.A0q("All fields for foreign key must be specified");
    }
}
