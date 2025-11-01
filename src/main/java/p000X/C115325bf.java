package p000X;

import java.io.Serializable;

/* renamed from: X.5bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115325bf implements Serializable {
    public static final C115325bf A00 = new C115325bf();
    public final boolean allowLessThanMinSegmentsInCache;
    public final boolean enableStartFromCache;

    public C115325bf() {
        this.enableStartFromCache = false;
        this.allowLessThanMinSegmentsInCache = false;
    }

    public C115325bf(boolean z) {
        this.enableStartFromCache = false;
        this.allowLessThanMinSegmentsInCache = z;
    }
}
