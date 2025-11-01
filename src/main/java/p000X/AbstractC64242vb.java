package p000X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64242vb extends C62982t8 {
    public final C99104k4 A00;

    public AbstractC64242vb(Context context, InterfaceC75613dL interfaceC75613dL, C99104k4 c99104k4, ImmutableList immutableList, String str) {
        super(context, interfaceC75613dL, immutableList, str);
        this.A00 = c99104k4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62982t8, p000X.C4F0
    public void AFI() {
        SQLiteDatabase sQLiteDatabase;
        if (C62982t8.A05) {
            ANY();
            return;
        }
        synchronized (this) {
            sQLiteDatabase = super.get();
        }
        ImmutableList immutableList = this.A02;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ((C44x) immutableList.get(i)).A06(super.A00);
        }
        this.A00.A00(sQLiteDatabase.getPath());
    }

    @Override // p000X.C62982t8, p000X.C4F0
    public void ANY() {
        String path;
        synchronized (this) {
            SQLiteDatabase sQLiteDatabase = super.A00;
            path = sQLiteDatabase != null ? sQLiteDatabase.getPath() : null;
        }
        if (path != null) {
            this.A00.A00(path);
        }
        super.ANY();
    }

    @Override // p000X.C62982t8, p000X.C4F0
    /* renamed from: AVx */
    public synchronized SQLiteDatabase get() {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = super.get();
            try {
                this.A00.A01(sQLiteDatabase.getPath());
            } catch (C155157Ml e) {
                AFI();
                try {
                    sQLiteDatabase = super.get();
                    try {
                        this.A00.A01(sQLiteDatabase.getPath());
                    } catch (C155157Ml e2) {
                        throw new IllegalStateException(AbstractC10760Rg.A0Z("Cannot store uid, initial exception: ", e.getMessage()), e2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sQLiteDatabase;
    }
}
