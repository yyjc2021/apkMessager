package p000X;

import android.content.BroadcastReceiver;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C97104gg {
    public final BroadcastReceiver A00;
    public final Looper A01;
    public final List A02;

    @NeverInline
    public C97104gg(BroadcastReceiver broadcastReceiver, Looper looper, Object obj) {
        this.A00 = broadcastReceiver;
        this.A01 = looper;
        ArrayList arrayList = new ArrayList(4);
        this.A02 = arrayList;
        arrayList.add(obj);
    }
}
