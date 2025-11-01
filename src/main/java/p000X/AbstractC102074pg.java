package p000X;

import android.content.Context;

/* renamed from: X.4pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC102074pg {
    public static final C102094pi A00(Context context, Class cls, String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            throw AnonymousClass001.A0L("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (str.equals(":memory:")) {
            throw AnonymousClass001.A0L("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new C102094pi(context, cls, str);
    }
}
