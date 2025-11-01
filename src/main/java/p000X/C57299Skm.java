package p000X;

import android.view.KeyEvent;

/* renamed from: X.Skm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57299Skm {
    public KeyEvent A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57299Skm) && C24750yX.areEqual(this.A00, ((C57299Skm) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        KeyEvent keyEvent = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("KeyEvent(nativeKeyEvent=");
        return AnonymousClass001.A0a(keyEvent, sbA0k);
    }
}
