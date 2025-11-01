package p000X;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.Lock;

/* renamed from: X.4rS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C4rS extends SQLiteOpenHelper {
    public boolean A00;
    public boolean A01;
    public final Context A02;
    public final C4rR A03;
    public final boolean A04;
    public final C4q8 A05;
    public final C4rU A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4rS(Context context, final C4q8 c4q8, final C4rR c4rR, String str, boolean z) {
        String str2 = str;
        super(context, str2, null, c4q8.A00, new DatabaseErrorHandler() { // from class: X.4rT
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                C4rR c4rR2 = c4rR;
                C24750yX.A0F(sQLiteDatabase);
                C103074rn c103074rnA00 = AbstractC103064rm.A00(sQLiteDatabase, c4rR2);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Corruption reported by sqlite on database: ");
                sbA0k.append(c103074rnA00);
                Log.e("SupportSQLite", AnonymousClass001.A0e(".path", sbA0k));
                SQLiteDatabase sQLiteDatabase2 = c103074rnA00.A00;
                if (sQLiteDatabase2.isOpen()) {
                    List<Pair<String, String>> attachedDbs = null;
                    try {
                        try {
                            attachedDbs = sQLiteDatabase2.getAttachedDbs();
                        } catch (SQLiteException unused) {
                        }
                        try {
                            c103074rnA00.close();
                        } catch (IOException unused2) {
                        }
                        if (attachedDbs != null) {
                            return;
                        }
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<Pair<String, String>> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = it.next().second;
                                C24750yX.A0B(obj);
                                C4q8.A00((String) obj);
                            }
                        } else {
                            String path = sQLiteDatabase2.getPath();
                            if (path != null) {
                                C4q8.A00(path);
                            }
                        }
                    }
                }
            }
        });
        this.A02 = context;
        this.A03 = c4rR;
        this.A05 = c4q8;
        this.A04 = z;
        this.A06 = new C4rU(context.getCacheDir(), str == null ? C24750yX.A03(UUID.randomUUID()) : str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC165557oC A00() throws Throwable {
        boolean z;
        SQLiteDatabase writableDatabase;
        InterfaceC165557oC interfaceC165557oCA00;
        File parentFile;
        try {
            C4rU c4rU = this.A06;
            if (!this.A00) {
                z = getDatabaseName() != null;
            }
            Lock lock = c4rU.A02;
            lock.lock();
            if (z) {
                try {
                    File file = c4rU.A01;
                    if (file == null) {
                        throw AnonymousClass001.A0H("No lock directory was provided.");
                    }
                    File parentFile2 = file.getParentFile();
                    if (parentFile2 != null) {
                        parentFile2.mkdirs();
                    }
                    FileChannel channel = new FileOutputStream(file).getChannel();
                    channel.lock();
                    c4rU.A00 = channel;
                } catch (IOException e) {
                    c4rU.A00 = null;
                    Log.w("SupportSQLiteLock", "Unable to grab file lock.", e);
                }
            }
            this.A01 = false;
            String databaseName = getDatabaseName();
            boolean z2 = this.A00;
            if (databaseName != null && !z2 && (parentFile = this.A02.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", AnonymousClass001.A0Z(parentFile, "Invalid database parent file, not a directory: ", AnonymousClass001.A0k()));
                }
            }
            try {
                writableDatabase = super.getWritableDatabase();
                if (writableDatabase == null) {
                    C24750yX.A0F(writableDatabase);
                }
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    writableDatabase = super.getWritableDatabase();
                    if (writableDatabase == null) {
                        C24750yX.A0F(writableDatabase);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof C160207f6) {
                        C160207f6 c160207f6 = (C160207f6) th;
                        Throwable th2 = c160207f6.cause;
                        int iOrdinal = c160207f6.callbackName.ordinal();
                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                            throw th2;
                        }
                        if (iOrdinal != 4) {
                            throw C18N.A16();
                        }
                        if (!(th2 instanceof SQLiteException)) {
                            throw th2;
                        }
                        th = th2;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.A04) {
                        throw th;
                    }
                    this.A02.deleteDatabase(databaseName);
                    try {
                        writableDatabase = super.getWritableDatabase();
                        if (writableDatabase == null) {
                            C24750yX.A0F(writableDatabase);
                        }
                    } catch (C160207f6 e2) {
                        throw e2.cause;
                    }
                }
            }
            if (this.A01) {
                close();
                interfaceC165557oCA00 = A00();
            } else {
                C24750yX.A0G(writableDatabase, 0);
                interfaceC165557oCA00 = AbstractC103064rm.A00(writableDatabase, this.A03);
            }
            try {
                FileChannel fileChannel = c4rU.A00;
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (IOException unused3) {
            }
            lock.unlock();
            return interfaceC165557oCA00;
        } catch (Throwable th3) {
            C4rU c4rU2 = this.A06;
            try {
                FileChannel fileChannel2 = c4rU2.A00;
                if (fileChannel2 != null) {
                    fileChannel2.close();
                }
            } catch (IOException unused4) {
            }
            c4rU2.A02.unlock();
            throw th3;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public void close() {
        try {
            C4rU c4rU = this.A06;
            Lock lock = c4rU.A02;
            lock.lock();
            super.close();
            this.A03.A00 = null;
            this.A00 = false;
            try {
                FileChannel fileChannel = c4rU.A00;
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (IOException unused) {
            }
            lock.unlock();
        } catch (Throwable th) {
            C4rU c4rU2 = this.A06;
            try {
                FileChannel fileChannel2 = c4rU2.A00;
                if (fileChannel2 != null) {
                    fileChannel2.close();
                }
            } catch (IOException unused2) {
            }
            c4rU2.A02.unlock();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (!this.A01 && this.A05.A00 != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            AbstractC103064rm.A00(sQLiteDatabase, this.A03);
        } catch (Throwable th) {
            throw new C160207f6(CK1.A02, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C24750yX.A0G(sQLiteDatabase, 0);
        try {
            this.A05.A01.A03(new C103084ro(AbstractC103064rm.A00(sQLiteDatabase, this.A03)));
        } catch (Throwable th) {
            throw new C160207f6(CK1.A03, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C24750yX.A0G(sQLiteDatabase, 0);
        this.A01 = true;
        try {
            this.A05.A01.A05(new C103084ro(AbstractC103064rm.A00(sQLiteDatabase, this.A03)), i, i2);
        } catch (Throwable th) {
            throw new C160207f6(CK1.A04, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (!this.A01) {
            try {
                C4q8 c4q8 = this.A05;
                C103074rn c103074rnA00 = AbstractC103064rm.A00(sQLiteDatabase, this.A03);
                C4q7 c4q7 = c4q8.A01;
                c4q7.A04(new C103084ro(c103074rnA00));
                c4q7.A00 = c103074rnA00;
            } catch (Throwable th) {
                throw new C160207f6(CK1.A05, th);
            }
        }
        this.A00 = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C24750yX.A0G(sQLiteDatabase, 0);
        this.A01 = true;
        try {
            this.A05.A01.A05(new C103084ro(AbstractC103064rm.A00(sQLiteDatabase, this.A03)), i, i2);
        } catch (Throwable th) {
            throw new C160207f6(CK1.A06, th);
        }
    }
}
