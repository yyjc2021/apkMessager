package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GeA */
/* loaded from: classes7.dex */
public final class C34717GeA implements InterfaceC36328HOd {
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
    public ShareContactMenuItemImplementation A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A01;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A04()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            this.A01 = i5;
            i2 = i5;
        }
        return i2;
    }

    private boolean A01() {
        int i;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch") == null) && (GHJ.A00 != (i = C1Y5.A00) || GHJ.A01 == null)) {
                        GHJ.A01(c1ye, atomicIntegerA15, i);
                    }
                    this.A0I = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:35:0x0014, B:37:0x0018, B:39:0x001e, B:42:0x0029, B:44:0x0033, B:45:0x0052, B:40:0x0023), top: B:57:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0J == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:44:0x0031, B:45:0x0042, B:40:0x0021), top: B:57:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0K == null) {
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
                            this.A0K = C1Y5.A02;
                        } else {
                            this.A0K = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0059, blocks: (B:40:0x0016, B:42:0x001a, B:44:0x0020, B:52:0x003a, B:54:0x0044, B:55:0x0054, B:45:0x0025, B:47:0x002b, B:49:0x002f, B:50:0x0034), top: B:67:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            String strA00 = AbstractC165597oP.A00(11);
            c1ye.A02("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47572Mkc.A00 != i || (bool = AbstractC47572Mkc.A01) == null) ? AbstractC47572Mkc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        User user = this.A0D;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC34249GEs.A01(fbUserSession, user)) {
                            this.A0H = new ShareContactMenuItemImplementation(this.A02, fbUserSession, this.A0B, user);
                            this.A0L = C1Y5.A02;
                        } else {
                            this.A0L = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36328HOd
    public ArrayList Ag9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "getContactMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A03()) {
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
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC34249GEs.A00(this.A02));
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC34246GEp.A00(this.A02));
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation", "getContactMenuItem");
                arrayListA0u.add(AbstractC33091Fjn.A00(this.A02));
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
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
                        if (A03()) {
                            ECG.A1K(c1ye, "onContactMenuItemSelected", atomicIntegerA15);
                            this.A0G.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 7) {
                        if (A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.sharecontact.entrypoints.contactmenuitem.ShareContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0H.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 8) {
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation", "onContactMenuItemSelected");
                            this.A0F.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 9 && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.graph.contactinfomenu.friendupdatecontactmenuitem.FriendUpdateContactMenuItemImplementation", "onContactMenuItemSelected");
                        throw AnonymousClass001.A0R("onContactMenuItemSelected");
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            C18P.A18(c1ye);
            throw th;
        }
    }
}
