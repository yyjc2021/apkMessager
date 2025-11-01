package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JTL {
    public int A00;
    public Cursor A01;
    public FbUserSession A02;
    public ImmutableList A03;
    public boolean A04;

    public static void A00(JTL jtl) {
        if (jtl.A04) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Cursor cursor = jtl.A01;
        int position = cursor.getPosition();
        try {
            cursor.moveToPosition(-1);
            while (cursor.moveToNext()) {
                String string = cursor.getString(jtl.A00);
                ThreadKey threadKeyA0Q = ThreadKey.A0Q(string, true);
                if (threadKeyA0Q == null) {
                    C18960nH.A0O("DefaultThreadResultsCursor", "Error parsing thread key from db cursor: %s", string);
                } else {
                    builder.add((Object) threadKeyA0Q);
                }
            }
            jtl.A03 = builder.build();
        } finally {
            cursor.moveToPosition(position);
            jtl.A04 = true;
        }
    }
}
