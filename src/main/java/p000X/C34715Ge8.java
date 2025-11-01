package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.dismisspymknoncontactmenuitem.DismissPYMKNoncontactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge8 */
/* loaded from: classes7.dex */
public final class C34715Ge8 implements InterfaceC36328HOd {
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
    public DismissPYMKNoncontactMenuItemImplementation A0C;
    public Object A0D;

    private boolean A00() {
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.dismisspymknoncontactmenuitem.DismissPYMKNoncontactMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(1, context, user, fbUserSession);
                        DismissPYMKNoncontactMenuItemImplementation dismissPYMKNoncontactMenuItemImplementation = new DismissPYMKNoncontactMenuItemImplementation();
                        dismissPYMKNoncontactMenuItemImplementation.A00 = context;
                        dismissPYMKNoncontactMenuItemImplementation.A02 = user;
                        dismissPYMKNoncontactMenuItemImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0C = dismissPYMKNoncontactMenuItemImplementation;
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
                c1ye.A04("messaging.graph.contactinfomenu.dismisspymknoncontactmenuitem.DismissPYMKNoncontactMenuItemImplementation", "getContactMenuItem");
                try {
                    try {
                        Context context = this.A01;
                        HashSet hashSetA13 = ECH.A13(context, 0);
                        String strA0u = ECH.A0u(context, 2132020750);
                        arrayListA0u.add(new C34219GDc(EnumC34131dQ.A3j, ECH.A0v(context, 2132020736), strA0u, AbstractC93764aE.A0e("icon", hashSetA13, hashSetA13), 11, false));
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
        if (i == 11) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.dismisspymknoncontactmenuitem.DismissPYMKNoncontactMenuItemImplementation", "onContactMenuItemSelected");
                    try {
                        try {
                            DismissPYMKNoncontactMenuItemImplementation dismissPYMKNoncontactMenuItemImplementation = this.A0C;
                            C1070651d c1070651d = (C1070651d) AbstractC29061Hl.A06(dismissPYMKNoncontactMenuItemImplementation.A01, 99116);
                            C48272Au c48272Au = (C48272Au) C272118f.A01(68574);
                            C22833AsR c22833AsR = (C22833AsR) C272118f.A01(82512);
                            String str = dismissPYMKNoncontactMenuItemImplementation.A02.A17;
                            c22833AsR.A09("pymk_messenger_universal_search", null, AbstractC93734aB.A09(str));
                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) str);
                            PrivacyContext privacyContextA00 = c48272Au.A00("2971616476299527");
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651d.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                            int iA02 = AbstractC62092re.A02(c1070751eA07, "dismissPYMKResults");
                            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59032Th5(iA02, 2, c1070651d, immutableListM411of, c1070751eA07, privacyContextA00), false), iA02);
                            c1070651d.A07(Long.parseLong(str));
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
