package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.OkF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51109OkF extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC51108OkE.A0I;
        A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
        A01 = ImmutableList.m422of(c275219w, AbstractC51108OkE.A0K, AbstractC51108OkE.A0J, AbstractC51108OkE.A0G, AbstractC51108OkE.A09, AbstractC51108OkE.A0H, AbstractC51108OkE.A0B, AbstractC51108OkE.A0F, AbstractC51108OkE.A0A, AbstractC51108OkE.A0C, AbstractC51108OkE.A03, AbstractC51108OkE.A02, AbstractC51108OkE.A00, AbstractC51108OkE.A01, AbstractC51108OkE.A07, AbstractC51108OkE.A04, AbstractC51108OkE.A06, AbstractC51108OkE.A0D, AbstractC51108OkE.A08, AbstractC51108OkE.A05, AbstractC51108OkE.A0E);
    }

    public C51109OkF() {
        super(A00, A01, "saved_videos");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (i >= 2) {
            if (i >= 3) {
                if (i >= 4) {
                    if (i >= 5) {
                        if (i >= 6) {
                            if (i >= 7) {
                                if (i >= 8) {
                                    if (i >= 9) {
                                        if (i >= 10) {
                                            if (i >= 11) {
                                                return;
                                            }
                                        }
                                        AbstractC058503g.A00(1366832433);
                                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                                        AbstractC058503g.A00(-966658096);
                                    }
                                    AbstractC058503g.A00(-155393914);
                                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                                    AbstractC058503g.A00(-1777640221);
                                    AbstractC058503g.A00(-216483513);
                                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                                    AbstractC058503g.A00(1111602587);
                                    AbstractC058503g.A00(1366832433);
                                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                                    AbstractC058503g.A00(-966658096);
                                }
                                AbstractC058503g.A00(-305474804);
                                sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
                                AbstractC058503g.A00(-40801975);
                                AbstractC058503g.A00(-155393914);
                                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                                AbstractC058503g.A00(-1777640221);
                                AbstractC058503g.A00(-216483513);
                                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                                AbstractC058503g.A00(1111602587);
                                AbstractC058503g.A00(1366832433);
                                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                                AbstractC058503g.A00(-966658096);
                            }
                            AbstractC058503g.A00(-143573065);
                            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
                            AbstractC058503g.A00(1556689977);
                            AbstractC058503g.A00(-305474804);
                            sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
                            AbstractC058503g.A00(-40801975);
                            AbstractC058503g.A00(-155393914);
                            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                            AbstractC058503g.A00(-1777640221);
                            AbstractC058503g.A00(-216483513);
                            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                            AbstractC058503g.A00(1111602587);
                            AbstractC058503g.A00(1366832433);
                            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                            AbstractC058503g.A00(-966658096);
                        }
                        AbstractC058503g.A00(822837448);
                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN dash_manifest TEXT");
                        AbstractC058503g.A00(-660619863);
                        AbstractC058503g.A00(-143573065);
                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
                        AbstractC058503g.A00(1556689977);
                        AbstractC058503g.A00(-305474804);
                        sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
                        AbstractC058503g.A00(-40801975);
                        AbstractC058503g.A00(-155393914);
                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                        AbstractC058503g.A00(-1777640221);
                        AbstractC058503g.A00(-216483513);
                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                        AbstractC058503g.A00(1111602587);
                        AbstractC058503g.A00(1366832433);
                        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                        AbstractC058503g.A00(-966658096);
                    }
                    AbstractC058503g.A00(-2016371639);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_url TEXT");
                    AbstractC058503g.A00(1195298453);
                    AbstractC058503g.A00(949031676);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_size INTEGER");
                    AbstractC058503g.A00(558164114);
                    AbstractC058503g.A00(761000523);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_downloaded_size INTEGER");
                    AbstractC058503g.A00(-1325720502);
                    AbstractC058503g.A00(1010390806);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_file TEXT");
                    AbstractC058503g.A00(-486360183);
                    AbstractC058503g.A00(-617607268);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_format_id TEXT");
                    AbstractC058503g.A00(-1675337355);
                    AbstractC058503g.A00(-1474249041);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_format_id TEXT");
                    AbstractC058503g.A00(693334135);
                    AbstractC058503g.A00(822837448);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN dash_manifest TEXT");
                    AbstractC058503g.A00(-660619863);
                    AbstractC058503g.A00(-143573065);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
                    AbstractC058503g.A00(1556689977);
                    AbstractC058503g.A00(-305474804);
                    sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
                    AbstractC058503g.A00(-40801975);
                    AbstractC058503g.A00(-155393914);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                    AbstractC058503g.A00(-1777640221);
                    AbstractC058503g.A00(-216483513);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                    AbstractC058503g.A00(1111602587);
                    AbstractC058503g.A00(1366832433);
                    sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                    AbstractC058503g.A00(-966658096);
                }
                AbstractC058503g.A00(381986198);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN last_update_time LONG");
                AbstractC058503g.A00(-1159274986);
                AbstractC058503g.A00(-2016371639);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_url TEXT");
                AbstractC058503g.A00(1195298453);
                AbstractC058503g.A00(949031676);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_size INTEGER");
                AbstractC058503g.A00(558164114);
                AbstractC058503g.A00(761000523);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_downloaded_size INTEGER");
                AbstractC058503g.A00(-1325720502);
                AbstractC058503g.A00(1010390806);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_file TEXT");
                AbstractC058503g.A00(-486360183);
                AbstractC058503g.A00(-617607268);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_format_id TEXT");
                AbstractC058503g.A00(-1675337355);
                AbstractC058503g.A00(-1474249041);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_format_id TEXT");
                AbstractC058503g.A00(693334135);
                AbstractC058503g.A00(822837448);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN dash_manifest TEXT");
                AbstractC058503g.A00(-660619863);
                AbstractC058503g.A00(-143573065);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
                AbstractC058503g.A00(1556689977);
                AbstractC058503g.A00(-305474804);
                sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
                AbstractC058503g.A00(-40801975);
                AbstractC058503g.A00(-155393914);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
                AbstractC058503g.A00(-1777640221);
                AbstractC058503g.A00(-216483513);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
                AbstractC058503g.A00(1111602587);
                AbstractC058503g.A00(1366832433);
                sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
                AbstractC058503g.A00(-966658096);
            }
            AbstractC058503g.A00(-694490583);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN download_type INTEGER");
            AbstractC058503g.A00(-993224228);
            AbstractC058503g.A00(381986198);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN last_update_time LONG");
            AbstractC058503g.A00(-1159274986);
            AbstractC058503g.A00(-2016371639);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_url TEXT");
            AbstractC058503g.A00(1195298453);
            AbstractC058503g.A00(949031676);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_size INTEGER");
            AbstractC058503g.A00(558164114);
            AbstractC058503g.A00(761000523);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_downloaded_size INTEGER");
            AbstractC058503g.A00(-1325720502);
            AbstractC058503g.A00(1010390806);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_file TEXT");
            AbstractC058503g.A00(-486360183);
            AbstractC058503g.A00(-617607268);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_format_id TEXT");
            AbstractC058503g.A00(-1675337355);
            AbstractC058503g.A00(-1474249041);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_format_id TEXT");
            AbstractC058503g.A00(693334135);
            AbstractC058503g.A00(822837448);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN dash_manifest TEXT");
            AbstractC058503g.A00(-660619863);
            AbstractC058503g.A00(-143573065);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
            AbstractC058503g.A00(1556689977);
            AbstractC058503g.A00(-305474804);
            sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
            AbstractC058503g.A00(-40801975);
            AbstractC058503g.A00(-155393914);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
            AbstractC058503g.A00(-1777640221);
            AbstractC058503g.A00(-216483513);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
            AbstractC058503g.A00(1111602587);
            AbstractC058503g.A00(1366832433);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
            AbstractC058503g.A00(-966658096);
        }
        AbstractC058503g.A00(1484442499);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN last_check_time LONG");
        AbstractC058503g.A00(644581516);
        AbstractC058503g.A00(975736140);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN scheduling_policy INTEGER");
        AbstractC058503g.A00(1847411093);
        AbstractC058503g.A00(-694490583);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN download_type INTEGER");
        AbstractC058503g.A00(-993224228);
        AbstractC058503g.A00(381986198);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN last_update_time LONG");
        AbstractC058503g.A00(-1159274986);
        AbstractC058503g.A00(-2016371639);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_url TEXT");
        AbstractC058503g.A00(1195298453);
        AbstractC058503g.A00(949031676);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_size INTEGER");
        AbstractC058503g.A00(558164114);
        AbstractC058503g.A00(761000523);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_downloaded_size INTEGER");
        AbstractC058503g.A00(-1325720502);
        AbstractC058503g.A00(1010390806);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_file TEXT");
        AbstractC058503g.A00(-486360183);
        AbstractC058503g.A00(-617607268);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_format_id TEXT");
        AbstractC058503g.A00(-1675337355);
        AbstractC058503g.A00(-1474249041);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_format_id TEXT");
        AbstractC058503g.A00(693334135);
        AbstractC058503g.A00(822837448);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN dash_manifest TEXT");
        AbstractC058503g.A00(-660619863);
        AbstractC058503g.A00(-143573065);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN offline_lifespan LONG");
        AbstractC058503g.A00(1556689977);
        AbstractC058503g.A00(-305474804);
        sQLiteDatabase.execSQL("UPDATE saved_videos SET download_status = 3 WHERE download_status = 4");
        AbstractC058503g.A00(-40801975);
        AbstractC058503g.A00(-155393914);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN video_stream_id TEXT");
        AbstractC058503g.A00(-1777640221);
        AbstractC058503g.A00(-216483513);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN audio_stream_id TEXT");
        AbstractC058503g.A00(1111602587);
        AbstractC058503g.A00(1366832433);
        sQLiteDatabase.execSQL("ALTER TABLE saved_videos ADD COLUMN owner INTEGER");
        AbstractC058503g.A00(-966658096);
    }
}
