package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TEU {
    public final C58411TDr A00;

    public TEU(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C58411TDr c58411TDr = new C58411TDr();
        c58411TDr.A04 = C1Y9.A02;
        c58411TDr.A00 = -1;
        c58411TDr.A08 = C1YE.A01;
        c58411TDr.A03 = fbUserSession;
        c58411TDr.A01 = context;
        c58411TDr.A09 = capabilities;
        c58411TDr.A06 = threadKey;
        c58411TDr.A02 = c0x0;
        c58411TDr.A07 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58411TDr;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public ArrayList A00() {
        C58411TDr c58411TDr = this.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c58411TDr.A08;
        c1ye.A05("messaging.groups.memberlistactionitem.MemberListActionItemInterfaceSpec", "getThreadSettingsMenuItem");
        try {
            int i = c58411TDr.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(C58411TDr.A00(c58411TDr) ? 1 : 0);
                c58411TDr.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (C58411TDr.A00(c58411TDr)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channelinvite.memberlistinviteaction.MemberListInviteActionImplementation", "getThreadSettingsMenuItem");
                try {
                    try {
                        arrayListA0u.add(new C22805Ary(null, new C35528Gtr(c58411TDr.A05, 0), 0, 2132034280, 0, 2132034279, true));
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = c58411TDr.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(C58411TDr.A00(c58411TDr) ? 1 : 0);
                    c58411TDr.A00 = A1N2;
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
}
