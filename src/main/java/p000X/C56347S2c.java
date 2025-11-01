package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.S2c, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56347S2c extends SQLiteOpenHelper {
    public static final String A02 = AbstractC10760Rg.A0X("INSERT INTO global_log_event_state VALUES (", System.currentTimeMillis(), ")");
    public static final U73 A03;
    public static final U73 A04;
    public static final U73 A05;
    public static final U73 A06;
    public static final U73 A07;
    public static final List A08;
    public int A00;
    public boolean A01;

    static {
        C59372TnC c59372TnC = new C59372TnC(0);
        A03 = c59372TnC;
        C59372TnC c59372TnC2 = new C59372TnC(1);
        A04 = c59372TnC2;
        C59372TnC c59372TnC3 = new C59372TnC(2);
        A05 = c59372TnC3;
        C59372TnC c59372TnC4 = new C59372TnC(3);
        A06 = c59372TnC4;
        C59372TnC c59372TnC5 = new C59372TnC(4);
        A07 = c59372TnC5;
        A08 = Arrays.asList(c59372TnC, c59372TnC2, c59372TnC3, c59372TnC4, c59372TnC5);
    }

    public static void A00(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        int i3;
        int i4 = i;
        List list = A08;
        if (i2 > list.size()) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A10("Migration from ", " to ", " was requested, but cannot be performed. Only ", " migrations are provided", i4, i2, list.size()));
        }
        while (i4 < i2) {
            switch (((C59372TnC) ((U73) list.get(i4))).f3420$t) {
                case 0:
                    AbstractC058503g.A00(872293847);
                    sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
                    AbstractC058503g.A00(964444809);
                    AbstractC058503g.A00(-1679059122);
                    sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
                    AbstractC058503g.A00(1888224200);
                    AbstractC058503g.A00(141164158);
                    sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
                    AbstractC058503g.A00(-1482004662);
                    AbstractC058503g.A00(1766862321);
                    sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
                    AbstractC058503g.A00(-1863147334);
                    AbstractC058503g.A00(1787604563);
                    sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
                    i3 = 293994338;
                    AbstractC058503g.A00(i3);
                    break;
                case 1:
                    AbstractC058503g.A00(-2002349610);
                    sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
                    AbstractC058503g.A00(1053140000);
                    AbstractC058503g.A00(174688346);
                    sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
                    AbstractC058503g.A00(1721799102);
                    AbstractC058503g.A00(435458980);
                    sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
                    i3 = -1863413454;
                    AbstractC058503g.A00(i3);
                    break;
                case 2:
                    AbstractC058503g.A00(-1382456598);
                    sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
                    i3 = -911584786;
                    AbstractC058503g.A00(i3);
                    break;
                case 3:
                    AbstractC058503g.A00(-323555290);
                    sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
                    AbstractC058503g.A00(121802160);
                    AbstractC058503g.A00(-947564199);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
                    AbstractC058503g.A00(-742929006);
                    AbstractC058503g.A00(-1829333376);
                    sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
                    i3 = -821582309;
                    AbstractC058503g.A00(i3);
                    break;
                case 4:
                    AbstractC058503g.A00(1927104977);
                    sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
                    AbstractC058503g.A00(2112923525);
                    AbstractC058503g.A00(305138947);
                    sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
                    AbstractC058503g.A00(1889578299);
                    String str = A02;
                    AbstractC058503g.A00(-1983275286);
                    sQLiteDatabase.execSQL(str);
                    i3 = -708043933;
                    AbstractC058503g.A00(i3);
                    break;
            }
            i4++;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.A01 = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        int i = this.A00;
        if (!this.A01) {
            onConfigure(sQLiteDatabase);
        }
        A00(sQLiteDatabase, 0, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        AbstractC058503g.A00(-28667001);
        sQLiteDatabase.execSQL("DROP TABLE events");
        AbstractC058503g.A00(-530818950);
        AbstractC058503g.A00(232898197);
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        AbstractC058503g.A00(1035748864);
        AbstractC058503g.A00(1646431583);
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        AbstractC058503g.A00(-807325544);
        AbstractC058503g.A00(-1421196070);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        AbstractC058503g.A00(-132062322);
        AbstractC058503g.A00(1944392383);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        AbstractC058503g.A00(-521031876);
        AbstractC058503g.A00(412213073);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        AbstractC058503g.A00(-1915604761);
        if (!this.A01) {
            onConfigure(sQLiteDatabase);
        }
        A00(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.A01) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (!this.A01) {
            onConfigure(sQLiteDatabase);
        }
        A00(sQLiteDatabase, i, i2);
    }
}
