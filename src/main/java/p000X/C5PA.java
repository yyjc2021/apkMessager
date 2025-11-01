package p000X;

import com.facebook.stash.core.FileStash;
import java.io.File;
import java.util.Collection;

/* renamed from: X.5PA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5PA implements C4ZY {
    public FileStash A00;
    public boolean A01;

    @Override // p000X.C4ZY
    public Collection AYb() {
        return this.A00.getAllKeys();
    }

    @Override // p000X.C4ZY
    public boolean BcF(String str) {
        File filePath = this.A00.getFilePath(str);
        return filePath.exists() && !filePath.canExecute();
    }

    @Override // p000X.C4ZY
    public long Bco(String str) {
        return 0L;
    }

    @Override // p000X.C4ZY
    public long[] getItemInformation(String str) {
        if (!this.A01) {
            return new long[]{0, this.A00.lastAccessTime(str), this.A00.getItemSizeBytes(str)};
        }
        long[] itemInformation = this.A00.getItemInformation(str);
        return new long[]{0, itemInformation[0], itemInformation[1]};
    }

    @Override // p000X.C4ZY
    public boolean remove(String str, int i) {
        return this.A00.remove(str, i);
    }
}
