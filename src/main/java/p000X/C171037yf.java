package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7yf */
/* loaded from: classes5.dex */
public final class C171037yf {
    public final C140146h8 A00;
    public final FbUserSession A01;
    public final C171057yh A02;

    @NeverInline
    public C171037yf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = (C171057yh) C272118f.A01(66669);
        this.A00 = (C140146h8) C1C7.A02(null, fbUserSession, 66670);
    }

    public ImmutableList A00() {
        SQLiteDatabase sQLiteDatabase = this.A00.get();
        AbstractC058503g.A01(sQLiteDatabase, 133984579);
        Cursor cursorQuery = sQLiteDatabase.query("recent_emoji", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        try {
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("list"));
                C171057yh c171057yh = this.A02;
                if (string == null || string.length() == 0) {
                    immutableListM410of = null;
                } else {
                    AbstractC38141kx abstractC38141kxA0F = c171057yh.A01.A0F(string);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int iA08 = abstractC38141kxA0F.A08();
                    for (int i = 0; i < iA08; i++) {
                        AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0F.A0E(i);
                        if (abstractC38141kxA0E == null) {
                            throw AnonymousClass001.A0O();
                        }
                        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) c171057yh.A00, C0FA.A0J(abstractC38141kxA0E.A0G("emojiText"), null));
                        if (basicEmojiA03 != null) {
                            builder.add((Object) basicEmojiA03);
                        }
                    }
                    immutableListM410of = builder.build();
                }
                sQLiteDatabase.setTransactionSuccessful();
            }
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1460904503);
            return immutableListM410of == null ? C18N.A0c() : immutableListM410of;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, 1514967615);
            throw th;
        }
    }
}
