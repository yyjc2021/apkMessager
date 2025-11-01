package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ge9 */
/* loaded from: classes7.dex */
public final class C34716Ge9 implements InterfaceC36328HOd {
    public int A00;
    public int A01;
    public Context A02;
    public C0X0 A03;
    public C2w4 A04;
    public FbUserSession A05;
    public C4H2 A06;
    public C33758FvC A07;
    public C48U A08;
    public MontageBucketPreview A09;
    public C1YE A0A;
    public GBI A0B;
    public Note A0C;
    public User A0D;
    public String A0E;
    public HideContactMenuItemImplementation A0F;
    public ViewProfileContactMenuItemImplementation A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;

    private boolean A00() {
        int i;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch") == null) && (GHJ.A00 != (i = C1Y5.A00) || GHJ.A01 == null)) {
                        GHJ.A01(c1ye, atomicIntegerA15, i);
                    }
                    this.A0H = C1Y5.A03;
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:35:0x0014, B:37:0x0018, B:39:0x001e, B:42:0x0029, B:44:0x0033, B:45:0x0052, B:40:0x0023), top: B:57:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        String str = this.A0E;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC34246GEp.A01(fbUserSession, str)) {
                            Context context = this.A02;
                            User user = this.A0D;
                            this.A0F = AbstractC26412Cd3.A00(context, this.A03, this.A04, fbUserSession, this.A08, this.A09, this.A0B, this.A0C, user, str, this.A00);
                            this.A0I = C1Y5.A02;
                        } else {
                            this.A0I = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:44:0x0031, B:45:0x0042, B:40:0x0021), top: B:57:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        User user = this.A0D;
                        if (AbstractC34248GEr.A01(user)) {
                            this.A0G = AbstractC33092Fjo.A00(this.A02, this.A03, fbUserSession, this.A0B, user);
                            this.A0J = C1Y5.A02;
                        } else {
                            this.A0J = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.InterfaceC36328HOd
    public ArrayList Ag9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "getContactMenuItem");
        try {
            int i = this.A01;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A00()) {
                    i4 = i3 + 1;
                }
                this.A01 = i4;
                i2 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A02()) {
                ECG.A1K(c1ye, "getContactMenuItem", atomicIntegerA15);
                try {
                    try {
                        arrayListA0u.add(AbstractC34248GEr.A00(this.A02, this.A0D));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC34246GEp.A00(this.A02));
                C18P.A18(c1ye);
            }
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC33091Fjn.A00(this.A02));
            }
            while (true) {
                int size = arrayListA0u.size();
                int i5 = this.A01;
                int i6 = i5;
                if (i5 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(A02() ? 1 : 0);
                    int i7 = A1N2;
                    if (A01()) {
                        i7 = A1N2 + 1;
                    }
                    int i8 = i7;
                    if (A00()) {
                        i8 = i7 + 1;
                    }
                    this.A01 = i8;
                    i6 = i8;
                }
                if (size >= i6) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36328HOd
    public void Bxp(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "onContactMenuItemSelected");
        try {
            try {
                try {
                    if (i == 1) {
                        if (A02()) {
                            ECG.A1K(c1ye, "onContactMenuItemSelected", atomicIntegerA15);
                            this.A0G.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 8) {
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0F.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 9 && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation", "onContactMenuItemSelected");
                        throw AnonymousClass001.A0R("onContactMenuItemSelected");
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
