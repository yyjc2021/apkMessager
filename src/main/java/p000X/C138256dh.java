package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import java.util.Map;

/* renamed from: X.6dh */
/* loaded from: classes4.dex */
public final class C138256dh {
    public static Stash A03;
    public static final Map A04 = AnonymousClass001.A0w();
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public static final Stash A00(C138256dh c138256dh) {
        if (A03 == null) {
            try {
                A03 = ((C50722Lj) C273418w.A0D(c138256dh.A02)).AMI(1628168637);
            } catch (Exception e) {
                C18960nH.A06(C138256dh.class, "Failed to initialize DiskCache for dash manifest cd_v2", e);
            }
        }
        return A03;
    }
}
