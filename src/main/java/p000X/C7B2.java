package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.7B2, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7B2 {
    public static final Set A00;
    public static final Set A01;
    public static final Set A02;

    static {
        String strA01 = AbstractC115555c4.A01(C0RG.A0D);
        String strA012 = AbstractC115555c4.A01(C0RG.A01);
        String strA013 = AbstractC115555c4.A01(C0RG.A0N);
        String strA014 = AbstractC115555c4.A01(C0RG.A0j);
        String strA015 = AbstractC115555c4.A01(C0RG.A02);
        C08060Dl c08060Dl = new C08060Dl(5);
        Collections.addAll(c08060Dl, strA01, strA012, strA013, strA014, strA015);
        A01 = Collections.unmodifiableSet(C18N.A0y(c08060Dl));
        C08060Dl c08060Dl2 = new C08060Dl(2);
        Collections.addAll(c08060Dl2, strA012, strA015);
        A02 = Collections.unmodifiableSet(C18N.A0y(c08060Dl2));
        C08060Dl c08060Dl3 = new C08060Dl(1);
        Collections.addAll(c08060Dl3, "video_chaining_impression");
        A00 = Collections.unmodifiableSet(C18N.A0y(c08060Dl3));
    }
}
