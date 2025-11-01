package p000X;

import java.util.Date;

/* loaded from: classes9.dex */
public enum MIB {
    PLACE_HOLDER_EXPERIMENT(AbstractC44812L6r.A1B(2021, 8, 17), AbstractC44812L6r.A1B(2021, 8, 27), new String[]{"control", "test"}, 0, 500, 2),
    TEST_EXPERIMENT(AbstractC44812L6r.A1B(2021, 8, 17), AbstractC44812L6r.A1B(2021, 11, 27), new String[]{"control", "test", "test2"}, 1, 800, 3),
    INTERNAL_SETTING_EXPERIMENT(AbstractC44812L6r.A1B(2020, 8, 17), AbstractC44812L6r.A1B(2050, 11, 27), new String[]{"control", "test1", "test2", "test3", "test4", "test5", "test6", "test7", "test8", "test9"}, 2, 500, 10),
    AA_TEST_EXPERIMENT(AbstractC44812L6r.A1B(2021, 9, 12), AbstractC44812L6r.A1B(2021, 11, 1), new String[]{"control", "test", "test2"}, 3, 500, 3),
    NDX_FDID_HOLDOUT(AbstractC44812L6r.A1B(2022, 1, 7), AbstractC44812L6r.A1B(2022, 5, 1), new String[]{"control", "holdout"}, 4, 250, 2),
    FB4A_FDID_OE_INTEGRATION_TEST_FDID(AbstractC44812L6r.A1B(2022, 1, 14), AbstractC44812L6r.A1B(2022, 3, 10), new String[]{"control", "backtest"}, 5, 5000, 2),
    IG4A_MULTIPLE_AR_FDID_BACKTEST(AbstractC44812L6r.A1B(2022, 1, 16), AbstractC44812L6r.A1B(2022, 3, 10), new String[]{"control", "test"}, 6, 5000, 2),
    CAA_V1_FULL_TEST_TRIAGE_ANDROID(AbstractC44812L6r.A1B(2022, 8, 12), AbstractC44812L6r.A1B(2024, 1, 28), new String[]{"caa_oe_group_1", "caa_oe_group_2", "caa_oe_group_3", "caa_oe_group_4", "caa_oe_group_5", "caa_oe_group_6", "caa_oe_group_7", "caa_oe_group_8", "caa_oe_group_9", "caa_oe_group_10", "caa_switcher_universe_1", "caa_switcher_universe_2", "caa_switcher_universe_3", "caa_switcher_universe_4", "caa_switcher_universe_5", "caa_switcher_universe_6", "caa_switcher_universe_7"}, 7, 400, 17),
    /* JADX INFO: Fake field, exist only in values array */
    CAA_LOGGED_OUT_PUSH_NOTIF_HOLDOUT(AbstractC44812L6r.A1B(2023, 4, 2), AbstractC44812L6r.A1B(2023, 7, 30), new String[]{"control", "holdout"}, 8, 500, 2);

    public final Date endDate;
    public final int groupCount;
    public final String[] groupNames;
    public final int groupSize;
    public final String name;
    public final Date startDate;

    /* renamed from: EF368 */
    MIB CAA_LOGGED_OUT_PUSH_NOTIF_HOLDOUT;

    MIB(Date date, Date date2, String[] strArr, int i, int i2, int i3) {
        this.name = str;
        this.groupSize = i2;
        this.groupCount = i3;
        this.groupNames = strArr;
        this.startDate = date;
        this.endDate = date2;
    }
}
