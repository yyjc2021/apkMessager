package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GkV */
/* loaded from: classes7.dex */
public final class C35095GkV implements InterfaceC36432HSm {
    public static final C7Y9 A0E;
    public static final C7Y9 A0F;
    public static final C7Y9 A0G;
    public static final C7Y9 A0H;
    public static final C7Y9 A0I;
    public static final C7Y9 A0J;
    public static final C7Y9 A0K;
    public static final C7Y9 A0L;
    public static final C7Y9[] A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Cursor A08;
    public FbUserSession A09;
    public JTL A0A;
    public C4G6 A0B;
    public InterfaceC12750aj A0C;
    public boolean A0D;

    static {
        C7Y9 c7y9 = new C7Y9("thread_key", "threads_thread_key");
        A0K = c7y9;
        C7Y9 c7y92 = new C7Y9("folder", "threads_folder");
        A0F = c7y92;
        C7Y9 c7y93 = new C7Y9("name", "threads_name");
        A0H = c7y93;
        C7Y9 c7y94 = new C7Y9("pic", "threads_pic");
        A0I = c7y94;
        C7Y9 c7y95 = new C7Y9("can_reply_to", "can_reply_to");
        A0E = c7y95;
        C7Y9 c7y96 = new C7Y9("group_thread_subtype", "group_thread_subtype");
        A0G = c7y96;
        C7Y9 c7y97 = new C7Y9("pic_hash", "threads_pic_hash");
        A0J = c7y97;
        C7Y9 c7y98 = new C7Y9("timestamp_ms", "threads_timestamp_ms");
        A0L = c7y98;
        A0M = new C7Y9[]{c7y9, c7y92, c7y93, c7y94, c7y95, c7y96, c7y97, c7y98};
    }

    @Override // p000X.InterfaceC36432HSm
    public ThreadSummary BlU() {
        Integer num;
        Cursor cursor = this.A08;
        if (!cursor.moveToNext()) {
            return null;
        }
        if (!this.A0D) {
            C4G6 c4g6 = this.A0B;
            c4g6.clear();
            SQLiteDatabase sQLiteDatabaseAVx = ((C44A) this.A0C.get()).A00.AVx();
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            JTL jtl = this.A0A;
            JTL.A00(jtl);
            sQLiteQueryBuilder.setTables(GSS.A00(jtl.A03));
            Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseAVx, null, null, null, null, null, null);
            try {
                Preconditions.checkNotNull(cursorQuery);
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("thread_key");
                int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("type");
                int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("user_key");
                int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("name");
                int columnIndex = cursorQuery.getColumnIndex("messaging_actor_type");
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(columnIndexOrThrow2);
                        Integer[] numArrA1b = AbstractC22354AkF.A1b();
                        int length = numArrA1b.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                num = null;
                                break;
                            }
                            num = numArrA1b[i];
                            if (Objects.equal(AbstractC33081Fjd.A00(num), string)) {
                                break;
                            }
                            i++;
                        }
                        if (num != C0RG.A00) {
                            break;
                        }
                        ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursorQuery.getString(columnIndexOrThrow), true);
                        Preconditions.checkNotNull(threadKeyA0Q, "ThreadKey cannot be null");
                        UserKey userKeyA02 = UserKey.A02(cursorQuery.getString(columnIndexOrThrow3));
                        Preconditions.checkNotNull(userKeyA02, "UserKey cannot be null");
                        String string2 = cursorQuery.getString(columnIndexOrThrow4);
                        String string3 = cursorQuery.getString(columnIndex);
                        C1CR c1crValueOf = string3 == null ? C1CR.A0D : C1CR.valueOf(string3);
                        C79113lz c79113lzA0l = ECF.A0l();
                        c79113lzA0l.A0A = userKeyA02;
                        c79113lzA0l.A0E = string2;
                        c79113lzA0l.A0D = null;
                        c79113lzA0l.A0F = null;
                        c79113lzA0l.A0H = null;
                        c79113lzA0l.A0M = false;
                        c79113lzA0l.A08 = c1crValueOf;
                        ThreadParticipant threadParticipantA0J = ECJ.A0J(c79113lzA0l);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4g6.Cjv(threadKeyA0Q, threadParticipantA0J);
                    } finally {
                    }
                }
                cursorQuery.close();
            } finally {
                this.A0D = true;
            }
        }
        ThreadKey threadKeyA0T = ECG.A0T(cursor.getString(this.A06));
        Preconditions.checkNotNull(threadKeyA0T, "ThreadKey cannot be null");
        C2MQ c2mqA0U = ECG.A0U(threadKeyA0T);
        c2mqA0U.A0c = EnumC28011By.A00(cursor.getString(this.A01));
        c2mqA0U.A0D(ImmutableList.copyOf(this.A0B.AWR(threadKeyA0T)));
        int i2 = this.A03;
        if (!cursor.isNull(i2)) {
            c2mqA0U.A1s = cursor.getString(i2);
        }
        int i3 = this.A04;
        if (!cursor.isNull(i3)) {
            String string4 = cursor.getString(i3);
            Preconditions.checkNotNull(string4);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(string4);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c2mqA0U.A0S = uriA04;
        }
        int i4 = this.A00;
        if (!cursor.isNull(i4)) {
            c2mqA0U.A29 = AnonymousClass001.A1N(cursor.getInt(i4));
        }
        int i5 = this.A02;
        if (!cursor.isNull(i5)) {
            String string5 = cursor.getString(i5);
            Preconditions.checkNotNull(string5);
            c2mqA0U.A0U = (EnumC52332Tp) EnumHelper.A00(string5, EnumC52332Tp.A0E);
        }
        int i6 = this.A05;
        if (!cursor.isNull(i6)) {
            String string6 = cursor.getString(i6);
            if (Platform.stringIsNullOrEmpty(string6)) {
                string6 = null;
            }
            c2mqA0U.A1v = string6;
        }
        int i7 = this.A07;
        if (!cursor.isNull(i7)) {
            c2mqA0U.A0N = cursor.getLong(i7);
        }
        return ECF.A0q(c2mqA0U);
    }

    @Override // p000X.InterfaceC36432HSm, java.lang.AutoCloseable
    public void close() {
        this.A08.close();
    }
}
