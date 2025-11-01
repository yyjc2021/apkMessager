package p000X;

/* renamed from: X.79D, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79D {
    public final int A00;
    public final int A01;

    public C79D(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public static void A00(InterfaceC50857OfT interfaceC50857OfT, String str) {
        AbstractC103134ru.A00(interfaceC50857OfT, str);
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE `WorkSpec`");
        AbstractC103134ru.A00(interfaceC50857OfT, "ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
    }

    public void A01(InterfaceC165557oC interfaceC165557oC) {
        throw new C25040zi("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
