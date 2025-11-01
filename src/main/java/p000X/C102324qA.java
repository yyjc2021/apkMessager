package p000X;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4qA */
/* loaded from: classes4.dex */
public final class C102324qA implements InterfaceC165537oA {
    public boolean A00;
    public final Context A01;
    public final C4q8 A02;
    public final String A03;
    public final C0K4 A04 = AnonymousClass016.A01(new Function0() { // from class: X.4qB
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Context context;
            C102324qA c102324qA = this.A00;
            String absolutePath = c102324qA.A03;
            if (absolutePath == null || !c102324qA.A06) {
                context = c102324qA.A01;
            } else {
                context = c102324qA.A01;
                File noBackupFilesDir = context.getNoBackupFilesDir();
                C24750yX.A0C(noBackupFilesDir);
                absolutePath = new File(noBackupFilesDir, absolutePath).getAbsolutePath();
            }
            C4rR c4rR = new C4rR();
            c4rR.A00 = null;
            C4rS c4rS = new C4rS(context, c102324qA.A02, c4rR, absolutePath, c102324qA.A05);
            c4rS.setWriteAheadLoggingEnabled(c102324qA.A00);
            return c4rS;
        }
    });
    public final boolean A05;
    public final boolean A06;

    public C102324qA(Context context, C4q8 c4q8, String str, boolean z, boolean z2) {
        this.A01 = context;
        this.A03 = str;
        this.A02 = c4q8;
        this.A06 = z;
        this.A05 = z2;
    }

    @Override // p000X.InterfaceC165537oA
    public InterfaceC165557oC BP6() {
        return ((C4rS) this.A04.getValue()).A00();
    }

    @Override // p000X.InterfaceC165537oA
    public void D6t(boolean z) {
        C0K4 c0k4 = this.A04;
        if (c0k4.isInitialized()) {
            ((SQLiteOpenHelper) c0k4.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.A00 = z;
    }

    @Override // p000X.InterfaceC165537oA, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C0K4 c0k4 = this.A04;
        if (c0k4.isInitialized()) {
            ((C4rS) c0k4.getValue()).close();
        }
    }
}
