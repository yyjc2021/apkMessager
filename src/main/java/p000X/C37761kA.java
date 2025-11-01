package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.1kA */
/* loaded from: classes2.dex */
public final class C37761kA {
    public final FbUserSession A00;
    public final C4GJ A03;
    public final C37771kB A04;
    public final C37781kC A05;
    public final C0M4 A01 = new C271818c(16587);
    public final Set A06 = Collections.newSetFromMap(new WeakHashMap());
    public final InterfaceC76223ei A02 = new C62622sW(this, 7);

    public C37761kA(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A03 = (C4GJ) C1C7.A04(fbUserSession, 16585);
        this.A04 = (C37771kB) C1C7.A04(fbUserSession, 98354);
        this.A05 = (C37781kC) C1C7.A04(fbUserSession, 65700);
    }
}
