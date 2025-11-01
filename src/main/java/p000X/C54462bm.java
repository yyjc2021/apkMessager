package p000X;

import android.text.TextUtils;
import com.facebook.advancedcryptotransport.DnsResolverImpl;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;

/* renamed from: X.2bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54462bm extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DnsResolverImpl$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ NativeHolder A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C54462bm(String str, NativeHolder nativeHolder, int i) {
        super("dnsResolverImplResolveIpsAsynchronously");
        this.A02 = str;
        this.A01 = nativeHolder;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() throws UnknownHostException {
        final C54832cQ c54832cQ;
        C02M.A05("dnsResolveAsync:dnsResolverImplResolveIpsAsynchronously:run", 282414238);
        String str = this.A02;
        DnsResolverImpl dnsResolverImpl = DnsResolverImpl.$redex_init_class;
        if (TextUtils.isEmpty(str)) {
            c54832cQ = new C54832cQ(null, 0);
        } else {
            try {
                C4Hp c4Hp = AbstractC31881Wz.A00;
                if (c4Hp != null) {
                    c54832cQ = c4Hp.AOC(str);
                } else {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    C1RM.A00(allByName);
                    ArrayList arrayListA0u = AnonymousClass001.A0u(allByName.length);
                    for (InetAddress inetAddress : allByName) {
                        arrayListA0u.add(inetAddress.getHostAddress());
                    }
                    c54832cQ = new C54832cQ(arrayListA0u, 1);
                }
                AbstractC54442bk.A00().A02(null, c54832cQ.A01, 1, AbstractC31881Wz.A00 != null);
            } catch (UnknownHostException e) {
                AbstractC54442bk.A00().A02(e.toString(), null, 0, AbstractC31881Wz.A00 != null);
                c54832cQ = new C54832cQ(null, 0);
            }
        }
        AbstractRunnableC50869Og6 abstractRunnableC50869Og6 = new AbstractRunnableC50869Og6() { // from class: X.2cX
            public static final String __redex_internal_original_name = "DnsResolverImpl$1$1";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("dnsResolverImplCallNativeCompletion");
            }

            @Override // java.lang.Runnable
            public void run() {
                C02M.A05("dnsResolveAsync:dnsResolverImplCallNativeCompletion:run", -2130266282);
                C54832cQ c54832cQ2 = c54832cQ;
                DnsResolverImpl.dnsResolveAsyncCompletionHandler(c54832cQ2.A01, c54832cQ2.A00, this.A00.A01);
                C02M.A00(-1991956619);
            }
        };
        int i = this.A00;
        boolean z = Execution.sInitialized;
        if (i != 1 && i != 3 && i != 4) {
            throw AbstractC10760Rg.A05("Execution context ", " is not global", i);
        }
        Execution.executeInternal(abstractRunnableC50869Og6, null, i, 0, 0L, false);
        C02M.A00(2020131144);
    }
}
