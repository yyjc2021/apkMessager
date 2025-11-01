package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.8Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176218Ko extends C8r3 {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC22214Ahr A07;
    public final Set A08;
    public final Context A09;
    public final C273418w A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176218Ko(FbUserSession fbUserSession, Context context) {
        super("DrawerContentPagerPresenter");
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A09 = context;
        this.A08 = new LinkedHashSet();
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A03 = C273318u.A01(context, 83310);
        this.A02 = C273318u.A01(context, 66427);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A06 = C273518x.A00(16426);
        this.A04 = C273318u.A00(66854);
        this.A07 = new C1916791i(this, 6);
    }

    public static final InterfaceC22289Aj9 A00(C176218Ko c176218Ko) {
        return (InterfaceC22289Aj9) c176218Ko.A0A.A00.get();
    }

    public static final void A01(C176218Ko c176218Ko) {
        C93C c93c;
        boolean z = ((C8GR) A00(c176218Ko)).A0C;
        InterfaceC22286Aj6 interfaceC22286Aj6 = ((C8GR) A00(c176218Ko)).A08;
        boolean zA1V = interfaceC22286Aj6 != null ? AbstractC165627oS.A1V(interfaceC22286Aj6.BY1() ? 1 : 0) : false;
        ArrayList arrayListAqr = A00(c176218Ko).Aqr();
        if (Optional.fromNullable(((C8r3) c176218Ko).A01).isPresent()) {
            Object objA0O = C8r3.A0O(c176218Ko);
            if (objA0O == null) {
                throw AnonymousClass001.A0O();
            }
            C93D c93d = (C93D) objA0O;
            c93c = new C93C();
            c93c.A02 = AnonymousClass001.A0x();
            C2N6.A06(c93d);
            c93c.A00 = c93d.A00;
            c93c.A01 = c93d.A01;
            c93c.A03 = c93d.A03;
            c93c.A04 = c93d.A04;
            c93c.A02 = C18N.A0y(c93d.A02);
        } else {
            c93c = new C93C();
        }
        c93c.A03 = z;
        c93c.A04 = zA1V;
        c93c.A00 = ((C8GR) A00(c176218Ko)).A08;
        c93c.A01 = arrayListAqr;
        if (!c93c.A02.contains("availablePlugins")) {
            HashSet hashSet = new HashSet(c93c.A02);
            c93c.A02 = hashSet;
            hashSet.add("availablePlugins");
        }
        c176218Ko.A0a(new C93D(c93c));
    }
}
