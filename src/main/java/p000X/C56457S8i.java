package p000X;

/* renamed from: X.S8i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56457S8i extends C79D {

    /* renamed from: $t */
    public final int f3313$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C56457S8i(int i) {
        int i2;
        int i3;
        this.f3313$t = i;
        switch (i) {
            case 0:
                i2 = 13;
                i3 = 14;
                break;
            case 1:
                i2 = 14;
                i3 = 15;
                break;
            case 2:
                i2 = 15;
                i3 = 16;
                break;
            default:
                i2 = 16;
                i3 = 17;
                break;
        }
        super(i2, i3);
    }

    @Override // p000X.C79D
    public void A01(InterfaceC165557oC interfaceC165557oC) {
        String str;
        switch (this.f3313$t) {
            case 0:
                C24750yX.A0G(interfaceC165557oC, 0);
                str = "ALTER TABLE `mdcore_threads` ADD COLUMN `folder` TEXT NOT NULL DEFAULT 'INBOX'";
                break;
            case 1:
                C24750yX.A0G(interfaceC165557oC, 0);
                str = "CREATE TABLE IF NOT EXISTS `mdcore_authoritative_store_pagination_cursors` (`folder` TEXT NOT NULL, `data` BLOB NULL, PRIMARY KEY(`folder`))";
                break;
            case 2:
                C24750yX.A0G(interfaceC165557oC, 0);
                interfaceC165557oC.ASS("CREATE TABLE IF NOT EXISTS `mdcore_authoritative_store_pagination_cursors_new` (`folder` TEXT NOT NULL, `tag` TEXT NOT NULL, `data` BLOB NULL, PRIMARY KEY(`folder`, `tag`))");
                interfaceC165557oC.ASS("INSERT INTO `mdcore_authoritative_store_pagination_cursors_new` (`folder`, `tag`, `data`) SELECT `folder`, 'all', `data` FROM `mdcore_authoritative_store_pagination_cursors`");
                interfaceC165557oC.ASS("DROP TABLE `mdcore_authoritative_store_pagination_cursors`");
                str = "ALTER TABLE `mdcore_authoritative_store_pagination_cursors_new` RENAME TO `mdcore_authoritative_store_pagination_cursors`";
                break;
            case 3:
                C24750yX.A0G(interfaceC165557oC, 0);
                str = "ALTER TABLE `mdcore_threads` ADD COLUMN `tags` TEXT NOT NULL DEFAULT ''";
                break;
            default:
                super.A01(interfaceC165557oC);
                throw C0RU.createAndThrow();
        }
        interfaceC165557oC.ASS(str);
    }
}
