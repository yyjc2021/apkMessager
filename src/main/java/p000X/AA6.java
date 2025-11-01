package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.graphql.Contact;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes5.dex */
public final class AA6 implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(AA6.class);
    public static final String __redex_internal_original_name = "DbPaymentsUtil";
    public final C0NH A00;
    public final C8LX A01;
    public final Map A02;

    public AA6() {
        C8LX c8lx = (C8LX) AbstractC272018e.A07(FbInjector.A00(), 67645);
        C0NH c0nhA0D = C18O.A0D();
        this.A02 = AnonymousClass001.A0w();
        this.A01 = c8lx;
        this.A00 = c0nhA0D;
    }

    public Contact A00(String str) {
        Map map = this.A02;
        if (!map.containsKey(str)) {
            if (str == null) {
                return null;
            }
            C1BN.A0B();
            A02(ImmutableList.m411of((Object) str));
        }
        return (Contact) map.get(str);
    }

    public C58462jc A01(String str) {
        Contact contactA00 = A00(str);
        if (contactA00 == null) {
            return null;
        }
        C64Z c64zA01 = C58462jc.A01();
        c64zA01.setString("id", str);
        c64zA01.A0A(AnonymousClass000.A00(73), contactA00.mIsMessengerUser);
        c64zA01.setString("name", contactA00.mName.A00());
        return (C58462jc) c64zA01.getResult(C58462jc.class, 684260477);
    }

    public void A02(ImmutableList immutableList) {
        C1F6 c1f6 = new C1F6();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            c1f6.A08(C18N.A0a(AnonymousClass001.A0h(it)));
        }
        C8LX c8lx = this.A01;
        ImmutableSet immutableSetBuild = c1f6.build();
        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A05;
        CallerContext callerContext = A03;
        C18O.A1L(immutableSetBuild, 1, callerContext);
        C1EZ c1ezA00 = C8LX.A00(callerContext, c8lx, enumC28211Dd, immutableSetBuild, true);
        H75 h75 = new H75(0);
        Preconditions.checkNotNull(c1ezA00);
        try {
            C4GG it2 = ((ImmutableCollection) new AOY(h75, c1ezA00).get(30L, TimeUnit.SECONDS)).iterator();
            while (it2.hasNext()) {
                Contact contact = (Contact) it2.next();
                this.A02.put(contact.mProfileFbid, contact);
            }
        } catch (InterruptedException e) {
            this.A00.softReport(__redex_internal_original_name, "InterruptedException raised while waiting for contact fetching futures to return.", e);
        } catch (ExecutionException e2) {
            C18960nH.A0H(__redex_internal_original_name, "Got execution exception while fetching contacts", e2);
        } catch (TimeoutException unused) {
        }
    }
}
