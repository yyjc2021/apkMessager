package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.Set;

/* renamed from: X.1Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29941Ln implements InterfaceC76433fJ {
    public final C0M4 A00;
    public final FbUserSession A01;
    public final Set A02;
    public final Set A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public volatile boolean A09 = false;

    public C29941Ln(FbUserSession fbUserSession, C0M4 c0m4, Set set, Set set2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A01 = fbUserSession;
        this.A08 = z;
        this.A03 = set;
        this.A02 = set2;
        this.A00 = c0m4;
        this.A06 = z2;
        this.A05 = z3;
        this.A04 = z5;
        this.A07 = z4;
    }

    @Override // p000X.InterfaceC76433fJ
    public void AOf() {
        if (this.A09) {
            this.A00.get();
        }
    }

    @Override // p000X.InterfaceC76433fJ
    public void BTo() {
        if (this.A05) {
            if (this.A07 && ((FbUserSessionImpl) this.A01).A04) {
                return;
            }
            this.A00.get();
        }
    }

    @Override // p000X.InterfaceC76433fJ
    public boolean BX6(String str) {
        if (this.A04 && this.A09) {
            this.A00.get();
        }
        return !this.A02.contains(str) && this.A03.contains(str);
    }

    @Override // p000X.InterfaceC76433fJ
    public /* synthetic */ boolean BbD() {
        return false;
    }

    @Override // p000X.InterfaceC76433fJ
    public boolean BbY() {
        return this.A08;
    }

    @Override // p000X.InterfaceC76433fJ
    public void DDf() {
        if (this.A07 && ((FbUserSessionImpl) this.A01).A04) {
            return;
        }
        this.A00.get();
        this.A09 = true;
    }
}
