package p000X;

/* loaded from: classes11.dex */
public final class Sl5 {
    public InterfaceC056402f A00;
    public InterfaceC12750aj A01;

    public long A00() {
        String strA00 = InterfaceC12750aj.A00(this.A01);
        if (strA00 == null) {
            return 0L;
        }
        return this.A00.getLong(AbstractC10760Rg.A0Z(strA00, "last_upload_success_ts"), 0L);
    }

    public String A01() {
        String strA00 = InterfaceC12750aj.A00(this.A01);
        if (strA00 == null) {
            return "";
        }
        String string = this.A00.getString(AbstractC10760Rg.A0Z(strA00, "last_upload_client_root_hash"), "");
        C24750yX.A0C(string);
        return string;
    }

    public boolean A02() {
        String strA00 = InterfaceC12750aj.A00(this.A01);
        if (strA00 == null) {
            return false;
        }
        return this.A00.getBoolean(AbstractC10760Rg.A0Z(strA00, "user_remote_setting_migration_completed"), false);
    }
}
