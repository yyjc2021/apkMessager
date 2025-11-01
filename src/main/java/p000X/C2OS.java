package p000X;

import com.facebook.stash.core.FileStash;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.2OS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2OS implements FileStash {
    public boolean A00;
    public final InterfaceC17960lN A01;
    public final C32411Zu A02;
    public final File A03;

    public C2OS(C32411Zu c32411Zu, File file) {
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A03 = file;
        this.A02 = c32411Zu;
        this.A01 = c17980lP;
    }

    @Override // com.facebook.stash.core.Stash
    public Set getAllKeys() {
        int length;
        String[] list = this.A03.list();
        if (list == null || (length = list.length) == 0) {
            return C18170lm.A00;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(length);
        C09U c09u = new C09U(list);
        while (c09u.hasNext()) {
            String string = (String) c09u.next();
            if (string == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            Set set = AbstractC54122bB.A00;
            char[] charArray = string.toCharArray();
            C24750yX.A0C(charArray);
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < charArray.length) {
                char c = charArray[i];
                if (c == '%') {
                    try {
                        sb.append((char) Integer.parseInt(new String(charArray, i + 1, 2), 16));
                        i += 2;
                    } catch (NumberFormatException unused) {
                    }
                } else {
                    sb.append(c);
                }
                i++;
            }
            string = sb.toString();
            C24750yX.A0C(string);
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    @Override // com.facebook.stash.core.Stash
    public File getBaseStoragePath_ForInternalUse() {
        return this.A03;
    }

    @Override // com.facebook.stash.core.FileStash
    public File getFile(String str) {
        C24750yX.A0G(str, 0);
        File filePath = getFilePath(str);
        if (!filePath.exists()) {
            return null;
        }
        filePath.setLastModified(this.A01.now());
        return filePath;
    }

    @Override // com.facebook.stash.core.FileStash
    public File getFilePath(String str) {
        C24750yX.A0G(str, 0);
        File file = this.A03;
        Set set = AbstractC54122bB.A00;
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            if (c == '%' || AbstractC54122bB.A00.contains(Character.valueOf(c))) {
                sb.append('%');
                sb.append(Integer.toHexString(c));
            } else {
                sb.append(c);
            }
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return new File(file, string);
    }

    @Override // com.facebook.stash.core.Stash
    public int getItemCount() {
        String[] list = this.A03.list();
        if (list != null) {
            return list.length;
        }
        return 0;
    }

    @Override // com.facebook.stash.core.FileStash
    public long[] getItemInformation(String str) {
        C24750yX.A0G(str, 0);
        File filePath = getFilePath(str);
        return new long[]{filePath.lastModified(), C5PK.A00(filePath)};
    }

    @Override // com.facebook.stash.core.Stash
    public long getItemSizeBytes(String str) {
        C24750yX.A0G(str, 0);
        return C5PK.A00(getFilePath(str));
    }

    @Override // com.facebook.stash.core.Stash
    public long getSizeBytes() {
        return C5PK.A00(this.A03);
    }

    @Override // com.facebook.stash.core.Stash
    public boolean hasKey(String str) {
        C24750yX.A0G(str, 0);
        return getFilePath(str).exists();
    }

    @Override // com.facebook.stash.core.FileStash
    public File insertFile(String str) {
        C24750yX.A0G(str, 0);
        this.A03.mkdirs();
        File filePath = getFilePath(str);
        filePath.setLastModified(this.A01.now());
        return filePath;
    }

    @Override // com.facebook.stash.core.Stash
    public long lastAccessTime(String str) {
        C24750yX.A0G(str, 0);
        return getFilePath(str).lastModified();
    }

    @Override // com.facebook.stash.core.Stash
    public InputStream read(String str) {
        C24750yX.A0G(str, 0);
        try {
            File file = getFile(str);
            if (file == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            return this.A00 ? new BufferedInputStream(fileInputStream) : fileInputStream;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.stash.core.Stash
    public byte[] readResourceToMemory(String str) throws IOException {
        C24750yX.A0G(str, 0);
        InputStream inputStream = read(str);
        byte[] byteArray = null;
        if (inputStream != null) {
            try {
                long length = getFilePath(str).length();
                if (length > 2147483647L) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0W("Trying to read too big resource, size (b): ", length));
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) length);
                byte[] bArr = new byte[256];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } finally {
            }
        }
        if (inputStream != null) {
            inputStream.close();
        }
        return byteArray;
    }

    @Override // com.facebook.stash.core.Stash
    public boolean remove(String str) {
        C24750yX.A0G(str, 0);
        return this.A02.A05(getFilePath(str));
    }

    @Override // com.facebook.stash.core.Stash
    public boolean removeAll() {
        C32411Zu c32411Zu = this.A02;
        File file = this.A03;
        if (!c32411Zu.A05(file)) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    @Override // com.facebook.stash.core.Stash
    public boolean touch(String str) {
        C24750yX.A0G(str, 0);
        return getFilePath(str).setLastModified(this.A01.now());
    }

    @Override // com.facebook.stash.core.Stash
    public OutputStream write(String str) {
        FileOutputStream fileOutputStream;
        C24750yX.A0G(str, 0);
        File filePath = getFilePath(str);
        filePath.setLastModified(this.A01.now());
        try {
            fileOutputStream = new FileOutputStream(filePath);
        } catch (FileNotFoundException unused) {
            this.A03.mkdirs();
            fileOutputStream = new FileOutputStream(filePath);
        }
        return this.A00 ? new BufferedOutputStream(fileOutputStream) : fileOutputStream;
    }

    @Override // com.facebook.stash.core.Stash
    public boolean remove(String str, int i) {
        C24750yX.A0G(str, 0);
        return remove(str);
    }

    @Override // com.facebook.stash.core.Stash
    public void write(String str, byte[] bArr) throws IOException {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        OutputStream outputStreamWrite = write(str);
        try {
            outputStreamWrite.write(bArr);
            outputStreamWrite.close();
        } finally {
        }
    }
}
