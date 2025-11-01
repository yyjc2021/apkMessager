package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* renamed from: X.1hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36171hI {
    public static final C36171hI A03 = new C36171hI(ImmutableList.m410of(), ImmutableList.m410of(), "");
    public ImmutableList A00;
    public final ImmutableList A01;
    public final String A02;

    public C36171hI(ImmutableList immutableList, ImmutableList immutableList2, String str) {
        this.A02 = str;
        this.A00 = immutableList;
        this.A01 = immutableList2;
        if (immutableList.size() == immutableList2.size()) {
            return;
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C36171hI c36171hI = (C36171hI) obj;
                if (!Objects.equal(this.A02, c36171hI.A02) || !this.A00.equals(c36171hI.A00) || !this.A01.equals(c36171hI.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A00, this.A01});
    }
}
