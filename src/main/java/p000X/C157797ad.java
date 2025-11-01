package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157797ad {
    public ThreadKey A00;
    public String A01;

    @NeverInline
    public C157797ad(ThreadKey threadKey) {
        this.A01 = "read_thread_started";
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public C157797ad(ThreadKey threadKey, String str) {
        this.A01 = str;
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
