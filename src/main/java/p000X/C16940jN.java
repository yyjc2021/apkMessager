package p000X;

import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.0jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16940jN {
    public InterfaceC17960lN A00 = C17980lP.A00;
    public final int A01;
    public final File A02;
    public final MappedByteBuffer A03;

    public C16940jN(Context context, File file, int i) throws Throwable {
        this.A02 = file;
        this.A01 = i;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                long j = i * 8;
                try {
                    randomAccessFile2.setLength(j);
                    MappedByteBuffer map = randomAccessFile2.getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, j);
                    this.A03 = map;
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    randomAccessFile2.close();
                } catch (FileNotFoundException e) {
                    e = e;
                    randomAccessFile = randomAccessFile2;
                    StringBuilder sbA0o = AnonymousClass001.A0o(e.getMessage());
                    sbA0o.append(" path: ");
                    sbA0o.append(file.getCanonicalPath());
                    sbA0o.append(" exists: ");
                    sbA0o.append(file.exists());
                    sbA0o.append(" canWrite: ");
                    sbA0o.append(file.canWrite());
                    sbA0o.append(" parent exists: ");
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        sbA0o.append(parentFile.exists());
                        sbA0o.append(" parent canWrite: ");
                        sbA0o.append(file.getParentFile().canWrite());
                        UserManager userManager = (UserManager) context.getSystemService("user");
                        UserHandle userHandleMyUserHandle = Process.myUserHandle();
                        if (userManager != null) {
                            long serialNumberForUser = userManager.getSerialNumberForUser(userHandleMyUserHandle);
                            sbA0o.append(" user id: ");
                            sbA0o.append(serialNumberForUser);
                            sbA0o.append(" is system user: ");
                            sbA0o.append(AnonymousClass001.A1O((serialNumberForUser > 0L ? 1 : (serialNumberForUser == 0L ? 0 : -1))));
                            try {
                                context.openFileOutput(file.getName(), 0);
                                File fileA0F = AnonymousClass001.A0F(context.getFilesDir(), file.getName());
                                sbA0o.append(" openFileOutput canwrite: ");
                                sbA0o.append(fileA0F.canWrite());
                            } catch (FileNotFoundException e2) {
                                sbA0o.append(" openFileOutput error: ");
                                sbA0o.append(e2.getMessage());
                            }
                            throw new FileNotFoundException(sbA0o.toString());
                        }
                        AnonymousClass066.A00(userManager);
                    } else {
                        AnonymousClass066.A00(parentFile);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    randomAccessFile.close();
                    throw th;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
            if (randomAccessFile == null) {
                throw th;
            }
        }
    }
}
