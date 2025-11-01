package p000X;

import android.app.PendingIntent;
import android.os.Bundle;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.3LD */
/* loaded from: classes2.dex */
public abstract class C3LD {
    public static C37H A00(Bundle bundle) {
        int i = bundle.getInt("session_id");
        int i2 = bundle.getInt("status");
        int i3 = bundle.getInt(TraceFieldType.ErrorCode);
        long j = bundle.getLong("bytes_downloaded");
        long j2 = bundle.getLong("total_bytes_to_download");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("module_names");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("languages");
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("user_confirmation_intent");
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("split_file_intents");
        C37H c37h = new C37H();
        c37h.A00 = i;
        c37h.A01 = i2;
        c37h.A02 = i3;
        c37h.A03 = j;
        c37h.A04 = j2;
        c37h.A06 = stringArrayList;
        c37h.A07 = stringArrayList2;
        c37h.A05 = pendingIntent;
        c37h.A08 = parcelableArrayList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37h;
    }

    public static C37H A01(List list, List list2, int i, int i2, int i3, long j, long j2) {
        C37H c37h = new C37H();
        c37h.A00 = i;
        c37h.A01 = i2;
        c37h.A02 = i3;
        c37h.A03 = j;
        c37h.A04 = j2;
        c37h.A06 = list;
        c37h.A07 = list2;
        c37h.A05 = null;
        c37h.A08 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37h;
    }

    public ArrayList A02() {
        List list = ((C37H) this).A06;
        return list != null ? AnonymousClass001.A0v(list) : AnonymousClass001.A0t();
    }
}
