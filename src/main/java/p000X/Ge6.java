package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidememorymenuitem.HideMemoryMenuItemImplementation;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ge6 implements InterfaceC36328HOd {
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
    public HideMemoryMenuItemImplementation A0C;
    public Object A0D;

    private boolean A00() {
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.graph.contactinfomenu.hidememorymenuitem.HideMemoryMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.contactinfomenu.GraphContactinfomenuKillSwitch")) == null) ? GHJ.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C48U c48u = this.A06;
                        C24750yX.A0H(context, 1, fbUserSession);
                        HideMemoryMenuItemImplementation hideMemoryMenuItemImplementation = new HideMemoryMenuItemImplementation();
                        hideMemoryMenuItemImplementation.A00 = context;
                        hideMemoryMenuItemImplementation.A01 = fbUserSession;
                        hideMemoryMenuItemImplementation.A02 = c48u;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0C = hideMemoryMenuItemImplementation;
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
                c1ye.A04("messaging.graph.contactinfomenu.hidememorymenuitem.HideMemoryMenuItemImplementation", "getContactMenuItem");
                try {
                    try {
                        HideMemoryMenuItemImplementation hideMemoryMenuItemImplementation = this.A0C;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Context context = hideMemoryMenuItemImplementation.A00;
                        arrayListA0u.add(new C34219GDc(null, ECH.A0v(context, 2132023530), ECH.A0u(context, 2132023531), hashSetA0x, 15, false));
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
        if (i == 15) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.contactinfomenu.hidememorymenuitem.HideMemoryMenuItemImplementation", "onContactMenuItemSelected");
                    try {
                        try {
                            HideMemoryMenuItemImplementation hideMemoryMenuItemImplementation = this.A0C;
                            C48U c48u = hideMemoryMenuItemImplementation.A02;
                            if (c48u instanceof C78063jw) {
                                MemoriesTrayPogModel memoriesTrayPogModel = ((C78063jw) c48u).A00;
                                if (memoriesTrayPogModel instanceof MemoriesTrayPogModel.Memory) {
                                    C24750yX.A0K(memoriesTrayPogModel, "null cannot be cast to non-null type com.facebook.messaging.memories.model.MemoriesTrayPogModel.Memory");
                                    MemoryListItemModel memoryListItemModel = (MemoryListItemModel) AbstractC12100Xa.A0U(((MemoriesTrayPogModel.Memory) memoriesTrayPogModel).A00);
                                    if (memoryListItemModel != null) {
                                        long j = memoryListItemModel.A01;
                                        AbstractC272018e.A05(82670);
                                        C27819D5u.A00(hideMemoryMenuItemImplementation.A01, String.valueOf(j));
                                        C120065lK.A03((C120065lK) AbstractC272018e.A05(69108), Long.valueOf(j), 3L, 81L);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
