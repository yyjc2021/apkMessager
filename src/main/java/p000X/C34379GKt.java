package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MentorshipThreadData;
import com.facebook.messaging.model.threads.ThreadGameData;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GKt */
/* loaded from: classes7.dex */
public final class C34379GKt {
    public final C0M4 A00 = C271918d.A00(100249);
    public final C0M4 A01 = C271818c.A00(98421);
    public final C0M4 A02 = AbstractC93744aC.A0G();

    public static ImmutableList A00(Cursor cursor, C34379GKt c34379GKt, String[] strArr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (cursor != null && cursor.getCount() != 0) {
            ImmutableSet immutableSetA09 = ImmutableSet.A09(strArr);
            try {
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("thread_key");
                int columnIndexOrThrow2 = immutableSetA09.contains("game_data") ? cursor.getColumnIndexOrThrow("game_data") : -1;
                int columnIndexOrThrow3 = immutableSetA09.contains("mentorship_data") ? cursor.getColumnIndexOrThrow("mentorship_data") : -1;
                int columnIndexOrThrow4 = immutableSetA09.contains("room_associated_group_can_viewer_create_chats") ? cursor.getColumnIndexOrThrow("room_associated_group_can_viewer_create_chats") : -1;
                int columnIndexOrThrow5 = immutableSetA09.contains("room_associated_group_rooms_count") ? cursor.getColumnIndexOrThrow("room_associated_group_rooms_count") : -1;
                while (cursor.moveToNext()) {
                    ImmutableMap immutableMapBuild = null;
                    MentorshipThreadData mentorshipThreadData = null;
                    int i = 0;
                    boolean zA1T = true;
                    ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursor.getString(columnIndexOrThrow), true);
                    Preconditions.checkNotNull(threadKeyA0Q);
                    C2N6.A07(threadKeyA0Q, "threadKey");
                    if (columnIndexOrThrow2 >= 0 && !cursor.isNull(columnIndexOrThrow2)) {
                        GHZ ghz = (GHZ) c34379GKt.A00.get();
                        String string = cursor.getString(columnIndexOrThrow2);
                        if (Platform.stringIsNullOrEmpty(string) || string.equals("{}")) {
                            immutableMapBuild = RegularImmutableMap.A03;
                        } else {
                            AbstractC38141kx abstractC38141kxA01 = ((C4n5) ghz.A00.get()).A01(string);
                            ImmutableMap.Builder builderA15 = ECF.A15();
                            Iterator itA0Q = abstractC38141kxA01.A0Q();
                            while (itA0Q.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                                Object key = entryA13.getKey();
                                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
                                String strA11 = ECG.A11(abstractC38141kx, "high_score_user");
                                int iA06 = abstractC38141kx.A0G("high_score").A06();
                                ThreadGameData threadGameData = new ThreadGameData();
                                threadGameData.A01 = strA11;
                                threadGameData.A00 = iA06;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builderA15.put(key, threadGameData);
                            }
                            immutableMapBuild = builderA15.build();
                        }
                    }
                    if (columnIndexOrThrow3 >= 0 && !cursor.isNull(columnIndexOrThrow3)) {
                        try {
                            C47P c47p = (C47P) c34379GKt.A01.get();
                            String string2 = cursor.getString(columnIndexOrThrow3);
                            Preconditions.checkNotNull(string2);
                            mentorshipThreadData = (MentorshipThreadData) c47p.A0S(string2, MentorshipThreadData.class);
                        } catch (IOException e) {
                            C18960nH.A0H(AbstractC93724aA.A00(244), "Failed to read mentorship data", e);
                        }
                    }
                    if (columnIndexOrThrow4 >= 0 && !cursor.isNull(columnIndexOrThrow4)) {
                        zA1T = AbstractC93754aD.A1T(cursor.getInt(columnIndexOrThrow4), 1);
                    }
                    if (columnIndexOrThrow5 >= 0 && !cursor.isNull(columnIndexOrThrow5)) {
                        i = cursor.getInt(columnIndexOrThrow5);
                    }
                    builder.add((Object) new ThreadMetadata(threadKeyA0Q, mentorshipThreadData, immutableMapBuild, i, zA1T));
                }
            } finally {
                cursor.close();
            }
        }
        return builder.build();
    }

    public ImmutableList A01(FbUserSession fbUserSession, ImmutableSet immutableSet, String[] strArr) {
        C6GI c6gi = new C6GI("thread_key", immutableSet);
        return A00(AbstractC93764aE.A06(fbUserSession).query("threads_metadata", strArr, c6gi.A01(), c6gi.A02(), null, null, null), this, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A02(SQLiteDatabase sQLiteDatabase, ImmutableList immutableList) {
        try {
            AbstractC058503g.A01(sQLiteDatabase, -472320010);
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                ThreadMetadata threadMetadata = (ThreadMetadata) immutableList.get(i);
                contentValuesA0A.put("thread_key", threadMetadata.A01.A0z());
                if (threadMetadata.A03 != null) {
                    this.A00.get();
                    contentValuesA0A.put("game_data", GHZ.A00(threadMetadata.A03));
                }
                if (threadMetadata.A02 != null) {
                    try {
                        contentValuesA0A.put("mentorship_data", ((C47P) this.A01.get()).A0T(threadMetadata.A02));
                    } catch (AbstractC79203mA e) {
                        C18960nH.A0H(AbstractC93724aA.A00(244), "Failed to write mentorship data", e);
                    }
                }
                contentValuesA0A.put("room_associated_group_can_viewer_create_chats", Boolean.valueOf(threadMetadata.A04));
                C18N.A1B(contentValuesA0A, "room_associated_group_rooms_count", threadMetadata.A00);
                AbstractC058503g.A00(-580727324);
                sQLiteDatabase.replaceOrThrow("threads_metadata", null, contentValuesA0A);
                AbstractC058503g.A00(959737675);
                contentValuesA0A.clear();
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, 1919533930);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, -1600511405);
            throw th;
        }
    }
}
