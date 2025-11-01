package p000X;

import com.facebook.stash.core.FileStash;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Set;

/* renamed from: X.4Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC89994Hs implements FileStash {
    public boolean A00;
    public final FileStash A01;

    public AbstractC89994Hs(FileStash fileStash) {
        this.A01 = fileStash;
        if (fileStash instanceof AbstractC89994Hs) {
            this.A00 = true;
        }
    }

    public File A02(String str) {
        if (!this.A00) {
            return this.A01.getFile(str);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, "null cannot be cast to non-null type com.facebook.stash.events.IStashWithEvents");
        return ((AbstractC89994Hs) fileStash).A02(str);
    }

    public File A03(String str) {
        if (!this.A00) {
            return this.A01.insertFile(str);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, "null cannot be cast to non-null type com.facebook.stash.events.IStashWithEvents");
        return ((AbstractC89994Hs) fileStash).A03(str);
    }

    public InputStream A04(String str) {
        if (!this.A00) {
            return this.A01.read(str);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, "null cannot be cast to non-null type com.facebook.stash.events.IStashWithEvents");
        return ((AbstractC89994Hs) fileStash).A04(str);
    }

    public OutputStream A05(String str) {
        return this.A00 ? ((AbstractC89994Hs) this.A01).A05(str) : this.A01.write(str);
    }

    public void A06(String str, byte[] bArr) {
        if (this.A00) {
            ((AbstractC89994Hs) this.A01).A06(str, bArr);
        }
        this.A01.write(str, bArr);
    }

    public boolean A07(String str) {
        if (this.A00) {
            FileStash fileStash = this.A01;
            C24750yX.A0K(fileStash, "null cannot be cast to non-null type com.facebook.stash.events.IStashWithEvents");
            ((AbstractC89994Hs) fileStash).A07(str);
        }
        return this.A01.remove(str);
    }

    public boolean A08(String str, int i) {
        if (!this.A00) {
            return this.A01.remove(str, i);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, "null cannot be cast to non-null type com.facebook.stash.events.IStashWithEvents");
        return ((AbstractC89994Hs) fileStash).A08(str, i);
    }

    public byte[] A09(String str) {
        return this.A00 ? ((AbstractC89994Hs) this.A01).A09(str) : this.A01.readResourceToMemory(str);
    }

    @Override // com.facebook.stash.core.Stash
    public Set getAllKeys() {
        return this.A01.getAllKeys();
    }

    @Override // com.facebook.stash.core.Stash
    public File getBaseStoragePath_ForInternalUse() {
        return this.A01.getBaseStoragePath_ForInternalUse();
    }

    @Override // com.facebook.stash.core.FileStash
    public /* synthetic */ File getFile(String str) {
        C24750yX.A0G(str, 1);
        return A02(str);
    }

    @Override // com.facebook.stash.core.FileStash
    public File getFilePath(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.getFilePath(str);
    }

    @Override // com.facebook.stash.core.Stash
    public int getItemCount() {
        return this.A01.getItemCount();
    }

    @Override // com.facebook.stash.core.FileStash
    public long[] getItemInformation(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.getItemInformation(str);
    }

    @Override // com.facebook.stash.core.Stash
    public long getItemSizeBytes(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.getItemSizeBytes(str);
    }

    @Override // com.facebook.stash.core.Stash
    public long getSizeBytes() {
        return this.A01.getSizeBytes();
    }

    @Override // com.facebook.stash.core.Stash
    public boolean hasKey(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.hasKey(str);
    }

    @Override // com.facebook.stash.core.FileStash
    public /* synthetic */ File insertFile(String str) {
        C24750yX.A0G(str, 1);
        return A03(str);
    }

    @Override // com.facebook.stash.core.Stash
    public long lastAccessTime(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.lastAccessTime(str);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ InputStream read(String str) {
        C24750yX.A0G(str, 1);
        return A04(str);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ byte[] readResourceToMemory(String str) {
        C24750yX.A0G(str, 1);
        return A09(str);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ boolean remove(String str) {
        C24750yX.A0G(str, 1);
        return A07(str);
    }

    @Override // com.facebook.stash.core.Stash
    public boolean removeAll() {
        return this.A01.removeAll();
    }

    @Override // com.facebook.stash.core.Stash
    public boolean touch(String str) {
        C24750yX.A0G(str, 0);
        return this.A01.touch(str);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ OutputStream write(String str) {
        C24750yX.A0G(str, 1);
        return A05(str);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ boolean remove(String str, int i) {
        C24750yX.A0G(str, 1);
        return A08(str, i);
    }

    @Override // com.facebook.stash.core.Stash
    public /* synthetic */ void write(String str, byte[] bArr) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(bArr, 2);
        A06(str, bArr);
    }
}
