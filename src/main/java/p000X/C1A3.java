package p000X;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.1A3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1A3 implements C4AV {
    @Override // p000X.C4AV
    public /* bridge */ /* synthetic */ Object Ckn(File file) throws Throwable {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
        boolean z = false;
        try {
            String utf = dataInputStream.readUTF();
            if ("GK_NAMES".equals(utf)) {
                int i = dataInputStream.readInt();
                if (i == 1) {
                    String utf2 = dataInputStream.readUTF();
                    int i2 = dataInputStream.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        arrayListA0u.add(dataInputStream.readUTF());
                    }
                    try {
                        C3H9 c3h9 = new C3H9();
                        c3h9.A00 = utf2;
                        c3h9.A01 = arrayListA0u;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC27591Ad.A00(dataInputStream, false);
                        return c3h9;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        AbstractC27591Ad.A00(dataInputStream, !z);
                        throw th;
                    }
                }
                C18960nH.A0P("NamesFileSerializer", "Cannot read gatekeepers, invalid version: %s", Integer.valueOf(i));
            } else {
                C18960nH.A0N("NamesFileSerializer", "Cannot read gatekeepers, invalid signature: %s", utf);
            }
            AbstractC27591Ad.A00(dataInputStream, true);
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p000X.C4AV
    public /* bridge */ /* synthetic */ void DM4(File file, Object obj) throws IOException {
        C3H9 c3h9 = (C3H9) obj;
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        try {
            dataOutputStream.writeUTF("GK_NAMES");
            dataOutputStream.writeInt(1);
            dataOutputStream.writeUTF(c3h9.A00);
            ArrayList arrayList = c3h9.A01;
            int size = arrayList.size();
            dataOutputStream.writeInt(size);
            for (int i = 0; i < size; i++) {
                dataOutputStream.writeUTF((String) arrayList.get(i));
            }
            AbstractC27591Ad.A00(dataOutputStream, false);
        } catch (Throwable th) {
            AbstractC27591Ad.A00(dataOutputStream, true);
            throw th;
        }
    }
}
