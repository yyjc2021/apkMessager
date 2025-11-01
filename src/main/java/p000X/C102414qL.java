package p000X;

import android.content.ContentValues;

/* renamed from: X.4qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102414qL implements InterfaceC161877hp {
    @Override // p000X.InterfaceC161877hp
    public void CLR(InterfaceC165557oC interfaceC165557oC) {
        interfaceC165557oC.ASS("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", AnonymousClass002.A06());
        interfaceC165557oC.DHS(contentValues, new Object[0]);
    }
}
