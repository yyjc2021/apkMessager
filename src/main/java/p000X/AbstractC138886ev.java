package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import java.util.ArrayList;

/* renamed from: X.6ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC138886ev {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C9HV A00(C6DJ c6dj) {
        String string;
        ECS ecs = (ECS) c6dj;
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 101);
        if (nullableLong == null || (string = nullableLong.toString()) == null || string.length() == 0) {
            return null;
        }
        String string2 = ecs.mResultSet.getString(0, 102);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(ecs.mResultSet.getString(0, MinidumpReader.MODULE_FULL_SIZE), ecs.mResultSet.getString(0, 119), ecs.mResultSet.getString(0, 130));
        ArrayList arrayListA1E2 = AbstractC16250gj.A1E(ecs.mResultSet.getNullableLong(0, 117), ecs.mResultSet.getNullableLong(0, 128), ecs.mResultSet.getNullableLong(0, 139));
        ArrayList arrayListA1E3 = AbstractC16250gj.A1E(ecs.mResultSet.getString(0, 113), ecs.mResultSet.getString(0, 124), ecs.mResultSet.getString(0, 135));
        return new C9HV(string, string2, ecs.mResultSet.getString(0, 106), arrayListA1E, arrayListA1E2, AbstractC16250gj.A1E(ecs.mResultSet.getString(0, 112), ecs.mResultSet.getString(0, 123), ecs.mResultSet.getString(0, 134)), AbstractC16250gj.A1E(ecs.mResultSet.getNullableInteger(0, 110), ecs.mResultSet.getNullableInteger(0, 121), ecs.mResultSet.getNullableInteger(0, 132)), arrayListA1E3);
    }
}
