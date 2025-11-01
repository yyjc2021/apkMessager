package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;

/* renamed from: X.6Ub */
/* loaded from: classes4.dex */
public final class C134796Ub extends C60262oM implements CallerContextable {
    public static final String __redex_internal_original_name = "AudioMediaDownloader";
    public final Context A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C134796Ub() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        super(contextA00, (C60212oG) C272118f.A01(16901), (OZF) C272118f.A01(65870), c60192oE, (C60222oI) C272118f.A01(16903), C273518x.A00(49259), (C4LK) AbstractC272018e.A05(67727), "audio");
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }
}
