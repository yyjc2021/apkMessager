package p000X;

import android.view.ContentInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.0UG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UG {
    public C0UD A00;

    public static C0UG A00(ContentInfo contentInfo) {
        C0UE c0ue = new C0UE(contentInfo);
        C0UG c0ug = new C0UG();
        c0ug.A00 = c0ue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0ug;
    }

    public ContentInfo A01() {
        ContentInfo contentInfoBP1 = this.A00.BP1();
        contentInfoBP1.getClass();
        return contentInfoBP1;
    }

    public String toString() {
        return this.A00.toString();
    }
}
