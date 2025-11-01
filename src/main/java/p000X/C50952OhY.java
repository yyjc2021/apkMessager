package p000X;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.OhY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50952OhY implements InterfaceC55561RkU {
    public PcR A00;
    public boolean A01;
    public final C50953OhZ A02;

    public C50952OhY(File file) {
        this.A02 = new C50953OhZ(file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public void A00(HashMap map) {
        PdF pdF;
        ?? r5;
        try {
            C50953OhZ c50953OhZ = this.A02;
            File file = c50953OhZ.A01;
            if (file.exists()) {
                File file2 = c50953OhZ.A00;
                if (file2.exists()) {
                    file.delete();
                } else if (!file.renameTo(file2)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Couldn't rename file ");
                    sbA0k.append(file);
                    AbstractC116545dq.A04("AtomicFile", AnonymousClass001.A0Z(file2, " to backup file ", sbA0k));
                }
            }
            try {
                pdF = new PdF();
                r5 = 0;
                pdF.A01 = false;
                pdF.A00 = AbstractC44810L6p.A0b(file);
            } catch (FileNotFoundException e) {
                File parentFile = file.getParentFile();
                if (parentFile == null || !parentFile.mkdirs()) {
                    throw new IOException(AbstractC36438HSt.A0y(file, "Couldn't create ").toString(), e);
                }
                try {
                    pdF = new PdF();
                    r5 = 0;
                    pdF.A01 = false;
                    pdF.A00 = AbstractC44810L6p.A0b(file);
                } catch (FileNotFoundException e2) {
                    throw new IOException(AbstractC36438HSt.A0y(file, "Couldn't create ").toString(), e2);
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = r5;
            PcR pcR = this.A00;
            if (pcR == null) {
                pcR = new PcR(pdF);
                this.A00 = pcR;
            } else {
                pcR.A00(pdF);
            }
            DataOutputStream dataOutputStream = new DataOutputStream(pcR);
            try {
                dataOutputStream.writeInt(2);
                int iA07 = 0;
                dataOutputStream.writeInt(r5);
                dataOutputStream.writeInt(map.size());
                Iterator itA11 = AnonymousClass001.A11(map);
                while (itA11.hasNext()) {
                    C51020Oie c51020Oie = (C51020Oie) itA11.next();
                    int i = c51020Oie.A01;
                    dataOutputStream.writeInt(i);
                    String str = c51020Oie.A02;
                    dataOutputStream.writeUTF(str);
                    Set setEntrySet = c51020Oie.A00.A01.entrySet();
                    dataOutputStream.writeInt(setEntrySet.size());
                    Iterator it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        dataOutputStream.writeUTF(AnonymousClass001.A0j(entryA13));
                        byte[] bArr = (byte[]) entryA13.getValue();
                        dataOutputStream.writeInt(bArr.length);
                        dataOutputStream.write(bArr);
                    }
                    iA07 += C18N.A07(c51020Oie.A00, AnonymousClass001.A04(str, i * 31));
                }
                dataOutputStream.writeInt(iA07);
                dataOutputStream.close();
                c50953OhZ.A00.delete();
                this.A01 = r5;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
