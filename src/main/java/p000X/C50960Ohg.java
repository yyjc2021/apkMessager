package p000X;

import android.os.ConditionVariable;
import android.util.SparseArray;
import androidx.media3.common.util.Util;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.Ohg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50960Ohg extends Thread {
    public static final String __redex_internal_original_name = "SimpleCacheV2$1";
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ C50959Ohf A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50960Ohg(ConditionVariable conditionVariable, C50959Ohf c50959Ohf) {
        super("ExoPlayer:SimpleCacheInit");
        this.A01 = c50959Ohf;
        this.A00 = conditionVariable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #3 {all -> 0x0269, blocks: (B:7:0x000c, B:9:0x0019, B:12:0x0020, B:103:0x0243, B:104:0x0255, B:16:0x002a, B:18:0x002e, B:20:0x003c, B:33:0x009e, B:35:0x00b0, B:36:0x00b5, B:38:0x00c3, B:40:0x00c9, B:87:0x01ea, B:88:0x01ee, B:89:0x01f6, B:91:0x01fc, B:92:0x0206, B:94:0x020b, B:82:0x01cf, B:83:0x01d3, B:85:0x01d8, B:96:0x0212, B:86:0x01dc, B:97:0x0213, B:98:0x021a, B:100:0x021c, B:22:0x005e, B:21:0x004e, B:25:0x0067, B:29:0x007d, B:31:0x0093, B:32:0x009d, B:28:0x0079, B:102:0x0230), top: B:129:0x000c, outer: #5, inners: #4, #8, #10, #12 }] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [long] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        File[] fileArrListFiles;
        C51018Oic c51018Oic;
        int i;
        int iHashCode;
        C50959Ohf c50959Ohf = this.A01;
        synchronized (c50959Ohf) {
            ConditionVariable conditionVariable = this.A00;
            if (conditionVariable != null) {
                conditionVariable.open();
            }
            try {
                AbstractC115865ce.A01("VPS-SimpleCacheV2Init");
                File file = c50959Ohf.A09;
                if (file.exists()) {
                    fileArrListFiles = file.listFiles();
                    if (fileArrListFiles == null) {
                    }
                    c50959Ohf.A00 = e;
                } else {
                    try {
                        C50959Ohf.A05(file);
                        fileArrListFiles = file.listFiles();
                        if (fileArrListFiles == null) {
                            int length = fileArrListFiles.length;
                            ?? r3 = 0;
                            while (true) {
                                if (r3 < length) {
                                    File file2 = fileArrListFiles[r3];
                                    String name = file2.getName();
                                    if (name.endsWith(".uid")) {
                                        try {
                                            r3 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                                            if (r3 == -1) {
                                                break;
                                            }
                                        } catch (NumberFormatException unused) {
                                            C18960nH.A0E("SimpleCacheV2", AnonymousClass001.A0Z(file2, "Malformed UID file: ", AnonymousClass001.A0k()));
                                            file2.delete();
                                        }
                                    }
                                    r3++;
                                }
                            }
                            try {
                                long jNextLong = new SecureRandom().nextLong();
                                File fileA0F = AnonymousClass001.A0F(file, AbstractC10760Rg.A0Z(Long.toString(jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong), 16), ".uid"));
                                if (!fileA0F.createNewFile()) {
                                    throw AbstractC50865Og0.A0e(fileA0F, "Failed to create UID file: ", AnonymousClass001.A0k());
                                }
                                try {
                                    C50951OhX c50951OhX = c50959Ohf.A08;
                                    C50952OhY c50952OhY = (C50952OhY) c50951OhX.A00;
                                    C50953OhZ c50953OhZ = c50952OhY.A02;
                                    File file3 = c50953OhZ.A01;
                                    if (!file3.exists()) {
                                        c50953OhZ.A00.exists();
                                    }
                                    HashMap map = c50951OhX.A03;
                                    SparseArray sparseArray = c50951OhX.A01;
                                    boolean z = !c50952OhY.A01;
                                    if (!z) {
                                        AbstractC116205dI.A06(z);
                                        throw C0RU.createAndThrow();
                                    }
                                    if (file3.exists() || c50953OhZ.A00.exists()) {
                                        try {
                                            try {
                                                File file4 = c50953OhZ.A00;
                                                if (file4.exists()) {
                                                    file3.delete();
                                                    file4.renameTo(file3);
                                                }
                                                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file3)));
                                                try {
                                                    int i2 = dataInputStream.readInt();
                                                    if (i2 >= 0 && i2 <= 2 && (dataInputStream.readInt() & 1) == 0) {
                                                        int i3 = dataInputStream.readInt();
                                                        int i4 = 0;
                                                        for (int i5 = 0; i5 < i3; i5++) {
                                                            int i6 = dataInputStream.readInt();
                                                            String utf = dataInputStream.readUTF();
                                                            if (i2 < 2) {
                                                                long j = dataInputStream.readLong();
                                                                C53857QhR c53857QhR = new C53857QhR();
                                                                C53857QhR.A01(c53857QhR, j);
                                                                c51018Oic = C51018Oic.A02.A01(c53857QhR);
                                                            } else {
                                                                int i7 = dataInputStream.readInt();
                                                                HashMap map2 = new HashMap();
                                                                for (int i8 = 0; i8 < i7; i8++) {
                                                                    String utf2 = dataInputStream.readUTF();
                                                                    int i9 = dataInputStream.readInt();
                                                                    if (i9 < 0) {
                                                                        throw AbstractC50864Ofz.A0m("Invalid value size: ", i9);
                                                                    }
                                                                    int iMin = Math.min(i9, 10485760);
                                                                    byte[] bArrCopyOf = Util.A07;
                                                                    int i10 = 0;
                                                                    while (i10 != i9) {
                                                                        int i11 = i10 + iMin;
                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11);
                                                                        dataInputStream.readFully(bArrCopyOf, i10, iMin);
                                                                        i10 = i11;
                                                                        iMin = Math.min(i9 - i11, 10485760);
                                                                    }
                                                                    map2.put(utf2, bArrCopyOf);
                                                                }
                                                                c51018Oic = new C51018Oic(map2);
                                                            }
                                                            C51020Oie c51020Oie = new C51020Oie(c51018Oic, utf, i6);
                                                            String str = c51020Oie.A02;
                                                            map.put(str, c51020Oie);
                                                            int i12 = c51020Oie.A01;
                                                            sparseArray.put(i12, str);
                                                            int iHashCode2 = (i12 * 31) + str.hashCode();
                                                            if (i2 < 2) {
                                                                i = iHashCode2 * 31;
                                                                iHashCode = C18O.A00(AbstractC53264Q9q.A00(c51020Oie.A00));
                                                            } else {
                                                                i = iHashCode2 * 31;
                                                                iHashCode = c51020Oie.A00.hashCode();
                                                            }
                                                            i4 += i + iHashCode;
                                                        }
                                                        int i13 = dataInputStream.readInt();
                                                        boolean z2 = dataInputStream.read() == -1;
                                                        if (i13 == i4 && z2) {
                                                            try {
                                                                dataInputStream.close();
                                                            } catch (IOException unused2) {
                                                            }
                                                        }
                                                    }
                                                } catch (IOException unused3) {
                                                } catch (Throwable th) {
                                                    try {
                                                        dataInputStream.close();
                                                        throw th;
                                                    } catch (IOException unused4) {
                                                        throw th;
                                                    }
                                                }
                                                dataInputStream.close();
                                            } catch (IOException unused5) {
                                            }
                                            map.clear();
                                            sparseArray.clear();
                                            file3.delete();
                                            c50953OhZ.A00.delete();
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    C50959Ohf.A02(c50959Ohf, file, fileArrListFiles, true);
                                    C4GG c4ggA0g = AbstractC50864Ofz.A0g(map.keySet());
                                    while (c4ggA0g.hasNext()) {
                                        c50951OhX.A02((String) c4ggA0g.next());
                                    }
                                    try {
                                        c50951OhX.A01();
                                    } catch (IOException e) {
                                        C18960nH.A0H("SimpleCacheV2", "Storing index file failed", e);
                                    }
                                } catch (IOException e2) {
                                    String strA0Z = AnonymousClass001.A0Z(file, "Failed to initialize cache indices: ", AnonymousClass001.A0k());
                                    C18960nH.A0H("SimpleCacheV2", strA0Z, e2);
                                    e = new C52128Pcc(strA0Z, e2);
                                }
                            } catch (IOException e3) {
                                String strA0Z2 = AnonymousClass001.A0Z(file, "Failed to create cache UID: ", AnonymousClass001.A0k());
                                C18960nH.A0H("SimpleCacheV2", strA0Z2, e3);
                                e = new C52128Pcc(strA0Z2, e3);
                            }
                        }
                        String strA0Z3 = AnonymousClass001.A0Z(file, "Failed to list cache directory files: ", AnonymousClass001.A0k());
                        C18960nH.A0E("SimpleCacheV2", strA0Z3);
                        e = new C52128Pcc(strA0Z3);
                    } catch (C52128Pcc e4) {
                        e = e4;
                    }
                    c50959Ohf.A00 = e;
                }
                AbstractC115865ce.A00();
                Object obj = c50959Ohf.A0A;
                synchronized (obj) {
                    try {
                        c50959Ohf.A01 = true;
                        obj.notifyAll();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                AbstractC115865ce.A00();
                throw th4;
            }
        }
    }
}
