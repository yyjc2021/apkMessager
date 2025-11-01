package p000X;

import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messagemetadata.types.p2ppayments.P2PPaymentMetadata;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Zb */
/* loaded from: classes5.dex */
public final class C178118Zb {
    public static final Set A0A = C27C.A05("124024574287414", "174829003346", "656877194440124", "105130332854716", "442164512652912", "855665214540622", "1618947608322644", "1025893017429199", "1630981187182691", "727991484011850", "1766110890282433", "1478965865731978", "1647803662125878", "1631905017080967", "878517022202731", "1693579324195246", "409282235929050", "127263487617977", "1463208340651717", "547540368734655", "1605839019680063", "671525626282582", "1486124138352877", "956860287702725", "48119224995");
    public C475727j A00;
    public final C178128Zc A05;
    public final C1Ae A09;
    public final C273418w A03 = C273518x.A00(16397);
    public final C273418w A04 = C273518x.A00(16398);
    public final C5RA A02 = (C5RA) C272118f.A01(65736);
    public final PackageManager A01 = (PackageManager) C272118f.A01(131194);
    public final C136166Zx A06 = (C136166Zx) C272118f.A01(131861);
    public final C178138Zd A07 = (C178138Zd) C272118f.A01(131869);
    public final C178148Ze A08 = (C178148Ze) C272118f.A01(115201);

    public C178118Zb(C1Ae c1Ae) {
        this.A09 = c1Ae;
        this.A05 = (C178128Zc) AbstractC272018e.A09(c1Ae.A00.A00, 131868);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C9cU A00(FbUserSession fbUserSession, Message message, Integer num) throws PackageManager.NameNotFoundException {
        ABK abk;
        ABJ abj;
        FNC fnc;
        Integer num2;
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(true);
        }
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 4) {
                ContentAppAttribution contentAppAttribution = message.A0A;
                if (contentAppAttribution != null && (fnc = contentAppAttribution.A02) != null) {
                    int iOrdinal = fnc.ordinal();
                    if (iOrdinal == 2) {
                        num2 = C0RG.A01;
                    } else if (iOrdinal == 3) {
                        num2 = C0RG.A0Y;
                    }
                    ABJ abj2 = new ABJ(message, num2);
                    ABL abl = new ABL(fbUserSession, this);
                    C9cU c9cU = new C9cU();
                    c9cU.A00 = abj2;
                    c9cU.A01 = abl;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c9cU;
                }
                return null;
            }
            if (iIntValue != 3) {
                return null;
            }
            ImmutableList immutableListA00 = AbstractC33151Fko.A00(message.A14);
            if (immutableListA00.isEmpty()) {
                throw C18N.A0k();
            }
            P2PPaymentMetadata p2PPaymentMetadata = (P2PPaymentMetadata) C18N.A0p(immutableListA00);
            long j = p2PPaymentMetadata.A01;
            String str = p2PPaymentMetadata.A02;
            C24750yX.A0B(str);
            String str2 = p2PPaymentMetadata.A04;
            C24750yX.A0B(str2);
            ABI abi = new ABI();
            abi.A02 = message;
            abi.A00 = j;
            abi.A03 = str;
            for (C9YN c9yn : C9YN.A00) {
                if (C24750yX.areEqual(c9yn.type, str2)) {
                    abi.A01 = c9yn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abk = null;
                    abj = abi;
                }
            }
            throw AnonymousClass001.A0L("Unkown P2P payment attribution type");
        }
        ContentAppAttribution contentAppAttribution2 = message.A0A;
        if (contentAppAttribution2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str3 = contentAppAttribution2.A07;
        if (str3 == null) {
            str3 = "";
        }
        boolean z = false;
        try {
            this.A01.getPackageInfo(str3, 0);
            z = true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        AttributionVisibility attributionVisibility = contentAppAttribution2.A01;
        String str4 = contentAppAttribution2.A07;
        boolean z2 = false;
        if (str4 != null && str4.length() != 0) {
            if (!(z ? attributionVisibility.A03 : attributionVisibility.A04)) {
                z2 = true;
            }
        }
        boolean zContains = A0A.contains(contentAppAttribution2.A04);
        Integer num3 = z2 ? z ? C0RG.A0u : C0RG.A15 : null;
        if (num3 == C0RG.A0u && zContains) {
            num3 = C0RG.A1G;
        }
        if (num3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ABJ abj3 = new ABJ(message, num3);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A03)).submit(new AnonymousClass958(this, abj3, 0));
        C24750yX.A0C(listenableFutureSubmit);
        AA7 aa7 = new AA7(this, abj3);
        this.A00 = new C475727j(aa7, listenableFutureSubmit);
        C273418w.A0J(this.A04, aa7, listenableFutureSubmit);
        abk = new ABK(this);
        abj = abj3;
        C9cU c9cU2 = new C9cU();
        c9cU2.A00 = abj;
        c9cU2.A01 = abk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9cU2;
    }
}
