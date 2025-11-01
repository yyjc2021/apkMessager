package p000X;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37551ji implements C4F0 {
    public C4F0 A00;
    public Function0 A01;
    public final Function0 A02;

    public C37551ji(C4F0 c4f0, Function0 function0, Function0 function02) {
        this.A02 = function02;
        this.A00 = c4f0;
        this.A01 = function0;
    }

    @Override // p000X.C4F0
    public void AFI() {
        this.A00.AFI();
    }

    @Override // p000X.C4F0
    public void AGI() {
        this.A00.AGI();
    }

    @Override // p000X.C4F0
    public void ANY() {
        this.A00.ANY();
    }

    @Override // com.google.common.base.Supplier
    /* renamed from: AVx, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase get() {
        synchronized (this) {
            if (((Boolean) this.A01.invoke()).booleanValue()) {
                this.A00.AGI();
                C4F0 c4f0 = (C4F0) this.A02.invoke();
                if (c4f0 instanceof C37551ji) {
                    C37551ji c37551ji = (C37551ji) c4f0;
                    this.A00 = c37551ji.A00;
                    this.A01 = c37551ji.A01;
                } else {
                    this.A00 = c4f0;
                }
            }
        }
        SQLiteDatabase sQLiteDatabase = this.A00.get();
        C24750yX.A0C(sQLiteDatabase);
        return sQLiteDatabase;
    }

    @Override // p000X.C4F0
    public long Ahx() {
        return this.A00.Ahx();
    }
}
