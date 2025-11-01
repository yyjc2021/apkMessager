package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fgz */
/* loaded from: classes7.dex */
public final class C32999Fgz {
    public MontageBucketPreview A00;
    public ImmutableList A01;
    public ImmutableList A02;

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public final int A00() {
        ?? A1S = AnonymousClass001.A1S(this.A00);
        ImmutableList immutableList = this.A02;
        int size = A1S;
        if (!immutableList.isEmpty()) {
            size = A1S + 1 + immutableList.size();
        }
        ImmutableList immutableList2 = this.A01;
        return !immutableList2.isEmpty() ? size + 1 + immutableList2.size() : size;
    }

    public final int A01() {
        if (this.A01.isEmpty()) {
            return -1;
        }
        int i = this.A00 == null ? 0 : 1;
        ImmutableList immutableList = this.A02;
        return immutableList.isEmpty() ? i : i + immutableList.size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MontageBucketPreview A02(int i) {
        int i2;
        ImmutableList immutableList;
        if (i == A01()) {
            return null;
        }
        if (this.A02.isEmpty()) {
            i2 = -1;
        } else {
            i2 = 1;
            if (this.A00 == null) {
                i2 = 0;
            }
        }
        if (i == i2 || i < 0 || i >= A00()) {
            return null;
        }
        MontageBucketPreview montageBucketPreview = this.A00;
        if (montageBucketPreview != null && i == 0) {
            return montageBucketPreview;
        }
        int size = i - 1;
        if (montageBucketPreview != null) {
            size--;
        }
        if (A01() == -1 || i <= A01()) {
            immutableList = this.A02;
            if (immutableList.isEmpty()) {
                throw C18N.A0k();
            }
        } else {
            ImmutableList immutableList2 = this.A02;
            if (!immutableList2.isEmpty()) {
                size = (size - immutableList2.size()) - 1;
            }
            immutableList = this.A01;
        }
        return (MontageBucketPreview) immutableList.get(size);
    }
}
