package p000X;

import java.util.Map;

/* renamed from: X.Anl */
/* loaded from: classes6.dex */
public final class C22566Anl extends C0JW {
    public final Map A00;

    public C22566Anl(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C22566Anl) && C24750yX.areEqual(this.A00, ((C22566Anl) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmojiReactionState(participantStates=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C22566Anl() {
        this(C05A.A0E());
    }
}
