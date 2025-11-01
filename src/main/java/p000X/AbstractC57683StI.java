package p000X;

/* renamed from: X.StI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57683StI {
    public static final String A00(AnonymousClass416 anonymousClass416) {
        String string;
        if (anonymousClass416.A0F()) {
            return "task was successful";
        }
        Exception excA04 = anonymousClass416.A04();
        return (excA04 == null || (string = excA04.toString()) == null) ? "Task was not successful but there was no exception?" : string;
    }
}
