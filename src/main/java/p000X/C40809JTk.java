package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.JTk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40809JTk {
    public int A00;
    public FbUserSession A01;
    public Emoji A02;
    public Set A03;
    public boolean A04;
    public boolean A05;

    public static final void A00(C40809JTk c40809JTk) {
        Iterator it = c40809JTk.A03.iterator();
        while (it.hasNext()) {
            ((InterfaceC44287Ku8) it.next()).Bu3(c40809JTk);
        }
    }
}
