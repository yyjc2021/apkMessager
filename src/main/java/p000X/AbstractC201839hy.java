package p000X;

import android.content.Context;
import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.9hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201839hy {
    public static A6J A00(Context context, Handler handler, C200899g2 c200899g2, C174348Cb c174348Cb, InterfaceC55907Rs9 interfaceC55907Rs9, InterfaceC56158Rwx interfaceC56158Rwx, HashMap map, int i, boolean z, boolean z2, boolean z3) {
        A6J a6j = new A6J();
        a6j.A00 = 0;
        a6j.A0Y = new AtomicBoolean();
        a6j.A0X = new CountDownLatch(0);
        a6j.A0G = new C21672AVs(a6j, a6j);
        a6j.A03 = AnonymousClass001.A09();
        a6j.A0c = null;
        a6j.A0d = null;
        a6j.A0F = new C208499vR(a6j);
        a6j.A0M = new C21131A9n(a6j);
        a6j.A02 = context;
        a6j.A04 = handler;
        a6j.A0E = c200899g2;
        a6j.A0K = c174348Cb;
        a6j.A01 = i;
        a6j.A0Q = interfaceC55907Rs9;
        a6j.A0R = interfaceC56158Rwx;
        a6j.A0B = EnumC174368Cd.FRONT;
        a6j.A0a = z;
        a6j.A0b = z2;
        a6j.A0Z = z3;
        a6j.A0W = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return a6j;
    }
}
