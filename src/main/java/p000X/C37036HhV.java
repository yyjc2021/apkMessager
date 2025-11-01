package p000X;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* renamed from: X.HhV */
/* loaded from: classes8.dex */
public final class C37036HhV extends ContentObserver {
    public final /* synthetic */ AbstractC37283HmO A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37036HhV(AbstractC37283HmO abstractC37283HmO) {
        super(new Handler());
        this.A00 = abstractC37283HmO;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        AbstractC37283HmO abstractC37283HmO = this.A00;
        if (!abstractC37283HmO.A05 || (cursor = abstractC37283HmO.A02) == null || cursor.isClosed()) {
            return;
        }
        abstractC37283HmO.A06 = abstractC37283HmO.A02.requery();
    }
}
