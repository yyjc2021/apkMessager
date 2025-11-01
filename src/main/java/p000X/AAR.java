package p000X;

import java.util.List;

/* loaded from: classes5.dex */
public final class AAR implements C4GI {
    public List A00;
    public List A01;
    public List A02;

    @Override // p000X.C4GI
    public int AVp() {
        return 34;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HuddleRosterEvent{activeSpeakers=");
        sbA0k.append(this.A00);
        sbA0k.append(", mutedSpeakers=");
        sbA0k.append(this.A01);
        sbA0k.append(", unmutedSpeakers=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }
}
