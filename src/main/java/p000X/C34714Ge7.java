package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hideunreadreelsmenuitem.HideUnreadReelsMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge7 */
/* loaded from: classes7.dex */
public final class C34714Ge7 implements InterfaceC36328HOd {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C33758FvC A05;
    public C48U A06;
    public MontageBucketPreview A07;
    public C1YE A08;
    public GBI A09;
    public Note A0A;
    public User A0B;
    public HideUnreadReelsMenuItemImplementation A0C;
    public Object A0D;

    private boolean A00() {
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.hideunreadreelsmenuitem.HideUnreadReelsMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C24750yX.A0G(context, 1);
                        HideUnreadReelsMenuItemImplementation hideUnreadReelsMenuItemImplementation = new HideUnreadReelsMenuItemImplementation();
                        hideUnreadReelsMenuItemImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0C = hideUnreadReelsMenuItemImplementation;
                        this.A0D = C1Y5.A02;
                    } else {
                        this.A0D = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // p000X.InterfaceC36328HOd
    public ArrayList Ag9() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "getContactMenuItem");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.contactinfomenu.hideunreadreelsmenuitem.HideUnreadReelsMenuItemImplementation", "getContactMenuItem");
                try {
                    try {
                        HideUnreadReelsMenuItemImplementation hideUnreadReelsMenuItemImplementation = this.A0C;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Context context = hideUnreadReelsMenuItemImplementation.A00;
                        arrayListA0u.add(new C34219GDc(null, ECH.A0v(context, 2132034918), ECH.A0u(context, 2132034919), hashSetA0x, 17, false));
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = this.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                    this.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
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
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.graph.contactinfomenuitem.ContactInfoMenuItemInterfaceSpec", "onContactMenuItemSelected");
        if (i == 17) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.hideunreadreelsmenuitem.HideUnreadReelsMenuItemImplementation", "onContactMenuItemSelected");
                    C18P.A18(c1ye);
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
