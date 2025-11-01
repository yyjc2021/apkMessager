package p000X;

import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C155117Mh extends IOException {
    public int errorCode;

    public C155117Mh(Throwable th) {
        super(th);
        this.errorCode = 6001;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
