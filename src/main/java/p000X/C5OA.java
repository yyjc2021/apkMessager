package p000X;

import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.5OA */
/* loaded from: classes4.dex */
public final class C5OA {
    public final ThreadThemeInfo A00;

    public C5OA(ThreadThemeInfo threadThemeInfo) {
        this.A00 = threadThemeInfo;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5OA) && C24750yX.areEqual(this.A00, ((C5OA) obj).A00));
    }

    public int hashCode() {
        return C2N6.A04(this.A00, 1);
    }
}
