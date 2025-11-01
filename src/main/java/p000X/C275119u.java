package p000X;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.19u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C275119u implements C4AV {
    @Override // p000X.C4AV
    public /* bridge */ /* synthetic */ Object Ckn(File file) throws Throwable {
        String str;
        Object[] objArr;
        boolean z = false;
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                Object utf = dataInputStream2.readUTF();
                if ("GK_STATE".equals(utf)) {
                    int i = dataInputStream2.readInt();
                    if (i == 1) {
                        String utf2 = dataInputStream2.readUTF();
                        byte[] bArr = new byte[dataInputStream2.readInt()];
                        dataInputStream2.readFully(bArr);
                        try {
                            C27581Ac c27581Ac = new C27581Ac(utf2, bArr);
                            AbstractC27591Ad.A00(dataInputStream2, false);
                            return c27581Ac;
                        } catch (Throwable th) {
                            th = th;
                            dataInputStream = dataInputStream2;
                            z = true;
                            AbstractC27591Ad.A00(dataInputStream, !z);
                            throw th;
                        }
                    }
                    str = "Cannot read gatekeepers state, invalid version: %s";
                    objArr = new Object[1];
                    utf = Integer.valueOf(i);
                } else {
                    str = "Cannot read gatekeepers state, invalid signature: %s";
                    objArr = new Object[1];
                }
                objArr[0] = utf;
                C18960nH.A0P("StateFileSerializer", str, objArr);
                AbstractC27591Ad.A00(dataInputStream2, true);
                return null;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p000X.C4AV
    public /* bridge */ /* synthetic */ void DM4(File file, Object obj) throws IOException {
        C27581Ac c27581Ac = (C27581Ac) obj;
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file), 1024));
        try {
            dataOutputStream.writeUTF("GK_STATE");
            dataOutputStream.writeInt(1);
            dataOutputStream.writeUTF(c27581Ac.A00);
            byte[] bArr = c27581Ac.A01;
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
            AbstractC27591Ad.A00(dataOutputStream, false);
        } catch (Throwable th) {
            AbstractC27591Ad.A00(dataOutputStream, true);
            throw th;
        }
    }
}
